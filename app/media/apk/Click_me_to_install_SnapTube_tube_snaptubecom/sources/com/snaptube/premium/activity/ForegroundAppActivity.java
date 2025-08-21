package com.snaptube.premium.activity;

import android.app.Activity;
import android.os.Bundle;
import com.snaptube.base.BaseActivity;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.app.PhoenixApplication;
import kotlin.Metadata;
import o.cr3;
import o.nn4;
import o.x6;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/snaptube/premium/activity/ForegroundAppActivity;", "Lcom/snaptube/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class ForegroundAppActivity extends BaseActivity {
    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Activity c = x6.c();
        super.onCreate(bundle);
        if (cr3.a(getIntent().getStringExtra("play_type"), "ONLINE_VIDEO") && (c instanceof ExploreActivity)) {
            NavigationManager.f(PhoenixApplication.y());
        } else if (isTaskRoot()) {
            NavigationManager.g(PhoenixApplication.y());
        }
        nn4.a(getIntent(), false);
        finish();
    }
}
