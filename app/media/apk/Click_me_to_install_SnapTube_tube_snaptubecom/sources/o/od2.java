package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.wandoujia.livechat.LiveChatManager;
/* loaded from: classes4.dex */
public final class od2 {
    public static final a b = new a(null);
    public String a;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public od2(String str) {
        this.a = str;
    }

    public final boolean a() {
        String str = this.a;
        if (str == null || wq7.A(str) || !ag2.i()) {
            return false;
        }
        return b();
    }

    public final boolean b() {
        return og8.l(this.a);
    }

    public final void c(Context context) {
        String str;
        if (context != null && a() && (str = this.a) != null) {
            if (!b()) {
                LiveChatManager.a.e(str);
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(this.a));
            intent.setPackage(context.getPackageName());
            y41.f(context, intent);
        }
    }
}
