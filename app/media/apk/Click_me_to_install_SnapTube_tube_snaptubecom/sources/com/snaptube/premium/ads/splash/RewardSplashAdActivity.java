package com.snaptube.premium.ads.splash;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.activity.SplashAdActivity;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import o.wj7;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/snaptube/premium/ads/splash/RewardSplashAdActivity;", "Lcom/snaptube/ads/activity/SplashAdActivity;", "<init>", "()V", CampaignEx.JSON_KEY_AD_R, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class RewardSplashAdActivity extends SplashAdActivity {
    public static final a r = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final void a(wj7 wj7Var) {
            cr3.f(wj7Var, "callback");
            SplashAdActivity.q = wj7Var;
        }

        public final Intent b(Context context, boolean z, String str, String str2, Bundle bundle, Map map, boolean z2) {
            Class cls;
            if (z2) {
                cls = SplashAdActivity.class;
            } else {
                cls = RewardSplashAdActivity.class;
            }
            Intent intent = new Intent(context, cls);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            intent.putExtra("force_show", z);
            intent.putExtra("entrance", str);
            intent.putExtra(IntentUtil.POS, str2);
            intent.putExtra("show_cover_bg", false);
            intent.putExtra("waterfall_load_time_out", 0L);
            intent.putExtra("use_cache", true);
            HashMap hashMap = new HashMap();
            if (map != null) {
                hashMap.putAll(map);
            }
            intent.putExtra("extras", hashMap);
            if (!z2) {
                intent.setFlags(intent.getFlags() | 276856832);
            }
            return intent;
        }

        public final void c() {
            SplashAdActivity.q = null;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
