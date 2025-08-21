package o;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.wandoujia.base.R$string;
import com.wandoujia.feedback.R$id;
import com.wandoujia.feedback.R$layout;
import java.util.Locale;
/* loaded from: classes4.dex */
public final class yf2 extends r22 {
    public final tu2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf2(Context context, int i, tu2 tu2Var) {
        super(context, i);
        cr3.f(context, "context");
        cr3.f(tu2Var, "onGiveUpClick");
        this.a = tu2Var;
    }

    public static final void g(yf2 yf2Var, View view) {
        cr3.f(yf2Var, "this$0");
        yf2Var.dismiss();
        yf2Var.a.invoke();
    }

    public static final void h(yf2 yf2Var, View view) {
        cr3.f(yf2Var, "this$0");
        yf2Var.dismiss();
    }

    @Override // o.r22
    public int c() {
        return R$layout.dialog_feedback_keep;
    }

    @Override // o.r22
    public void d() {
        TextView textView = (TextView) findViewById(R$id.tv_give_up);
        TextView textView2 = (TextView) findViewById(R$id.tv_keep);
        String string = getContext().getString(R$string.give_up);
        cr3.e(string, "context.getString(com.wa…ia.base.R.string.give_up)");
        Locale locale = Locale.ROOT;
        String upperCase = string.toUpperCase(locale);
        cr3.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        textView.setText(upperCase);
        String string2 = getContext().getString(R$string.keep_editing);
        cr3.e(string2, "context.getString(com.wa…se.R.string.keep_editing)");
        String upperCase2 = string2.toUpperCase(locale);
        cr3.e(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        textView2.setText(upperCase2);
        textView.setOnClickListener(new View.OnClickListener() { // from class: o.wf2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yf2.g(yf2.this, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: o.xf2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yf2.h(yf2.this, view);
            }
        });
    }
}
