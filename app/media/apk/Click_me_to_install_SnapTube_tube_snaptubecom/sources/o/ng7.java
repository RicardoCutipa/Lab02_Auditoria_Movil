package o;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.ads.selfbuild.request.model.api.SnaptubeAPIV1AdModel;
import com.snaptube.ads.selfbuild.request.model.api.SnaptubeAPIV1ResponseModel;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import net.pubnative.AdvertisingIdClient;
import net.pubnative.mediation.exception.AdException;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.exception.AdSingleRequestException;
import o.dg7;
/* loaded from: classes3.dex */
public class ng7 implements dg7.g, AdvertisingIdClient.Listener {
    public static String h = "ng7";
    public static volatile String i = "";
    public static boolean j = true;
    public static volatile String k;
    public final String a;
    public Context b;
    public Map c = new HashMap();
    public e d = null;
    public dg7 e = null;
    public boolean f = false;
    @Inject
    r93 g;

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(List list) {
            ng7.this.g(list);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            if (th instanceof AdException) {
                ng7.this.f((AdException) th);
            } else {
                ng7.this.f(new AdSingleRequestException(AdSingleExceptionMessage.ILLEGAL_ARGUMENT_EXCEPTION, th, 5));
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Callable {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public List call() {
            SnaptubeAPIV1ResponseModel snaptubeAPIV1ResponseModel = (SnaptubeAPIV1ResponseModel) d03.b(this.a, SnaptubeAPIV1ResponseModel.class);
            if (snaptubeAPIV1ResponseModel != null) {
                if ("ok".equals(snaptubeAPIV1ResponseModel.status)) {
                    List<SnaptubeAPIV1AdModel> list = snaptubeAPIV1ResponseModel.ads;
                    ArrayList arrayList = null;
                    if (list != null) {
                        for (SnaptubeAPIV1AdModel snaptubeAPIV1AdModel : list) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(SnaptubeAdModel.create(snaptubeAPIV1AdModel));
                        }
                    }
                    if (arrayList != null) {
                        return arrayList;
                    }
                    throw new AdSingleRequestException("no_fill", 6);
                }
                throw new AdSingleRequestException("no_fill", snaptubeAPIV1ResponseModel.error_message, 6);
            }
            throw new AdSingleRequestException("unknown", 6);
        }
    }

    /* loaded from: classes3.dex */
    public interface d {
        void q(ng7 ng7Var);
    }

    /* loaded from: classes3.dex */
    public interface e {
        void onSnaptubeRequestFailed(ng7 ng7Var, AdException adException);

        void onSnaptubeRequestSuccess(ng7 ng7Var, List list);
    }

    public ng7(Context context, String str) {
        this.b = null;
        this.b = context;
        this.a = str;
        if (TextUtils.isEmpty(i)) {
            String gaid = GlobalConfig.getGAID();
            if (!TextUtils.isEmpty(gaid)) {
                i = gaid;
            }
        }
        if (k == null) {
            k = vv7.g("_");
        }
    }

    public static void d(Context context, Map map) {
        String str;
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String str2 = "";
        TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService(AttributeType.PHONE);
        try {
            str = telephonyManager.getDeviceId();
        } catch (Throwable unused) {
            str = "";
        }
        try {
            str2 = telephonyManager.getSimOperator();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        boolean z = j;
        if (!z) {
            map.put("useIp", String.valueOf(z));
        }
        map.put(GuardianManager.IMSI, str2);
        map.put(GuardianManager.ANDROID_ID, string);
        map.put(GuardianManager.IMEI, str);
        map.put(GuardianManager.ADVERTISING_ID, i);
        map.put(GuardianManager.ANDROID_VERSION_RELEASE, Build.VERSION.RELEASE);
        map.put(GuardianManager.NETWORK_TYPE, z35.v(context));
        map.put(GuardianManager.MODEL, Build.MODEL);
        map.put(GuardianManager.BRAND, Build.BRAND);
        map.put("cpu_abi", k);
        map.put(GuardianManager.PPI, String.valueOf(context.getResources().getDisplayMetrics().densityDpi));
    }

    @Override // o.dg7.g
    public void a(dg7 dg7Var) {
        ProductionEnv.v(h, "onSnaptubeHttpRequestStart");
    }

    @Override // o.dg7.g
    public void b(dg7 dg7Var, String str) {
        ProductionEnv.v(h, "onSnaptubeHttpRequestFinish");
        rx.c.K(new c(str)).x0(pu6.d()).W(yh.c()).s0(new a(), new b());
    }

    @Override // o.dg7.g
    public void c(dg7 dg7Var, AdException adException) {
        String str = h;
        ProductionEnv.v(str, "onSnaptubeHttpRequestFail: " + adException);
        f(adException);
    }

    public String e() {
        ProductionEnv.v(h, "getRequestURL");
        Uri.Builder buildUpon = Uri.parse(this.a).buildUpon();
        for (String str : this.c.keySet()) {
            String str2 = (String) this.c.get(str);
            if (str != null && str2 != null) {
                buildUpon.appendQueryParameter(str, str2);
            }
        }
        return buildUpon.build().toString();
    }

    public void f(AdException adException) {
        String str = h;
        ProductionEnv.v(str, "invokeOnFail: " + adException);
        this.f = false;
        e eVar = this.d;
        if (eVar != null) {
            eVar.onSnaptubeRequestFailed(this, adException);
        }
    }

    public void g(List list) {
        ProductionEnv.v(h, "invokeOnSuccess");
        this.f = false;
        e eVar = this.d;
        if (eVar != null) {
            eVar.onSnaptubeRequestSuccess(this, list);
        }
    }

    public void h() {
        ProductionEnv.v(h, "sendNetworkRequest");
        String e2 = e();
        if (e2 == null) {
            f(new AdSingleRequestException("pos_info_illegal", 3));
            return;
        }
        dg7 dg7Var = new dg7(this.b);
        this.e = dg7Var;
        dg7Var.n(this.b, e2, this);
    }

    public void i(Context context) {
        Map a2;
        ProductionEnv.v(h, "setDefaultParameters");
        d(context, this.c);
        String str = this.a;
        if (str != null && str.startsWith(Format.DOWNLOAD_HTTPS)) {
            if (this.g == null) {
                ((d) fb1.a(context.getApplicationContext())).q(this);
            }
            r93 r93Var = this.g;
            if (r93Var != null && (a2 = r93Var.a(2)) != null) {
                for (Map.Entry entry : a2.entrySet()) {
                    this.c.put((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
    }

    public void j(String str, String str2) {
        String str3 = h;
        ProductionEnv.v(str3, "setParameter: " + str + " : " + str2);
        if (TextUtils.isEmpty(str)) {
            ProductionEnv.errorLog(h, "Invalid key passed for parameter");
        } else if (TextUtils.isEmpty(str2)) {
            this.c.remove(str);
        } else {
            this.c.put(str, str2);
        }
    }

    public void k(Context context, e eVar) {
        ProductionEnv.v(h, "start");
        if (eVar == null) {
            ProductionEnv.errorLog(h, "start - Request started without listener, dropping call");
            return;
        }
        this.d = eVar;
        if (this.b == null) {
            f(new AdSingleRequestException("pos_no_config", 3));
        } else if (this.f) {
            ProductionEnv.w(h, "SnaptubeRequest - this request is already running, dropping the call");
        } else {
            this.f = true;
            this.b = context;
            i(context);
            if (TextUtils.isEmpty(i)) {
                AdvertisingIdClient.getAdvertisingId(this.b, this);
                return;
            }
            this.c.put(GuardianManager.ADVERTISING_ID, i);
            h();
        }
    }

    @Override // net.pubnative.AdvertisingIdClient.Listener
    public void onAdvertisingIdClientFail(Exception exc) {
        ProductionEnv.v(h, "onAdvertisingIdClientFail");
        if (this.e == null) {
            h();
        }
    }

    @Override // net.pubnative.AdvertisingIdClient.Listener
    public void onAdvertisingIdClientFinish(AdvertisingIdClient.AdInfo adInfo) {
        ProductionEnv.v(h, "onAdvertisingIdClientFinish");
        if (adInfo != null && !TextUtils.isEmpty(adInfo.getId())) {
            this.c.put(GuardianManager.ADVERTISING_ID, adInfo.getId());
            i = adInfo.getId();
        }
        h();
    }
}
