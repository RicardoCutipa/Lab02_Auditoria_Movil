package com.snaptube.premium.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import io.intercom.android.sdk.models.carousel.ActionType;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.ef5;
import o.ib8;
import o.vv7;
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0010H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u001aH\u0014¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00102\u0006\u0010)\u001a\u00020,¢\u0006\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/snaptube/premium/fragment/BaseDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lo/dd8;", "onStart", "", "C2", "()I", "B2", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", Format.Fields.TAG, "", "H2", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)Z", "G2", "(Landroidx/fragment/app/FragmentManager;)Z", ActionType.DISMISS, "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onResume", "onDestroy", "D2", "()Z", "Lo/ef5;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "E2", "(Lo/ef5;)V", "Landroid/content/DialogInterface$OnDismissListener;", "F2", "(Landroid/content/DialogInterface$OnDismissListener;)V", "b", "Landroid/content/DialogInterface$OnDismissListener;", "dismissListener", com.snaptube.player_guide.c.a, "Lo/ef5;", "mBackPressedListener", "base_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBaseDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseDialogFragment.kt\ncom/snaptube/premium/fragment/BaseDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
/* loaded from: classes4.dex */
public abstract class BaseDialogFragment extends DialogFragment {
    public DialogInterface.OnDismissListener b;
    public ef5 c;

    /* loaded from: classes4.dex */
    public static final class a extends Dialog {
        public a(Context context, int i) {
            super(context, i);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            ef5 ef5Var = BaseDialogFragment.this.c;
            if (ef5Var == null || !ef5Var.onBackPressed()) {
                super.onBackPressed();
            }
        }
    }

    public int B2() {
        return -2;
    }

    public int C2() {
        return (int) (ib8.d(getContext()) * 0.9d);
    }

    public boolean D2() {
        return true;
    }

    public final void E2(ef5 ef5Var) {
        cr3.f(ef5Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.c = ef5Var;
    }

    public final void F2(DialogInterface.OnDismissListener onDismissListener) {
        cr3.f(onDismissListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.b = onDismissListener;
    }

    public boolean G2(FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return false;
        }
        String simpleName = getClass().getSimpleName();
        cr3.e(simpleName, "this::class.java.simpleName");
        return H2(fragmentManager, simpleName);
    }

    public boolean H2(FragmentManager fragmentManager, String str) {
        cr3.f(fragmentManager, "fragmentManager");
        cr3.f(str, Format.Fields.TAG);
        if (!fragmentManager.isStateSaved() && !fragmentManager.isDestroyed()) {
            Fragment findFragmentByTag = fragmentManager.findFragmentByTag(str);
            if (findFragmentByTag != null) {
                fragmentManager.beginTransaction().remove(findFragmentByTag).commitAllowingStateLoss();
            }
            show(fragmentManager, str);
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (getFragmentManager() == null) {
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new a(requireContext(), getTheme());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (D2()) {
            RxBus.d().f(1067);
            RxBus.d().f(1209);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        cr3.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.b;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (D2()) {
            RxBus.d().f(1066);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Object obj;
        Fragment fragment;
        Dialog dialog;
        Window window;
        try {
            super.onStart();
        } catch (WindowManager.BadTokenException e) {
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                obj = Boolean.valueOf(vv7.U(dialog2.getContext()));
            } else {
                obj = "dialog == null";
            }
            boolean U = vv7.U(requireContext());
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null) {
                fragment = fragmentManager.findFragmentByTag(getClass().getSimpleName());
            } else {
                fragment = null;
            }
            ProductionEnv.throwExceptForDebugging(new RuntimeException("dialog context isActivityValid:" + obj + ", current requireContext isActivityValid:" + U + "current fragment:" + this + ", before fragment:" + fragment, e));
        }
        try {
            if (vv7.U(getActivity()) && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
                window.setLayout(C2(), B2());
            }
        } catch (IllegalArgumentException e2) {
            boolean U2 = vv7.U(getActivity());
            ProductionEnv.throwExceptForDebugging(new RuntimeException("activity is valid:" + U2, e2));
        }
    }
}
