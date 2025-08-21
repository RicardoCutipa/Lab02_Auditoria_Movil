package o;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import o.sr8;
/* loaded from: classes4.dex */
public class gr8 extends v70 {
    public WeakReference b;

    public gr8(sr8.b bVar) {
        this.b = new WeakReference(bVar);
    }

    public static void d(View view, String str) {
        String replaceFirst = str.replaceFirst("mailto:", "");
        int indexOf = replaceFirst.indexOf(63);
        if (indexOf != -1) {
            replaceFirst = replaceFirst.substring(indexOf + 1);
        }
        String str2 = null;
        String str3 = null;
        for (String str4 : replaceFirst.split("&")) {
            String[] split = str4.split("=");
            if (split.length == 2) {
                String str5 = split[0];
                String decode = URLDecoder.decode(split[1], "UTF-8");
                if (str5.equals("subject")) {
                    str2 = decode;
                } else if (str5.equals("body")) {
                    str3 = decode;
                }
            }
        }
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        if (str2 != null) {
            intent.putExtra("android.intent.extra.SUBJECT", str2);
        }
        if (str3 != null) {
            intent.putExtra("android.intent.extra.TEXT", str3);
        }
        if (intent.resolveActivity(view.getContext().getPackageManager()) != null) {
            intent.addFlags(268435456);
            view.getContext().startActivity(intent);
        }
    }

    public static void e(View view, String str) {
        String replaceFirst = str.replaceFirst("sms:", "");
        int indexOf = replaceFirst.indexOf(63);
        if (indexOf != -1) {
            replaceFirst = replaceFirst.substring(indexOf + 1);
        }
        String str2 = null;
        for (String str3 : replaceFirst.split("&")) {
            String[] split = str3.split("=");
            if (split.length == 2) {
                String str4 = split[0];
                String decode = URLDecoder.decode(split[1], "UTF-8");
                if (str4.equals("body")) {
                    str2 = decode;
                }
            }
        }
        if (str2 == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("smsto:"));
        intent.putExtra("sms_body", str2);
        if (intent.resolveActivity(view.getContext().getPackageManager()) != null) {
            intent.addFlags(268435456);
            view.getContext().startActivity(intent);
        }
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
        sr8.b bVar = (sr8.b) this.b.get();
        if (bVar != null) {
            bVar.f2(webView, str, z);
        }
    }

    public boolean f() {
        return Config.D3();
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        sr8.b bVar = (sr8.b) this.b.get();
        if (bVar != null) {
            bVar.F1(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        sr8.b bVar = (sr8.b) this.b.get();
        if (bVar != null) {
            bVar.e(webView, str);
        }
    }

    @Override // o.v70, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        sr8.b bVar = (sr8.b) this.b.get();
        if (bVar != null) {
            bVar.j(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        sr8.b bVar = (sr8.b) this.b.get();
        if (bVar != null) {
            bVar.v(webView, webResourceRequest, webResourceError);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        sr8.b bVar = (sr8.b) this.b.get();
        if (bVar != null) {
            bVar.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        ProductionEnv.w("WebView", "onReceivedSslError: " + sslError);
        if (f()) {
            sslErrorHandler.proceed();
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        sr8.b bVar = (sr8.b) this.b.get();
        if (bVar != null) {
            return bVar.x(webView, str);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        sr8.b bVar;
        if (str == null || (bVar = (sr8.b) this.b.get()) == null) {
            return true;
        }
        if (!str.startsWith(Format.DOWNLOAD_HTTP) && !str.startsWith(Format.DOWNLOAD_HTTPS)) {
            if (str.startsWith("intent://")) {
                try {
                    bVar.v2(webView, webView.getUrl(), NavigationManager.m1(webView.getContext(), str));
                } catch (URISyntaxException e) {
                    e.printStackTrace();
                }
                return true;
            } else if (str.startsWith("market://")) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent.addFlags(268435456);
                    webView.getContext().startActivity(intent);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                return true;
            } else if (str.startsWith("mailto:")) {
                try {
                    d(webView, str);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                return true;
            } else {
                if (str.startsWith("sms:")) {
                    try {
                        e(webView, str);
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                }
                return true;
            }
        }
        MediaUtil.MediaType t = MediaUtil.t(str);
        if (t != MediaUtil.MediaType.VIDEO && t != MediaUtil.MediaType.AUDIO) {
            return bVar.n(webView, str);
        }
        return bVar.s2(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        sr8.b bVar = (sr8.b) this.b.get();
        if (bVar != null) {
            bVar.s(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        sr8.b bVar = (sr8.b) this.b.get();
        if (bVar != null) {
            return bVar.w(webView, webResourceRequest);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }
}
