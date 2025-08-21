package com.snaptube.premium.log.network;

import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.log.network.CommonOkHttpEventListener;
import com.snaptube.premium.log.network.b;
import com.snaptube.util.ProductionEnv;
import com.snaptube.video.videoextractor.net.HttpRequest;
import com.vungle.ads.internal.ui.AdActivity;
import com.wandoujia.base.config.GlobalConfig;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.cr3;
import o.di6;
import o.dp1;
import o.gk6;
import o.i14;
import o.i53;
import o.ig0;
import o.m73;
import o.n21;
import o.nf1;
import o.nf3;
import o.q18;
import o.tu2;
import o.vu0;
import o.wq7;
import o.wu0;
import okhttp3.Protocol;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class CommonOkHttpEventListener extends b {
    public static final a k = new a(null);
    public final i14 j = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.log.network.CommonOkHttpEventListener$mReportableRegexes$2
        @Override // o.tu2
        @NotNull
        public final List<Regex> invoke() {
            String string = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.reportable_http_connection_url_regexes", "");
            if (string != null && !wq7.A(string)) {
                List<String> C0 = StringsKt__StringsKt.C0(string, new String[]{RequestTimeModel.DELIMITER}, false, 0, 6, null);
                ArrayList arrayList = new ArrayList(wu0.t(C0, 10));
                for (String str : C0) {
                    arrayList.add(new Regex(str));
                }
                return arrayList;
            }
            return vu0.j();
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static /* synthetic */ void P(CommonOkHttpEventListener commonOkHttpEventListener, ig0 ig0Var, String str, IOException iOException, Long l, int i, Object obj) {
        if ((i & 4) != 0) {
            iOException = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        commonOkHttpEventListener.O(ig0Var, str, iOException, l);
    }

    public static final void Q(CommonOkHttpEventListener commonOkHttpEventListener, m73 m73Var, int i, String str, String str2, IOException iOException, Long l, int i2, long j, long j2, String str3) {
        cr3.f(commonOkHttpEventListener, "this$0");
        cr3.f(m73Var, "$httpUrl");
        cr3.f(str2, "$pos");
        commonOkHttpEventListener.R(m73Var, i, str, str2, iOException, l, i2, j, j2, str3);
    }

    public final List M() {
        return (List) this.j.getValue();
    }

    public final boolean N(String str) {
        try {
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("UnexpectedRegexException", th);
        }
        if (M().isEmpty()) {
            return false;
        }
        for (Regex regex : M()) {
            if (regex.containsMatchIn(str)) {
                return true;
            }
        }
        return false;
    }

    public final void O(ig0 ig0Var, final String str, final IOException iOException, final Long l) {
        final int i;
        long j;
        final int hashCode = ig0Var.hashCode();
        final m73 k2 = ig0Var.request().k();
        final String I = I();
        Integer num = (Integer) J().get(str);
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long l2 = (Long) D().get(str);
        long j2 = 0;
        if (l2 != null) {
            j = l2.longValue();
        } else {
            j = 0;
        }
        final long j3 = elapsedRealtime - j;
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        Long l3 = (Long) D().get("Call");
        if (l3 != null) {
            j2 = l3.longValue();
        }
        final long j4 = elapsedRealtime2 - j2;
        final String b = i53.a.b(hashCode);
        q18.d.execute(new Runnable() { // from class: o.pw0
            @Override // java.lang.Runnable
            public final void run() {
                CommonOkHttpEventListener.Q(CommonOkHttpEventListener.this, k2, hashCode, I, str, iOException, l, i, j3, j4, b);
            }
        });
    }

    public final void R(m73 m73Var, int i, String str, String str2, IOException iOException, Long l, int i2, long j, long j2, String str3) {
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        String str8;
        String str9;
        InetAddress inetAddress;
        String c;
        Throwable cause;
        if (!N(m73Var.toString())) {
            return;
        }
        nf3 eventName = ReportPropertyBuilder.e().setEventName("TimeStatistics");
        if (iOException != null) {
            str4 = "http_connection.failed";
        } else {
            str4 = "http_connection";
        }
        nf3 property = eventName.setAction(str4).setProperty("position_source", str2).setProperty("request_id", Integer.valueOf(i));
        b.C0416b E = E();
        String str10 = null;
        if (E != null) {
            str5 = E.b();
        } else {
            str5 = null;
        }
        nf3 property2 = property.setProperty(HttpRequest.KEY_HTTP_PROTOCOL, str5);
        b.C0416b E2 = E();
        if (E2 != null) {
            str6 = E2.d();
        } else {
            str6 = null;
        }
        nf3 property3 = property2.setProperty("tls_version", str6);
        b.C0416b E3 = E();
        if (E3 != null) {
            str7 = E3.c();
        } else {
            str7 = null;
        }
        nf3 property4 = property3.setProperty("server_ip", str7);
        b.C0416b E4 = E();
        boolean z2 = false;
        if (E4 != null) {
            z = E4.a();
        } else {
            z = false;
        }
        nf3 property5 = property4.setProperty("arg_bool", Boolean.valueOf(z)).setProperty("content_length", l).setProperty("fail_times", Integer.valueOf(i2)).setProperty("elapsed", Long.valueOf(j)).setProperty(IntentUtil.DURATION, Long.valueOf(j2)).setProperty("event_url", m73Var.toString());
        if (str3 == null) {
            str3 = m73Var.i();
        }
        nf3 property6 = property5.setProperty(SiteExtractLog.INFO_HOST, str3).setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, m73Var.d());
        if (iOException != null) {
            str8 = K(iOException);
        } else {
            str8 = null;
        }
        nf3 property7 = property6.setProperty("error", str8);
        if (iOException != null && (cause = iOException.getCause()) != null) {
            str9 = K(cause);
        } else {
            str9 = null;
        }
        nf3 property8 = property7.setProperty("cause", str9).setProperty("network_type", H()).setProperty(Format.Fields.ORIGIN_TAG, m73Var.i());
        b.C0416b E5 = E();
        if (E5 != null && (c = E5.c()) != null) {
            str10 = c;
        } else {
            List G = G();
            if (G != null && (inetAddress = (InetAddress) CollectionsKt___CollectionsKt.a0(G)) != null) {
                str10 = inetAddress.getHostAddress();
            }
        }
        if (str10 != null) {
            z2 = dp1.h(str10, iOException);
        }
        nf3 property9 = property8.setProperty("is_trigger", Boolean.valueOf(z2));
        if (str != null) {
            property9.setProperty("status_code", str);
        }
        List G2 = G();
        if (G2 != null && !G2.isEmpty()) {
            List G3 = G();
            cr3.c(G3);
            property9.setProperty("full_url", CollectionsKt___CollectionsKt.i0(G3, null, null, null, 0, null, null, 63, null));
        }
        if (!F().isEmpty()) {
            property9.setProperty("extra_info", F().toString());
        }
        property9.reportEvent();
    }

    @Override // com.snaptube.premium.log.network.b, o.a52
    public void d(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        super.d(ig0Var);
        P(this, ig0Var, "Call", null, null, 12, null);
        i53.a.a(ig0Var.hashCode());
    }

    @Override // o.a52
    public void e(ig0 ig0Var, IOException iOException) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(iOException, "ioe");
        super.e(ig0Var, iOException);
        P(this, ig0Var, "Call", iOException, null, 8, null);
        i53.a.a(ig0Var.hashCode());
    }

    @Override // com.snaptube.premium.log.network.b, o.a52
    public void h(ig0 ig0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(inetSocketAddress, "inetSocketAddress");
        cr3.f(proxy, "proxy");
        super.h(ig0Var, inetSocketAddress, proxy, protocol);
        P(this, ig0Var, "Connect", null, null, 12, null);
    }

    @Override // com.snaptube.premium.log.network.b, o.a52
    public void i(ig0 ig0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(inetSocketAddress, "inetSocketAddress");
        cr3.f(proxy, "proxy");
        cr3.f(iOException, "ioe");
        super.i(ig0Var, inetSocketAddress, proxy, protocol, iOException);
        P(this, ig0Var, "Connect", iOException, null, 8, null);
    }

    @Override // com.snaptube.premium.log.network.b, o.a52
    public void l(ig0 ig0Var, n21 n21Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(n21Var, "connection");
        super.l(ig0Var, n21Var);
        P(this, ig0Var, "ConnectionAcquired", null, null, 12, null);
    }

    @Override // com.snaptube.premium.log.network.b, o.a52
    public void m(ig0 ig0Var, String str, List list) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(str, "domainName");
        cr3.f(list, "inetAddressList");
        super.m(ig0Var, str, list);
        P(this, ig0Var, "DNS", null, null, 12, null);
    }

    @Override // com.snaptube.premium.log.network.b, o.a52
    public void q(ig0 ig0Var, long j) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        super.q(ig0Var, j);
        P(this, ig0Var, "RequestBody", null, null, 12, null);
    }

    @Override // com.snaptube.premium.log.network.b, o.a52
    public void t(ig0 ig0Var, di6 di6Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        super.t(ig0Var, di6Var);
        P(this, ig0Var, "RequestHeaders", null, null, 12, null);
    }

    @Override // com.snaptube.premium.log.network.b, o.a52
    public void v(ig0 ig0Var, long j) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        super.v(ig0Var, j);
        P(this, ig0Var, "ResponseBody", null, Long.valueOf(j), 4, null);
    }

    @Override // com.snaptube.premium.log.network.b, o.a52
    public void y(ig0 ig0Var, gk6 gk6Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(gk6Var, "response");
        super.y(ig0Var, gk6Var);
        P(this, ig0Var, "ResponseHeaders", null, null, 12, null);
    }
}
