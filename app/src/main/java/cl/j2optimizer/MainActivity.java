package cl.j2optimizer;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.usage.StorageStatsManager;
import android.app.usage.StorageStats;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.storage.StorageManager;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.provider.DocumentsContract;
import android.provider.Settings;
import android.view.View;
import android.widget.*;
import java.io.File;
import java.util.*;

public final class MainActivity extends Activity {
    private final int BG=Color.rgb(16,24,25), PANEL=Color.rgb(26,39,40), INK=Color.rgb(239,248,245), MUTED=Color.rgb(172,196,190), ACCENT=Color.rgb(120,221,193);
    private LinearLayout body;
    private String screen="home";
    private volatile int generation=0;
    private Uri selectedTree;
    private boolean cleanupScan=false;
    private final HashSet<String> selectedDocs=new HashSet<>();
    private static final int PICK_FOLDER=100;
    private static final long MB=1024L*1024;
    private int dp(float n){return Math.round(n*getResources().getDisplayMetrics().density);}
    @Override public void onCreate(Bundle b){super.onCreate(b);home();}
    @Override protected void onResume(){super.onResume();if("home".equals(screen))home();}
    @Override protected void onDestroy(){generation++;super.onDestroy();}
    @Override public void onBackPressed(){if(!"home".equals(screen))home();else super.onBackPressed();}
    private GradientDrawable bg(int color,int radius){GradientDrawable g=new GradientDrawable();g.setColor(color);g.setCornerRadius(dp(radius));return g;}
    private void base(String page,String title,String subtitle){
        generation++;screen=page; ScrollView scroll=new ScrollView(this);scroll.setFillViewport(true);scroll.setFitsSystemWindows(true);scroll.setBackgroundColor(BG);
        body=new LinearLayout(this);body.setOrientation(LinearLayout.VERTICAL);body.setPadding(dp(16),dp(18),dp(16),dp(24));scroll.addView(body);setContentView(scroll);
        if(!"home".equals(page))button(body,"‹  Inicio",()->home());
        text(body,title,27,INK,true);text(body,subtitle,14,MUTED,false);space(body,12);
    }
    private TextView text(LinearLayout target,String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);t.setLineSpacing(dp(2),1f);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);target.addView(t,new LinearLayout.LayoutParams(-1,-2));return t;}
    private void space(LinearLayout p,int n){View v=new View(this);p.addView(v,new LinearLayout.LayoutParams(1,dp(n)));}
    private LinearLayout card(){LinearLayout p=new LinearLayout(this);p.setOrientation(LinearLayout.VERTICAL);p.setPadding(dp(14),dp(14),dp(14),dp(14));p.setBackground(bg(PANEL,14));body.addView(p,new LinearLayout.LayoutParams(-1,-2));space(body,10);return p;}
    private void button(LinearLayout target,String name,Runnable run){Button b=new Button(this);b.setText(name);b.setAllCaps(false);b.setTextSize(14);b.setTextColor(ACCENT);b.setGravity(android.view.Gravity.CENTER_VERTICAL|android.view.Gravity.START);b.setPadding(dp(14),dp(6),dp(12),dp(6));b.setBackground(bg(Color.rgb(35,54,53),9));LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=dp(7);b.setMinHeight(dp(48));target.addView(b,lp);b.setOnClickListener(v->run.run());}
    private void meter(String name,String detail,int percent,String note){LinearLayout p=card();text(p,name,16,INK,true);text(p,detail,23,ACCENT,true);ProgressBar bar=new ProgressBar(this,null,android.R.attr.progressBarStyleHorizontal);bar.setMax(100);bar.setProgress(Math.max(0,Math.min(100,percent)));p.addView(bar,new LinearLayout.LayoutParams(-1,dp(12)));text(p,note,13,MUTED,false);}
    private String bytes(long x){if(x<0)return "Desconocido";if(x>=1024L*MB)return String.format(Locale.US,"%.2f GB",x/(1024.0*MB));if(x>=MB)return String.format(Locale.US,"%.0f MB",x/(double)MB);return String.format(Locale.US,"%.0f KB",x/1024.0);}
    private int pct(long a,long b){return b<=0?0:(int)Math.min(100,Math.max(0,Math.round(100.0*a/b)));}
    private void home(){
        base("home","J2 Core Optimizer","Diagnóstico y mantenimiento · Sin root");
        ActivityManager am=(ActivityManager)getSystemService(ACTIVITY_SERVICE);ActivityManager.MemoryInfo mem=new ActivityManager.MemoryInfo();am.getMemoryInfo(mem);
        meter("Memoria RAM",bytes(mem.availMem)+" disponibles",pct(mem.totalMem-mem.availMem,mem.totalMem),mem.lowMemory?"Android informa presión de memoria.":"Memoria utilizada incluye memoria que Android puede recuperar.");
        StatFs fs=new StatFs(Environment.getDataDirectory().getPath());long total=fs.getTotalBytes(),free=fs.getAvailableBytes();
        meter("Almacenamiento",bytes(free)+" libres",pct(total-free,total),free<500*MB?"Espacio escaso. Revisa archivos grandes y aplicaciones.":"Total de la partición de datos: "+bytes(total));
        Intent battery=registerReceiver(null,new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        if(battery!=null){int level=battery.getIntExtra(BatteryManager.EXTRA_LEVEL,-1),scale=battery.getIntExtra(BatteryManager.EXTRA_SCALE,-1),temp=battery.getIntExtra(BatteryManager.EXTRA_TEMPERATURE,Integer.MIN_VALUE);String t=temp==Integer.MIN_VALUE?"Temperatura no disponible":String.format(Locale.US,"Temperatura de batería: %.1f °C",temp/10.0);if(level>=0&&scale>0)meter("Batería",pct(level,scale)+" %",pct(level,scale),t);}
        button(body,"Liberar RAM",()->ram());button(body,"Liberar espacio",()->clean());button(body,"Analizar caché de aplicaciones",()->cacheReport());button(body,"Revisar y optimizar",()->guide());button(body,"Administrar aplicaciones",()->apps());button(body,"Buscar archivos grandes",()->{cleanupScan=false;pick();});button(body,"Ajustes de batería",()->open(Settings.ACTION_BATTERY_SAVER_SETTINGS,Settings.ACTION_SETTINGS));button(body,"Actualizar diagnóstico",()->home());
        space(body,12);text(body,"No funciona en segundo plano ni modifica archivos sin confirmación.",12,MUTED,false);
    }

    private long availableRam(){
        ActivityManager am=(ActivityManager)getSystemService(ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo info=new ActivityManager.MemoryInfo();am.getMemoryInfo(info);return info.availMem;
    }
    private long availableDisk(){return new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes();}
    private String delta(long before,long after){return (after>=before?"+":"−")+bytes(Math.abs(after-before));}
    private List<ApplicationInfo> userApps(){
        ArrayList<ApplicationInfo> out=new ArrayList<>();PackageManager pm=getPackageManager();
        for(ApplicationInfo a:pm.getInstalledApplications(0)){
            if((a.flags&ApplicationInfo.FLAG_SYSTEM)!=0||(a.flags&ApplicationInfo.FLAG_UPDATED_SYSTEM_APP)!=0||a.packageName.equals(getPackageName()))continue;
            if(pm.getLaunchIntentForPackage(a.packageName)!=null)out.add(a);
        }
        Collections.sort(out,(a,b)->a.loadLabel(pm).toString().compareToIgnoreCase(b.loadLabel(pm).toString()));return out;
    }
    private void appSettings(String pkg){try{startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,Uri.parse("package:"+pkg)));}catch(Exception e){toast("No se pudieron abrir los ajustes.");}}
    private void ram(){
        base("ram","Liberar RAM","Selecciona aplicaciones que no estés usando. No se cierran aplicaciones del sistema.");
        LinearLayout p=card();text(p,bytes(availableRam())+" disponibles ahora",23,ACCENT,true);
        text(p,"Android administra la memoria automáticamente. Cerrar procesos puede retrasar notificaciones, interrumpir tareas o aumentar el consumo si se reinician. No selecciones apps de mensajería, música, descargas o trabajo activo.",14,MUTED,false);
        if(Build.VERSION.SDK_INT>=34){text(body,"Android 14 o superior impide cerrar procesos de otras apps desde aquí.",14,INK,true);button(body,"Administrar aplicaciones",()->apps());return;}
        final ArrayList<ApplicationInfo> chosen=new ArrayList<>();final TextView status=text(body,"0 aplicaciones seleccionadas",14,ACCENT,true);
        button(body,"Liberar RAM de las seleccionadas",()->{
            if(chosen.isEmpty()){toast("Selecciona al menos una aplicación.");return;}
            final ArrayList<ApplicationInfo> targets=new ArrayList<>(chosen);
            new AlertDialog.Builder(this).setTitle("¿Cerrar procesos en segundo plano?").setMessage("Se solicitará a Android cerrar procesos en segundo plano de "+targets.size()+" aplicaciones. No se garantiza que haya procesos activos ni que se libere RAM.").setNegativeButton("Cancelar",null).setPositiveButton("Continuar",(d,w)->runRam(targets)).show();
        });
        try{PackageManager pm=getPackageManager();List<ApplicationInfo> apps=userApps();if(apps.isEmpty())text(body,"No se encontraron aplicaciones seleccionables.",14,MUTED,false);
            for(ApplicationInfo a:apps){CheckBox cb=new CheckBox(this);cb.setText(a.loadLabel(pm));cb.setTextColor(INK);cb.setPadding(dp(4),dp(6),dp(4),dp(6));body.addView(cb);cb.setOnCheckedChangeListener((v,checked)->{if(checked)chosen.add(a);else chosen.remove(a);status.setText(chosen.size()+" aplicaciones seleccionadas");});}
        }catch(Exception e){text(body,"No fue posible consultar las aplicaciones.",14,MUTED,false);}
    }
    private void runRam(List<ApplicationInfo> apps){
        base("ramResult","Resultado de RAM","Midiendo memoria disponible antes y después.");
        long before=availableRam();int sent=0;
        ActivityManager am=(ActivityManager)getSystemService(ACTIVITY_SERVICE);
        for(ApplicationInfo a:apps){try{am.killBackgroundProcesses(a.packageName);sent++;}catch(Exception ignored){}}
        final int requests=sent,gen=generation;
        text(body,"Solicitudes enviadas: "+requests,15,INK,true);
        text(body,"Antes: "+bytes(before),18,INK,false);
        new Handler(Looper.getMainLooper()).postDelayed(()->{if(gen!=generation||isFinishing())return;long after=availableRam();LinearLayout p=card();text(p,"Después: "+bytes(after),22,ACCENT,true);text(p,"Variación observada: "+delta(before,after),18,INK,true);text(p,"La variación es una medición del sistema, no una cantidad atribuible con certeza a esta acción. Las aplicaciones pueden reiniciarse.",13,MUTED,false);button(body,"Volver al inicio",()->home());},1600);
    }
    private void clean(){
        base("clean","Liberar espacio","Revisa archivos y caché antes de borrar. No se eliminan fotos ni datos automáticamente.");
        LinearLayout p=card();text(p,bytes(availableDisk())+" libres",23,ACCENT,true);
        button(p,"Buscar APK antiguos y temporales",()->{cleanupScan=true;pick();});
        button(p,"Buscar archivos pesados",()->{cleanupScan=false;pick();});
        button(p,"Ver caché por aplicación",()->cacheReport());
        button(p,"Abrir almacenamiento del sistema",()->open("android.os.storage.action.MANAGE_STORAGE",Settings.ACTION_INTERNAL_STORAGE_SETTINGS));
        button(p,"Limpiar caché de J2 Core Optimizer",()->new AlertDialog.Builder(this).setTitle("Limpiar caché propia").setMessage("Solo se borrarán archivos temporales del optimizador, no los de otras aplicaciones.").setNegativeButton("Cancelar",null).setPositiveButton("Limpiar",(d,w)->clearOwn()).show());
        text(body,"Para limpiar la caché de otras apps, utiliza su pantalla de almacenamiento en Ajustes. No pulses Borrar datos si quieres conservar sus archivos y sesiones.",14,MUTED,false);
    }
    private long clearCacheDirectory(File root,File file)throws java.io.IOException{
        if(file==null||!file.exists())return 0;
        String rootPath=root.getCanonicalPath(),path=file.getCanonicalPath();
        if(!path.startsWith(rootPath+File.separator))return 0;
        if(file.isDirectory()){long n=0;File[] children=file.listFiles();if(children!=null)for(File c:children)n+=clearCacheDirectory(root,c);file.delete();return n;}
        long n=file.length();return file.delete()?n:0;
    }
    private void clearOwn(){
        base("cacheResult","Caché propia","Limpieza de archivos temporales del optimizador.");
        long before=availableDisk(),removed=0;
        File[] roots={getCacheDir(),getExternalCacheDir()};
        for(File root:roots){if(root==null)continue;File[] files=root.listFiles();if(files!=null)for(File file:files){try{removed+=clearCacheDirectory(root,file);}catch(Exception ignored){}}}
        text(body,"Archivos eliminados: "+bytes(removed),22,ACCENT,true);text(body,"Espacio libre antes: "+bytes(before),15,INK,false);text(body,"Espacio libre después: "+bytes(availableDisk()),15,INK,false);button(body,"Más opciones de limpieza",()->clean());
    }
    private boolean hasUsageAccess(){
        try{AppOpsManager ops=(AppOpsManager)getSystemService(APP_OPS_SERVICE);return ops.checkOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS,Process.myUid(),getPackageName())==AppOpsManager.MODE_ALLOWED;}catch(Exception e){return false;}
    }
    private static final class CacheRow{String name,pkg;long cache;CacheRow(String n,String p,long c){name=n;pkg=p;cache=c;}}
    private void cacheReport(){
        base("appCache","Caché de aplicaciones","Consulta local de tamaños. Android no permite borrar directamente la caché de otras apps.");
        if(!hasUsageAccess()){
            text(body,"Para medir la caché de otras aplicaciones, Android requiere acceso de uso. Es opcional; no se envía información a internet.",15,MUTED,false);
            button(body,"Conceder acceso de uso",()->open(Settings.ACTION_USAGE_ACCESS_SETTINGS,Settings.ACTION_SETTINGS));button(body,"Actualizar análisis",()->cacheReport());button(body,"Abrir lista de aplicaciones sin permiso",()->apps());return;
        }
        text(body,"Analizando aplicaciones visibles…",14,MUTED,false);final int gen=generation;
        new Thread(()->{ArrayList<CacheRow> rows=new ArrayList<>();int failures=0;
            try{StorageStatsManager sm=(StorageStatsManager)getSystemService(STORAGE_STATS_SERVICE);PackageManager pm=getPackageManager();
                for(ApplicationInfo a:pm.getInstalledApplications(0)){if(gen!=generation)return;if(a.packageName.equals(getPackageName()))continue;try{StorageStats stat=sm.queryStatsForPackage(a.storageUuid==null?StorageManager.UUID_DEFAULT:a.storageUuid,a.packageName,Process.myUserHandle());rows.add(new CacheRow(a.loadLabel(pm).toString(),a.packageName,stat.getCacheBytes()));}catch(Exception e){failures++;}}
            }catch(Exception e){failures++;}
            Collections.sort(rows,(a,b)->Long.compare(b.cache,a.cache));final int failed=failures;
            runOnUiThread(()->{if(gen!=generation||isFinishing())return;body.removeViewAt(body.getChildCount()-1);
                text(body,"Ordenadas por caché. Toca una app y entra a Almacenamiento → Borrar caché.",14,MUTED,false);
                if(failed>0)text(body,"No se pudo medir la caché de "+failed+" aplicaciones.",13,MUTED,false);
                if(rows.isEmpty())text(body,"No hay mediciones disponibles.",14,MUTED,false);
                for(CacheRow row:rows)button(body,row.name+" · caché "+bytes(row.cache),()->appSettings(row.pkg));
                button(body,"Actualizar análisis",()->cacheReport());
            });
        }).start();
    }
    private boolean isCleanupCandidate(String name){
        if(name==null)return false;String n=name.toLowerCase(Locale.ROOT);
        return n.endsWith(".apk")||n.endsWith(".tmp")||n.endsWith(".temp");
    }
    private void bulkDelete(Uri tree,List<Doc> docs){
        final ArrayList<Doc> targets=new ArrayList<>();long estimate=0;
        for(Doc d:docs)if(selectedDocs.contains(d.id)&&(d.flags&DocumentsContract.Document.FLAG_SUPPORTS_DELETE)!=0){targets.add(d);estimate+=d.size;}
        if(targets.isEmpty()){toast("Selecciona archivos que se puedan eliminar.");return;}
        StringBuilder names=new StringBuilder();for(int i=0;i<Math.min(8,targets.size());i++)names.append("\n• ").append(targets.get(i).name);if(targets.size()>8)names.append("\n… y ").append(targets.size()-8).append(" más");
        new AlertDialog.Builder(this).setTitle("¿Eliminar "+targets.size()+" archivos?").setMessage("Tamaño estimado: "+bytes(estimate)+". La eliminación puede ser irreversible. Revisa que no necesites los archivos."+names).setNegativeButton("Cancelar",null).setPositiveButton("Eliminar",(d,w)->{
            base("deleteResult","Resultado de limpieza","Eliminando solo los archivos que seleccionaste…");final int gen=generation;final long before=availableDisk();
            new Thread(()->{long removed=0;int count=0,failed=0;
                for(Doc doc:targets){try{if(DocumentsContract.deleteDocument(getContentResolver(),DocumentsContract.buildDocumentUriUsingTree(tree,doc.id))){count++;removed+=doc.size;}else failed++;}catch(Exception e){failed++;}}
                final long sum=removed;final int ok=count,errors=failed;final long after=availableDisk();
                runOnUiThread(()->{if(gen!=generation||isFinishing())return;LinearLayout p=card();text(p,ok+" archivos eliminados",22,ACCENT,true);text(p,"Tamaño de archivos: "+bytes(sum),16,INK,true);text(p,"Espacio interno antes: "+bytes(before)+"\nDespués: "+bytes(after)+"\nVariación: "+delta(before,after),14,MUTED,false);if(errors>0)text(p,errors+" archivos no se pudieron eliminar.",14,INK,false);text(p,"Si la carpeta está en una tarjeta SD, su espacio no se refleja en la memoria interna.",13,MUTED,false);button(body,"Volver a analizar",()->scan(tree));button(body,"Inicio",()->home());});
            }).start();
        }).show();
    }

    private void guide(){base("guide","Optimización segura","Acciones reales que puedes realizar sin root. Cada cambio es opcional.");
        LinearLayout a=card();text(a,"1 · Liberar almacenamiento",19,INK,true);text(a,"Deja espacio libre eliminando archivos innecesarios. En las aplicaciones, elige Borrar caché, no Borrar datos si quieres conservar tu información.",14,MUTED,false);button(a,"Abrir administrador de almacenamiento",()->open("android.os.storage.action.MANAGE_STORAGE",Settings.ACTION_INTERNAL_STORAGE_SETTINGS));button(a,"Buscar archivos grandes",()->{cleanupScan=false;pick();});
        LinearLayout b=card();text(b,"2 · Reducir carga de aplicaciones",19,INK,true);text(b,"Desinstala aplicaciones que no utilizas. En los ajustes de cada app, revisa las opciones de batería o desactivación si están disponibles. Evita cerrar todos los procesos repetidamente.",14,MUTED,false);button(b,"Ver aplicaciones instaladas",()->apps());
        LinearLayout c=card();text(c,"3 · Animaciones y pantalla",19,INK,true);text(c,"Para una interfaz más ágil, en Opciones de desarrollador cambia las tres escalas de animación a 0,5x o desactívalas. Si no aparecen, activa el menú tocando siete veces Número de compilación en Información de software. No cambies otros ajustes.",14,MUTED,false);button(c,"Opciones de desarrollador",()->open(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS,Settings.ACTION_DEVICE_INFO_SETTINGS));button(c,"Ajustes de pantalla",()->open(Settings.ACTION_DISPLAY_SETTINGS,Settings.ACTION_SETTINGS));
        LinearLayout d=card();text(d,"4 · Batería",19,INK,true);text(d,"Reduce brillo y limita la actividad innecesaria. El ahorro de batería puede reducir el rendimiento y retrasar notificaciones: úsalo cuando necesites autonomía.",14,MUTED,false);button(d,"Abrir ahorro de batería",()->open(Settings.ACTION_BATTERY_SAVER_SETTINGS,Settings.ACTION_SETTINGS));
    }
    private void open(String action,String fallback){try{startActivity(new Intent(action));}catch(Exception e){try{startActivity(new Intent(fallback));}catch(Exception x){toast("Este ajuste no está disponible en tu versión de Android.");}}}
    private void toast(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}
    private static final class AppRow{String name,pkg;long size;AppRow(String n,String p,long s){name=n;pkg=p;size=s;}}
    private void apps(){base("apps","Aplicaciones","Ordenadas por tamaño del APK. No incluye datos ni caché. Toca una para abrir sus ajustes.");text(body,"Cargando…",14,MUTED,false);final int gen=generation;
        new Thread(()->{List<AppRow> rows=new ArrayList<>();PackageManager pm=getPackageManager();try{for(ApplicationInfo app:pm.getInstalledApplications(0)){if((app.flags&ApplicationInfo.FLAG_SYSTEM)!=0&&(app.flags&ApplicationInfo.FLAG_UPDATED_SYSTEM_APP)==0)continue;if(app.packageName.equals(getPackageName()))continue;long s=app.sourceDir==null?0:new File(app.sourceDir).length();if(app.splitSourceDirs!=null)for(String path:app.splitSourceDirs)s+=new File(path).length();rows.add(new AppRow(app.loadLabel(pm).toString(),app.packageName,s));}rows.sort((a,b)->Long.compare(b.size,a.size));}catch(Exception ignored){}
            runOnUiThread(()->{if(gen!=generation||isFinishing())return;body.removeViewAt(body.getChildCount()-1);text(body,rows.size()+" aplicaciones de usuario o actualizadas",13,MUTED,false);for(AppRow app:rows){button(body,app.name+" · "+bytes(app.size),()->{try{startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,Uri.parse("package:"+app.pkg)));}catch(Exception e){toast("No se pudieron abrir los ajustes.");}});}});
        }).start();}
    private void pick(){try{startActivityForResult(new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_GRANT_WRITE_URI_PERMISSION),PICK_FOLDER);}catch(Exception e){toast("No se encontró el selector de carpetas de Android.");}}
    @Override protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);if(request==PICK_FOLDER&&result==RESULT_OK&&data!=null&&data.getData()!=null){selectedTree=data.getData();scan(selectedTree);}}
    private static final class Doc{String id,name;long size;int flags;Doc(String i,String n,long s,int f){id=i;name=n;size=s;flags=f;}}
    private void scan(Uri tree){base("files",cleanupScan?"APK y temporales":"Archivos grandes","Solo se revisa la carpeta que seleccionaste. Ningún archivo está marcado inicialmente.");selectedDocs.clear();final boolean candidates=cleanupScan;text(body,candidates?"Buscando APK y posibles temporales…":"Analizando archivos de 5 MB o más…",14,MUTED,false);final int gen=generation;
        new Thread(()->{ArrayList<Doc> found=new ArrayList<>();ArrayDeque<String> pending=new ArrayDeque<>();HashSet<String> seen=new HashSet<>();int visited=0;boolean partial=false;try{pending.add(DocumentsContract.getTreeDocumentId(tree));while(!pending.isEmpty()&&visited<3000){if(gen!=generation)return;String parent=pending.removeFirst();if(!seen.add(parent))continue;Uri children=DocumentsContract.buildChildDocumentsUriUsingTree(tree,parent);String[] columns={DocumentsContract.Document.COLUMN_DOCUMENT_ID,DocumentsContract.Document.COLUMN_DISPLAY_NAME,DocumentsContract.Document.COLUMN_MIME_TYPE,DocumentsContract.Document.COLUMN_SIZE,DocumentsContract.Document.COLUMN_FLAGS};try(Cursor cursor=getContentResolver().query(children,columns,null,null,null)){if(cursor==null){partial=true;continue;}while(cursor.moveToNext()){if(gen!=generation)return;if(visited>=3000){partial=true;break;}visited++;String id=cursor.getString(0),name=cursor.getString(1),mime=cursor.getString(2);if(id==null)continue;if(DocumentsContract.Document.MIME_TYPE_DIR.equals(mime)){pending.addLast(id);continue;}long size=cursor.isNull(3)?-1:cursor.getLong(3);if(size>=0&&(candidates?isCleanupCandidate(name):size>=5*MB))found.add(new Doc(id,name==null?"Archivo":name,size,cursor.getInt(4)));}}catch(Exception ex){partial=true;}}if(!pending.isEmpty())partial=true;}catch(Exception e){partial=true;}found.sort((a,b)->Long.compare(b.size,a.size));final boolean incomplete=partial;final int count=visited;runOnUiThread(()->{if(gen!=generation||isFinishing())return;body.removeViewAt(body.getChildCount()-1);text(body,count+" elementos revisados · "+found.size()+" coincidencias",14,INK,true);if(incomplete)text(body,"Revisión parcial: límite de 3000 elementos o acceso restringido.",13,MUTED,false);if(found.isEmpty())text(body,"No se encontraron archivos que coincidan.",14,MUTED,false);if(found.size()>100)text(body,"Se muestran los 100 archivos más grandes.",13,MUTED,false);if(candidates)text(body,"Los instaladores APK pueden ser respaldos útiles. Los temporales pueden estar en uso. Revisa antes de eliminar.",14,MUTED,false);final TextView selected=text(body,"0 seleccionados",14,ACCENT,true);button(body,"Eliminar seleccionados",()->bulkDelete(tree,found));for(int i=0;i<Math.min(100,found.size());i++){Doc doc=found.get(i);CheckBox cb=new CheckBox(this);cb.setText(doc.name+" · "+bytes(doc.size));cb.setTextColor(INK);cb.setEnabled((doc.flags&DocumentsContract.Document.FLAG_SUPPORTS_DELETE)!=0);body.addView(cb);cb.setOnCheckedChangeListener((v,checked)->{if(checked)selectedDocs.add(doc.id);else selectedDocs.remove(doc.id);long sum=0;for(Doc item:found)if(selectedDocs.contains(item.id))sum+=item.size;selected.setText(selectedDocs.size()+" seleccionados · "+bytes(sum));});button(body,"Revisar archivo",()->document(tree,doc));}button(body,"Elegir otra carpeta",()->pick());});}).start();}
    private void document(Uri tree,Doc doc){Uri uri=DocumentsContract.buildDocumentUriUsingTree(tree,doc.id);AlertDialog.Builder b=new AlertDialog.Builder(this).setTitle(doc.name).setMessage("Tamaño: "+bytes(doc.size)+"\nPuedes abrirlo para comprobar su contenido antes de eliminarlo.").setNegativeButton("Cancelar",null).setNeutralButton("Abrir",(d,w)->{try{String type=getContentResolver().getType(uri);Intent i=new Intent(Intent.ACTION_VIEW).setDataAndType(uri,type==null?"*/*":type).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);startActivity(i);}catch(Exception e){toast("No se pudo abrir el archivo.");}});if((doc.flags&DocumentsContract.Document.FLAG_SUPPORTS_DELETE)!=0)b.setPositiveButton("Eliminar…",(d,w)->new AlertDialog.Builder(this).setTitle("¿Eliminar definitivamente?").setMessage(doc.name+"\nLa eliminación puede ser irreversible.").setNegativeButton("Cancelar",null).setPositiveButton("Eliminar",(a,c)->{try{if(DocumentsContract.deleteDocument(getContentResolver(),uri)){toast("Archivo eliminado.");scan(tree);}else toast("No se pudo eliminar.");}catch(Exception e){toast("No hay permiso para eliminar el archivo.");}}).show());b.show();}
}
