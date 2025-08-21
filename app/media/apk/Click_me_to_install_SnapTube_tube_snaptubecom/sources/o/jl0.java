package o;

import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ILog;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class jl0 extends c35 {
    public static final long e = TimeUnit.MINUTES.toMillis(1);
    public String d;

    /* loaded from: classes3.dex */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(File file, File file2) {
            return (int) (file.lastModified() - file2.lastModified());
        }
    }

    public jl0(tl0 tl0Var, boolean z) {
        super(tl0Var, z);
    }

    private boolean f(tl0 tl0Var) {
        if (di2.v(tl0Var.d) && tl0Var.a + TimeUnit.DAYS.toMillis(7L) >= System.currentTimeMillis()) {
            boolean z = this.b;
            tl0Var.e = System.currentTimeMillis() + e;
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
        String d = rh2.d(tl0Var.d);
        if (di2.v(parent) && io6.a(file, d)) {
            String str = ILog.l0;
            File b = io6.b(file, str, d);
            h(str, 5);
            this.d = b.getAbsolutePath();
            SnapTubeLoggerManager.Instance.clearCheckWrapper(tl0Var);
            String str2 = tl0Var.f;
            try {
                JSONObject jSONObject = new JSONObject(tl0Var.f);
                jSONObject.put("subType", "fb_download");
                str2 = jSONObject.toString();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
            snapTubeLoggerManager.insertReportWrapper(new zh6(this.d, "fb_download", "", str2));
            snapTubeLoggerManager.insertDownloadWrapper(new jt1(tl0Var.b, "fb_download", b.getAbsolutePath(), ""));
        }
    }

    public static void h(String str, int i) {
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
        if (f(this.a) && di2.v(this.d)) {
            SnapTubeLoggerManager.Instance.reportFeedbackLog(this.d, 0L);
        }
    }
}
