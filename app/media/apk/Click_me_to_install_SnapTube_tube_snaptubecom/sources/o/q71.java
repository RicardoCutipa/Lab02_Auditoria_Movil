package o;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import o.r47;
import o.vn7;
/* loaded from: classes2.dex */
public class q71 {
    public static final Charset d = Charset.forName("UTF-8");
    public final Context a;
    public final e15 b;
    public final zh2 c;

    public q71(Context context, e15 e15Var, zh2 zh2Var) {
        this.a = context;
        this.b = e15Var;
        this.c = zh2Var;
    }

    public static File b(File file, String str) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return null;
        }
        for (File file2 : listFiles) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    public static void h(zh2 zh2Var, String str, String str2, String str3) {
        j(new File(zh2Var.h(str), str3), str2);
    }

    public static void j(File file, String str) {
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), d));
        } catch (IOException unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            bufferedWriter.write(str);
            CommonUtils.e(bufferedWriter, "Failed to close " + file);
        } catch (IOException unused2) {
            bufferedWriter2 = bufferedWriter;
            CommonUtils.e(bufferedWriter2, "Failed to close " + file);
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            CommonUtils.e(bufferedWriter2, "Failed to close " + file);
            throw th;
        }
    }

    public r47 a(String str) {
        String str2;
        File h = this.c.h(str);
        File file = new File(h, UpgradeConfig.STATUS_PENDING);
        jb4 f = jb4.f();
        f.i("Minidump directory: " + file.getAbsolutePath());
        File b = b(file, ".dmp");
        jb4 f2 = jb4.f();
        StringBuilder sb = new StringBuilder();
        sb.append("Minidump file ");
        if (b != null && b.exists()) {
            str2 = "exists";
        } else {
            str2 = "does not exist";
        }
        sb.append(str2);
        f2.i(sb.toString());
        r47.b bVar = new r47.b();
        if (h != null && h.exists() && file.exists()) {
            bVar.l(b(file, ".dmp")).k(b(h, ".device_info")).n(new File(h, "session.json")).h(new File(h, "app.json")).j(new File(h, "device.json")).m(new File(h, "os.json"));
        }
        return bVar.i();
    }

    public boolean c(String str) {
        File file = a(str).a;
        if (file != null && file.exists()) {
            return true;
        }
        return false;
    }

    public boolean d(String str, String str2, long j, vn7 vn7Var) {
        File h = this.c.h(str);
        if (h != null) {
            try {
                if (this.b.a(h.getCanonicalPath(), this.a.getAssets())) {
                    e(str, str2, j);
                    f(str, vn7Var.a());
                    i(str, vn7Var.d());
                    g(str, vn7Var.c());
                    return true;
                }
                return false;
            } catch (IOException e) {
                jb4.f().e("Error initializing Crashlytics NDK", e);
                return false;
            }
        }
        return false;
    }

    public void e(String str, String str2, long j) {
        h(this.c, str, u47.b(str, str2, j), "session.json");
    }

    public void f(String str, vn7.a aVar) {
        h(this.c, str, u47.c(aVar.a(), aVar.f(), aVar.g(), aVar.e(), aVar.c(), aVar.d().d(), aVar.d().e()), "app.json");
    }

    public void g(String str, vn7.b bVar) {
        h(this.c, str, u47.d(bVar.a(), bVar.g(), bVar.b(), bVar.j(), bVar.d(), bVar.e(), bVar.i(), bVar.f(), bVar.h()), "device.json");
    }

    public void i(String str, vn7.c cVar) {
        h(this.c, str, u47.e(cVar.d(), cVar.c(), cVar.b()), "os.json");
    }
}
