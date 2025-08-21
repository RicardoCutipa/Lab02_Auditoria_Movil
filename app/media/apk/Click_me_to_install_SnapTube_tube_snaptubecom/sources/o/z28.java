package o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.phoenix.slog.SnapTubeLoggerManager;
/* loaded from: classes3.dex */
public class z28 extends Handler {
    public z28(Looper looper) {
        super(looper);
    }

    public void a() {
        getLooper().quit();
    }

    public void b(String str, String str2) {
        boolean q = lo6.q(str);
        new sl0(str2, str, q).a();
        if (q) {
            lo6.s(str);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        boolean z = true;
        switch (message.what) {
            case 1:
                if (jo6.c()) {
                    b("logcat", null);
                    return;
                }
                return;
            case 2:
                if (jo6.c()) {
                    b("extract", (String) message.obj);
                    return;
                }
                return;
            case 3:
                if (jo6.l()) {
                    new sl0(null, "logcat", true).a();
                    new sl0(null, "extract", true).a();
                    return;
                }
                return;
            case 4:
                if (jo6.l()) {
                    Object obj = message.obj;
                    new yh6((obj == null || !((Boolean) obj).booleanValue()) ? false : false).a();
                    return;
                }
                return;
            case 5:
                if (jo6.c()) {
                    b("youtubeDataAdapter", (String) message.obj);
                    return;
                }
                return;
            case 6:
                if (jo6.c()) {
                    b("search", (String) message.obj);
                    return;
                }
                return;
            case 7:
                b("fb_extract", (String) message.obj);
                return;
            case 8:
                b("fb_download", (String) message.obj);
                return;
            case 9:
                b("fb_play", (String) message.obj);
                return;
            case 10:
                new ml0((String) message.obj).a();
                return;
            case 11:
                if (jo6.l()) {
                    String str = (String) message.obj;
                    zh6 reportWrapper = SnapTubeLoggerManager.Instance.getReportWrapper(str);
                    if (di2.v(str) && reportWrapper != null) {
                        new ig2(reportWrapper, true).i();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }
}
