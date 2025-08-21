package o;

import com.phoenix.slog.SnapTubeLoggerManager;
import java.util.List;
/* loaded from: classes3.dex */
public class yh6 implements mo6 {
    public boolean a;

    public yh6(boolean z) {
        this.a = z;
    }

    @Override // o.mo6
    public void a() {
        if (no6.i(this.a)) {
            for (zh6 zh6Var : b()) {
                if (di2.v(zh6Var.J())) {
                    if (c(zh6Var)) {
                        new ig2(zh6Var, this.a).i();
                    } else {
                        new nc7(zh6Var, this.a).j();
                    }
                } else {
                    SnapTubeLoggerManager.Instance.clearReportWrapper(zh6Var);
                }
            }
        }
    }

    public final List b() {
        return SnapTubeLoggerManager.Instance.getAllReportWrapper();
    }

    public final boolean c(zh6 zh6Var) {
        String L;
        if (zh6Var == null) {
            L = "";
        } else {
            L = zh6Var.L();
        }
        if (!"fb_extract".equals(L) && !"fb_download".equals(L) && !"fb_play".equals(L) && !"fb_common".equals(L)) {
            return false;
        }
        return true;
    }
}
