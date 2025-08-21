package com.snaptube;

import android.os.SystemClock;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.DataSourceMonitor;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.List;
import kotlin.b;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.cr3;
import o.dd8;
import o.i14;
import o.nf3;
import o.q43;
import o.s18;
import o.tu2;
import o.v3;
import o.vq7;
import o.vu0;
import o.vu2;
import o.w3;
import o.wq7;
import org.jetbrains.annotations.NotNull;
import rx.c;
/* loaded from: classes3.dex */
public final class DataSourceMonitor {
    public static final DataSourceMonitor a = new DataSourceMonitor();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.DataSourceMonitor$mReportRegexes$2
        @Override // o.tu2
        @NotNull
        public final List<String> invoke() {
            String string = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.report_datasource_fetch_regex", "");
            if (string != null && !wq7.A(string)) {
                return StringsKt__StringsKt.C0(string, new String[]{RequestTimeModel.DELIMITER}, false, 0, 6, null);
            }
            return vu0.j();
        }
    });

    public static final c i(c cVar) {
        return cVar;
    }

    public static final c j(final q43 q43Var, final String str, final String str2, final boolean z, final CacheControl cacheControl, c cVar) {
        cr3.f(q43Var, "$startTime");
        c x = cVar.x(new v3() { // from class: o.xc1
            @Override // o.v3
            public final void call() {
                DataSourceMonitor.k(q43.this);
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.DataSourceMonitor$monitoring$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ListPageResponse) obj);
                return dd8.a;
            }

            public final void invoke(ListPageResponse listPageResponse) {
                nf3 property = ReportPropertyBuilder.e().setEventName("TimeStatistics").setAction("fetch_from_datasource").setProperty("event_url", str);
                String str3 = str2;
                nf3 property2 = property.setProperty("arg2", str3 != null ? vq7.m(str3) : null).setProperty("arg3", String.valueOf(z));
                CacheControl cacheControl2 = cacheControl;
                nf3 property3 = property2.setProperty("content_source", cacheControl2 != null ? cacheControl2.toString() : null);
                List<Card> list = listPageResponse.card;
                nf3 property4 = property3.setProperty(GuardianManager.COUNT, list != null ? Integer.valueOf(list.size()).toString() : null).setProperty("arg1", listPageResponse.nextOffset);
                Boolean bool = listPageResponse.clear;
                nf3 property5 = property4.setProperty("arg4", bool != null ? String.valueOf(bool) : null);
                String str4 = listPageResponse.extras.get(ListPageResponse.EXTRAS_KEY_TOTAL_FILTER_COUNT);
                if (str4 == null) {
                    str4 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                }
                nf3 property6 = property5.setProperty("arg5", str4).setProperty("sum", listPageResponse.totalCount);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Object a2 = q43Var.a();
                cr3.e(a2, "startTime.get()");
                nf3 property7 = property6.setProperty("elapsed", Long.valueOf(elapsedRealtime - ((Number) a2).longValue()));
                StringBuilder sb = new StringBuilder();
                sb.append("Server");
                sb.append(".");
                if (listPageResponse.card.isEmpty()) {
                    sb.append("Empty");
                } else {
                    sb.append("NotEmpty");
                }
                sb.append(".");
                if (listPageResponse.nextOffset == null) {
                    sb.append("TheEnd");
                } else {
                    sb.append("Continue");
                }
                String sb2 = sb.toString();
                cr3.e(sb2, "StringBuilder()\n        …              .toString()");
                property7.setProperty("status", sb2);
                property7.reportEvent();
            }
        };
        c w = x.w(new w3() { // from class: o.yc1
            @Override // o.w3
            public final void call(Object obj) {
                DataSourceMonitor.l(vu2.this, obj);
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.DataSourceMonitor$monitoring$2$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                nf3 property = ReportPropertyBuilder.e().setEventName("TimeStatistics").setAction("fetch_from_datasource.failed").setProperty("event_url", str);
                String str3 = str2;
                nf3 property2 = property.setProperty("arg2", str3 != null ? vq7.m(str3) : null).setProperty("arg3", String.valueOf(z));
                CacheControl cacheControl2 = cacheControl;
                nf3 property3 = property2.setProperty("content_source", cacheControl2 != null ? cacheControl2.toString() : null).setProperty("error", th.getMessage());
                Throwable cause = th.getCause();
                nf3 property4 = property3.setProperty("cause", cause != null ? s18.b(cause) : null);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Object a2 = q43Var.a();
                cr3.e(a2, "startTime.get()");
                property4.setProperty("elapsed", Long.valueOf(elapsedRealtime - ((Number) a2).longValue())).reportEvent();
            }
        };
        return w.v(new w3() { // from class: o.zc1
            @Override // o.w3
            public final void call(Object obj) {
                DataSourceMonitor.m(vu2.this, obj);
            }
        });
    }

    public static final void k(q43 q43Var) {
        cr3.f(q43Var, "$startTime");
        q43Var.b(Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public static final void l(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void m(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final List f() {
        return (List) b.getValue();
    }

    public final boolean g(String str) {
        if (str != null && str.length() != 0) {
            for (String str2 : f()) {
                try {
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (new Regex(str2).containsMatchIn(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final c.InterfaceC0596c h(final String str, final String str2, int i, final boolean z, final CacheControl cacheControl) {
        if (!g(str)) {
            return new c.InterfaceC0596c() { // from class: o.vc1
                @Override // o.pu2
                public final Object call(Object obj) {
                    rx.c i2;
                    i2 = DataSourceMonitor.i((rx.c) obj);
                    return i2;
                }
            };
        }
        final q43 q43Var = new q43(0L);
        return new c.InterfaceC0596c() { // from class: o.wc1
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c j;
                j = DataSourceMonitor.j(q43.this, str, str2, z, cacheControl, (rx.c) obj);
                return j;
            }
        };
    }
}
