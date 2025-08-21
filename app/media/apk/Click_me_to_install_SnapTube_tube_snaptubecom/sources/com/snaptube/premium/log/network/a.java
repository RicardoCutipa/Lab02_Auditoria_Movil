package com.snaptube.premium.log.network;

import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.log.network.b;
import com.snaptube.util.ProductionEnv;
import com.snaptube.video.videoextractor.net.HttpRequest;
import com.wandoujia.base.config.GlobalConfig;
import java.io.IOException;
import java.net.InetAddress;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.dp1;
import o.ig0;
import o.m73;
import o.nf1;
import o.nf3;
import o.z35;
/* loaded from: classes4.dex */
public final class a extends b {
    public static final C0415a j = new C0415a(null);

    /* renamed from: com.snaptube.premium.log.network.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0415a {
        public C0415a() {
        }

        public /* synthetic */ C0415a(nf1 nf1Var) {
            this();
        }
    }

    public static /* synthetic */ void M(a aVar, ig0 ig0Var, String str, IOException iOException, int i, Object obj) {
        if ((i & 4) != 0) {
            iOException = null;
        }
        aVar.L(ig0Var, str, iOException);
    }

    public final void L(ig0 ig0Var, String str, IOException iOException) {
        int i;
        long j2;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z;
        String str7;
        String str8;
        InetAddress inetAddress;
        boolean z2;
        boolean z3;
        InetAddress inetAddress2;
        String c;
        Throwable cause;
        int hashCode = ig0Var.hashCode();
        m73 k = ig0Var.request().k();
        String I = I();
        Integer num = (Integer) J().get(str);
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long l = (Long) D().get(str);
        long j3 = 0;
        if (l != null) {
            j2 = l.longValue();
        } else {
            j2 = 0;
        }
        long j4 = elapsedRealtime - j2;
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        Long l2 = (Long) D().get("Call");
        if (l2 != null) {
            j3 = l2.longValue();
        }
        long j5 = elapsedRealtime2 - j3;
        Map q = z35.q(GlobalConfig.getAppContext());
        String str9 = null;
        if (q != null) {
            str2 = q.toString();
        } else {
            str2 = null;
        }
        nf3 eventName = ReportPropertyBuilder.e().setEventName("TimeStatistics");
        String str10 = "dns_detect_success";
        if (iOException == null) {
            str3 = "dns_detect_success";
        } else {
            str3 = "dns_detect_failed";
        }
        nf3 property = eventName.setAction(str3).setProperty("position_source", str).setProperty("request_id", Integer.valueOf(hashCode));
        b.C0416b E = E();
        if (E != null) {
            str4 = E.b();
        } else {
            str4 = null;
        }
        nf3 property2 = property.setProperty(HttpRequest.KEY_HTTP_PROTOCOL, str4);
        b.C0416b E2 = E();
        if (E2 != null) {
            str5 = E2.d();
        } else {
            str5 = null;
        }
        nf3 property3 = property2.setProperty("tls_version", str5);
        b.C0416b E3 = E();
        if (E3 != null) {
            str6 = E3.c();
        } else {
            str6 = null;
        }
        nf3 property4 = property3.setProperty("server_ip", str6);
        OnlineDnsDetectConfig f = DnsDetectConfig.a.f();
        if (f != null) {
            z = f.isOkHttpDnsEnable();
        } else {
            z = false;
        }
        nf3 property5 = property4.setProperty("arg_bool", Boolean.valueOf(z)).setProperty("fail_times", Integer.valueOf(i)).setProperty("elapsed", Long.valueOf(j4)).setProperty(IntentUtil.DURATION, Long.valueOf(j5)).setProperty("event_url", k.toString()).setProperty(SiteExtractLog.INFO_HOST, k.i()).setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, k.d());
        if (iOException != null) {
            str7 = K(iOException);
        } else {
            str7 = null;
        }
        nf3 property6 = property5.setProperty("error", str7);
        if (iOException != null && (cause = iOException.getCause()) != null) {
            str8 = K(cause);
        } else {
            str8 = null;
        }
        nf3 property7 = property6.setProperty("cause", str8).setProperty("network_type", H()).setProperty("status_code", I).setProperty("arg3", str2);
        b.C0416b E4 = E();
        if (E4 != null && (c = E4.c()) != null) {
            str9 = c;
        } else {
            List G = G();
            if (G != null && (inetAddress = (InetAddress) CollectionsKt___CollectionsKt.a0(G)) != null) {
                str9 = inetAddress.getHostAddress();
            }
        }
        if (str9 != null) {
            z2 = dp1.h(str9, iOException);
        } else {
            z2 = false;
        }
        nf3 property8 = property7.setProperty("is_trigger", Boolean.valueOf(z2));
        List G2 = G();
        if (G2 != null && !G2.isEmpty()) {
            List G3 = G();
            cr3.c(G3);
            property8.setProperty("full_url", CollectionsKt___CollectionsKt.i0(G3, null, null, null, 0, null, null, 63, null));
        }
        if (!F().isEmpty()) {
            property8.setProperty("extra_info", F().toString());
        }
        property8.reportEvent();
        if (ProductionEnv.isLoggable()) {
            if (iOException != null) {
                str10 = "dns_detect_failed";
            }
            List G4 = G();
            ConcurrentHashMap F = F();
            List G5 = G();
            if (G5 != null && (inetAddress2 = (InetAddress) CollectionsKt___CollectionsKt.a0(G5)) != null) {
                z3 = dp1.h(inetAddress2.getHostAddress(), iOException);
            } else {
                z3 = false;
            }
            ProductionEnv.d("DnsDetect", "action:" + str10 + ", url:" + k + " inetAddressList:" + G4 + ", connectionMap:" + F + ", isTrigger: " + z3);
        }
    }

    @Override // com.snaptube.premium.log.network.b, o.a52
    public void d(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        super.d(ig0Var);
        M(this, ig0Var, "Call", null, 4, null);
    }

    @Override // o.a52
    public void e(ig0 ig0Var, IOException iOException) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(iOException, "ioe");
        super.e(ig0Var, iOException);
        L(ig0Var, "Call", iOException);
    }
}
