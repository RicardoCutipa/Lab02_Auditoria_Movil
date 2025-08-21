package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.seu.Zd;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.PS;
import com.bytedance.sdk.openadsdk.core.WDI;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.oA.dZO;
import com.bytedance.sdk.openadsdk.core.oA.oIF;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.net.URLEncoder;
import java.util.HashMap;
/* loaded from: classes.dex */
public class TTWebsiteActivity extends TTBaseActivity {
    private String EW = null;
    private PS NP;
    private WebView lc;

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.PS.NP(getApplicationContext());
        if (!Wd.oA()) {
            finish();
            return;
        }
        final String stringExtra = getIntent().getStringExtra("_extra_meta");
        String stringExtra2 = getIntent().getStringExtra("_extra_glo_d");
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(this);
        if (Build.VERSION.SDK_INT >= 35) {
            oAVar.setFitsSystemWindows(true);
        }
        oAVar.setBackgroundColor(-1);
        oAVar.setId(520093726);
        oAVar.setOrientation(1);
        oAVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(oAVar);
            int lc = jio.lc(this, 5.0f);
            int lc2 = jio.lc(this, 8.0f);
            int lc3 = jio.lc(this, 10.0f);
            int lc4 = jio.lc(this, 12.0f);
            int lc5 = jio.lc(this, 14.0f);
            int lc6 = jio.lc(this, 20.0f);
            int lc7 = jio.lc(this, 24.0f);
            int lc8 = jio.lc(this, 40.0f);
            int lc9 = jio.lc(this, 44.0f);
            int lc10 = jio.lc(this, 191.0f);
            oIF oif = new oIF(this);
            oif.setGravity(15);
            oif.setLayoutParams(new LinearLayout.LayoutParams(-1, lc9));
            com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(this);
            zd.setId(520093720);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(lc8, lc9);
            layoutParams.setMarginStart(lc2);
            zd.setLayoutParams(layoutParams);
            zd.setClickable(true);
            zd.setFocusable(true);
            zd.setPadding(lc5, lc4, lc5, lc4);
            zd.setImageDrawable(du.lc(this, "tt_ad_arrow_backward"));
            final com.bytedance.sdk.openadsdk.core.oA.Zd zd2 = new com.bytedance.sdk.openadsdk.core.oA.Zd(this);
            zd2.setId(520093716);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(lc8, lc9);
            layoutParams2.addRule(17, 520093720);
            zd2.setLayoutParams(layoutParams2);
            zd2.setClickable(true);
            zd2.setFocusable(true);
            zd2.setPadding(lc4, lc5, lc4, lc5);
            zd2.setImageDrawable(du.lc(this, "tt_ad_xmark"));
            dZO dzo = new dZO(this);
            dzo.setId(dms.Prr);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(lc10, lc7);
            layoutParams3.setMarginStart(lc);
            layoutParams3.addRule(15);
            layoutParams3.addRule(16, 520093741);
            layoutParams3.addRule(17, 520093716);
            dzo.setLayoutParams(layoutParams3);
            dzo.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            dzo.setGravity(17);
            dzo.setSingleLine(true);
            dzo.setTextColor(Color.parseColor("#222222"));
            dzo.setTextSize(17.0f);
            com.bytedance.sdk.openadsdk.core.oA.Zd zd3 = new com.bytedance.sdk.openadsdk.core.oA.Zd(this);
            zd3.setId(520093741);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(lc8, lc9);
            layoutParams4.addRule(16, 520093742);
            zd3.setLayoutParams(layoutParams4);
            zd3.setPadding(lc3, lc4, lc3, lc4);
            zd3.setImageDrawable(du.lc(this, "tt_ad_link"));
            com.bytedance.sdk.openadsdk.core.oA.Zd zd4 = new com.bytedance.sdk.openadsdk.core.oA.Zd(this);
            zd4.setId(520093742);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(lc8, lc9);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(lc2);
            zd4.setLayoutParams(layoutParams5);
            zd4.setPadding(lc4, lc6, lc4, lc6);
            zd4.setImageDrawable(du.lc(this, "tt_ad_threedots"));
            final com.bytedance.sdk.openadsdk.core.oA.bTk btk = new com.bytedance.sdk.openadsdk.core.oA.bTk(this, null, 16973855);
            btk.setId(520093743);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, jio.lc(this, 2.0f));
            layoutParams6.addRule(12);
            btk.setLayoutParams(layoutParams6);
            btk.setProgress(1);
            btk.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.dZO.EW(this, "tt_privacy_progress_style"));
            View view = new View(this);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, jio.lc(this, 1.0f));
            layoutParams7.addRule(12);
            view.setLayoutParams(layoutParams7);
            oif.addView(zd);
            oif.addView(zd2);
            oif.addView(dzo);
            oif.addView(zd3);
            oif.addView(zd4);
            oif.addView(btk);
            oif.addView(view);
            oAVar.addView(oif);
            try {
                WebView webView = new WebView(getApplicationContext());
                this.lc = webView;
                webView.setBackgroundColor(-1);
                oAVar.addView(this.lc, new ViewGroup.LayoutParams(-1, -1));
                zd.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.lc.canGoBack()) {
                            TTWebsiteActivity.this.lc.goBack();
                        } else {
                            TTWebsiteActivity.this.finish();
                        }
                    }
                });
                zd2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.this.finish();
                    }
                });
                zd2.setVisibility(4);
                zd2.setClickable(false);
                dzo.setText(du.EW(this, "tt_privacy_title"));
                zd3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        String url = TTWebsiteActivity.this.lc.getUrl();
                        if (!TextUtils.isEmpty(url)) {
                            intent.setData(Uri.parse(url));
                            com.bytedance.sdk.component.utils.NP.EW(TTWebsiteActivity.this, intent, null);
                        }
                    }
                });
                zd4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.NP == null) {
                            TTWebsiteActivity.this.NP = new PS(TTWebsiteActivity.this);
                            TTWebsiteActivity.this.NP.EW(stringExtra);
                            TTWebsiteActivity.this.NP.setCanceledOnTouchOutside(false);
                        }
                        TTWebsiteActivity.this.NP.show();
                    }
                });
                if (com.bytedance.sdk.openadsdk.core.PS.Zd() != null) {
                    this.EW = com.bytedance.sdk.openadsdk.core.PS.Zd().xW();
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        String encode = URLEncoder.encode(stringExtra2);
                        if (this.EW.contains("?")) {
                            this.EW += "&gdid_encrypted=" + encode;
                        } else {
                            this.EW += "?gdid_encrypted=" + encode;
                        }
                    }
                }
                if (this.EW != null) {
                    WebSettings settings = this.lc.getSettings();
                    settings.setMixedContentMode(0);
                    try {
                        settings.setJavaScriptEnabled(true);
                        settings.setDomStorageEnabled(true);
                        settings.setSavePassword(false);
                        settings.setAllowFileAccess(false);
                    } catch (Throwable unused) {
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put(HttpHeader.KEY_REFERER, TTAdConstant.REQUEST_HEAD_REFERER);
                    try {
                        this.lc.loadUrl(this.EW, hashMap);
                    } catch (Throwable unused2) {
                        this.lc.loadUrl(this.EW);
                    }
                    this.lc.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.5
                        @Override // android.webkit.WebChromeClient
                        public void onProgressChanged(WebView webView2, int i) {
                            super.onProgressChanged(webView2, i);
                            if (btk != null && !TTWebsiteActivity.this.isFinishing()) {
                                if (i == 100) {
                                    btk.setVisibility(8);
                                    if (webView2.canGoBack()) {
                                        zd2.setVisibility(0);
                                        zd2.setClickable(true);
                                        return;
                                    }
                                    zd2.setVisibility(4);
                                    zd2.setClickable(false);
                                    return;
                                }
                                btk.setVisibility(0);
                                btk.setProgress(i);
                            }
                        }
                    });
                    this.lc.setWebViewClient(new Zd.EW() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.6
                        @Override // android.webkit.WebViewClient
                        public void onPageFinished(WebView webView2, String str) {
                            super.onPageFinished(webView2, str);
                        }

                        @Override // android.webkit.WebViewClient
                        @RequiresApi(api = 23)
                        public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                            int errorCode;
                            super.onReceivedError(webView2, webResourceRequest, webResourceError);
                            StringBuilder sb = new StringBuilder("onReceivedError invoke....onReceivedError=");
                            errorCode = webResourceError.getErrorCode();
                            sb.append(errorCode);
                            ypP.EW("TTAD.TTWebsiteActivity", sb.toString());
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                            super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                            ypP.EW("TTAD.TTWebsiteActivity", "onReceivedHttpError invoke....errorResponse=".concat(String.valueOf(webResourceResponse)));
                        }

                        @Override // android.webkit.WebViewClient
                        public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                            if (webView2 != null && webResourceRequest != null) {
                                webView2.loadUrl(webResourceRequest.getUrl().toString());
                                return true;
                            }
                            return false;
                        }

                        @Override // android.webkit.WebViewClient
                        public void onReceivedError(WebView webView2, int i, String str, String str2) {
                            super.onReceivedError(webView2, i, str, str2);
                        }
                    });
                    com.bytedance.sdk.openadsdk.core.widget.EW.lc.NP(this.lc);
                    return;
                }
                finish();
            } catch (Exception e) {
                ypP.EW("TTAD.TTWebsiteActivity", "onCreate: ", e);
                finish();
            }
        } catch (Throwable unused3) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        WDI.EW(this.lc);
        super.onDestroy();
    }

    public static void EW(Context context, UtC utC, String str) {
        if (context == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(System.currentTimeMillis(), utC, str, "open_policy");
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.PS.Zd().xW())) {
            return;
        }
        Intent intent = new Intent(context, TTWebsiteActivity.class);
        if (utC != null) {
            intent.putExtra("_extra_meta", utC.Do().toString());
            intent.putExtra("_extra_glo_d", utC.ztV());
        }
        com.bytedance.sdk.component.utils.NP.EW(context, intent, null);
    }
}
