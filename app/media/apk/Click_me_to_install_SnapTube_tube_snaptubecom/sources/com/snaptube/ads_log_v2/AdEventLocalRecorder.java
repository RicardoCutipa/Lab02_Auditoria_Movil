package com.snaptube.ads_log_v2;

import android.content.SharedPreferences;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads_log_v2.AdEventLocalRecorder;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.b;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import o.cr3;
import o.i14;
import o.tu2;
import o.vu0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class AdEventLocalRecorder {
    public static final AdEventLocalRecorder a = new AdEventLocalRecorder();
    public static final i14 b;
    public static final i14 c;
    public static final b.d d;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        b = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.ads_log_v2.AdEventLocalRecorder$preferences$2
            @Override // o.tu2
            public final SharedPreferences invoke() {
                return GlobalConfig.getAppContext().getSharedPreferences("ad.event.persistent", 0);
            }
        });
        c = kotlin.b.a(lazyThreadSafetyMode, new tu2() { // from class: com.snaptube.ads_log_v2.AdEventLocalRecorder$reportAdPosList$2
            @Override // o.tu2
            @NotNull
            public final List<AdsPos> invoke() {
                return vu0.m(AdsPos.INTERSTITIAL_LAUNCH, AdsPos.START_DOWNLOAD_INTERSTITIAL, AdsPos.DOWNLOAD_OUTSIDE_REWARD, AdsPos.HOT_SPLASH);
            }
        });
        d = new b.d() { // from class: o.g8
            @Override // com.snaptube.ads_log_v2.b.d
            public final void a(AdLogV2Event adLogV2Event) {
                AdEventLocalRecorder.h(adLogV2Event);
            }
        };
    }

    public static final void h(AdLogV2Event adLogV2Event) {
        if (adLogV2Event.getAction() == AdLogV2Action.AD_IMPRESSION_NETWORK) {
            AdEventLocalRecorder adEventLocalRecorder = a;
            String str = adLogV2Event.getAdForm().name;
            cr3.e(str, "it.adForm.name");
            adEventLocalRecorder.g(str);
            String adPosToParent = AdsPos.adPosToParent(adLogV2Event.getRealAdPos());
            if (adPosToParent == null) {
                adPosToParent = "unknown";
            }
            adEventLocalRecorder.g(adPosToParent);
        }
    }

    public final JSONObject b() {
        AdForm[] values;
        JSONObject jSONObject = new JSONObject();
        for (AdForm adForm : AdForm.values()) {
            AdEventLocalRecorder adEventLocalRecorder = a;
            String str = adForm.name;
            cr3.e(str, "it.name");
            adEventLocalRecorder.i(jSONObject, str);
        }
        for (AdsPos adsPos : a.e()) {
            AdEventLocalRecorder adEventLocalRecorder2 = a;
            String pos = adsPos.pos();
            cr3.e(pos, "it.pos()");
            adEventLocalRecorder2.i(jSONObject, pos);
        }
        return jSONObject;
    }

    public final b.d c() {
        return d;
    }

    public final SharedPreferences d() {
        return (SharedPreferences) b.getValue();
    }

    public final List e() {
        return (List) c.getValue();
    }

    public final String f(String str) {
        return str + "_impression_count";
    }

    public final void g(String str) {
        String f = f(str);
        SharedPreferences.Editor edit = d().edit();
        edit.putLong(f, a.d().getLong(f, 0L) + 1);
        edit.apply();
    }

    public final void i(JSONObject jSONObject, String str) {
        long j = d().getLong(f(str), 0L);
        if (j > 0) {
            try {
                jSONObject.put(str, j);
            } catch (JSONException unused) {
            }
        }
    }
}
