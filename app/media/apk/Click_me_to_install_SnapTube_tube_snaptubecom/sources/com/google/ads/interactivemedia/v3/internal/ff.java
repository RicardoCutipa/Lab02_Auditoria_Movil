package com.google.ads.interactivemedia.v3.internal;

import android.webkit.WebView;
import com.google.ads.interactivemedia.v3.internal.fg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public class ff<T extends fg> implements fd<T> {
    private final ez a;
    private final fg b;
    private final WebView c;
    private final String f;
    private final List<e> d = new ArrayList();
    private final String e = null;
    private final c g = c.HTML;

    private ff(fg fgVar, WebView webView, String str, List<e> list, String str2) {
        this.b = fgVar;
        this.c = webView;
        this.f = str2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fd
    public final int a() {
        return 1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fd
    public final ez b() {
        return this.a;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fd
    public final T c() {
        return null;
    }

    public fg d() {
        return this.b;
    }

    public List<e> e() {
        return Collections.unmodifiableList(this.d);
    }

    public WebView f() {
        return this.c;
    }

    public String g() {
        return this.f;
    }

    public String h() {
        return this.e;
    }

    public c i() {
        return this.g;
    }

    public static ff a(fg fgVar, WebView webView, String str) {
        ho.a(fgVar, "Partner is null");
        ho.a(webView, "WebView is null");
        if (str != null) {
            ho.a(str, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new ff(fgVar, webView, null, null, str);
    }
}
