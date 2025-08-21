package o;

import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class pf9 extends AdSessionStatePublisher {
    public WebView f;
    public Long g = null;
    public final Map h;
    public final String i;

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public final WebView a;

        public a() {
            this.a = pf9.this.f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.destroy();
        }
    }

    public pf9(Map map, String str) {
        this.h = map;
        this.i = str;
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    public void k(bf9 bf9Var, lc lcVar) {
        JSONObject jSONObject = new JSONObject();
        Map f = lcVar.f();
        for (String str : f.keySet()) {
            ng9.h(jSONObject, str, ((ml8) f.get(str)).f());
        }
        l(bf9Var, lcVar, jSONObject);
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    public void o() {
        long convert;
        super.o();
        if (this.g == null) {
            convert = 4000;
        } else {
            convert = TimeUnit.MILLISECONDS.convert(sh9.b() - this.g.longValue(), TimeUnit.NANOSECONDS);
        }
        new Handler().postDelayed(new a(), Math.max(4000 - convert, (long) AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS));
        this.f = null;
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    public void w() {
        super.w();
        y();
    }

    public void y() {
        WebView webView = new WebView(xh9.c().a());
        this.f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f.getSettings().setAllowContentAccess(false);
        c(this.f);
        yh9.a().p(this.f, this.i);
        for (String str : this.h.keySet()) {
            yh9.a().e(this.f, ((ml8) this.h.get(str)).c().toExternalForm(), str);
        }
        this.g = Long.valueOf(sh9.b());
    }
}
