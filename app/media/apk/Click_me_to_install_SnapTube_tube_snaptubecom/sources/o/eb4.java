package o;

import android.text.TextUtils;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ILog;
import com.phoenix.slog.record.log.Logcat;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
/* loaded from: classes3.dex */
public class eb4 extends u {
    public final Logcat a;
    public td0 b;

    public eb4(Logcat logcat) {
        this.a = logcat;
    }

    public static boolean m(String str) {
        String[] split = di2.D(str).split("_");
        if (split.length <= 2 || pd1.a(lc5.f(split[2], -1L)) != 0) {
            return false;
        }
        return true;
    }

    @Override // o.u
    public void d() {
        Logcat logcat = this.a;
        if (logcat.a >= 5) {
            o(logcat);
        }
    }

    @Override // o.u
    public void e() {
        jd3.b(this.b);
        SnapTubeLoggerManager.Instance.insertLogcatCheckWrapper();
    }

    @Override // o.u
    public void f() {
        int i = this.a.a;
        if (i != 2 && i != 3 && i != 4) {
            if (i == 6) {
                h();
                return;
            }
            return;
        }
        g();
    }

    public final void g() {
        SnapTubeLoggerManager snapTubeLoggerManager = SnapTubeLoggerManager.Instance;
        if (snapTubeLoggerManager.getBufferSize() >= 15) {
            Logcat pollFromBuffer = snapTubeLoggerManager.pollFromBuffer();
            int i = 0;
            while (true) {
                i++;
                if (i >= 5242880 || pollFromBuffer == null) {
                    break;
                }
                o(pollFromBuffer);
                pollFromBuffer = SnapTubeLoggerManager.Instance.pollFromBuffer();
            }
        }
        SnapTubeLoggerManager.Instance.insertToBuffer(this.a);
    }

    public final void h() {
        while (true) {
            Logcat pollFromBuffer = SnapTubeLoggerManager.Instance.pollFromBuffer();
            if (pollFromBuffer != null) {
                o(pollFromBuffer);
            } else {
                return;
            }
        }
    }

    public final void i() {
        jd3.b(this.b);
        this.b = null;
    }

    public String j(int i) {
        return k() + no6.f("logcat", i);
    }

    public String k() {
        return ILog.c0;
    }

    public final void l(String str) {
        if (this.b == null) {
            if (!di2.v(k())) {
                di2.T(k());
            }
            this.b = se5.c(se5.h(new FileOutputStream(new File(str), true)));
        }
    }

    public final void n() {
        if (!di2.v(k())) {
            di2.T(k());
        }
        int e = lo6.e();
        String g = lo6.g("logcat", e);
        if (TextUtils.isEmpty(g)) {
            g = j(e);
            lo6.m("logcat", e, g);
        }
        if (di2.H(g) >= 102400 || !m(g)) {
            int g2 = no6.g(e, 11);
            if (di2.v(g)) {
                di2.s(g);
            }
            lo6.k(g2);
            i();
            g = j(g2);
            lo6.m("logcat", g2, g);
        }
        if (this.b == null && di2.y(k()) > 5) {
            try {
                l(g);
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging(e2);
            }
        }
    }

    public final void o(Logcat logcat) {
        n();
        td0 td0Var = this.b;
        if (td0Var != null) {
            td0Var.writeString(logcat.a(), Charset.defaultCharset());
        }
    }
}
