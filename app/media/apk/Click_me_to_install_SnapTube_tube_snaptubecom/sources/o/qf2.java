package o;

import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.FeedbackDownloadLog;
import java.io.File;
import java.nio.charset.Charset;
/* loaded from: classes3.dex */
public class qf2 extends u {
    public final FeedbackDownloadLog a;
    public String b;
    public int c = jo6.a();

    public qf2(FeedbackDownloadLog feedbackDownloadLog) {
        this.a = feedbackDownloadLog;
    }

    private tl0 g() {
        tl0 tl0Var = new tl0("fb_download");
        tl0Var.d = this.b;
        FeedbackDownloadLog feedbackDownloadLog = this.a;
        tl0Var.b = feedbackDownloadLog.a;
        tl0Var.f = feedbackDownloadLog.c;
        return tl0Var;
    }

    private int h() {
        return (lo6.f("fb_download") + 1) % this.c;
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
            lo6.l("fb_download", h);
            lo6.m("fb_download", h, this.b);
        }
    }

    @Override // o.u
    public void f() {
        if (!di2.v(j())) {
            di2.T(j());
        }
        c("fb_download", h());
    }

    public String i(int i) {
        return j() + no6.d(this.a.a);
    }

    public String j() {
        return no6.a(this.a.a);
    }
}
