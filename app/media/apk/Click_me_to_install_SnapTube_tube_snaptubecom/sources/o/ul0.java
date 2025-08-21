package o;

import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ILog;
import java.io.File;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public class ul0 extends c35 {
    public static final long d = TimeUnit.MINUTES.toMillis(5);

    public ul0(tl0 tl0Var, boolean z) {
        super(tl0Var, z);
    }

    private boolean f(tl0 tl0Var) {
        if (di2.v(tl0Var.d) && tl0Var.a + TimeUnit.DAYS.toMillis(7L) >= System.currentTimeMillis()) {
            boolean z = this.b;
            tl0Var.e = System.currentTimeMillis() + d;
            SnapTubeLoggerManager.Instance.updateCheckWrapper(tl0Var);
            if (!z) {
                z = d("youtubeDataAdapter", tl0Var.b, tl0Var.e, null);
            }
            if (z) {
                i(tl0Var);
            }
            b(tl0Var);
            return z;
        }
        b(tl0Var);
        return false;
    }

    private boolean g() {
        while (true) {
            boolean z = false;
            for (tl0 tl0Var : SnapTubeLoggerManager.Instance.getAllCheckWrapper()) {
                if ("youtubeDataAdapter".equals(tl0Var.F()) && io6.c(tl0Var)) {
                    if (z || f(tl0Var)) {
                        z = true;
                    }
                }
            }
            return z;
        }
    }

    private String h(String str) {
        return rh2.i(ILog.p0, this.a.c + "_" + this.a.b + File.separator + str);
    }

    private void i(tl0 tl0Var) {
        String parent = new File(tl0Var.d).getParent();
        File file = new File(parent);
        String d2 = rh2.d(tl0Var.d);
        if (di2.v(parent) && io6.a(file, d2)) {
            File b = io6.b(file, h(d2), d2);
            b(tl0Var);
            SnapTubeLoggerManager.Instance.insertReportWrapper(new zh6(b.getAbsolutePath(), tl0Var.c, tl0Var.b));
        }
    }

    @Override // o.c35
    public void a() {
        if (f(this.a)) {
            g();
            SnapTubeLoggerManager.Instance.report(this.b);
        }
    }
}
