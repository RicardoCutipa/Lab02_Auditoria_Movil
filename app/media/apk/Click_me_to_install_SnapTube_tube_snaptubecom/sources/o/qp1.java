package o;

import android.os.Bundle;
import com.snaptube.premium.configs.Config;
/* loaded from: classes3.dex */
public abstract class qp1 {
    public static final a a = new a(null);
    public static int b = 1;
    public static final int c = 2;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final int a() {
            return qp1.b;
        }

        public final int b() {
            return qp1.c;
        }

        public final void c(int i) {
            qp1.b = i;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public abstract int d(Bundle bundle);

    public abstract String e(Bundle bundle);

    public final int f(String str, int i) {
        return Config.c0().getInt(str, i);
    }

    public final String g(String str) {
        String string = Config.c0().getString(str, "new_user");
        if (string == null) {
            return "new_user";
        }
        return string;
    }

    public abstract void h(Bundle bundle);

    public abstract void i(Bundle bundle, long j);

    public abstract void j(Bundle bundle, int i);

    public final void k(String str, String str2, int i, String str3, int i2) {
        Config.c0().edit().putInt(str, Math.max(0, f(str, i2) + i)).apply();
        if (str3 != null) {
            l(str2, str3);
        }
    }

    public final void l(String str, String str2) {
        Config.c0().edit().putString(str, str2).apply();
    }
}
