package com.snaptube.premium.dialog;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.dialog.ExitDialog;
import com.snaptube.premium.fragment.BaseDialogFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.wandoujia.base.utils.RxBus;
import kotlin.Metadata;
import me.imid.swipebacklayout.lib.app.SwipeBackActivity;
import o.bo6;
import o.cr3;
import o.vp3;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/snaptube/premium/dialog/ExitDialog;", "Lcom/snaptube/premium/fragment/BaseDialogFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lo/dd8;", "onResume", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "N2", "(Landroid/view/View;)V", "M2", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "getMBtnBackToThirdPartApp$snaptube_classicNormalRelease", "()Landroid/widget/TextView;", "O2", "(Landroid/widget/TextView;)V", "mBtnBackToThirdPartApp", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ExitDialog extends BaseDialogFragment {
    public TextView d;

    public static final void K2(ExitDialog exitDialog, View view) {
        cr3.f(exitDialog, "this$0");
        cr3.e(view, "v");
        exitDialog.N2(view);
    }

    public static final void L2(ExitDialog exitDialog, View view) {
        cr3.f(exitDialog, "this$0");
        cr3.e(view, "v");
        exitDialog.M2(view);
    }

    public final void M2(View view) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click").setAction("download_reco_exit_button");
        bo6.K().g(reportPropertyBuilder);
        if (getActivity() instanceof SwipeBackActivity) {
            FragmentActivity activity = getActivity();
            cr3.d(activity, "null cannot be cast to non-null type me.imid.swipebacklayout.lib.app.SwipeBackActivity");
            ((SwipeBackActivity) activity).z0();
            RxBus.d().f(1102);
        }
        dismiss();
    }

    public final void N2(View view) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click").setAction("download_reco_stay_button");
        bo6.K().g(reportPropertyBuilder);
        Intent b = vp3.b(view.getContext(), ExploreActivity.class, "tab/first");
        cr3.e(b, "buildTargetCategoryHomeT…y::class.java, FIRST_TAB)");
        b.setFlags(335544320);
        NavigationManager.q1(view.getContext(), b);
        dismiss();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void O2(TextView textView) {
        cr3.f(textView, "<set-?>");
        this.d = textView;
    }

    @Override // com.snaptube.premium.fragment.BaseDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View inflate = layoutInflater.inflate(R.layout.dialog_exit, viewGroup, false);
        View findViewById = inflate.findViewById(R.id.btn_leave);
        cr3.e(findViewById, "view.findViewById(R.id.btn_leave)");
        O2((TextView) findViewById);
        inflate.findViewById(R.id.btn_stay).setOnClickListener(new View.OnClickListener() { // from class: o.w62
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExitDialog.K2(ExitDialog.this, view);
            }
        });
        inflate.findViewById(R.id.btn_leave).setOnClickListener(new View.OnClickListener() { // from class: o.x62
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExitDialog.L2(ExitDialog.this, view);
            }
        });
        return inflate;
    }

    @Override // com.snaptube.premium.fragment.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        bo6.K().h("/download/recommended/exit_dialog", null);
    }
}
