package o;

import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ILog;
import java.io.File;
import java.io.FilenameFilter;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public class nl0 extends c35 {

    /* loaded from: classes3.dex */
    public class a implements FilenameFilter {
        public a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (io6.a(file, str)) {
                File b = io6.b(file, ILog.o0, str);
                SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
                snapTubeLoggerManager.clearCheckWrapper(nl0.this.a);
                snapTubeLoggerManager.insertReportWrapper(new zh6(b.getAbsolutePath(), "logcat", ""));
                return false;
            }
            return false;
        }
    }

    public nl0(tl0 tl0Var, boolean z) {
        super(tl0Var, z);
    }

    @Override // o.c35
    public void a() {
        boolean z = this.b;
        if (!z) {
            z = d("logcat", null, System.currentTimeMillis() + TimeUnit.DAYS.toMillis(1L), null);
        }
        if (z) {
            f();
            SnapTubeLoggerManager.Instance.report(this.b);
            return;
        }
        SnapTubeLoggerManager.Instance.updateLogcatCheckWrapper(this.a);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof nl0)) {
            return true;
        }
        return false;
    }

    public final void f() {
        String str = ILog.c0;
        if (di2.v(str)) {
            new File(str).listFiles(new a());
        }
        lo6.n("logcat");
    }
}
