package com.snaptube.premium.webview;

import android.net.Uri;
import android.os.Build;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.webview.f;
import o.cr3;
import o.nf1;
import o.nf3;
import o.og8;
import o.qd7;
import o.rb4;
/* loaded from: classes4.dex */
public final class a extends f.a {
    public static final C0446a d = new C0446a(null);
    public final String c;

    /* renamed from: com.snaptube.premium.webview.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0446a {
        public C0446a() {
        }

        public final void a(String str, boolean z, boolean z2) {
            String str2;
            nf3 property = new ReportPropertyBuilder().setEventName("BrowserInside").setAction("click_detail_extract_btn").setProperty("event_url", str).setProperty(SiteExtractLog.INFO_HOST, og8.j(str));
            if (z) {
                str2 = "clickable";
            } else {
                str2 = "non_clickable";
            }
            property.setProperty("trigger_tag", str2).setProperty("is_result_empty", Boolean.valueOf(z2)).reportEvent();
        }

        public /* synthetic */ C0446a(nf1 nf1Var) {
            this();
        }
    }

    public a(String str) {
        cr3.f(str, IntentUtil.POS);
        this.c = str;
    }

    public static final void d(String str, boolean z, boolean z2) {
        d.a(str, z, z2);
    }

    public final void f(WebResourceRequest webResourceRequest, int i) {
        String str;
        Uri url;
        String str2 = "";
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) {
            str = "";
        } else {
            String uri = url.toString();
            cr3.e(uri, "it.toString()");
            String host = url.getHost();
            if (host != null) {
                cr3.e(host, "it.host ?: \"\"");
                str2 = host;
            }
            str = str2;
            str2 = uri;
        }
        new ReportPropertyBuilder().setEventName("BrowserInside").setAction("visit_website").setProperty("event_url", str2).setProperty(SiteExtractLog.INFO_HOST, str).setProperty("status_code", Integer.valueOf(i)).reportEvent();
    }

    public final void g(String str) {
        new ReportPropertyBuilder().setEventName("BrowserInside").setAction("visit_website").setProperty("event_url", str).setProperty(SiteExtractLog.INFO_HOST, og8.j(str)).setProperty("position_source", this.c).setProperty("browser_inside_site_login_status", Boolean.valueOf(rb4.a(str))).setProperty("is_support", Boolean.valueOf(PhoenixApplication.N().e(str))).reportEvent();
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void j(WebView webView, String str) {
        super.j(webView, str);
        if (!qd7.a(str) || !PhoenixApplication.N().l(str)) {
            g(str);
        }
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        int i;
        if (webResourceResponse != null) {
            i = webResourceResponse.getStatusCode();
        } else {
            i = 0;
        }
        f(webResourceRequest, i);
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void v(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        int i;
        if (Build.VERSION.SDK_INT >= 23) {
            if (webResourceError != null) {
                i = webResourceError.getErrorCode();
            } else {
                i = 0;
            }
            f(webResourceRequest, i);
        }
    }
}
