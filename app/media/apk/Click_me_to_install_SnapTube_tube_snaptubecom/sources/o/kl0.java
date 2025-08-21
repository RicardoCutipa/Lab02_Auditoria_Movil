package o;

import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ILog;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public class kl0 extends c35 {
    public static final long d = TimeUnit.MINUTES.toMillis(1);

    /* loaded from: classes3.dex */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(File file, File file2) {
            return (int) (file.lastModified() - file2.lastModified());
        }
    }

    public kl0(tl0 tl0Var, boolean z) {
        super(tl0Var, z);
    }

    private boolean f(tl0 tl0Var) {
        if (di2.v(tl0Var.d) && tl0Var.a + TimeUnit.DAYS.toMillis(7L) >= System.currentTimeMillis()) {
            boolean z = this.b;
            tl0Var.e = System.currentTimeMillis() + d;
            SnapTubeLoggerManager.Instance.updateCheckWrapper(tl0Var);
            if (!z) {
                z = d("feedback", tl0Var.b, tl0Var.e, tl0Var.f);
            }
            if (z) {
                g(tl0Var);
                b(tl0Var);
            }
            return z;
        }
        b(tl0Var);
        return false;
    }

    private void g(tl0 tl0Var) {
        String parent = new File(tl0Var.d).getParent();
        File file = new File(parent);
        String d2 = rh2.d(tl0Var.d);
        if (di2.v(parent) && io6.a(file, d2)) {
            String str = ILog.k0;
            File b = io6.b(file, str, d2);
            h(str, 5);
            SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
            snapTubeLoggerManager.clearCheckWrapper(tl0Var);
            snapTubeLoggerManager.insertReportWrapper(new zh6(b.getAbsolutePath(), tl0Var.c, "", tl0Var.f));
            snapTubeLoggerManager.insertDownloadWrapper(new jt1(tl0Var.b, tl0Var.c, b.getAbsolutePath(), ""));
        }
    }

    private static void h(String str, int i) {
        File[] listFiles = new File(str).listFiles();
        if (listFiles != null && listFiles.length > i) {
            Arrays.sort(listFiles, new a());
            int length = listFiles.length - i;
            for (int i2 = 0; i2 < length; i2++) {
                File file = listFiles[i2];
                SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
                zh6 reportWrapper = snapTubeLoggerManager.getReportWrapper(file.getAbsolutePath());
                if (reportWrapper != null) {
                    snapTubeLoggerManager.clearReportWrapper(reportWrapper);
                }
                file.delete();
            }
        }
    }

    @Override // o.c35
    public void a() {
        if (f(this.a)) {
            SnapTubeLoggerManager.Instance.reportFeedExtractorLog(this.a.b);
        }
    }
}
