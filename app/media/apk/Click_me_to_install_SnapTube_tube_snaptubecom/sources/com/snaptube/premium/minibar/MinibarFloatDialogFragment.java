package com.snaptube.premium.minibar;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import o.dd8;
import o.nf1;
import o.qr7;
import o.um6;
import o.vu2;
import o.vv7;
import o.x6;
import o.yh;
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/snaptube/premium/minibar/MinibarFloatDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lo/dd8;", "onPause", "onDestroy", "B2", "Lo/qr7;", "b", "Lo/qr7;", "safeSubscribe", "Lcom/snaptube/premium/minibar/MinibarFloatDialog;", com.snaptube.player_guide.c.a, "Lcom/snaptube/premium/minibar/MinibarFloatDialog;", "minibarFloatDialog", "d", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class MinibarFloatDialogFragment extends DialogFragment {
    public static final a d = new a(null);
    public qr7 b;
    public MinibarFloatDialog c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context, FloatBarInfo floatBarInfo) {
            cr3.f(context, "context");
            cr3.f(floatBarInfo, "floatBarInfo");
            Activity c = x6.c();
            if (c == null) {
                c = vv7.i(context);
            }
            if (c instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) c;
                if (fragmentActivity.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
                    Fragment findFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("MinibarFloatDialogFragment");
                    if (findFragmentByTag != null) {
                        ((MinibarFloatDialogFragment) findFragmentByTag).dismiss();
                    }
                    MinibarFloatDialogFragment minibarFloatDialogFragment = new MinibarFloatDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("float_bar_info", floatBarInfo);
                    minibarFloatDialogFragment.setArguments(bundle);
                    minibarFloatDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "MinibarFloatDialogFragment");
                    return;
                }
                Lifecycle.State b = fragmentActivity.getLifecycle().b();
                ProductionEnv.throwExceptForDebugging("MinibarClickException", new IllegalStateException("MinibarFloatDialogFragment--topActivity=" + c + ", state=" + b));
                return;
            }
            ProductionEnv.throwExceptForDebugging("MinibarClickException", new IllegalStateException("MinibarFloatDialogFragment--topActivity=" + c));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final void B2() {
        rx.c W = RxBus.d().c(1238, 1239).W(yh.c());
        cr3.e(W, "getInstance()\n      .fil…dSchedulers.mainThread())");
        this.b = ObservableKt.i(W, new vu2() { // from class: com.snaptube.premium.minibar.MinibarFloatDialogFragment$registerPipCloseEvent$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                MinibarFloatDialog minibarFloatDialog;
                if (dVar != null && dVar.a == 1238) {
                    minibarFloatDialog = MinibarFloatDialogFragment.this.c;
                    if (minibarFloatDialog != null) {
                        MinibarFloatDialog.V(minibarFloatDialog, false, 1, null);
                    }
                } else if (dVar.a == 1239) {
                    MinibarFloatDialogFragment.this.dismiss();
                }
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Serializable serializable;
        B2();
        Bundle arguments = getArguments();
        FloatBarInfo floatBarInfo = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("float_bar_info");
        } else {
            serializable = null;
        }
        if (serializable instanceof FloatBarInfo) {
            floatBarInfo = (FloatBarInfo) serializable;
        }
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        MinibarFloatDialog minibarFloatDialog = new MinibarFloatDialog(floatBarInfo, requireContext);
        this.c = minibarFloatDialog;
        cr3.d(minibarFloatDialog, "null cannot be cast to non-null type com.snaptube.premium.minibar.MinibarFloatDialog");
        return minibarFloatDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        qr7 qr7Var = this.b;
        if (qr7Var != null) {
            um6.a(qr7Var);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        dismiss();
    }
}
