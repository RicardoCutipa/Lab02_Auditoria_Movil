package o;

import android.text.TextUtils;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class ei1 implements a67 {
    public final String a;
    public final i73 b;
    public final jb4 c;

    public ei1(String str, i73 i73Var) {
        this(str, i73Var, jb4.f());
    }

    @Override // o.a67
    public JSONObject a(z57 z57Var, boolean z) {
        if (z) {
            try {
                Map f = f(z57Var);
                a73 b = b(d(f), z57Var);
                jb4 jb4Var = this.c;
                jb4Var.b("Requesting settings from " + this.a);
                jb4 jb4Var2 = this.c;
                jb4Var2.i("Settings query params were: " + f);
                return g(b.c());
            } catch (IOException e) {
                this.c.e("Settings request failed.", e);
                return null;
            }
        }
        throw new RuntimeException("An invalid data collection token was used.");
    }

    public final a73 b(a73 a73Var, z57 z57Var) {
        c(a73Var, "X-CRASHLYTICS-GOOGLE-APP-ID", z57Var.a);
        c(a73Var, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        c(a73Var, "X-CRASHLYTICS-API-CLIENT-VERSION", r61.l());
        c(a73Var, HttpHeader.KEY_ACCEPT, "application/json");
        c(a73Var, "X-CRASHLYTICS-DEVICE-MODEL", z57Var.b);
        c(a73Var, "X-CRASHLYTICS-OS-BUILD-VERSION", z57Var.c);
        c(a73Var, "X-CRASHLYTICS-OS-DISPLAY-VERSION", z57Var.d);
        c(a73Var, "X-CRASHLYTICS-INSTALLATION-ID", z57Var.e.a());
        return a73Var;
    }

    public final void c(a73 a73Var, String str, String str2) {
        if (str2 != null) {
            a73Var.d(str, str2);
        }
    }

    public a73 d(Map map) {
        a73 a = this.b.a(this.a, map);
        return a.d("User-Agent", "Crashlytics Android SDK/" + r61.l()).d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    public final JSONObject e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            jb4 jb4Var = this.c;
            jb4Var.l("Failed to parse settings JSON from " + this.a, e);
            jb4 jb4Var2 = this.c;
            jb4Var2.k("Settings response " + str);
            return null;
        }
    }

    public final Map f(z57 z57Var) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", z57Var.h);
        hashMap.put("display_version", z57Var.g);
        hashMap.put("source", Integer.toString(z57Var.i));
        String str = z57Var.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public JSONObject g(k73 k73Var) {
        int b = k73Var.b();
        jb4 jb4Var = this.c;
        jb4Var.i("Settings response code was: " + b);
        if (h(b)) {
            return e(k73Var.a());
        }
        jb4 jb4Var2 = this.c;
        jb4Var2.d("Settings request failed; (status: " + b + ") from " + this.a);
        return null;
    }

    public boolean h(int i) {
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            return false;
        }
        return true;
    }

    public ei1(String str, i73 i73Var, jb4 jb4Var) {
        if (str != null) {
            this.c = jb4Var;
            this.b = i73Var;
            this.a = str;
            return;
        }
        throw new IllegalArgumentException("url must not be null.");
    }
}
