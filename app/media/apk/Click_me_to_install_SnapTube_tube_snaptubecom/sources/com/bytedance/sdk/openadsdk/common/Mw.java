package com.bytedance.sdk.openadsdk.common;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.widget.EW.bTk;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Mw {
    private final LinearLayout EW;
    private final com.bytedance.sdk.component.seu.Zd NP;
    private final String Zd;
    private ImageView bTk;
    private bTk.EW dZO;
    private final com.bytedance.sdk.openadsdk.core.model.UtC lc;
    private final Context oA;
    private ImageView oIF;

    public Mw(Context context, LinearLayout linearLayout, com.bytedance.sdk.component.seu.Zd zd, com.bytedance.sdk.openadsdk.core.model.UtC utC, String str) {
        this.oA = context;
        this.EW = linearLayout;
        this.NP = zd;
        this.lc = utC;
        this.Zd = str;
        lc();
    }

    private void lc() {
        this.bTk = (ImageView) this.EW.findViewById(com.bytedance.sdk.openadsdk.utils.dms.chG);
        this.oIF = (ImageView) this.EW.findViewById(com.bytedance.sdk.openadsdk.utils.dms.Dz);
        this.bTk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.Mw.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Mw.this.NP != null && Mw.this.NP.oA()) {
                    if (Mw.this.dZO != null) {
                        Mw.this.dZO.EW();
                    }
                    Mw.this.EW(ToolBar.BACKWARD);
                    Mw.this.NP.bTk();
                }
            }
        });
        this.oIF.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.Mw.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Mw.this.NP != null && Mw.this.NP.oIF()) {
                    Mw.this.EW(ToolBar.FORWARD);
                    Mw.this.NP.dZO();
                }
            }
        });
        ((ImageView) this.EW.findViewById(com.bytedance.sdk.openadsdk.utils.dms.oKG)).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.Mw.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Mw.this.NP != null) {
                    Mw.this.NP("refresh");
                    Mw.this.NP.Zd();
                }
            }
        });
        ((ImageView) this.EW.findViewById(com.bytedance.sdk.openadsdk.utils.dms.ds)).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.Mw.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Mw.this.NP != null) {
                    Mw.this.NP("external_btn_click");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    String url = Mw.this.NP.getUrl();
                    if (!TextUtils.isEmpty(url)) {
                        intent.setData(Uri.parse(url));
                        com.bytedance.sdk.component.utils.NP.EW(Mw.this.oA, intent, null);
                    }
                }
            }
        });
        this.EW.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.Mw.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.bTk.setClickable(false);
        this.oIF.setClickable(false);
        ImageView imageView = this.bTk;
        int parseColor = Color.parseColor("#A8FFFFFF");
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        imageView.setColorFilter(parseColor, mode);
        this.oIF.setColorFilter(Color.parseColor("#A8FFFFFF"), mode);
    }

    public void EW(WebView webView, bTk.EW ew) {
        this.dZO = ew;
        try {
            if (this.bTk != null) {
                if (webView.canGoBack()) {
                    this.bTk.setClickable(true);
                    this.bTk.clearColorFilter();
                } else {
                    this.bTk.setClickable(false);
                    this.bTk.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
            if (this.oIF != null) {
                if (webView.canGoForward()) {
                    this.oIF.setClickable(true);
                    this.oIF.clearColorFilter();
                    return;
                }
                this.oIF.setClickable(false);
                this.oIF.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
            }
        } catch (Throwable unused) {
        }
    }

    public void NP() {
        if (this.EW.getAlpha() == 1.0f) {
            ObjectAnimator.ofFloat(this.EW, "alpha", 1.0f, 0.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(String str) {
        WebBackForwardList copyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.NP.getWebView() != null && (copyBackForwardList = this.NP.getWebView().copyBackForwardList()) != null) {
                String url = copyBackForwardList.getItemAtIndex(copyBackForwardList.getCurrentIndex()).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.NP.getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("first_page", Integer.valueOf(copyBackForwardList.getCurrentIndex() == 0 ? 1 : 0));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(System.currentTimeMillis(), this.lc, this.Zd, str, jSONObject, (com.bytedance.sdk.openadsdk.Zd.oIF) null, (com.bytedance.sdk.openadsdk.Zd.NP.EW) null);
    }

    public void EW() {
        if (this.EW.getAlpha() == 0.0f) {
            ObjectAnimator.ofFloat(this.EW, "alpha", 0.0f, 1.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(String str) {
        WebBackForwardList copyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.NP.getWebView() != null && (copyBackForwardList = this.NP.getWebView().copyBackForwardList()) != null) {
                int currentIndex = copyBackForwardList.getCurrentIndex();
                String url = copyBackForwardList.getItemAtIndex(currentIndex).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.NP.getUrl();
                }
                String str2 = "";
                if (str.equals(ToolBar.BACKWARD)) {
                    str2 = copyBackForwardList.getItemAtIndex(currentIndex - 1).getUrl();
                }
                int i = 1;
                if (str.equals(ToolBar.FORWARD)) {
                    str2 = copyBackForwardList.getItemAtIndex(currentIndex + 1).getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("next_url", str2);
                if (copyBackForwardList.getCurrentIndex() != 0) {
                    i = 0;
                }
                jSONObject2.putOpt("first_page", Integer.valueOf(i));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(System.currentTimeMillis(), this.lc, this.Zd, str, jSONObject, (com.bytedance.sdk.openadsdk.Zd.oIF) null, (com.bytedance.sdk.openadsdk.Zd.NP.EW) null);
    }
}
