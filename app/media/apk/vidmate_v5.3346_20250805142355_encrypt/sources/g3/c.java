package g3;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.update.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Timer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import o3.g;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: Analytics.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d  reason: collision with root package name */
    public static c f1503d;

    /* renamed from: a  reason: collision with root package name */
    public a f1504a;

    /* renamed from: b  reason: collision with root package name */
    public v2.a f1505b = new v2.a(Arrays.asList(new i3.f(), new i3.d()));

    /* renamed from: c  reason: collision with root package name */
    public ArrayList<ArrayList<String>> f1506c;

    /* compiled from: Analytics.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public f f1507a;

        /* renamed from: c  reason: collision with root package name */
        public o3.c f1509c;

        /* renamed from: d  reason: collision with root package name */
        public File f1510d;

        /* renamed from: b  reason: collision with root package name */
        public ArrayList<f> f1508b = new ArrayList<>();

        /* renamed from: f  reason: collision with root package name */
        public boolean f1511f = false;
        public ExecutorService e = Executors.newSingleThreadExecutor(new g3.a());

        /* compiled from: Analytics.java */
        /* renamed from: g3.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0022a implements n3.d<g> {
            public C0022a() {
            }

            @Override // n3.d
            public final void a(n3.a aVar, Throwable th) {
                a.this.f1509c = null;
            }
        }

        /* compiled from: Analytics.java */
        /* loaded from: classes.dex */
        public class b implements n3.f<g> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ f f1514a;

            public b(f fVar) {
                this.f1514a = fVar;
            }
        }

        public a(Context context) {
            new Timer(true).schedule(new g3.b(this), 60000L, 60000L);
            File externalFilesDir = context.getExternalFilesDir(null);
            externalFilesDir = externalFilesDir == null ? context.getFilesDir() : externalFilesDir;
            StringBuilder sb = new StringBuilder();
            sb.append(externalFilesDir.getAbsolutePath());
            String str = File.separator;
            File file = new File(c.b.b(k3.e.f(sb, str, "host"), str, "log"));
            this.f1510d = file;
            if (!file.exists()) {
                this.f1510d.mkdirs();
            }
        }

        public final void a(f fVar) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<ArrayList<String>> it = fVar.iterator();
                while (it.hasNext()) {
                    ArrayList<String> next = it.next();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("action_code", next.get(0));
                    jSONObject.put("network_type", next.get(1));
                    jSONObject.put("log_time", next.get(2));
                    if (next.size() > 3) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (int i6 = 3; i6 < next.size(); i6 += 2) {
                            jSONObject2.put(next.get(i6), next.get(i6 + 1));
                        }
                        jSONObject.put("log_content", jSONObject2);
                    }
                    jSONArray.put(jSONObject);
                }
                String jSONArray2 = jSONArray.toString();
                o3.c l6 = u1.a.l("https://log.v-videoapp.com/log");
                this.f1509c = l6;
                l6.c("request_time", String.valueOf(System.currentTimeMillis() / 1000));
                this.f1509c.c("log_id", fVar.f1520b);
                this.f1509c.d("log_data", jSONArray2);
                if (!TextUtils.isEmpty("")) {
                    this.f1509c.d("vparam_str", "");
                }
                o3.c cVar = this.f1509c;
                cVar.f3208c = new C0022a();
                cVar.f3207b = new b(fVar);
                n3.a.f3205j.post(new n3.b(cVar));
            } catch (Exception unused) {
            }
        }

        public final void b() {
            boolean z5;
            File[] listFiles;
            c.this.getClass();
            int i6 = MyApplication.f1033i;
            if (i6 != 0 && i6 != 2) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5 && !this.f1511f && (listFiles = this.f1510d.listFiles()) != null) {
                for (File file : listFiles) {
                    if (file != null && file.exists() && file.isFile()) {
                        f fVar = new f();
                        String name = file.getName();
                        StringBuilder c6 = c.b.c(".");
                        c6.append(MyApplication.f1033i);
                        if (name.endsWith(c6.toString())) {
                            File file2 = this.f1510d;
                            fVar.f1519a = file.getName();
                            try {
                                ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(new File(file2, fVar.f1519a)));
                                f fVar2 = (f) objectInputStream.readObject();
                                long currentTimeMillis = System.currentTimeMillis() / 1000;
                                fVar.addAll(fVar2);
                                fVar.f1520b = fVar2.f1520b;
                                objectInputStream.close();
                            } catch (Exception e) {
                                e.printStackTrace();
                            } catch (OutOfMemoryError unused) {
                            }
                            if (fVar.size() == 0) {
                                new File(this.f1510d, fVar.f1519a).delete();
                            } else {
                                synchronized (this.f1508b) {
                                    this.f1508b.add(fVar);
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            this.f1511f = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0045 A[DONT_GENERATE] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0047 A[Catch: all -> 0x0063, TRY_ENTER, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x0005, B:6:0x000e, B:12:0x0022, B:17:0x0028, B:22:0x002f, B:30:0x0047, B:31:0x0049, B:32:0x004a, B:34:0x0052, B:35:0x005d, B:7:0x000f, B:9:0x0019, B:10:0x0020), top: B:46:0x0001 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final synchronized void c() {
            /*
                r4 = this;
                monitor-enter(r4)
                g3.f r0 = r4.f1507a     // Catch: java.lang.Throwable -> L63
                if (r0 == 0) goto L28
                long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L63
                r2 = 1000(0x3e8, double:4.94E-321)
                long r0 = r0 / r2
                java.util.ArrayList<g3.f> r0 = r4.f1508b     // Catch: java.lang.Throwable -> L63
                monitor-enter(r0)     // Catch: java.lang.Throwable -> L63
                java.util.ArrayList<g3.f> r1 = r4.f1508b     // Catch: java.lang.Throwable -> L25
                int r1 = r1.size()     // Catch: java.lang.Throwable -> L25
                r2 = 200(0xc8, float:2.8E-43)
                if (r1 >= r2) goto L20
                java.util.ArrayList<g3.f> r1 = r4.f1508b     // Catch: java.lang.Throwable -> L25
                g3.f r2 = r4.f1507a     // Catch: java.lang.Throwable -> L25
                r1.add(r2)     // Catch: java.lang.Throwable -> L25
            L20:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L25
                r0 = 0
                r4.f1507a = r0     // Catch: java.lang.Throwable -> L63
                goto L28
            L25:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L25
                throw r1     // Catch: java.lang.Throwable -> L63
            L28:
                o3.c r0 = r4.f1509c     // Catch: java.lang.Throwable -> L63
                if (r0 == 0) goto L2e
                monitor-exit(r4)
                return
            L2e:
                r0 = 0
                com.nemo.vidmate.MyApplication r1 = com.nemo.vidmate.MyApplication.f1031g     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L63
                java.lang.String r2 = "connectivity"
                java.lang.Object r1 = r1.getSystemService(r2)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L63
                android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L63
                android.net.NetworkInfo r1 = r1.getActiveNetworkInfo()     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L63
                if (r1 == 0) goto L42
                r1 = 1
                goto L43
            L41:
            L42:
                r1 = 0
            L43:
                if (r1 != 0) goto L47
                monitor-exit(r4)
                return
            L47:
                java.util.ArrayList<g3.f> r1 = r4.f1508b     // Catch: java.lang.Throwable -> L63
                monitor-enter(r1)     // Catch: java.lang.Throwable -> L63
                java.util.ArrayList<g3.f> r2 = r4.f1508b     // Catch: java.lang.Throwable -> L60
                int r2 = r2.size()     // Catch: java.lang.Throwable -> L60
                if (r2 == 0) goto L5d
                java.util.ArrayList<g3.f> r2 = r4.f1508b     // Catch: java.lang.Throwable -> L60
                java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Throwable -> L60
                g3.f r0 = (g3.f) r0     // Catch: java.lang.Throwable -> L60
                r4.a(r0)     // Catch: java.lang.Throwable -> L60
            L5d:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L60
                monitor-exit(r4)
                return
            L60:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L60
                throw r0     // Catch: java.lang.Throwable -> L63
            L63:
                r0 = move-exception
                monitor-exit(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: g3.c.a.c():void");
        }
    }

    public static c a() {
        if (f1503d == null) {
            f1503d = new c();
        }
        return f1503d;
    }

    public final void b(ArrayList<String> arrayList) {
        if (this.f1504a == null) {
            if (this.f1506c == null) {
                this.f1506c = new ArrayList<>();
            }
            this.f1506c.add(arrayList);
            return;
        }
        ArrayList<ArrayList<String>> arrayList2 = this.f1506c;
        if (arrayList2 != null) {
            Iterator<ArrayList<String>> it = arrayList2.iterator();
            while (it.hasNext()) {
                a aVar = this.f1504a;
                aVar.e.execute(new d(aVar, it.next()));
            }
            this.f1506c = null;
        }
        a aVar2 = this.f1504a;
        aVar2.e.execute(new d(aVar2, arrayList));
    }

    public final synchronized void c(String str, Object... objArr) {
        boolean z5;
        ArrayList<String> arrayList;
        q4.d<Boolean, w2.a> a6;
        int i6 = MyApplication.f1033i;
        if (i6 != 0 && i6 != 2) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5) {
            return;
        }
        try {
            arrayList = new ArrayList<>();
            arrayList.add(str);
            arrayList.add(c1.a.l());
            arrayList.add(String.valueOf(System.currentTimeMillis() / 1000));
            int i7 = 0;
            while (i7 < objArr.length) {
                Object obj = objArr[i7];
                if (obj instanceof p3.b) {
                    Iterator<p3.a> it = ((p3.b) obj).iterator();
                    while (it.hasNext()) {
                        p3.a next = it.next();
                        arrayList.add(next.f4088a);
                        arrayList.add(next.f4089b);
                    }
                } else if (!(obj instanceof String)) {
                    return;
                } else {
                    i7++;
                    Object obj2 = objArr[i7];
                    if (obj2 == null) {
                        obj2 = "null";
                    }
                    arrayList.add((String) obj);
                    if (obj2 instanceof String) {
                        arrayList.add((String) obj2);
                    } else {
                        arrayList.add(obj2.toString());
                    }
                }
                i7++;
            }
            arrayList.add("process");
            arrayList.add(MyApplication.f1032h);
            arrayList.add("pid");
            arrayList.add(String.valueOf(Process.myPid()));
            com.nemo.vidmate.update.a aVar = a.C0015a.f1061a;
            if (aVar != null) {
                String b6 = j3.d.b(aVar.b(false));
                arrayList.add("versionPlugin");
                arrayList.add(b6);
            }
            arrayList.add("versionHost");
            arrayList.add(String.valueOf(47000));
            arrayList.add("verApk");
            arrayList.add(String.valueOf(53346));
            arrayList.add("model");
            arrayList.add(Build.MODEL);
            arrayList.add("uv_ratio");
            StringBuilder sb = new StringBuilder();
            q4.f fVar = i3.a.f1899a;
            sb.append(((Number) i3.a.f1900b.a()).intValue());
            sb.append("");
            arrayList.add(sb.toString());
            a6 = this.f1505b.a(str, arrayList);
        } catch (Exception unused) {
        }
        if (a6 != null && a6.f4122a.booleanValue()) {
            return;
        }
        b(arrayList);
    }

    public final void d() {
        a aVar = this.f1504a;
        if (aVar != null) {
            aVar.e.execute(new e(aVar));
        }
    }
}
