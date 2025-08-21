package k3;

import f4.e;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import org.json.JSONObject;
/* compiled from: PluginApkUpdater.kt */
/* loaded from: classes.dex */
public final class g implements m3.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f2165a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ v3.e<q4.d<d3.b, String>> f2166b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d3.b f2167c;

    public g(d3.b bVar, f fVar, e.a aVar) {
        this.f2165a = fVar;
        this.f2166b = aVar;
        this.f2167c = bVar;
    }

    @Override // m3.c
    public final void a(String str, String str2, d3.b bVar) {
        y4.f.f(str, "url");
        y4.f.f(str2, "path");
        y4.f.f(bVar, "updateInfo");
        boolean z5 = j3.c.f2079a;
        j3.c.f2080b.c("pluginUpdate", "what", "dlBegin", "versionTo", Long.valueOf(j3.d.c(bVar)));
        this.f2165a.getClass();
    }

    @Override // m3.c
    public final void b(String str, String str2, d3.b bVar, int i6, Exception exc) {
        Exception exc2;
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace;
        y4.f.f(str, "url");
        y4.f.f(str2, "path");
        y4.f.f(bVar, "updateInfo");
        this.f2165a.getClass();
        boolean z5 = j3.c.f2079a;
        g3.c cVar = j3.c.f2080b;
        Object[] objArr = new Object[8];
        objArr[0] = "what";
        objArr[1] = "dlError";
        objArr[2] = "versionTo";
        objArr[3] = Long.valueOf(j3.d.c(bVar));
        objArr[4] = "reason";
        Object obj = "-";
        if (exc == null) {
            exc2 = "-";
        } else {
            exc2 = exc;
        }
        objArr[5] = exc2;
        objArr[6] = "at";
        if (exc != null && (stackTrace = exc.getStackTrace()) != null) {
            stackTraceElement = stackTrace[0];
        } else {
            stackTraceElement = null;
        }
        if (stackTraceElement != null) {
            obj = stackTraceElement;
        }
        objArr[7] = obj;
        cVar.c("pluginUpdate", objArr);
        ((e.a) this.f2166b).a(new a(String.valueOf(i6), exc));
    }

    @Override // m3.c
    public final void c(String str, String str2, d3.b bVar) {
        y4.f.f(str, "url");
        y4.f.f(str2, "path");
        y4.f.f(bVar, "updateInfo");
    }

    @Override // m3.c
    public final void d(String str, String str2, d3.b bVar) {
        boolean equalsIgnoreCase;
        y4.f.f(str, "url");
        y4.f.f(str2, "path");
        y4.f.f(bVar, "updateInfo");
        if (!e3.d.f1199a.exists()) {
            ((e.a) this.f2166b).a(new a("download file not exist"));
            return;
        }
        JSONObject jSONObject = new JSONObject(bVar.f1147l);
        String string = jSONObject.getString("UUID");
        boolean z5 = false;
        String string2 = jSONObject.getJSONArray("plugins").getJSONObject(0).getString("hash");
        File file = e3.d.f1199a;
        y4.f.e(file, "newPluginFile");
        String c6 = j3.g.c(file);
        if (string2 == null) {
            equalsIgnoreCase = false;
        } else {
            equalsIgnoreCase = string2.equalsIgnoreCase(c6);
        }
        if (!equalsIgnoreCase) {
            e3.d.f1199a.delete();
            this.f2165a.getClass();
            v3.e<q4.d<d3.b, String>> eVar = this.f2166b;
            ((e.a) eVar).a(new a("md5 not match, expect=" + string2 + ", fileMd5=" + c6));
            return;
        }
        g3.c cVar = j3.c.f2080b;
        cVar.c("pluginUpdate", "what", "dlSuccess", "versionTo", Long.valueOf(j3.d.c(bVar)));
        cVar.d();
        e3.d.f1201c.delete();
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(e3.d.f1201c)));
        try {
            bufferedWriter.write(this.f2167c.f1147l);
            bufferedWriter.flush();
            c1.a.j(bufferedWriter, null);
            v3.e<q4.d<d3.b, String>> eVar2 = this.f2166b;
            q4.d dVar = new q4.d(this.f2167c, string);
            e.a aVar = (e.a) eVar2;
            if (aVar.get() == a4.b.f138a) {
                z5 = true;
            }
            if (!z5) {
                aVar.f1351a.e(dVar);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c1.a.j(bufferedWriter, th);
                throw th2;
            }
        }
    }
}
