package com.snaptube.premium.activity;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import com.snaptube.base.BaseCleanActivity;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.ads.SplashAdManager;
@Deprecated
/* loaded from: classes3.dex */
public class PhoneBoostJumpActivity extends BaseCleanActivity {
    @Override // com.snaptube.base.BaseCleanActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            if (SplashAdManager.d0().j0()) {
                intent.setComponent(new ComponentName(this, PhoneBoostInsideActivity.class));
                intent.putExtra("from_inside_app", true);
            } else {
                intent.setComponent(new ComponentName(this, PhoneBoostActivity.class));
            }
            NavigationManager.q1(this, intent);
        }
        finish();
    }
}
