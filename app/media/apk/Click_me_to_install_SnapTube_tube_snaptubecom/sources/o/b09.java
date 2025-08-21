package o;

import android.content.Context;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.web.WebViewExtKt;
import o.jh4;
/* loaded from: classes4.dex */
public final class b09 implements jh4 {
    public final boolean a;

    public b09(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context y = PhoenixApplication.y();
        cr3.e(y, "context");
        String a = uf7.a(y);
        cr3.e(a, "getProcessName(context)");
        WebViewExtKt.h(y, a, this.a);
    }

    @Override // o.vg3
    public String tag() {
        return "WebViewTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
