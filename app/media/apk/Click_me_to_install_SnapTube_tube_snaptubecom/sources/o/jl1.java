package o;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes2.dex */
public class jl1 {
    public final Context a;
    public b b = null;

    /* loaded from: classes2.dex */
    public class b {
        public final String a;
        public final String b;

        public b() {
            int q = CommonUtils.q(jl1.this.a, "com.google.firebase.crashlytics.unity_version", "string");
            if (q == 0) {
                if (jl1.this.c("flutter_assets/NOTICES.Z")) {
                    this.a = "Flutter";
                    this.b = null;
                    jb4.f().i("Development platform is: Flutter");
                    return;
                }
                this.a = null;
                this.b = null;
                return;
            }
            this.a = "Unity";
            String string = jl1.this.a.getResources().getString(q);
            this.b = string;
            jb4 f = jb4.f();
            f.i("Unity Editor version is: " + string);
        }
    }

    public jl1(Context context) {
        this.a = context;
    }

    public static boolean g(Context context) {
        if (CommonUtils.q(context, "com.google.firebase.crashlytics.unity_version", "string") != 0) {
            return true;
        }
        return false;
    }

    public final boolean c(String str) {
        if (this.a.getAssets() == null) {
            return false;
        }
        try {
            InputStream open = this.a.getAssets().open(str);
            if (open != null) {
                open.close();
                return true;
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public String d() {
        return f().a;
    }

    public String e() {
        return f().b;
    }

    public final b f() {
        if (this.b == null) {
            this.b = new b();
        }
        return this.b;
    }
}
