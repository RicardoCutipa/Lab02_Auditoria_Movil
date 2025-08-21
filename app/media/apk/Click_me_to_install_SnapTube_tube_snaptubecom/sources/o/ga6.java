package o;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.push_lib.protocol.PushEntityV1;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public class ga6 implements cf3 {
    public qh1 a;
    public final Context b;
    public String c;

    public ga6(Context context, String str) {
        this.b = context;
        this.c = str;
        qh1 qh1Var = new qh1(context, str, new rf1());
        this.a = qh1Var;
        qh1Var.b(this);
    }

    public int a(PushEntityV1.Redirect redirect) {
        ra6.c(redirect);
        int c = this.a.c(redirect);
        if (c == 0 && !TextUtils.isEmpty(redirect.getUrl()) && b(redirect.getUrl())) {
            return c | 4;
        }
        return c;
    }

    public final boolean b(String str) {
        Intent a = e7.a(this.b, str, null);
        ProductionEnv.d("Push", "Got push redirect to " + str + ", the intent is " + a);
        if (a != null) {
            a.addFlags(268435456);
            c(a);
            return true;
        }
        return false;
    }

    public final void c(Intent intent) {
        if (!intent.hasExtra("launch_from")) {
            intent.putExtra("launch_from", "notification_push");
        }
        if (!intent.hasExtra("launch_keyword")) {
            intent.putExtra("launch_keyword", this.c);
        }
        NavigationManager.q1(this.b, intent);
    }
}
