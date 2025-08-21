package o;

import android.net.NetworkInfo;
import android.text.TextUtils;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.NonFatalConsts;
import com.snaptube.premium.receiver.ReceiverMonitor;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import o.di6;
/* loaded from: classes4.dex */
public class oe2 implements ReceiverMonitor.c {
    public static volatile oe2 b;
    public static int c;
    @Inject
    @Named(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    ee5 a;

    /* loaded from: classes4.dex */
    public class a implements kg0 {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            if (!NonFatalConsts.d(iOException)) {
                ProductionEnv.throwExceptForDebugging(new RuntimeException("Report failed.", iOException));
            }
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            if (gk6Var.f() == 200) {
                b.e(this.a);
                ReceiverMonitor.d().i(oe2.this);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class b {
        public static int a() {
            return Config.c0().getInt("KEY_FCM_DAILY_RETRY_TIMES_OF_REPORT_TOKEN", 0);
        }

        public static long b() {
            return Config.c0().getLong("KEY_FCM_LAST_TIME_OF_REPORT_TOKEN", 0L);
        }

        public static String c() {
            return Config.c0().getString("KEY_FCM_LATEST_TOKEN_REPORTED_SUCCESS", null);
        }

        public static String d() {
            return Config.c0().getString("KEY_FCM_LATEST_TOKEN_TRY_TO_REPORT", null);
        }

        public static void e(String str) {
            Config.c0().edit().putString("KEY_FCM_LATEST_TOKEN_REPORTED_SUCCESS", str).apply();
        }

        public static void f(String str) {
            int i;
            long currentTimeMillis = System.currentTimeMillis();
            if (TextUtils.equals(str, d()) && rd1.d(currentTimeMillis, b()) == 0) {
                i = a() + 1;
            } else {
                i = 0;
            }
            Config.c0().edit().putString("KEY_FCM_LATEST_TOKEN_TRY_TO_REPORT", str).putLong("KEY_FCM_LAST_TIME_OF_REPORT_TOKEN", currentTimeMillis).putInt("KEY_FCM_DAILY_RETRY_TIMES_OF_REPORT_TOKEN", i).apply();
        }
    }

    public oe2() {
        ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).t0(this);
        ReceiverMonitor.d().c(this);
    }

    public static di6 a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(RemoteConfigConstants$RequestFieldKey.APP_ID, "SnapTube");
        hashMap.put("udid", eb8.g(PhoenixApplication.y()));
        hashMap.put(BidResponsed.KEY_TOKEN, str);
        hashMap.put("platform", "AND");
        hashMap.put("channel", AppMeasurement.FCM_ORIGIN);
        hashMap.put("pn", PhoenixApplication.y().getPackageName());
        return new di6.a().s(bk.e()).k(fi6.create(x21.a, d03.i(hashMap, Map.class))).b();
    }

    public static void b() {
        b.e("");
        GlobalConfig.setFcmToken("");
    }

    public static oe2 c() {
        if (b == null) {
            synchronized (oe2.class) {
                try {
                    if (b == null) {
                        b = new oe2();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static boolean d(String str) {
        if (!TextUtils.equals(str, b.d()) || rd1.d(System.currentTimeMillis(), b.b()) != 0 || b.a() < 3) {
            return true;
        }
        return false;
    }

    public void e() {
        fo6.a(new Runnable() { // from class: o.ne2
            @Override // java.lang.Runnable
            public final void run() {
                oe2.this.f();
            }
        });
    }

    public void f() {
        if (!je2.c()) {
            return;
        }
        String fcmToken = GlobalConfig.getFcmToken();
        if (TextUtils.isEmpty(fcmToken) || !z35.B(PhoenixApplication.y()) || TextUtils.equals(fcmToken, b.c()) || !d(fcmToken)) {
            return;
        }
        int i = c;
        if (i == 5) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("report count: " + c + ", latestTokenTryToReport: " + b.d() + ", current token: " + fcmToken + ", latestTokenReportedSuccess: " + b.c()));
        } else if (i == 10) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("report count: " + c + ", latestTokenTryToReport: " + b.d() + ", current token: " + fcmToken + ", latestTokenReportedSuccess: " + b.c()));
        } else if (i == 50) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("report count: " + c + ", latestTokenTryToReport: " + b.d() + ", current token: " + fcmToken + ", latestTokenReportedSuccess: " + b.c()));
        } else if (i == 100) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("report count: " + c + ", latestTokenTryToReport: " + b.d() + ", current token: " + fcmToken + ", latestTokenReportedSuccess: " + b.c()));
        }
        c++;
        b.f(fcmToken);
        FirebasePerfOkHttpClient.enqueue(this.a.a(a(fcmToken)), new a(fcmToken));
    }

    @Override // com.snaptube.premium.receiver.ReceiverMonitor.c
    public void x(NetworkInfo networkInfo) {
        e();
    }
}
