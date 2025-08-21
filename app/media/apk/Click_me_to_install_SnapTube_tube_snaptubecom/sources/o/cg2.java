package o;

import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.FeedbackPlayLog;
import java.io.File;
import java.nio.charset.Charset;
/* loaded from: classes3.dex */
public class cg2 extends u {
    public final FeedbackPlayLog a;
    public String b;
    public int c = jo6.q();

    public cg2(FeedbackPlayLog feedbackPlayLog) {
        this.a = feedbackPlayLog;
    }

    private tl0 g() {
        tl0 tl0Var = new tl0("fb_play");
        tl0Var.d = this.b;
        FeedbackPlayLog feedbackPlayLog = this.a;
        tl0Var.b = feedbackPlayLog.a;
        tl0Var.f = feedbackPlayLog.c;
        return tl0Var;
    }

    private int h() {
        return (lo6.f("fb_play") + 1) % this.c;
    }

    @Override // o.u
    public void d() {
        this.b = i(h());
        td0 td0Var = null;
        try {
            td0Var = se5.c(se5.f(new File(this.b)));
            td0Var.writeString(this.a.a(), Charset.defaultCharset());
        } finally {
            jd3.b(td0Var);
        }
    }

    @Override // o.u
    public void e() {
        if (di2.v(this.b)) {
            int h = h();
            SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
            snapTubeLoggerManager.clearCheckWrapper(this.b);
            snapTubeLoggerManager.insertCheckWrapper(g());
            lo6.l("fb_play", h);
            lo6.m("fb_play", h, this.b);
        }
    }

    @Override // o.u
    public void f() {
        if (!di2.v(j())) {
            di2.T(j());
        }
        c("fb_play", h());
    }

    public String i(int i) {
        return j() + no6.d(this.a.a);
    }

    public String j() {
        return no6.e(this.a.a);
    }
}
