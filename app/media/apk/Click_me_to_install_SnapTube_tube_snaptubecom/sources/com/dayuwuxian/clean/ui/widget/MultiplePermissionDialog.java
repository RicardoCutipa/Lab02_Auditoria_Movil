package com.dayuwuxian.clean.ui.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Property;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.dayuwuxian.clean.ui.widget.MultiplePermissionDialog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import kotlin.Metadata;
import o.cr3;
import o.jk1;
import o.nf1;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/dayuwuxian/clean/ui/widget/MultiplePermissionDialog;", "Lcom/dayuwuxian/clean/ui/widget/BottomAskDialog;", "Landroid/content/Context;", "context", "", "from", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "title", "subTitle", "", "resId", "faqArticleId", "Lo/dd8;", "m0", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "Landroid/content/DialogInterface$OnDismissListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnDismissListener", "(Landroid/content/DialogInterface$OnDismissListener;)V", o.a, "Ljava/lang/String;", "getFrom", "()Ljava/lang/String;", "", TtmlNode.TAG_P, "Z", "getNeedNotifyDismiss", "()Z", "k0", "(Z)V", "needNotifyDismiss", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class MultiplePermissionDialog extends BottomAskDialog {

    /* renamed from: o  reason: collision with root package name */
    public final String f109o;
    public boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiplePermissionDialog(Context context, String str) {
        super(context);
        cr3.f(context, "context");
        this.f109o = str;
        this.p = true;
    }

    public static final void l0(MultiplePermissionDialog multiplePermissionDialog, DialogInterface.OnDismissListener onDismissListener, DialogInterface dialogInterface) {
        cr3.f(multiplePermissionDialog, "this$0");
        if (multiplePermissionDialog.p && onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static /* synthetic */ void n0(MultiplePermissionDialog multiplePermissionDialog, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        multiplePermissionDialog.m0(str, str2, i, str3);
    }

    public static final void o0(MultiplePermissionDialog multiplePermissionDialog, String str, String str2, int i, String str3) {
        cr3.f(multiplePermissionDialog, "this$0");
        cr3.f(str, AopConstants.TITLE);
        cr3.f(str2, "$subTitle");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        TextView textView = multiplePermissionDialog.W().g;
        Property property = View.TRANSLATION_X;
        animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, jk1.b(multiplePermissionDialog.getContext(), 200), 0.0f), ObjectAnimator.ofFloat(multiplePermissionDialog.W().f, property, jk1.b(multiplePermissionDialog.getContext(), 200), 0.0f), ObjectAnimator.ofFloat(multiplePermissionDialog.W().e, property, jk1.b(multiplePermissionDialog.getContext(), 200), 0.0f), ObjectAnimator.ofFloat(multiplePermissionDialog.W().c, View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(multiplePermissionDialog.W().c, View.SCALE_Y, 0.7f, 1.0f), ObjectAnimator.ofFloat(multiplePermissionDialog.W().c, View.ALPHA, 0.0f, 1.0f));
        animatorSet.start();
        multiplePermissionDialog.h0(str);
        multiplePermissionDialog.g0(str2);
        multiplePermissionDialog.f0(i);
        multiplePermissionDialog.b0(str3);
    }

    public final void k0(boolean z) {
        this.p = z;
    }

    public final void m0(final String str, final String str2, final int i, final String str3) {
        View decorView;
        cr3.f(str, "title");
        cr3.f(str2, "subTitle");
        Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.postDelayed(new Runnable() { // from class: o.ly4
                @Override // java.lang.Runnable
                public final void run() {
                    MultiplePermissionDialog.o0(MultiplePermissionDialog.this, str, str2, i, str3);
                }
            }, 500L);
        }
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(final DialogInterface.OnDismissListener onDismissListener) {
        super.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.my4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                MultiplePermissionDialog.l0(MultiplePermissionDialog.this, onDismissListener, dialogInterface);
            }
        });
    }

    public /* synthetic */ MultiplePermissionDialog(Context context, String str, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : str);
    }
}
