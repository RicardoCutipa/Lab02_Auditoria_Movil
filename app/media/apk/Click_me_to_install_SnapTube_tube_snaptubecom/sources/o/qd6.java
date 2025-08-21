package o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ExtractLog;
import com.phoenix.slog.record.log.ILog;
import com.phoenix.slog.record.log.SearchLog;
import com.phoenix.slog.record.log.YoutubeDataLog;
/* loaded from: classes3.dex */
public class qd6 extends Handler {
    public qd6(Looper looper) {
        super(looper);
    }

    public void a() {
        getLooper().quit();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        ILog iLog;
        if (message.what == 1 && jo6.k() && (iLog = (ILog) message.obj) != null) {
            u.b(iLog).a();
            if (iLog instanceof ExtractLog) {
                SnapTubeLoggerManager.Instance.checkExtract(((ExtractLog) iLog).a);
            }
            if (iLog instanceof YoutubeDataLog) {
                SnapTubeLoggerManager.Instance.checkYoutubeData(((YoutubeDataLog) iLog).b, 0L);
            }
            if (iLog instanceof SearchLog) {
                SnapTubeLoggerManager.Instance.checkSearchData(((SearchLog) iLog).b, 0L);
            }
        }
    }
}
