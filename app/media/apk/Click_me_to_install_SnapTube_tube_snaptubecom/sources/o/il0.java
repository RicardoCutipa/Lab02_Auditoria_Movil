package o;

import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ILog;
import java.io.File;
import java.util.concurrent.TimeUnit;
/* loaded from: classes3.dex */
public class il0 extends c35 {
    public static final long d = TimeUnit.MINUTES.toMillis(1);

    public il0(tl0 tl0Var, boolean z) {
        super(tl0Var, z);
    }

    @Override // o.c35
    public void a() {
        if (f(this.a)) {
            g();
            SnapTubeLoggerManager.Instance.report(this.b);
        }
    }

    public final boolean f(tl0 tl0Var) {
        if (di2.v(tl0Var.d) && tl0Var.a + TimeUnit.DAYS.toMillis(7L) >= System.currentTimeMillis()) {
            boolean z = this.b;
            tl0Var.e = System.currentTimeMillis() + d;
            SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
            snapTubeLoggerManager.updateCheckWrapper(tl0Var);
            if (!z) {
                z = d("extract", tl0Var.b, tl0Var.e, tl0Var.f);
            }
            if (z) {
                h(tl0Var);
                b(tl0Var);
            } else {
                di2.s(tl0Var.d);
                snapTubeLoggerManager.clearCheckWrapper(tl0Var);
            }
            return z;
        }
        b(tl0Var);
        return false;
    }

    public final boolean g() {
        while (true) {
            boolean z = false;
            for (tl0 tl0Var : SnapTubeLoggerManager.Instance.getAllCheckWrapper()) {
                if ("extract".equals(tl0Var.F()) && io6.c(tl0Var)) {
                    if (z || f(tl0Var)) {
                        z = true;
                    }
                }
            }
            return z;
        }
    }

    public final void h(tl0 tl0Var) {
        String parent = new File(tl0Var.d).getParent();
        File file = new File(parent);
        String d2 = rh2.d(tl0Var.d);
        if (di2.v(parent) && io6.a(file, d2)) {
            File b = io6.b(file, rh2.i(ILog.n0, tl0Var.c), d2);
            SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
            snapTubeLoggerManager.clearCheckWrapper(tl0Var);
            snapTubeLoggerManager.insertReportWrapper(new zh6(b.getAbsolutePath(), tl0Var.c, "", tl0Var.f));
        }
    }
}
