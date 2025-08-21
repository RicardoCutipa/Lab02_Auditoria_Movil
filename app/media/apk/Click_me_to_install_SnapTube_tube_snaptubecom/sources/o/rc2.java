package o;

import com.snaptube.premium.ffmpegkit.FFmpegKitConfig;
import com.snaptube.premium.ffmpegkit.LogRedirectionStrategy;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes4.dex */
public class rc2 extends k1 implements o47 {
    public final xn7 n;

    /* renamed from: o  reason: collision with root package name */
    public final sc2 f649o;
    public final List p;
    public final Object q;

    public rc2(String[] strArr, sc2 sc2Var, ia4 ia4Var, xn7 xn7Var, LogRedirectionStrategy logRedirectionStrategy) {
        super(strArr, ia4Var, logRedirectionStrategy);
        this.f649o = sc2Var;
        this.n = xn7Var;
        this.p = new LinkedList();
        this.q = new Object();
    }

    public static rc2 r(String[] strArr, sc2 sc2Var, ia4 ia4Var, xn7 xn7Var) {
        return new rc2(strArr, sc2Var, ia4Var, xn7Var, FFmpegKitConfig.h());
    }

    @Override // o.o47
    public boolean c() {
        return true;
    }

    public void q(wn7 wn7Var) {
        synchronized (this.q) {
            this.p.add(wn7Var);
        }
    }

    public sc2 s() {
        return this.f649o;
    }

    public xn7 t() {
        return this.n;
    }

    public String toString() {
        return "FFmpegSession{sessionId=" + this.a + ", createTime=" + this.b + ", startTime=" + this.c + ", endTime=" + this.d + ", arguments=" + FFmpegKitConfig.c(this.e) + ", logs=" + k() + ", state=" + this.i + ", returnCode=" + this.j + ", failStackTrace='" + this.k + "'}";
    }
}
