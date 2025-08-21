package o;

import com.wandoujia.m3u8download.M3u8DownloadException;
import com.wandoujia.m3u8download.model.Key;
import com.wandoujia.m3u8download.model.MediaPlaylist;
import com.wandoujia.m3u8download.model.MediaSegment;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
/* loaded from: classes4.dex */
public class n17 implements Callable {
    public ExecutorService a;
    public MediaPlaylist b;
    public int c;
    public int d;
    public String e;
    public Future f = null;
    public volatile boolean g;
    public int h;
    public int i;
    public int j;
    public long k;
    public a l;
    public in2 m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f609o;

    /* loaded from: classes4.dex */
    public interface a {
        void a(n17 n17Var, int i, int i2, int i3);

        void b(n17 n17Var);

        void c(n17 n17Var, M3u8DownloadException m3u8DownloadException);
    }

    public n17(int i, String str, int i2, int i3, MediaPlaylist mediaPlaylist) {
        this.n = i;
        this.b = mediaPlaylist;
        this.c = i2;
        this.d = i3;
        this.h = b(i2);
        this.i = a((i3 - i2) + 1);
        this.e = str;
    }

    public final boolean c() {
        boolean z;
        synchronized (this) {
            try {
                z = true;
                this.f609o++;
                if (this.g || this.f609o > 2) {
                    z = false;
                }
            } finally {
            }
        }
        return z;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        String resUrl;
        synchronized (this) {
            try {
                if (this.g) {
                    return "";
                }
                try {
                    for (int i = this.c; i <= this.d; i++) {
                        synchronized (this) {
                            try {
                                if (this.g) {
                                    ag4.n("Task stop.", this.c + "", this.d + "", i + "");
                                    return "";
                                }
                                MediaSegment f = f(i);
                                Key key = f.getKey();
                                if (key != null && !"NONE".equals(key.getMethod())) {
                                    resUrl = this.b.getResUrl(key.getUri());
                                    String h = ag4.h(resUrl);
                                    if (h != null && !h.isEmpty()) {
                                        String m = ag4.m(this.e, h);
                                        if (!this.m.a(resUrl)) {
                                            try {
                                                if (!ag4.j(m)) {
                                                    ag4.n(String.valueOf(this.n), "download key", resUrl);
                                                    v63.a(resUrl, m);
                                                    if (ag4.f(m) <= 0) {
                                                        ag4.c(m);
                                                        throw new M3u8DownloadException(2, "download key failed");
                                                    }
                                                }
                                                this.m.b(resUrl);
                                            } finally {
                                            }
                                        }
                                    } else {
                                        throw new M3u8DownloadException(1, "getSaveName error, uri:" + resUrl);
                                    }
                                }
                                resUrl = this.b.getResUrl(f.getUri());
                                String h2 = ag4.h(resUrl);
                                if (h2 != null && !h2.isEmpty()) {
                                    String m2 = ag4.m(this.e, h2);
                                    if (this.m.a(resUrl)) {
                                        j(a((i - this.c) + 1), (int) ag4.f(m2));
                                    } else {
                                        try {
                                            if (!ag4.j(m2)) {
                                                ag4.n(String.valueOf(this.n), "download ts", resUrl);
                                                v63.a(resUrl, m2);
                                            }
                                            this.m.b(resUrl);
                                            long f2 = (int) ag4.f(m2);
                                            if (f2 > 0) {
                                                j(a((i - this.c) + 1), f2);
                                            } else {
                                                ag4.c(m2);
                                                throw new M3u8DownloadException(2, "download Media Segment failed");
                                            }
                                        } finally {
                                        }
                                    }
                                } else {
                                    throw new M3u8DownloadException(1, "getSaveName error, uri:" + resUrl);
                                }
                            } finally {
                            }
                        }
                    }
                    i();
                    return "";
                } catch (M3u8DownloadException e) {
                    h(e);
                    return "";
                } catch (Exception e2) {
                    h(new M3u8DownloadException(e2));
                    return "";
                }
            } finally {
            }
        }
    }

    public long d() {
        return this.j;
    }

    public long e() {
        return this.k;
    }

    public final MediaSegment f(int i) {
        return this.b.getMediaSegments().get(i);
    }

    public int g() {
        return this.n;
    }

    public final void h(M3u8DownloadException m3u8DownloadException) {
        synchronized (this) {
            try {
                if (c()) {
                    m3u8DownloadException.printStackTrace();
                    ag4.n(String.valueOf(this.n), "retry", String.valueOf(this.f609o));
                    this.f = null;
                    n();
                    return;
                }
                a aVar = this.l;
                if (aVar != null) {
                    aVar.c(this, m3u8DownloadException);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        a aVar = this.l;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public final void j(int i, long j) {
        if (i > this.j) {
            this.j = i;
            if (this.k == 0 && j != 0) {
                this.k = j;
            }
            a aVar = this.l;
            if (aVar != null) {
                aVar.a(this, this.h, this.i, i);
            }
        }
    }

    public void k(a aVar) {
        this.l = aVar;
    }

    public void l(ExecutorService executorService) {
        this.a = executorService;
    }

    public void m(in2 in2Var) {
        this.m = in2Var;
    }

    public void n() {
        synchronized (this) {
            try {
                if (this.f == null) {
                    this.f = this.a.submit(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o() {
        synchronized (this) {
            try {
                this.g = true;
                Future future = this.f;
                if (future != null) {
                    future.cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int a(int i) {
        return i;
    }

    public static int b(int i) {
        return i;
    }
}
