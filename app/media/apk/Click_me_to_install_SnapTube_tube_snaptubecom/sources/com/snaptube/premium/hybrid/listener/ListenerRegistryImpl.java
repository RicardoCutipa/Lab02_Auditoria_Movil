package com.snaptube.premium.hybrid.listener;

import android.graphics.Bitmap;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import o.cr3;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ListenerRegistryImpl implements b {
    public final i14 a = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.hybrid.listener.ListenerRegistryImpl$mListeners$2
        @Override // o.tu2
        @NotNull
        public final ArrayList<b> invoke() {
            return new ArrayList<>();
        }
    });

    public final List a() {
        return (List) this.a.getValue();
    }

    public void b(b bVar) {
        cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        a().add(bVar);
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void e(WebView webView, String str) {
        for (b bVar : a()) {
            bVar.e(webView, str);
        }
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public boolean n(WebView webView, String str) {
        for (b bVar : a()) {
            if (bVar.n(webView, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void s(WebView webView, int i, String str, String str2) {
        for (b bVar : a()) {
            bVar.s(webView, i, str, str2);
        }
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void u(WebView webView, int i) {
        for (b bVar : a()) {
            bVar.u(webView, i);
        }
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void v(WebView webView, String str, Bitmap bitmap) {
        for (b bVar : a()) {
            bVar.v(webView, str, bitmap);
        }
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public void w(WebView webView, String str) {
        for (b bVar : a()) {
            bVar.w(webView, str);
        }
    }

    @Override // com.snaptube.premium.hybrid.listener.b
    public boolean x(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        while (true) {
            boolean z = false;
            for (b bVar : a()) {
                if (z || bVar.x(webView, valueCallback, fileChooserParams)) {
                    z = true;
                }
            }
            return z;
        }
    }
}
