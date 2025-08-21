package o;

import android.os.Build;
import coil.size.Size;
/* loaded from: classes.dex */
public abstract class l13 {
    public static final a a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final l13 a() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 26 && !k13.b) {
                if (i != 26 && i != 27) {
                    return new wk3(true);
                }
                return u24.b;
            }
            return new wk3(false);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public l13() {
    }

    public abstract boolean a(Size size, hb4 hb4Var);

    public /* synthetic */ l13(nf1 nf1Var) {
        this();
    }
}
