package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import o.nh7;
/* loaded from: classes4.dex */
public final class ph7 {
    public static final ph7 a = new ph7();

    public static /* synthetic */ void d(ph7 ph7Var, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        ph7Var.c(str, str2, str3, str4);
    }

    public final String a(String str) {
        if (cr3.a(str, nh7.c.h.b())) {
            return "search_instagram";
        }
        if (cr3.a(str, nh7.b.h.b())) {
            return "search_facebook";
        }
        if (cr3.a(str, nh7.d.h.b())) {
            return "search_tiktok";
        }
        return "";
    }

    public final void b(String str, String str2, String str3) {
        cr3.f(str, "eventName");
        cr3.f(str2, "action");
        ReportPropertyBuilder.e().setEventName(str).setAction(str2).setProperty("position_source", a(str3)).reportEvent();
    }

    public final void c(String str, String str2, String str3, String str4) {
        cr3.f(str, "action");
        cr3.f(str3, IntentUtil.POS);
        new ReportPropertyBuilder().setEventName("Account").setAction(str).setProperty("platform", str2).setProperty("error", str4).setProperty("position_source", str3).reportEvent();
    }
}
