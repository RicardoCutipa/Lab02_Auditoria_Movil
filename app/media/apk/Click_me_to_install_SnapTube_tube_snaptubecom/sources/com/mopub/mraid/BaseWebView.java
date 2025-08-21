package com.mopub.mraid;

import android.content.Context;
import android.webkit.WebView;
import androidx.annotation.VisibleForTesting;
import o.vv8;
/* loaded from: classes3.dex */
public class BaseWebView extends WebView {
    public static boolean b = false;
    public boolean a;

    public BaseWebView(Context context) {
        super(context.getApplicationContext());
        b();
        WebViews.c(this);
        if (!b) {
            a(getContext());
            b = true;
        }
    }

    public final void a(Context context) {
    }

    public final void b() {
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setAllowUniversalAccessFromFileURLs(false);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.a) {
            return;
        }
        this.a = true;
        vv8.d(this);
        removeAllViews();
        super.destroy();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        WebViews.a(this);
    }

    @VisibleForTesting
    @Deprecated
    public void setIsDestroyed(boolean z) {
        this.a = z;
    }
}
