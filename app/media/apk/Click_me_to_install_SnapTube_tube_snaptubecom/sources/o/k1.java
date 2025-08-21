package o;

import android.util.Log;
import com.snaptube.premium.ffmpegkit.FFmpegKitConfig;
import com.snaptube.premium.ffmpegkit.LogRedirectionStrategy;
import com.snaptube.premium.ffmpegkit.SessionState;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes4.dex */
public abstract class k1 implements o47 {
    public static final AtomicLong m = new AtomicLong(1);
    public final String[] e;
    public final LogRedirectionStrategy l;
    public final long a = m.getAndIncrement();
    public final Date b = new Date();
    public Date c = null;
    public Date d = null;
    public final List f = new LinkedList();
    public final Object g = new Object();
    public Future h = null;
    public SessionState i = SessionState.CREATED;
    public il6 j = null;
    public String k = null;

    public k1(String[] strArr, ia4 ia4Var, LogRedirectionStrategy logRedirectionStrategy) {
        this.e = strArr;
        this.l = logRedirectionStrategy;
        FFmpegKitConfig.b(this);
    }

    @Override // o.o47
    public LogRedirectionStrategy a() {
        return this.l;
    }

    @Override // o.o47
    public ia4 b() {
        return null;
    }

    @Override // o.o47
    public void d(fa4 fa4Var) {
        synchronized (this.g) {
            this.f.add(fa4Var);
        }
    }

    public void e() {
        if (this.i == SessionState.RUNNING) {
            oc2.a(this.a);
        }
    }

    public void f(il6 il6Var) {
        this.j = il6Var;
        this.i = SessionState.COMPLETED;
        this.d = new Date();
    }

    public void g(Exception exc) {
        this.k = exc.toString();
        this.i = SessionState.FAILED;
        this.d = new Date();
    }

    @Override // o.o47
    public long getSessionId() {
        return this.a;
    }

    public String h() {
        return i(5000);
    }

    public String i(int i) {
        p(i);
        if (o()) {
            Log.i("ffmpeg-kit", String.format("getAllLogsAsString was called to return all logs but there are still logs being transmitted for session id %d.", Long.valueOf(this.a)));
        }
        return k();
    }

    public String[] j() {
        return this.e;
    }

    public String k() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.g) {
            try {
                for (fa4 fa4Var : this.f) {
                    sb.append(fa4Var.a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }

    public il6 l() {
        return this.j;
    }

    public void m(Future future) {
        this.h = future;
    }

    public void n() {
        this.i = SessionState.RUNNING;
        this.c = new Date();
    }

    public boolean o() {
        if (FFmpegKitConfig.messagesInTransmit(this.a) != 0) {
            return true;
        }
        return false;
    }

    public void p(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        while (o() && System.currentTimeMillis() < i + currentTimeMillis) {
            synchronized (this) {
                try {
                    wait(100L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }
}
