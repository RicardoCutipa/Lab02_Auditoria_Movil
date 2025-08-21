package com.snaptube.ads.feedback.newui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.snaptube.ads.feedback.AdFeedbackDataManager;
import com.snaptube.ads.feedback.newui.AdFeedbackFragment;
import com.snaptube.ads.mraid.utils.CmnUtils;
import com.snaptube.player_guide.c;
import com.snaptube.ui.library.R$drawable;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import kotlin.Metadata;
import me.imid.swipebacklayout.lib.app.SwipeBackActivity;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.k24;
import o.nf1;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003¨\u0006\u0011"}, d2 = {"Lcom/snaptube/ads/feedback/newui/AdFeedbackActivity;", "Lme/imid/swipebacklayout/lib/app/SwipeBackActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "", "useThemeColor", "()Z", "onDestroy", OpsMetricTracker.FINISH, c.a, "a", "ads_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class AdFeedbackActivity extends SwipeBackActivity {
    public static final a c = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(Context context) {
            cr3.f(context, "context");
            return cr3.a(context.getClass().getName(), "com.snaptube.premium.activity.ChooseFormatActivity");
        }

        public final void b(Context context, PubnativeAdModel pubnativeAdModel) {
            cr3.f(context, "context");
            if (context instanceof Activity) {
                AdFeedbackDataManager.p().C((Activity) context);
            }
            AdFeedbackDataManager.p().D(pubnativeAdModel);
            if (a(context)) {
                AdFeedbackFragment.a.d(AdFeedbackFragment.x, context, new Bundle(), null, 4, null);
                return;
            }
            Intent intent = new Intent();
            intent.setClass(context, AdFeedbackActivity.class);
            CmnUtils.safeStartActivity$default(CmnUtils.INSTANCE, context, intent, null, 4, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!isFinishing()) {
            super.onBackPressed();
        }
    }

    @Override // me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(R$drawable.shape_transparent);
        k24.a(this).f(new AdFeedbackActivity$onCreate$1(this, null));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        AdFeedbackDataManager.p().k();
        super.onDestroy();
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean useThemeColor() {
        return false;
    }
}
