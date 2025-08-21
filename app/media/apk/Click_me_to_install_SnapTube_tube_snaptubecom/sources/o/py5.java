package o;

import android.app.Activity;
/* loaded from: classes4.dex */
public class py5 extends y70 {
    public py5(Activity activity) {
        super(activity);
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void a(String str) {
        super.a(str);
    }

    @Override // o.y70
    public void f(String str) {
        m(str);
    }

    @Override // o.y70
    public boolean k(String str) {
        if (com.snaptube.premium.webview.e.d(str) != null) {
            return true;
        }
        return false;
    }

    public final String l() {
        return "youtube-webview-intercept-search";
    }

    public final void m(String str) {
        fz8.a.b(b(), str, l());
    }
}
