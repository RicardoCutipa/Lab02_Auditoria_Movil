package o;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.snaptube.dataadapter.youtube.Constants;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public class q79 {
    public static final String g = "q79";
    public static final Pattern h = Pattern.compile("playerScript\\.src\\s*=\\s*\"(.*?base\\.js)");
    public volatile String a;
    public boolean b;
    public final Runnable d = new a();
    public final Runnable e = new b();
    public final Runnable f = new c();
    public final Handler c = new Handler(Looper.getMainLooper());

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!q79.this.b && q79.this.a == null) {
                q79.this.b = true;
                o18.h(q79.this.e);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            long currentTimeMillis = System.currentTimeMillis();
            q79.this.r();
            try {
                str = q79.this.t();
            } catch (Throwable th) {
                try {
                    Log.e(q79.g, "request player script url failed", th);
                    q79.this.q(th);
                    String str2 = q79.g;
                    Log.d(str2, "load task time:" + (System.currentTimeMillis() - currentTimeMillis));
                    str = null;
                } finally {
                    String str3 = q79.g;
                    Log.d(str3, "load task time:" + (System.currentTimeMillis() - currentTimeMillis));
                }
            }
            if (!TextUtils.isEmpty(str)) {
                q79.this.s(currentTimeMillis, str);
                q79.this.a = str;
                q79.this.u(str);
            }
            q79.this.c.post(q79.this.f);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q79.this.b = false;
        }
    }

    public q79() {
        w();
    }

    public final String n() {
        String p = p();
        if (p == null) {
            return "/yts/jsbin/player-plasma-ias-phone-en_US-vflyMvkqF/base.js";
        }
        return p;
    }

    public String o() {
        if (this.a != null) {
            return this.a;
        }
        w();
        return n();
    }

    public final String p() {
        return gm3.d().f().m();
    }

    public final void q(Throwable th) {
        if (!v()) {
            return;
        }
        mf3 action = uh6.a().setEventName("SignatureScriptUrlFetcher").setAction(MetricTracker.Action.FAILED);
        action.setProperty("error", th.getClass().getSimpleName() + ": " + th.getMessage()).setProperty("old_script_url", n()).reportEvent();
    }

    public final void r() {
        if (!v()) {
            return;
        }
        uh6.a().setEventName("SignatureScriptUrlFetcher").setAction("start").reportEvent();
    }

    public final void s(long j, String str) {
        if (!v()) {
            return;
        }
        String n = n();
        uh6.a().setEventName("SignatureScriptUrlFetcher").setAction("success").setProperty("new_script_url", str).setProperty("old_script_url", n).setProperty("elapsed", Long.valueOf(System.currentTimeMillis() - j)).setProperty("is_changed", Boolean.valueOf(!TextUtils.equals(str, n))).reportEvent();
    }

    public final String t() {
        try {
            String h2 = p73.h(Constants.MOBILE_BASE_URL, "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1");
            if (!oq7.g(h2)) {
                Matcher matcher = h.matcher(h2);
                if (matcher.find()) {
                    return matcher.group(1);
                }
                throw new ExtractException(5, "match playerScript failed");
            }
            throw new ExtractException(5, "host page is empty");
        } catch (IOException e) {
            throw new ExtractException(15, e);
        }
    }

    public final void u(String str) {
        gm3.d().f().h(str);
    }

    public final boolean v() {
        return gm3.d().g().i();
    }

    public final void w() {
        if (this.a != null) {
            return;
        }
        this.c.post(this.d);
    }
}
