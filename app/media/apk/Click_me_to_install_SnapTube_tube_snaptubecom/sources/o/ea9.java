package o;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public final class ea9 extends r22 {
    public boolean a;
    public boolean b;
    public Intent c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea9(Context context) {
        super(context);
        cr3.f(context, "context");
        this.a = true;
    }

    private final String g() {
        if (this.b) {
            return "extract_fail_common_popup";
        }
        return "download_limit_login_popup";
    }

    public static final void h(ea9 ea9Var, View view) {
        cr3.f(ea9Var, "this$0");
        ea9Var.dismiss();
        Context context = ea9Var.getContext();
        cr3.e(context, "context");
        ga9.f(context, ea9Var.g(), null, ea9Var.c, 4, null);
    }

    @Override // o.r22
    public void a() {
        k3.c(g());
    }

    @Override // o.r22
    public int c() {
        return R.layout.dialog_guide_ytb_login;
    }

    @Override // o.r22
    public void d() {
        ((TextView) findViewById(R.id.sign_button)).setOnClickListener(new View.OnClickListener() { // from class: o.da9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ea9.h(ea9.this, view);
            }
        });
    }

    public final void f() {
        this.a = false;
    }

    public final void i(Intent intent) {
        this.c = intent;
    }

    public final void n() {
        TextView textView = (TextView) findViewById(R.id.tv_detail);
        String string = textView.getContext().getString(R.string.download_login_guide_subtitle1);
        String string2 = textView.getContext().getString(R.string.download_login_guide_subtitle2);
        textView.setText(string + "\n" + string2);
        textView.setGravity(8388611);
        ((TextView) findViewById(R.id.tv_title)).setText(R.string.download_login_guide_title);
    }

    public final void o() {
        this.b = true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        cr3.f(keyEvent, NotificationCompat.CATEGORY_EVENT);
        if (i == 4 && !this.a) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
