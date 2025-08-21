package com.dayuwuxian.clean.ui.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.dayuwuxian.clean.R$style;
import com.dayuwuxian.clean.ui.widget.BottomAskDialog;
import com.google.android.material.bottomsheet.a;
import com.snaptube.premium.base.ui.DrawableCompatTextView;
import kotlin.Metadata;
import kotlin.b;
import o.cm1;
import o.cr3;
import o.i14;
import o.i24;
import o.n24;
import o.od2;
import o.tu2;
import o.vv7;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u0017J\u0017\u0010\u001e\u001a\u00020\u00072\b\b\u0001\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b!\u0010\u0017R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001b\u00101\u001a\u00020,8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/dayuwuxian/clean/ui/widget/BottomAskDialog;", "Lcom/google/android/material/bottomsheet/a;", "Lo/i24;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lo/dd8;", "X", "()V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onActivityStopped", "show", "Landroid/content/DialogInterface$OnClickListener;", "onClickListener", "e0", "(Landroid/content/DialogInterface$OnClickListener;)V", "", "title", "h0", "(Ljava/lang/String;)V", "V", "()Ljava/lang/String;", "subTitle", "g0", "", "resId", "f0", "(I)V", "faqArticleId", "b0", "l", "Landroid/content/DialogInterface$OnClickListener;", "Landroid/view/View$OnClickListener;", "m", "Landroid/view/View$OnClickListener;", "getOnFaqClickListener", "()Landroid/view/View$OnClickListener;", "setOnFaqClickListener", "(Landroid/view/View$OnClickListener;)V", "onFaqClickListener", "Lo/cm1;", "n", "Lo/i14;", "W", "()Lo/cm1;", "viewBinding", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public class BottomAskDialog extends a implements i24 {
    public DialogInterface.OnClickListener l;
    public View.OnClickListener m;
    public final i14 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomAskDialog(final Context context) {
        super(context, R$style.bottom_dialog_style);
        cr3.f(context, "context");
        this.n = b.b(new tu2() { // from class: com.dayuwuxian.clean.ui.widget.BottomAskDialog$viewBinding$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final cm1 invoke() {
                return cm1.c(LayoutInflater.from(context));
            }
        });
        X();
    }

    private final void X() {
        WindowManager.LayoutParams layoutParams;
        setContentView(W().b());
        W().d.setOnClickListener(new View.OnClickListener() { // from class: o.fc0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomAskDialog.Z(BottomAskDialog.this, view);
            }
        });
        Window window = getWindow();
        if (window != null) {
            layoutParams = window.getAttributes();
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.width = -1;
        }
        if (layoutParams != null) {
            layoutParams.height = -2;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(layoutParams);
        }
    }

    public static final void Z(BottomAskDialog bottomAskDialog, View view) {
        cr3.f(bottomAskDialog, "this$0");
        DialogInterface.OnClickListener onClickListener = bottomAskDialog.l;
        if (onClickListener != null) {
            cr3.c(onClickListener);
            onClickListener.onClick(bottomAskDialog, -1);
        }
    }

    public static final void d0(od2 od2Var, BottomAskDialog bottomAskDialog, View view) {
        cr3.f(od2Var, "$faqArticleHelper");
        cr3.f(bottomAskDialog, "this$0");
        od2Var.c(bottomAskDialog.getContext());
        View.OnClickListener onClickListener = bottomAskDialog.m;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public final String V() {
        return W().g.getText().toString();
    }

    public final cm1 W() {
        return (cm1) this.n.getValue();
    }

    public final void b0(String str) {
        int i;
        final od2 od2Var = new od2(str);
        boolean a = od2Var.a();
        DrawableCompatTextView drawableCompatTextView = W().e;
        if (a) {
            i = 0;
        } else {
            i = 8;
        }
        drawableCompatTextView.setVisibility(i);
        if (!a) {
            return;
        }
        W().e.setOnClickListener(new View.OnClickListener() { // from class: o.ec0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomAskDialog.d0(od2.this, this, view);
            }
        });
    }

    public final void e0(DialogInterface.OnClickListener onClickListener) {
        this.l = onClickListener;
    }

    public final void f0(int i) {
        W().c.setImageResource(i);
    }

    public final void g0(String str) {
        cr3.f(str, "subTitle");
        W().f.setText(str);
    }

    public final void h0(String str) {
        cr3.f(str, "title");
        W().g.setText(str);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onActivityStopped() {
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.NoEnterWindowAnimationStyle);
        }
    }

    @Override // com.google.android.material.bottomsheet.a, o.in, o.py0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n24.a(getContext(), this);
    }

    @Override // android.app.Dialog
    public void show() {
        if (!vv7.U(getContext())) {
            return;
        }
        super.show();
    }
}
