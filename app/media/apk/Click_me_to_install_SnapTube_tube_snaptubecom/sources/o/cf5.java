package o;

import androidx.activity.OnBackPressedDispatcher;
/* loaded from: classes.dex */
public abstract class cf5 {

    /* loaded from: classes.dex */
    public static final class a extends af5 {
        public final /* synthetic */ vu2 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, vu2 vu2Var) {
            super(z);
            this.a = vu2Var;
        }

        @Override // o.af5
        public void handleOnBackPressed() {
            this.a.invoke(this);
        }
    }

    public static final af5 a(OnBackPressedDispatcher onBackPressedDispatcher, j24 j24Var, boolean z, vu2 vu2Var) {
        cr3.f(onBackPressedDispatcher, "<this>");
        cr3.f(vu2Var, "onBackPressed");
        a aVar = new a(z, vu2Var);
        if (j24Var != null) {
            onBackPressedDispatcher.h(j24Var, aVar);
        } else {
            onBackPressedDispatcher.i(aVar);
        }
        return aVar;
    }

    public static /* synthetic */ af5 b(OnBackPressedDispatcher onBackPressedDispatcher, j24 j24Var, boolean z, vu2 vu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j24Var = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return a(onBackPressedDispatcher, j24Var, z, vu2Var);
    }
}
