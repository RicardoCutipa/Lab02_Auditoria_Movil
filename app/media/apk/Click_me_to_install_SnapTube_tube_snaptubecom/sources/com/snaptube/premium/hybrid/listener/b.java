package com.snaptube.premium.hybrid.listener;

import android.graphics.Bitmap;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
/* loaded from: classes4.dex */
public interface b {

    /* loaded from: classes4.dex */
    public static final class a {
        public static void a(b bVar, WebView webView, String str) {
        }

        public static void b(b bVar, WebView webView, String str, Bitmap bitmap) {
        }

        public static void c(b bVar, WebView webView, int i) {
        }

        public static void d(b bVar, WebView webView, String str) {
        }

        public static void e(b bVar, WebView webView, int i, String str, String str2) {
        }

        public static boolean f(b bVar, WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            return false;
        }

        public static boolean g(b bVar, WebView webView, String str) {
            return false;
        }
    }

    void e(WebView webView, String str);

    boolean n(WebView webView, String str);

    void s(WebView webView, int i, String str, String str2);

    void u(WebView webView, int i);

    void v(WebView webView, String str, Bitmap bitmap);

    void w(WebView webView, String str);

    boolean x(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams);
}
