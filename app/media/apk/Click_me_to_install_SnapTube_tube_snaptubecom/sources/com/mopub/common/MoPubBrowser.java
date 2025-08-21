package com.mopub.common;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieSyncManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mopub.common.util.Drawables;
import com.mopub.mobileads.BaseWebView;
import com.mopub.mobileads.util.WebViews;
import com.snaptube.base.BaseActivity;
import com.snaptube.premium.web.BaseWebChromeClient;
import com.wandoujia.base.R$string;
import o.fq3;
/* loaded from: classes3.dex */
public class MoPubBrowser extends BaseActivity {
    public WebView b;
    public ImageButton c;
    public ImageButton d;
    public ImageButton e;
    public ImageButton f;
    public DoubleTimeTracker g;
    public String h;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ Bundle a;
        public final /* synthetic */ Intent b;

        public a(Bundle bundle, Intent intent) {
            this.a = bundle;
            this.b = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            MoPubBrowser.this.H0(this.a, this.b);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public final /* synthetic */ Intent a;

        public b(Intent intent) {
            this.a = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            MoPubBrowser.this.H0(null, this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MoPubBrowser.this.b != null && MoPubBrowser.this.b.canGoBack()) {
                MoPubBrowser.this.b.goBack();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MoPubBrowser.this.b != null && MoPubBrowser.this.b.canGoForward()) {
                MoPubBrowser.this.b.goForward();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MoPubBrowser.this.b != null) {
                MoPubBrowser.this.b.reload();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MoPubBrowser.this.finish();
        }
    }

    public final void A0() {
        CookieSyncManager.createInstance(this);
        CookieSyncManager.getInstance().startSync();
    }

    public ImageButton B0() {
        return this.c;
    }

    public final ImageButton C0(Drawable drawable) {
        ImageButton imageButton = new ImageButton(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2, 1.0f);
        layoutParams.gravity = 16;
        imageButton.setLayoutParams(layoutParams);
        imageButton.setImageDrawable(drawable);
        return imageButton;
    }

    public ImageButton D0() {
        return this.d;
    }

    public final View E0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(relativeLayout);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setId(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout2.setBackgroundDrawable(Drawables.BACKGROUND.createDrawable(this));
        relativeLayout.addView(linearLayout2);
        this.c = C0(Drawables.LEFT_ARROW.createDrawable(this));
        this.d = C0(Drawables.RIGHT_ARROW.createDrawable(this));
        this.e = C0(Drawables.REFRESH.createDrawable(this));
        this.f = C0(Drawables.CLOSE.createDrawable(this));
        linearLayout2.addView(this.c);
        linearLayout2.addView(this.d);
        linearLayout2.addView(this.e);
        linearLayout2.addView(this.f);
        WebView a2 = com.snaptube.premium.web.a.a(this, relativeLayout, BaseWebView.class);
        this.b = a2;
        if (a2 != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) a2.getLayoutParams();
            layoutParams2.addRule(2, 1);
            this.b.setLayoutParams(layoutParams2);
        }
        return linearLayout;
    }

    public WebView G0() {
        return this.b;
    }

    public final void H0(Bundle bundle, Intent intent) {
        String str;
        if (bundle != null) {
            str = bundle.getString("URL");
        } else if (intent != null) {
            if ("android.intent.action.VIEW".equals(intent.getAction())) {
                str = intent.getDataString();
            } else {
                str = intent.getStringExtra("URL");
            }
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Uri parse = Uri.parse(str);
            if (UrlAction.OPEN_APP_MARKET.shouldTryHandlingUrl(parse)) {
                fq3.h(this, parse);
                finish();
                return;
            }
        } catch (Exception unused) {
        }
        WebView webView = this.b;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    public final void L0() {
        this.c.setBackgroundColor(0);
        this.c.setOnClickListener(new c());
        this.d.setBackgroundColor(0);
        this.d.setOnClickListener(new d());
        this.e.setBackgroundColor(0);
        this.e.setOnClickListener(new e());
        this.f.setBackgroundColor(0);
        this.f.setOnClickListener(new f());
    }

    public final void N0() {
        WebView webView = this.b;
        if (webView == null) {
            return;
        }
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        this.h = getIntent().getStringExtra("mopub-dsp-creative-id");
        this.b.setWebViewClient(new com.mopub.common.a(this));
        this.b.setWebChromeClient(new BaseWebChromeClient() { // from class: com.mopub.common.MoPubBrowser.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i) {
                MoPubBrowser moPubBrowser = MoPubBrowser.this;
                moPubBrowser.setTitle(moPubBrowser.getString(R$string.loading));
                try {
                    MoPubBrowser.this.setProgress(i * 100);
                } catch (NullPointerException e2) {
                    e2.printStackTrace();
                }
                if (i == 100) {
                    MoPubBrowser.this.setTitle(webView2.getUrl());
                }
            }
        });
    }

    @Override // android.app.Activity
    public void finish() {
        ((ViewGroup) getWindow().getDecorView()).removeAllViews();
        super.finish();
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setResult(-1);
        getWindow().requestFeature(2);
        getWindow().setFeatureInt(2, -1);
        setContentView(E0());
        this.g = new DoubleTimeTracker();
        N0();
        L0();
        A0();
        new Handler().post(new a(bundle, getIntent()));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WebView webView = this.b;
        if (webView != null) {
            webView.setWebChromeClient(null);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WebView webView = this.b;
        if (webView != null) {
            webView.destroy();
            this.b = null;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        new Handler().post(new b(intent));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        CookieSyncManager.getInstance().stopSync();
        WebViews.a(this.b, isFinishing());
        this.g.b();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        CookieSyncManager.getInstance().startSync();
        WebViews.b(this.b);
        this.g.c();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        WebView webView = this.b;
        if (webView != null) {
            bundle.putString("URL", webView.getUrl());
        }
    }
}
