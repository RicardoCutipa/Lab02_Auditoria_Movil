package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes2.dex */
public final class x extends v {
    private WebView a;
    private List<e> b;
    private final String c;

    public x(List<e> list, String str) {
        this.b = list;
        this.c = str;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.v
    public final void a() {
        super.a();
        WebView webView = new WebView(n.a().b());
        this.a = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        a(this.a);
        o.a();
        o.a(this.a, this.c);
        Iterator<e> it2 = this.b.iterator();
        if (it2.hasNext()) {
            it2.next();
            throw new NoSuchMethodError();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.v
    public final void b() {
        super.b();
        new Handler().postDelayed(new y(this), AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        this.a = null;
    }
}
