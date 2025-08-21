package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.premium.api_service.response.RegionResult;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes3.dex */
public class i56 {
    public static boolean a = false;
    public static volatile String b;
    public static List c = Arrays.asList("BR");

    /* loaded from: classes3.dex */
    public class a implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(RegionResult regionResult) {
            String region = regionResult.getRegion();
            if (!TextUtils.isEmpty(region)) {
                i56.b = region.toUpperCase();
                String O1 = Config.O1();
                Config.w6(i56.b);
                bo6.K().c(region);
                if (!TextUtils.equals(O1, i56.b)) {
                    bo6.K().g(new ReportPropertyBuilder().setEventName("Account").setAction("update_server_region").setProperty("arg1", i56.b));
                    return;
                }
                return;
            }
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Server return empty region"));
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Get region error:", th));
        }
    }

    public static String c(Context context) {
        String C = Config.C();
        if (!TextUtils.isEmpty(C)) {
            return C;
        }
        String C2 = vv7.C(context);
        if (Config.m4()) {
            if (TextUtils.isEmpty(C2)) {
                C2 = vv7.E(context);
            }
            if (TextUtils.isEmpty(C2)) {
                return e();
            }
            return C2;
        }
        return C2;
    }

    public static synchronized void d() {
        synchronized (i56.class) {
            if (!Config.m4()) {
                return;
            }
            if (a) {
                return;
            }
            if (!z35.B(PhoenixApplication.y())) {
                return;
            }
            a = true;
            ((un) fb1.a(PhoenixApplication.y())).h().d().l0(2L).x0(q18.c).W(yh.c()).s0(new a(), new b());
        }
    }

    public static synchronized String e() {
        synchronized (i56.class) {
            if (!TextUtils.isEmpty(b)) {
                return b;
            }
            String O1 = Config.O1();
            d();
            return O1;
        }
    }

    public static boolean f() {
        String c2 = c(PhoenixApplication.y());
        for (String str : c) {
            if (TextUtils.equals(c2, str)) {
                return true;
            }
        }
        return false;
    }
}
