package com.bytedance.sdk.openadsdk.core.seu;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.Zd.AJB;
import com.bytedance.sdk.openadsdk.core.DF;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
/* loaded from: classes.dex */
public class AJB extends com.bytedance.sdk.openadsdk.core.widget.EW.oA {
    private com.bytedance.sdk.component.adexpress.NP.dms AJB;
    public ArrayList<Integer> EW;
    private final com.bytedance.sdk.openadsdk.core.model.UtC NP;

    public AJB(Context context, DF df, com.bytedance.sdk.openadsdk.core.model.UtC utC, com.bytedance.sdk.openadsdk.Zd.YB yb, com.bytedance.sdk.component.adexpress.NP.dms dmsVar) {
        super(context, df, utC.QK(), yb, false);
        this.EW = new ArrayList<>();
        this.NP = utC;
        this.AJB = dmsVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.webkit.WebResourceResponse Zd() {
        /*
            r4 = this;
            com.bytedance.sdk.openadsdk.core.seu r0 = com.bytedance.sdk.openadsdk.core.seu.NP()
            int r0 = r0.oIF()
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.PS.EW()
            android.content.res.Resources r2 = r2.getResources()
            if (r2 == 0) goto L25
            java.io.InputStream r0 = r2.openRawResource(r0)     // Catch: android.content.res.Resources.NotFoundException -> L1b
            goto L26
        L1b:
            r0 = move-exception
            java.lang.String r2 = "ExpressClient"
            java.lang.String r0 = r0.toString()
            com.bytedance.sdk.component.utils.ypP.EW(r2, r0)
        L25:
            r0 = r1
        L26:
            if (r0 == 0) goto L35
            android.webkit.WebResourceResponse r1 = new android.webkit.WebResourceResponse
            com.bytedance.sdk.component.adexpress.Zd.AJB$EW r2 = com.bytedance.sdk.component.adexpress.Zd.AJB.EW.IMAGE
            java.lang.String r2 = r2.EW()
            java.lang.String r3 = "UTF-8"
            r1.<init>(r2, r3, r0)
        L35:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.seu.AJB.Zd():android.webkit.WebResourceResponse");
    }

    private String lc() {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.NP;
        if (utC != null) {
            if (utC.Uo() != null) {
                return this.NP.Uo().dms();
            }
            if (this.NP.uZU() != null) {
                return "v3";
            }
            return null;
        }
        return null;
    }

    private WebResourceResponse oA(String str) {
        InputStream EW;
        if (TextUtils.isEmpty(str) || (EW = com.bytedance.sdk.openadsdk.core.Zd.EW.EW().EW(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("audio/*", "UTF-8", EW);
        EW(webResourceResponse);
        return webResourceResponse;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int EW() {
        /*
            r5 = this;
            java.util.ArrayList<java.lang.Integer> r0 = r5.EW
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            r2 = -1
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r3 = r1.intValue()
            r4 = 3
            if (r3 == r4) goto L27
            int r3 = r1.intValue()
            r4 = 2
            if (r3 == r4) goto L27
            int r3 = r1.intValue()
            if (r3 != r2) goto L6
        L27:
            int r0 = r1.intValue()
            return r0
        L2c:
            java.lang.String r0 = r5.lc()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L37
            return r2
        L37:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.seu.AJB.EW():int");
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.oIF = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.dZO = false;
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.adexpress.EW.NP.EW EW = EW(webView, str);
            EW(currentTimeMillis, System.currentTimeMillis(), str, (EW == null || EW.EW() == null) ? 2 : 1);
            if (EW != null && EW.NP() != 5) {
                EW.NP();
                this.EW.add(Integer.valueOf(EW.NP()));
            }
            if (EW != null && EW.EW() != null) {
                return EW.EW();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    private com.bytedance.sdk.component.adexpress.EW.NP.EW EW(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.model.Jjt jjt = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.equals("local://pag_open_icon_id") && !str.equals(com.bytedance.sdk.openadsdk.core.seu.EW.NP.EW)) {
            UtC.EW Uo = this.NP.Uo();
            if (Uo != null && !TextUtils.isEmpty(str) && str.equals(Uo.Zd())) {
                com.bytedance.sdk.component.adexpress.EW.NP.EW ew = new com.bytedance.sdk.component.adexpress.EW.NP.EW();
                ew.EW(5);
                WebResourceResponse oA = oA(str);
                ew.EW(oA);
                com.bytedance.sdk.openadsdk.core.Zd.EW.EW().EW(oA != null);
                return ew;
            }
            AJB.EW EW = com.bytedance.sdk.component.adexpress.Zd.AJB.EW(str);
            if (EW != AJB.EW.IMAGE) {
                Iterator<com.bytedance.sdk.openadsdk.core.model.Jjt> it2 = this.NP.FEW().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    com.bytedance.sdk.openadsdk.core.model.Jjt next = it2.next();
                    if (!TextUtils.isEmpty(next.EW()) && !TextUtils.isEmpty(str)) {
                        String EW2 = next.EW();
                        if (EW2.startsWith("https")) {
                            EW2 = EW2.replaceFirst("https", "http");
                        }
                        if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(EW2)) {
                            jjt = next;
                            break;
                        }
                    }
                }
            }
            if (EW != AJB.EW.IMAGE && jjt == null) {
                return com.bytedance.sdk.component.adexpress.EW.NP.NP.EW(str, EW, "", lc());
            }
            com.bytedance.sdk.component.adexpress.EW.NP.EW ew2 = new com.bytedance.sdk.component.adexpress.EW.NP.EW();
            ew2.EW(5);
            ew2.EW(EW(str, com.bytedance.sdk.openadsdk.core.seu.EW.NP.EW(this.NP, str)));
            return ew2;
        }
        com.bytedance.sdk.component.adexpress.EW.NP.EW ew3 = new com.bytedance.sdk.component.adexpress.EW.NP.EW();
        ew3.EW(5);
        ew3.EW(Zd());
        return ew3;
    }

    private WebResourceResponse EW(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream EW = com.bytedance.sdk.openadsdk.seu.Zd.EW(str, str2);
            if (EW != null) {
                WebResourceResponse webResourceResponse2 = new WebResourceResponse(AJB.EW.IMAGE.EW(), "utf-8", EW);
                try {
                    EW(webResourceResponse2);
                    return webResourceResponse2;
                } catch (Throwable th) {
                    th = th;
                    webResourceResponse = webResourceResponse2;
                    com.bytedance.sdk.component.utils.ypP.EW("ExpressClient", "get image WebResourceResponse error", th);
                    return webResourceResponse;
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void EW(long j, long j2, String str, int i) {
        com.bytedance.sdk.openadsdk.Zd.YB yb = this.bTk;
        if (yb == null || yb.NP() == null) {
            return;
        }
        AJB.EW EW = com.bytedance.sdk.component.adexpress.Zd.AJB.EW(str);
        if (EW == AJB.EW.HTML) {
            this.bTk.NP().EW(str, j, j2, i);
        } else if (EW == AJB.EW.JS) {
            this.bTk.NP().NP(str, j, j2, i);
        }
    }

    private void EW(WebResourceResponse webResourceResponse) {
        if (webResourceResponse == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("Access-Control-Allow-Origin", "*");
        webResourceResponse.setResponseHeaders(hashMap);
    }
}
