package com.snaptube.premium.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.f;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.dialog.ToastDialog;
import com.snaptube.premium.fragment.BaseDialogFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.marketActivitySupport.SupportMarketActivityManager;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 /2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001a8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\u001a8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u0018\u0010(\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/snaptube/premium/dialog/ToastDialog;", "Lcom/snaptube/premium/fragment/BaseDialogFragment;", "<init>", "()V", "Lo/dd8;", "Q2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onStart", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "L2", "(Landroid/view/View;)V", "", "action", "N2", "(Ljava/lang/String;)V", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "K2", "()Landroid/widget/TextView;", "P2", "(Landroid/widget/TextView;)V", "mTvTitle", "e", "J2", "O2", "mTvContent", f.c, "Ljava/lang/String;", "mTitle", "g", "mContent", "", h.a, "I", "mType", "i", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ToastDialog extends BaseDialogFragment {
    public static final a i = new a(null);
    public TextView d;
    public TextView e;
    public String f;
    public String g;
    public int h = 1;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void M2(ToastDialog toastDialog, View view) {
        cr3.f(toastDialog, "this$0");
        cr3.e(view, "v");
        toastDialog.L2(view);
    }

    private final void Q2() {
        if (!TextUtils.isEmpty(this.f)) {
            K2().setText(Html.fromHtml(this.f));
        }
        if (!TextUtils.isEmpty(this.g)) {
            J2().setText(Html.fromHtml(this.g));
        }
    }

    public final TextView J2() {
        TextView textView = this.e;
        if (textView != null) {
            return textView;
        }
        cr3.w("mTvContent");
        return null;
    }

    public final TextView K2() {
        TextView textView = this.d;
        if (textView != null) {
            return textView;
        }
        cr3.w("mTvTitle");
        return null;
    }

    public final void L2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        NavigationManager.b1(getContext(), SupportMarketActivityManager.i.a().c(), 0);
        N2("click");
        dismiss();
    }

    public final void N2(String str) {
        new ReportPropertyBuilder().setEventName("Dialog").setAction(str).setProperty("type", "campaign_download_pop_up").reportEvent();
    }

    public final void O2(TextView textView) {
        cr3.f(textView, "<set-?>");
        this.e = textView;
    }

    public final void P2(TextView textView) {
        cr3.f(textView, "<set-?>");
        this.d = textView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f = arguments.getString("toast_title");
            this.g = arguments.getString("toast_content");
            this.h = arguments.getInt("style_type");
        }
    }

    @Override // com.snaptube.premium.fragment.BaseDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View inflate = layoutInflater.inflate(R.layout.dialog_toast, viewGroup, false);
        View findViewById = inflate.findViewById(R.id.tv_title);
        cr3.e(findViewById, "view.findViewById(R.id.tv_title)");
        P2((TextView) findViewById);
        View findViewById2 = inflate.findViewById(R.id.tv_content);
        cr3.e(findViewById2, "view.findViewById(R.id.tv_content)");
        O2((TextView) findViewById2);
        inflate.findViewById(R.id.iv_bg).setOnClickListener(new View.OnClickListener() { // from class: o.n48
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ToastDialog.M2(ToastDialog.this, view);
            }
        });
        Q2();
        return inflate;
    }

    @Override // com.snaptube.premium.fragment.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        N2("show");
    }

    @Override // com.snaptube.premium.fragment.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(-2, -2);
            }
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                window2.setGravity(80);
            }
            Window window3 = dialog.getWindow();
            if (window3 != null) {
                window3.setBackgroundDrawableResource(R.color.transparent);
            }
        }
    }
}
