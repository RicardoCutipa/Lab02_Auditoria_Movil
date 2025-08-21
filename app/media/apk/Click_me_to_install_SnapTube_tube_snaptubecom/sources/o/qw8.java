package o;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.snaptube.ads_vungle.R$string;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.ThreadPool;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.pubnative.mediation.custom.AdSDKInitializer;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.exception.AdSingleRequestException;
import net.pubnative.mediation.request.BiddingAdRequestManager;
import net.pubnative.mediation.request.VungleAdRequestManager;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public class qw8 extends AdSDKInitializer {
    public static final String a = w52.a("VungleSDK");
    public static volatile boolean b = false;
    public static Set c = new HashSet();
    public static volatile String d = null;
    public static boolean e = false;

    /* loaded from: classes3.dex */
    public class a implements InitializationListener {
        public final /* synthetic */ long a;
        public final /* synthetic */ Context b;

        public a(long j, Context context) {
            this.a = j;
            this.b = context;
        }

        @Override // com.vungle.ads.InitializationListener
        public void onError(VungleError vungleError) {
            ProductionEnv.d(qw8.a, "init: onError");
            qw8.b = false;
            com.snaptube.ads_log_v2.a.c(SystemClock.elapsedRealtime() - this.a, "vungle", false);
            qw8.o(new AdSingleRequestException(AdSingleExceptionMessage.SDK_INITIALIZE_ERROR, vungleError, 14));
        }

        @Override // com.vungle.ads.InitializationListener
        public void onSuccess() {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.a;
            String str = qw8.a;
            ProductionEnv.d(str, "init: onSuccess cost " + elapsedRealtime);
            qw8.b = false;
            com.snaptube.ads_log_v2.a.c(elapsedRealtime, "vungle", true);
            qw8.o(null);
            qw8.h(this.b);
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void onError(AdSingleRequestException adSingleRequestException);

        void onSuccess();
    }

    public qw8(Context context) {
        super(context.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0).getString("/vungle/app_id", context.getResources().getString(R$string.vungle_app_id)), "");
    }

    public static boolean g(File file) {
        try {
            if (file.exists()) {
                File file2 = new File(file, ".nomedia");
                if (!file2.exists()) {
                    return file2.createNewFile();
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            ProductionEnv.errorLog("AdFileUtils", th);
            return false;
        }
    }

    public static void h(final Context context) {
        if (context != null && context.getExternalFilesDir(null) != null) {
            ThreadPool.a(new Runnable() { // from class: o.pw8
                @Override // java.lang.Runnable
                public final void run() {
                    qw8.q(context);
                }
            });
        }
    }

    public static String i(Context context) {
        if (!p(context)) {
            return null;
        }
        if (!VungleAds.isInitialized()) {
            m(context, null);
        }
        s();
        String biddingToken = VungleAds.getBiddingToken(context);
        t(biddingToken);
        return biddingToken;
    }

    public static String j(Context context) {
        if (!p(context)) {
            return null;
        }
        if (!TextUtils.isEmpty(d)) {
            return d;
        }
        return GlobalConfig.getVungleBiddingToken();
    }

    public static String k() {
        return VungleAds.getSdkVersion();
    }

    public static String l(Context context) {
        return context.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0).getString("/vungle/price_regex", "[\\?|\\&]auction_price=([0-9\\.]+)");
    }

    public static void m(final Context context, final b bVar) {
        ThreadPool.a(new Runnable() { // from class: o.ow8
            @Override // java.lang.Runnable
            public final void run() {
                qw8.n(context, bVar);
            }
        });
    }

    public static synchronized void n(Context context, b bVar) {
        synchronized (qw8.class) {
            if (bVar != null) {
                if (!p(context)) {
                    bVar.onError(new AdSingleRequestException("pos_no_config", 14));
                    return;
                } else if (VungleAds.isInitialized()) {
                    bVar.onSuccess();
                    return;
                } else {
                    c.add(new WeakReference(bVar));
                }
            }
            if (!b && p(context)) {
                b = true;
                Context applicationContext = context.getApplicationContext();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                VungleAds.setIntegrationName(VungleAds.WrapperFramework.vunglehbs, "7.0");
                VungleAds.init(applicationContext, new qw8(context).getAppId(), new a(elapsedRealtime, context));
            }
        }
    }

    public static synchronized void o(AdSingleRequestException adSingleRequestException) {
        synchronized (qw8.class) {
            try {
                Iterator it2 = c.iterator();
                while (it2.hasNext()) {
                    b bVar = (b) ((WeakReference) it2.next()).get();
                    if (bVar != null) {
                        if (adSingleRequestException == null) {
                            bVar.onSuccess();
                        } else {
                            bVar.onError(adSingleRequestException);
                        }
                    }
                    it2.remove();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean p(Context context) {
        return context.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0).getBoolean("/vungle/enable", true);
    }

    public static /* synthetic */ void q(Context context) {
        String parent = context.getExternalFilesDir(null).getParent();
        g(new File(new File(parent + File.separator + "no_backup"), "vungle_cache"));
    }

    public static void s() {
        if (!e) {
            e = true;
            BiddingAdRequestManager.INSTANCE.registerBiddingAdRequest("vungle", VungleAdRequestManager.INSTANCE);
        }
    }

    public static void t(String str) {
        if (!TextUtils.isEmpty(str)) {
            d = str;
            GlobalConfig.setVungleBiddingToken(str);
        }
    }

    @Override // net.pubnative.mediation.test.TestableSDK
    public String getTestAppId() {
        return "62f9d501b129976566286cdf";
    }
}
