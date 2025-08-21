package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.app_guide_tnb.AppGuideInfo;
import com.snaptube.premium.log.ReportPropertyBuilder;
/* loaded from: classes4.dex */
public final class jo {
    public static final a c = new a(null);
    public final AppGuideInfo a;
    public final String b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public jo(AppGuideInfo appGuideInfo, String str) {
        cr3.f(appGuideInfo, "appGuideInfo");
        cr3.f(str, IntentUtil.POS);
        this.a = appGuideInfo;
        this.b = str;
    }

    public final void a(nf3 nf3Var) {
        nf3Var.setProperty("position_source", this.b).setProperty("url", this.a.getWebUrl()).setProperty("jump_type", this.a.getPackageName()).setProperty("refer_url", this.a.getGpReferrer());
    }

    public final void b() {
        nf3 action = ReportPropertyBuilder.e().setEventName("Click").setAction("app_guide_install");
        cr3.e(action, "builder");
        a(action);
        action.reportEvent();
    }

    public final void c() {
        nf3 property = ReportPropertyBuilder.e().setEventName("Exposure").setAction("app_guide_exposure").setProperty("card_id", 3002);
        cr3.e(property, "builder");
        a(property);
        property.reportEvent();
    }

    public final void d() {
        nf3 action = ReportPropertyBuilder.e().setEventName("Click").setAction("app_guide_not_interested");
        cr3.e(action, "builder");
        a(action);
        action.reportEvent();
    }
}
