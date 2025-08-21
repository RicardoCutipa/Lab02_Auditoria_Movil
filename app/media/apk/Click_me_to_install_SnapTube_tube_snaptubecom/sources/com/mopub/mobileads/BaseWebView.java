package com.mopub.mobileads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebSettings;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.util.VersionCode;
import com.mopub.mobileads.util.WebViews;
import com.snaptube.premium.web.NoCrashWebView;
import o.wv8;
/* loaded from: classes3.dex */
public class BaseWebView extends NoCrashWebView {
    private static boolean sDeadlockCleared = false;
    protected boolean mIsDestroyed;

    public BaseWebView(Context context) {
        super(context.getApplicationContext());
        enablePlugins(false);
        e();
        WebViews.c(this);
        if (!sDeadlockCleared) {
            d(getContext());
            sDeadlockCleared = true;
        }
    }

    public final void d(Context context) {
    }

    @Override // com.snaptube.premium.web.NoCrashWebView, android.webkit.WebView
    public void destroy() {
        this.mIsDestroyed = true;
        wv8.a(this);
        removeAllViews();
        super.destroy();
    }

    public final void e() {
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setAllowUniversalAccessFromFileURLs(false);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void enableJavascriptCaching() {
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setCacheMode(-1);
    }

    public void enablePlugins(boolean z) {
        if (VersionCode.currentApiLevel().isAtLeast(VersionCode.JELLY_BEAN_MR2)) {
            return;
        }
        if (z) {
            getSettings().setPluginState(WebSettings.PluginState.ON);
        } else {
            getSettings().setPluginState(WebSettings.PluginState.OFF);
        }
    }

    @VisibleForTesting
    @Deprecated
    public void setIsDestroyed(boolean z) {
        this.mIsDestroyed = z;
    }
}
