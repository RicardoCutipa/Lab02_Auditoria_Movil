package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import net.pubnative.mediation.broadcast.MediationEventBus;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class eg2 {
    public static final eg2 a = new eg2();
    public static va3 b;

    public static final void f(final String str, final Boolean bool) {
        cr3.f(str, IntentUtil.POS);
        o18.i(new Runnable() { // from class: o.dg2
            @Override // java.lang.Runnable
            public final void run() {
                eg2.h(str, bool);
            }
        });
    }

    public static /* synthetic */ void g(String str, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        f(str, bool);
    }

    public static final void h(String str, Boolean bool) {
        JSONObject jSONObject;
        cr3.f(str, "$pos");
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Feedback");
        e.setAction("click_entrance");
        e.setProperty("position_source", str);
        e.setProperty("is_have_guide_badge", bool);
        va3 va3Var = b;
        if (va3Var != null) {
            jSONObject = va3Var.a();
        } else {
            jSONObject = null;
        }
        e.addAllProperties(jSONObject);
        e.reportEvent();
    }

    public static /* synthetic */ void m(eg2 eg2Var, String str, String str2, int i, long j, String str3, String str4, Long l, int i2, Object obj) {
        String str5;
        Long l2;
        if ((i2 & 32) != 0) {
            str5 = null;
        } else {
            str5 = str4;
        }
        if ((i2 & 64) != 0) {
            l2 = 0L;
        } else {
            l2 = l;
        }
        eg2Var.l(str, str2, i, j, str3, str5, l2);
    }

    public final void b(va3 va3Var) {
        cr3.f(va3Var, MediationEventBus.PARAM_PROVIDER);
        b = va3Var;
    }

    public final nf3 c() {
        return ReportPropertyBuilder.e().setEventName("Feedback");
    }

    public final void d(String str) {
        cr3.f(str, "action");
        c().setAction(str).reportEvent();
    }

    public final void e(String str) {
        cr3.f(str, "articleId");
        c().setAction("show_intercom_article").setProperty("content_id", str).reportEvent();
    }

    public final void i(String str, String str2) {
        cr3.f(str, "act");
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Feedback");
        e.setAction(str);
        e.setProperty("position_source", str2);
        e.reportEvent();
    }

    public final void j(String str, String str2) {
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Feedback");
        e.setAction("file_not_exist");
        e.setProperty("position_source", str);
        e.setProperty("content_id", str2);
        e.reportEvent();
    }

    public final void k(String str, String str2, String str3) {
        cr3.f(str, "act");
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Feedback");
        e.setAction(str);
        e.setProperty("position_source", str2);
        e.setProperty("content_id", str3);
        e.reportEvent();
    }

    public final void l(String str, String str2, int i, long j, String str3, String str4, Long l) {
        cr3.f(str, "act");
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Feedback");
        e.setAction(str);
        e.setProperty("position_source", str2);
        e.setProperty("media_count", Integer.valueOf(i));
        e.setProperty("send_duration", Long.valueOf(j));
        e.setProperty("content_id", str3);
        e.setProperty("error", str4);
        if (cr3.a(str, "feedback_send_success") || cr3.a(str, "feedback_send_fail")) {
            e.setProperty("file_size", l);
        }
        e.reportEvent();
    }

    public final void n(String str, String str2, Boolean bool, String str3) {
        cr3.f(str, "act");
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Feedback");
        e.setAction(str);
        e.setProperty("content_id", str2);
        e.setProperty("is_have_guide_badge", bool);
        e.setProperty("position_source", str3);
        e.reportEvent();
    }

    public final void o(String str, String str2, Boolean bool) {
        cr3.f(str, "act");
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Feedback");
        e.setAction(str);
        e.setProperty("content_id", str2);
        e.setProperty("is_have_guide_badge", bool);
        e.reportEvent();
    }

    public final void p(String str, Boolean bool) {
        cr3.f(str, IntentUtil.POS);
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Feedback");
        e.setAction("new_feedback_history");
        e.setProperty("position_source", str);
        e.setProperty("is_have_guide_badge", bool);
        e.reportEvent();
    }

    public final void q(String str) {
        cr3.f(str, "from");
        c().setAction("show_intercom_messenger").setProperty("from", str).reportEvent();
    }
}
