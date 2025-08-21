package o;

import android.content.Context;
import java.io.File;
/* loaded from: classes.dex */
public abstract class yy3 {
    public static boolean a = false;
    public static boolean b = false;
    public static String[] c;
    public static long[] d;
    public static int e;
    public static int f;
    public static vd4 g;
    public static ud4 h;
    public static volatile f35 i;
    public static volatile d35 j;

    /* loaded from: classes.dex */
    public class a implements ud4 {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o.ud4
        public File a() {
            return new File(this.a.getCacheDir(), "lottie_network_cache");
        }
    }

    public static void a(String str) {
        if (!b) {
            return;
        }
        int i2 = e;
        if (i2 == 20) {
            f++;
            return;
        }
        c[i2] = str;
        d[i2] = System.nanoTime();
        h68.a(str);
        e++;
    }

    public static float b(String str) {
        int i2 = f;
        if (i2 > 0) {
            f = i2 - 1;
            return 0.0f;
        } else if (!b) {
            return 0.0f;
        } else {
            int i3 = e - 1;
            e = i3;
            if (i3 != -1) {
                if (str.equals(c[i3])) {
                    h68.b();
                    return ((float) (System.nanoTime() - d[e])) / 1000000.0f;
                }
                throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + c[e] + ".");
            }
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
    }

    public static d35 c(Context context) {
        Context applicationContext = context.getApplicationContext();
        d35 d35Var = j;
        if (d35Var == null) {
            synchronized (d35.class) {
                try {
                    d35Var = j;
                    if (d35Var == null) {
                        ud4 ud4Var = h;
                        if (ud4Var == null) {
                            ud4Var = new a(applicationContext);
                        }
                        d35Var = new d35(ud4Var);
                        j = d35Var;
                    }
                } finally {
                }
            }
        }
        return d35Var;
    }

    public static f35 d(Context context) {
        f35 f35Var = i;
        if (f35Var == null) {
            synchronized (f35.class) {
                try {
                    f35Var = i;
                    if (f35Var == null) {
                        d35 c2 = c(context);
                        vd4 vd4Var = g;
                        if (vd4Var == null) {
                            vd4Var = new ng1();
                        }
                        f35Var = new f35(c2, vd4Var);
                        i = f35Var;
                    }
                } finally {
                }
            }
        }
        return f35Var;
    }
}
