package o;

import android.view.Window;
import androidx.appcompat.R$style;
/* loaded from: classes4.dex */
public final class hm1 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Window window) {
            cr3.f(window, "window");
            window.setWindowAnimations(R$style.Base_Animation_AppCompat_Dialog);
            window.setFlags(67108864, 67108864);
            window.setFlags(134217728, 134217728);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void a(Window window) {
        a.a(window);
    }
}
