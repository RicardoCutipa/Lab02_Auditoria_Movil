package o;

import android.app.Activity;
import android.content.Context;
/* loaded from: classes4.dex */
public final class qy5 extends y70 {
    public static final a f = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy5(Activity activity) {
        super(activity);
        cr3.f(activity, "activity");
    }

    @Override // o.y70
    public void f(String str) {
        fz8 fz8Var = fz8.a;
        Context b = b();
        cr3.e(b, "context");
        fz8Var.b(b, str, "youtube-webview-intercept-playlist");
    }

    @Override // o.y70
    public boolean k(String str) {
        return gb9.l(str);
    }
}
