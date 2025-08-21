package o;

import com.phoenix.slog.SnapTubeLogger;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.FeedbackExtractLog;
import com.snaptube.premium.extractor.ExtractorException;
import java.io.File;
import java.io.FileOutputStream;
/* loaded from: classes3.dex */
public class sf2 extends u {
    public final FeedbackExtractLog a;
    public String b;
    public int c = jo6.n();
    public int d = jo6.o();

    public sf2(FeedbackExtractLog feedbackExtractLog) {
        this.a = feedbackExtractLog;
    }

    private tl0 g() {
        tl0 tl0Var = new tl0("fb_extract");
        tl0Var.d = this.b;
        FeedbackExtractLog feedbackExtractLog = this.a;
        tl0Var.b = feedbackExtractLog.a;
        tl0Var.f = feedbackExtractLog.c;
        return tl0Var;
    }

    private int h() {
        return (lo6.f(this.a.b) + 1) % this.c;
    }

    @Override // o.u
    public void d() {
        this.b = i(h());
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(this.b));
            try {
                l(this.a.d, fileOutputStream2);
                jd3.b(fileOutputStream2);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                try {
                    SnapTubeLogger.e(th);
                } finally {
                    jd3.b(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // o.u
    public void e() {
        if (di2.v(this.b)) {
            int h = h();
            int k = k();
            SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
            snapTubeLoggerManager.clearCheckWrapper(this.b);
            snapTubeLoggerManager.insertCheckWrapper(g());
            lo6.l(this.a.b, h);
            lo6.m(this.a.b, h, this.b);
            lo6.l("fb_extract", k);
            lo6.m("fb_extract", k, this.b);
        }
    }

    @Override // o.u
    public void f() {
        if (!di2.v(j())) {
            di2.T(j());
        }
        c(this.a.b, h());
        c("fb_extract", k());
    }

    public String i(int i) {
        return j() + no6.d(this.a.a);
    }

    public String j() {
        return no6.b(this.a.a);
    }

    public final int k() {
        return (lo6.f("fb_extract") + 1) % this.d;
    }

    public final void l(Throwable th, FileOutputStream fileOutputStream) {
        if (th != null && ExtractorException.class.getSimpleName().equals(th.getClass().getSimpleName())) {
            if (th instanceof ExtractorException) {
                ((ExtractorException) th).writeTraceItemsToStream(fileOutputStream);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("wrong exception", th);
    }
}
