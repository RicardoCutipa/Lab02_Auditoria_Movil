package com.snaptube.premium.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import javax.inject.Inject;
import o.fb1;
import o.gb9;
import o.nf3;
import o.wc3;
import o.yj;
/* loaded from: classes3.dex */
public class LandingActivity extends BaseSwipeBackActivity {
    @Inject
    wc3 h;

    /* loaded from: classes3.dex */
    public interface a {
        void I(LandingActivity landingActivity);
    }

    private boolean E0(Intent intent) {
        String intent2;
        try {
            nf3 action = ReportPropertyBuilder.e().setEventName("behavior").setAction("deep_link_start");
            if (intent.getData() != null) {
                intent2 = intent.getData().toString();
            } else {
                intent2 = intent.toString();
            }
            action.setProperty("url", intent2).setProperty("extra_info", "LandingActivity").reportEvent();
            Intent intent3 = (Intent) intent.clone();
            intent3.putExtra("finish_on_back_pressed", true);
            Uri data = intent.getData();
            if (data != null && gb9.j(data.toString())) {
                intent3.setData(Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath("/list/youtube/playlist").appendQueryParameter("url", data.toString()).build());
            }
            boolean g0 = this.h.g0(this, null, intent3);
            if (!g0) {
                return this.h.g0(this, null, new Intent("snaptube.intent.action.SHOW_UPGRADE_DIALOG"));
            }
            return g0;
        } catch (RuntimeException e) {
            ProductionEnv.throwExceptForDebugging(e);
            return false;
        }
    }

    @Override // com.snaptube.premium.activity.BaseSwipeBackActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            StringBuilder sb = new StringBuilder(yj.a(this));
            String action = getIntent().getAction();
            if (action != null) {
                sb.append(". action: ");
                sb.append(action);
            }
            Uri data = getIntent().getData();
            if (data != null) {
                sb.append(". uri: ");
                sb.append(data);
            }
            FirebaseCrashlytics.getInstance().log(sb.toString());
        } catch (Throwable unused) {
        }
        ((a) fb1.a(this)).I(this);
        E0(getIntent());
        finish();
    }
}
