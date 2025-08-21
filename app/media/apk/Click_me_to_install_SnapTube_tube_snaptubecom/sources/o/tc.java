package o;

import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import java.util.Map;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.ym7;
/* loaded from: classes3.dex */
public final class tc {
    public static final tc a = new tc();
    public static final Regex b = new Regex("\\{[^{}]*\\}");
    public static final List c = vu0.m(AdsPos.BATCH_DOWNLOAD_REWARD.pos(), AdsPos.DOWNLOAD_OUTSIDE_REWARD.pos());
    public static final List d = vu0.m(AdsPos.INTERSTITIAL_LAUNCH.pos(), AdsPos.START_DOWNLOAD_INTERSTITIAL.pos(), AdsPos.CLEAN_INTERSTITIAL.pos(), AdsPos.PHONE_BOOST_INTERSTITIAL.pos(), AdsPos.BATTERY_SAVER_INTERSTITIAL.pos(), AdsPos.HOT_SPLASH.pos());

    public static final String c(String str) {
        cr3.f(str, "value");
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong <= 100) {
                return "100+";
            }
            if (parseLong < 1000) {
                return (parseLong / 100) + "00+";
            } else if (parseLong < 1000000) {
                return (parseLong / 1000) + "K+";
            } else if (parseLong < 1000000000) {
                return (parseLong / 1000000) + "M+";
            } else if (parseLong < 5000000000L) {
                return (parseLong / 1000000000) + "B+";
            } else {
                return "5B+";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static final boolean d(String str) {
        return d.contains(str);
    }

    public static final boolean e(String str) {
        return c.contains(str);
    }

    public static final boolean h(ym7.b bVar, boolean z, long j, long j2) {
        boolean z2;
        cr3.f(bVar, "strategy");
        boolean z3 = true;
        if (z) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - j >= bVar.h) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (currentTimeMillis - j2 < bVar.i) {
            z3 = false;
        }
        String str = bVar.b;
        ProductionEnv.d("AdUtils", "canShow() called with: placementAlias = [" + str + "] sColdLaunch " + z + " impressionGapMatch " + z2 + " backgroundGapMatch " + z3);
        return z2 & z3;
    }

    public final String a(String str, Map map) {
        String str2;
        String str3;
        cr3.f(str, "url");
        if (map != null && !map.isEmpty()) {
            synchronized (map) {
                try {
                    str2 = str;
                    for (Map.Entry entry : map.entrySet()) {
                        String str4 = "{" + entry.getKey() + "}";
                        Object value = entry.getValue();
                        if (value != null) {
                            str3 = value.toString();
                            if (str3 == null) {
                            }
                            str2 = wq7.G(str2, str4, str3, false, 4, null);
                        }
                        str3 = "";
                        str2 = wq7.G(str2, str4, str3, false, 4, null);
                    }
                    dd8 dd8Var = dd8.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }
        return str;
    }

    public final String b(String str, String str2, String str3) {
        cr3.f(str, "url");
        cr3.f(str2, "key");
        cr3.f(str3, "value");
        return str + "&" + str2 + "=" + str3;
    }

    public final boolean f(PubnativeAdModel pubnativeAdModel) {
        if (pubnativeAdModel != null) {
            String provider = pubnativeAdModel.getProvider();
            cr3.e(provider, "adData.provider");
            if (StringsKt__StringsKt.R(provider, "vungle", false, 2, null) && (pubnativeAdModel.getAdForm() == AdForm.BANNER || pubnativeAdModel.getAdForm() == AdForm.MREC)) {
                return true;
            }
        }
        return false;
    }

    public final String g(String str) {
        cr3.f(str, "url");
        return b.replace(str, "");
    }
}
