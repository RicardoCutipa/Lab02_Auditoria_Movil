package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public final class es {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(String str, long j) {
            new ReportPropertyBuilder().setEventName("TimeStatistics").setAction(str).setProperty(IntentUtil.DURATION, Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j))).reportEvent();
        }

        public final void b(long j) {
            a("app_background_consume_time", j);
        }

        public final void c(long j) {
            a("app_foreground_consume_time", j);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
