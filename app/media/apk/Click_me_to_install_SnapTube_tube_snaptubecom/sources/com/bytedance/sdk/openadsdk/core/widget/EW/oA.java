package com.bytedance.sdk.openadsdk.core.widget.EW;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.seu.Zd;
import com.bytedance.sdk.component.utils.Jjt;
import com.bytedance.sdk.openadsdk.Zd.NP;
import com.bytedance.sdk.openadsdk.Zd.YB;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.model.AJB;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.du;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA extends Zd.EW {
    private static final HashSet<String> UtC;
    private AJB AJB;
    private final boolean EW;
    private final Stack<String> Jjt;
    private JSONObject Mw;
    private String NP;
    private UtC PS;
    private String Wd;
    private Map<String, Object> YB;
    protected final Context Zd;
    protected YB bTk;
    protected boolean dZO;
    private com.bytedance.sdk.openadsdk.common.Zd dms;
    protected final DF lc;
    protected final String oA;
    protected boolean oIF;
    protected boolean seu;
    private boolean ypP;

    static {
        HashSet<String> hashSet = new HashSet<>();
        UtC = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    public oA(Context context, DF df, String str, com.bytedance.sdk.openadsdk.common.Zd zd, YB yb, boolean z) {
        this(context, df, str, yb, z);
        this.dms = zd;
    }

    public static String Zd(String str) {
        int lastIndexOf;
        String substring;
        if (str == null || (lastIndexOf = str.lastIndexOf(46)) < 0 || lastIndexOf == str.length() - 1 || (substring = str.substring(lastIndexOf)) == null || !UtC.contains(substring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/".concat(substring);
    }

    private boolean oA(String str) {
        if (!Mw.oIF(this.PS)) {
            return false;
        }
        return TextUtils.equals(this.PS.ly(), str);
    }

    public void EW(AJB ajb) {
        this.AJB = ajb;
    }

    public boolean NP(String str) {
        String str2;
        String str3;
        if (this.Zd == null) {
            return false;
        }
        UtC utC = this.PS;
        if (utC != null && utC.XN() != null) {
            str2 = this.PS.XN().lc();
            str3 = this.PS.XN().EW();
        } else {
            str2 = "";
            str3 = "";
        }
        if (!com.bytedance.sdk.openadsdk.UtC.EW.EW.lc.EW()) {
            return com.bytedance.sdk.openadsdk.UtC.EW.EW.EW.EW(str, this.Zd, this.NP, this.PS, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.UtC.EW.EW.EW.EW(this.PS, str2, this.Zd, this.NP, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.UtC.EW.EW.Zd.EW(this.Zd, str3, str2, this.NP, this.PS);
        }
        Context context = this.Zd;
        UtC utC2 = this.PS;
        return com.bytedance.sdk.openadsdk.UtC.EW.EW.lc.EW(context, str, utC2, WDI.NP(utC2), null, true) || com.bytedance.sdk.openadsdk.UtC.EW.EW.oA.EW(this.PS, str2, this.Zd, this.NP, (Map<String, Object>) null) || com.bytedance.sdk.openadsdk.UtC.EW.EW.oA.EW(this.Zd, str3, str2, this.NP, this.PS);
    }

    public boolean lc(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if ("play.google.com".equals(parse.getHost())) {
                if (Mw.oIF(this.PS) && this.Mw == null && this.AJB == null) {
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (!(this.Zd instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.setData(parse);
                intent.setPackage("com.android.vending");
                this.Zd.startActivity(intent);
                NP();
                this.Mw = null;
                this.AJB = null;
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        YB yb = this.bTk;
        if (yb != null) {
            yb.EW(webView, str, this.EW);
        }
        com.bytedance.sdk.openadsdk.common.Zd zd = this.dms;
        if (zd != null) {
            zd.NP(webView, str, this.EW);
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        int i;
        UtC utC;
        super.onPageStarted(webView, str, bitmap);
        UtC utC2 = this.PS;
        if (utC2 != null && utC2.oKp() && com.bytedance.sdk.openadsdk.fg.EW.EW("opt_web_index", false)) {
            i = WDI.EW(webView);
        } else {
            i = -1;
        }
        YB yb = this.bTk;
        if (yb != null) {
            yb.EW(webView, str, bitmap, this.EW, i);
        }
        com.bytedance.sdk.openadsdk.common.Zd zd = this.dms;
        if (zd != null) {
            zd.lc(webView, str, this.EW);
        }
        if (this.EW && (utC = this.PS) != null && utC.oKp() && this.PS.AJB().NP() >= 2) {
            if (!TextUtils.isEmpty(str) && !str.equals(this.Wd)) {
                if (this.Jjt.contains(str)) {
                    while (!str.equals(this.Jjt.peek())) {
                        this.Jjt.pop();
                    }
                } else {
                    this.Jjt.push(str);
                }
            }
            this.Wd = str;
        }
        if (this.dZO && !this.seu) {
            this.seu = true;
            lc.EW(this.Zd).EW(true).NP(webView.getSettings().getBuiltInZoomControls()).EW(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        if (Build.VERSION.SDK_INT < 23 && this.bTk != null) {
            this.bTk.EW(webView, i, str, str2, Zd(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String str;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.bTk != null && webResourceResponse != null) {
            Uri url = webResourceRequest.getUrl();
            String str2 = "";
            if (url == null) {
                str = "";
            } else {
                str = url.toString();
            }
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (requestHeaders.containsKey("accept")) {
                str2 = requestHeaders.get("accept");
            }
            boolean isForMainFrame = webResourceRequest.isForMainFrame();
            this.bTk.EW(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), str, str2, isForMainFrame);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.bTk != null) {
            int i = 0;
            String str = "SslError: unknown";
            String str2 = null;
            if (sslError != null) {
                try {
                    i = sslError.getPrimaryError();
                    str = "SslError: ".concat(String.valueOf(sslError));
                    str2 = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            String str3 = str2;
            this.bTk.EW(webView, i, str, str3, Zd(str3), true);
        }
    }

    @Override // com.bytedance.sdk.component.seu.Zd.EW, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.bytedance.sdk.component.adexpress.oA.oA.EW().NP();
        } catch (Exception unused) {
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Uri parse;
        String lowerCase;
        YB yb = this.bTk;
        if (yb != null) {
            yb.EW(str, this.EW);
        }
        com.bytedance.sdk.openadsdk.common.Zd zd = this.dms;
        if (zd != null) {
            zd.EW(webView, str, this.EW);
        }
        if (EW(webView, str)) {
            return true;
        }
        try {
            parse = Uri.parse(str);
            lowerCase = parse.getScheme().toLowerCase();
        } catch (Throwable unused) {
            DF df = this.lc;
            if (df != null && df.Zd()) {
                return true;
            }
        }
        if ("bytedance".equals(lowerCase)) {
            com.bytedance.sdk.openadsdk.utils.Mw.EW(parse, this.lc);
            return true;
        } else if (lc(str)) {
            return true;
        } else {
            if (!Jjt.EW(str)) {
                if (Mw.oIF(this.PS)) {
                    EW(lowerCase, str);
                    return true;
                }
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(parse);
                    intent.addFlags(268435456);
                    com.bytedance.sdk.component.utils.NP.EW(this.Zd, intent, null);
                } catch (Throwable unused2) {
                }
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    public void EW(Map<String, Object> map) {
        this.YB = map;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        YB yb = this.bTk;
        if (yb != null) {
            yb.NP(webView, str, this.EW);
        }
        com.bytedance.sdk.openadsdk.common.Zd zd = this.dms;
        if (zd != null) {
            zd.EW(webView, str);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public oA(Context context, DF df, String str, YB yb, boolean z) {
        this.oIF = true;
        this.dZO = true;
        this.seu = false;
        this.Zd = context;
        this.lc = df;
        this.oA = str;
        this.bTk = yb;
        this.EW = z;
        this.Jjt = new Stack<>();
    }

    public void EW(JSONObject jSONObject) {
        this.Mw = jSONObject;
    }

    public void EW(String str) {
        this.NP = str;
    }

    public void EW(UtC utC) {
        this.PS = utC;
    }

    private void EW(String str, String str2) {
        if ((oA(str) || "market".equals(str)) && ((this.AJB != null || this.Mw != null) && NP(str2))) {
            NP();
        }
        this.AJB = null;
        this.Mw = null;
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        int errorCode;
        CharSequence description;
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (Build.VERSION.SDK_INT < 23 || this.bTk == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String str = "";
        String uri = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (requestHeaders.containsKey("accept")) {
            str = requestHeaders.get("accept");
        }
        boolean isForMainFrame = webResourceRequest.isForMainFrame();
        YB yb = this.bTk;
        errorCode = webResourceError.getErrorCode();
        description = webResourceError.getDescription();
        yb.EW(webView, errorCode, String.valueOf(description), uri, str, isForMainFrame);
    }

    private boolean EW(WebView webView, String str) {
        if (!WDI.Zd(this.PS) || this.PS.AJB() == null || webView == null) {
            return false;
        }
        if (this.Jjt.size() + 1 == this.PS.AJB().NP()) {
            du.EW(this.Zd, str, this.PS, NP.EW.Zd);
            return true;
        }
        return false;
    }

    public void NP() {
        if (TextUtils.isEmpty(this.NP) || !Mw.bTk(this.PS) || this.ypP) {
            return;
        }
        AJB ajb = this.AJB;
        if (ajb != null) {
            com.bytedance.sdk.openadsdk.Zd.lc.EW("click", this.PS, ajb, this.NP, true, this.YB, 1);
            this.ypP = true;
            return;
        }
        JSONObject jSONObject = this.Mw;
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(this.PS, this.NP, "click", jSONObject);
            this.ypP = true;
        }
    }
}
