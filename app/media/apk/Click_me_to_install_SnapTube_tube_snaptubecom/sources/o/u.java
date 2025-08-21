package o;

import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ExtractLog;
import com.phoenix.slog.record.log.FeedbackDownloadLog;
import com.phoenix.slog.record.log.FeedbackExtractLog;
import com.phoenix.slog.record.log.FeedbackPlayLog;
import com.phoenix.slog.record.log.ILog;
import com.phoenix.slog.record.log.Logcat;
import com.phoenix.slog.record.log.SearchLog;
import com.phoenix.slog.record.log.YoutubeDataLog;
import com.snaptube.util.ProductionEnv;
import java.io.IOException;
/* loaded from: classes3.dex */
public abstract class u implements if3 {
    public static if3 b(ILog iLog) {
        if (iLog instanceof FeedbackPlayLog) {
            return new cg2((FeedbackPlayLog) iLog);
        }
        if (iLog instanceof FeedbackDownloadLog) {
            return new qf2((FeedbackDownloadLog) iLog);
        }
        if (iLog instanceof FeedbackExtractLog) {
            return new sf2((FeedbackExtractLog) iLog);
        }
        if (iLog instanceof ExtractLog) {
            return new va2((ExtractLog) iLog);
        }
        if (iLog instanceof Logcat) {
            return new eb4((Logcat) iLog);
        }
        if (iLog instanceof YoutubeDataLog) {
            return new o99((YoutubeDataLog) iLog);
        }
        if (iLog instanceof SearchLog) {
            return new az6((SearchLog) iLog);
        }
        throw new IllegalStateException("error log type");
    }

    @Override // o.mo6
    public void a() {
        try {
            f();
            d();
            e();
        } catch (IOException e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
    }

    public void c(String str, int i) {
        String g = lo6.g(str, i);
        if (di2.v(g)) {
            di2.s(g);
        }
        SnapTubeLoggerManager.Instance.clearCheckWrapper(g);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();
}
