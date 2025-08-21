package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
/* loaded from: classes4.dex */
public final class ry5 extends y70 {
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry5(Activity activity, String str) {
        super(activity);
        cr3.f(activity, "activity");
        cr3.f(str, "from");
        this.f = str;
    }

    @Override // o.y70
    public void f(String str) {
        fz8 fz8Var = fz8.a;
        Context b = b();
        cr3.e(b, "context");
        fz8Var.b(b, str, this.f);
    }

    @Override // o.y70
    public boolean k(String str) {
        String str2;
        Intent d;
        Uri data;
        i70 i70Var = i70.a;
        tw7 m = i70Var.m();
        if (m != null && (d = m.d()) != null && (data = d.getData()) != null) {
            str2 = data.toString();
        } else {
            str2 = null;
        }
        tw7 m2 = i70Var.m();
        if ((m2 == null || !m2.i() || !TextUtils.equals(gb9.f(str2), gb9.f(str))) && gb9.k(str)) {
            return true;
        }
        return false;
    }
}
