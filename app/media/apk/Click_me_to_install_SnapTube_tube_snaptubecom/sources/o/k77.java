package o;

import com.snaptube.premium.log.ReportPropertyBuilder;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes3.dex */
public final class k77 {
    public static final k77 a = new k77();

    public static final void a(Card card) {
        cr3.c(card);
        b(ri0.u(card));
    }

    public static final void b(String str) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("NewShare").setAction("click_more_menu").setProperty("position_source", str);
        reportPropertyBuilder.reportEvent();
    }
}
