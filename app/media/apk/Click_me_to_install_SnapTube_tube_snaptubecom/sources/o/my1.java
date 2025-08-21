package o;

import android.app.Application;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class my1 {
    public static final my1 a = new my1();

    public static final void a(Application application) {
        cr3.f(application, MimeTypes.BASE_TYPE_APPLICATION);
        com.dywx.dyapm.a.d().a(application, ny1.a, new a());
    }

    /* loaded from: classes4.dex */
    public static final class a implements oy1 {
        @Override // o.oy1
        public void a(u20 u20Var, String str) {
            try {
                if (u20Var instanceof jq2) {
                    ProductionEnv.d("DyApmManager", String.valueOf(u20Var));
                    new ReportPropertyBuilder().setEventName("TechStatistics").setAction("trace_fps").setProperty("$url", ((jq2) u20Var).b).setProperty("trigger_tag", ((jq2) u20Var).q).setProperty("arg3", Long.valueOf(((jq2) u20Var).r)).setProperty("arg1", str).reportEvent();
                }
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging("ApmException", e);
            }
        }

        @Override // o.oy1
        public void b(String str) {
        }
    }
}
