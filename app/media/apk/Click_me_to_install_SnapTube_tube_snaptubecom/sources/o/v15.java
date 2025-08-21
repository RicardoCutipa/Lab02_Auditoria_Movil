package o;

import android.content.Context;
import androidx.activity.OnBackPressedDispatcher;
import androidx.navigation.NavController;
/* loaded from: classes.dex */
public class v15 extends NavController {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v15(Context context) {
        super(context);
        cr3.f(context, "context");
    }

    @Override // androidx.navigation.NavController
    public final void g0(j24 j24Var) {
        cr3.f(j24Var, "owner");
        super.g0(j24Var);
    }

    @Override // androidx.navigation.NavController
    public final void h0(OnBackPressedDispatcher onBackPressedDispatcher) {
        cr3.f(onBackPressedDispatcher, "dispatcher");
        super.h0(onBackPressedDispatcher);
    }

    @Override // androidx.navigation.NavController
    public final void i0(mt8 mt8Var) {
        cr3.f(mt8Var, "viewModelStore");
        super.i0(mt8Var);
    }

    @Override // androidx.navigation.NavController
    public final void s(boolean z) {
        super.s(z);
    }
}
