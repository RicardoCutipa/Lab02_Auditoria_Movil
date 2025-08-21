package o;

import android.os.Looper;
import com.mobiuspace.framework.launchconductor.Policy;
/* loaded from: classes3.dex */
public final class a04 implements sb3 {
    public static final a04 a = new a04();
    public static n04 b;

    /* loaded from: classes3.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Policy.values().length];
            try {
                iArr[Policy.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Policy.MAIN_THREAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Policy.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    static {
        n04 n04Var = new n04(Policy.BACKGROUND, 0L, 2, null);
        b = n04Var;
        cr3.c(n04Var);
        n04Var.start();
    }

    @Override // o.sb3
    public sb3 a(vg3 vg3Var) {
        cr3.f(vg3Var, "task");
        int i = a.a[vg3Var.x().ordinal()];
        if (i != 1) {
            if (i == 2) {
                cr3.a(Thread.currentThread(), Looper.getMainLooper().getThread());
                vg3Var.run();
            }
        } else {
            n04 b2 = b();
            if (vg3Var instanceof b36) {
                x26.f.a().d((b36) vg3Var);
            }
            b2.b(new jt3(vg3Var.tag(), vg3Var));
        }
        return this;
    }

    public final n04 b() {
        n04 n04Var = b;
        if (n04Var == null) {
            n04 n04Var2 = new n04(Policy.BACKGROUND, 0L, 2, null);
            n04Var2.start();
            b = n04Var2;
            return n04Var2;
        }
        return n04Var;
    }

    public final void c(Policy policy) {
        cr3.f(policy, "policy");
        if (a.a[policy.ordinal()] == 1) {
            b = null;
        }
    }
}
