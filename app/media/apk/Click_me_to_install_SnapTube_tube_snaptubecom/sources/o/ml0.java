package o;

import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ILog;
import java.io.File;
/* loaded from: classes3.dex */
public class ml0 extends c35 {
    public String d;

    public ml0(String str) {
        super(null, false);
        this.d = str;
    }

    @Override // o.c35
    public void a() {
        File file = new File(ILog.g0);
        if (f(file)) {
            String absolutePath = file.getAbsolutePath();
            try {
                SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
                snapTubeLoggerManager.insertReportWrapper(new zh6(absolutePath, "fb_common", "", this.d));
                snapTubeLoggerManager.insertDownloadWrapper(new jt1("", "fb_common", absolutePath, ""));
                snapTubeLoggerManager.reportFeedbackLog(absolutePath, 0L);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final boolean f(File file) {
        File[] listFiles;
        if (file == null || !file.exists() || (listFiles = file.listFiles()) == null || listFiles.length == 0) {
            return false;
        }
        boolean z = false;
        for (File file2 : listFiles) {
            if (file2.isFile() && file2.length() > 0) {
                return true;
            }
            if (file2.isDirectory() && (z = f(file2))) {
                return z;
            }
        }
        return z;
    }
}
