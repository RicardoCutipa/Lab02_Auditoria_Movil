package com.snaptube.ads;

import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebView;
import com.mopub.common.MoPubBrowser;
/* loaded from: classes3.dex */
public class AdsBrowser extends MoPubBrowser {
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        WebView G0 = G0();
        if (G0 != null && G0.canGoBack()) {
            G0.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.mopub.common.MoPubBrowser, com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
