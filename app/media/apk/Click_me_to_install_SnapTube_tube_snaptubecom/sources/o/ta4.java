package o;

import com.snaptube.premium.log.ReportPropertyBuilder;
/* loaded from: classes4.dex */
public abstract class ta4 {
    public static final void a(vu2 vu2Var) {
        cr3.f(vu2Var, "block");
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        vu2Var.invoke(reportPropertyBuilder);
        reportPropertyBuilder.reportEvent();
    }
}
