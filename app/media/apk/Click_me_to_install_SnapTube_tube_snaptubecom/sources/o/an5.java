package o;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.dayuwuxian.safebox.R$id;
import com.dayuwuxian.safebox.R$layout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes2.dex */
public final class an5 extends r22 {
    public LottieAnimationView a;
    public TextView b;
    public TextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an5(Context context) {
        super(context);
        cr3.f(context, "context");
    }

    public static final void C(an5 an5Var) {
        cr3.f(an5Var, "this$0");
        LottieAnimationView lottieAnimationView = an5Var.a;
        if (lottieAnimationView == null) {
            cr3.w("animation");
            lottieAnimationView = null;
        }
        lottieAnimationView.x();
    }

    public static final void n(an5 an5Var, pc4 pc4Var) {
        cr3.f(an5Var, "this$0");
        LottieAnimationView lottieAnimationView = an5Var.a;
        if (lottieAnimationView == null) {
            cr3.w("animation");
            lottieAnimationView = null;
        }
        lottieAnimationView.setComposition(pc4Var);
    }

    public static final void o(Throwable th) {
        ProductionEnv.logException("LottieException", th);
    }

    public static final void s(DialogInterface.OnClickListener onClickListener, an5 an5Var, View view) {
        cr3.f(onClickListener, "$listener");
        cr3.f(an5Var, "this$0");
        onClickListener.onClick(an5Var, 0);
    }

    public static final void y(DialogInterface.OnClickListener onClickListener, an5 an5Var, View view) {
        cr3.f(onClickListener, "$listener");
        cr3.f(an5Var, "this$0");
        onClickListener.onClick(an5Var, 0);
    }

    @Override // o.r22
    public int c() {
        return R$layout.dialog_password_set;
    }

    @Override // o.r22
    public void d() {
        View findViewById = findViewById(R$id.lt_animation);
        cr3.e(findViewById, "findViewById(R.id.lt_animation)");
        this.a = (LottieAnimationView) findViewById;
        yc4.j(getContext(), "dialog_pw_set.lottie").d(new sd4() { // from class: o.xm5
            @Override // o.sd4
            public final void a(Object obj) {
                an5.n(an5.this, (pc4) obj);
            }
        }).c(new sd4() { // from class: o.ym5
            @Override // o.sd4
            public final void a(Object obj) {
                an5.o((Throwable) obj);
            }
        });
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView == null) {
            cr3.w("animation");
            lottieAnimationView = null;
        }
        lottieAnimationView.setRepeatCount(-1);
        View findViewById2 = findViewById(R$id.tv_dialog_password_set);
        cr3.e(findViewById2, "findViewById(R.id.tv_dialog_password_set)");
        this.b = (TextView) findViewById2;
        View findViewById3 = findViewById(R$id.tv_dialog_password_exit);
        cr3.e(findViewById3, "findViewById(R.id.tv_dialog_password_exit)");
        this.c = (TextView) findViewById3;
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = ib8.d(window.getContext()) - jk1.a(window.getContext(), 60.0f);
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(true);
        setCancelable(true);
    }

    public final an5 r(final DialogInterface.OnClickListener onClickListener) {
        cr3.f(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        TextView textView = this.c;
        if (textView == null) {
            cr3.w("exitTv");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: o.wm5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                an5.s(onClickListener, this, view);
            }
        });
        return this;
    }

    @Override // o.r22, android.app.Dialog
    public void show() {
        super.show();
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView == null) {
            cr3.w("animation");
            lottieAnimationView = null;
        }
        lottieAnimationView.post(new Runnable() { // from class: o.zm5
            @Override // java.lang.Runnable
            public final void run() {
                an5.C(an5.this);
            }
        });
    }

    public final an5 t(final DialogInterface.OnClickListener onClickListener) {
        cr3.f(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        TextView textView = this.b;
        if (textView == null) {
            cr3.w("setPasswordTv");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: o.vm5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                an5.y(onClickListener, this, view);
            }
        });
        return this;
    }
}
