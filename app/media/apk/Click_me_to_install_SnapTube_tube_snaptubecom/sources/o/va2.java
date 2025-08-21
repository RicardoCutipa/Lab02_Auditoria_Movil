package o;

import android.text.TextUtils;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ExtractLog;
import com.phoenix.slog.record.log.ILog;
import java.io.File;
import java.nio.charset.Charset;
/* loaded from: classes3.dex */
public class va2 extends u {
    public final ExtractLog a;
    public String b;

    public va2(ExtractLog extractLog) {
        this.a = extractLog;
    }

    @Override // o.u
    public void d() {
        this.b = h(g());
        td0 td0Var = null;
        try {
            td0Var = se5.c(se5.f(new File(this.b)));
            td0Var.writeString(this.a.a(), Charset.defaultCharset());
        } finally {
            jd3.b(td0Var);
        }
    }

    @Override // o.u
    public void e() {
        if (!TextUtils.isEmpty(this.b)) {
            int g = g();
            SnapTubeLoggerManager.Instance.insertCheckWrapper(new tl0(this.a, this.b));
            lo6.l(this.a.b, g);
            lo6.m(this.a.b, g, this.b);
        }
    }

    @Override // o.u
    public void f() {
        if (!di2.v(i())) {
            di2.T(i());
        }
        c(this.a.b, g());
    }

    public final int g() {
        return (lo6.f(this.a.b) + 1) % 15;
    }

    public String h(int i) {
        return i() + no6.f(this.a.b, i);
    }

    public String i() {
        return ILog.b0 + this.a.b + "/";
    }
}
