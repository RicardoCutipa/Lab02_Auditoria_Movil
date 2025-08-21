package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import o.sz;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class iy8 implements sz {
    public static final void c(String str, JSONObject jSONObject) {
        new ReportPropertyBuilder().setEventName(str).addAllProperties(jSONObject).reportEvent();
    }

    public final void b() {
        v73.b(rz3.a());
        v73.c(i56.c(PhoenixApplication.y()));
        v73.d(eb8.g(PhoenixApplication.y()));
        v73.a(new ja3() { // from class: o.hy8
            @Override // o.ja3
            public final void a(String str, JSONObject jSONObject) {
                iy8.c(str, jSONObject);
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        b();
    }

    @Override // o.vg3
    public String tag() {
        return "WebHybridInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
