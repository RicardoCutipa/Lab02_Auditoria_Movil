package com.snaptube.premium.activity;

import android.content.Context;
import android.content.Intent;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.activity.SplashAdActivity;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/snaptube/premium/activity/CleanSplashAdActivity;", "Lcom/snaptube/ads/activity/SplashAdActivity;", "<init>", "()V", CampaignEx.JSON_KEY_AD_R, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class CleanSplashAdActivity extends SplashAdActivity {
    public static final a r = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final Intent a(Context context, boolean z, String str, String str2, boolean z2) {
            cr3.f(context, "context");
            cr3.f(str, "entrance");
            cr3.f(str2, IntentUtil.POS);
            Intent intent = new Intent(context, CleanSplashAdActivity.class);
            intent.putExtra("force_show", z);
            intent.putExtra("entrance", str);
            intent.putExtra(IntentUtil.POS, str2);
            intent.putExtra("show_cover_bg", z2);
            intent.setFlags(intent.getFlags() | 276856832);
            return intent;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
