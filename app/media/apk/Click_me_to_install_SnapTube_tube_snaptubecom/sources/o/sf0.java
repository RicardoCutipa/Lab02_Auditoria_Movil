package o;

import com.mbridge.msdk.foundation.download.Command;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import o.b23;
import o.gk6;
/* loaded from: classes5.dex */
public final class sf0 {
    public static final a c = new a(null);
    public final di6 a;
    public final gk6 b;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(gk6 gk6Var, di6 di6Var) {
            cr3.f(gk6Var, "response");
            cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
            int f = gk6Var.f();
            if (f != 200 && f != 410 && f != 414 && f != 501 && f != 203 && f != 204) {
                if (f != 307) {
                    if (f != 308 && f != 404 && f != 405) {
                        switch (f) {
                            case 300:
                            case MRAID_ERROR_VALUE:
                                break;
                            case INVALID_IFA_STATUS_VALUE:
                                break;
                            default:
                                return false;
                        }
                    }
                }
                if (gk6.o(gk6Var, "Expires", null, 2, null) == null && gk6Var.b().d() == -1 && !gk6Var.b().c() && !gk6Var.b().b()) {
                    return false;
                }
            }
            if (gk6Var.b().i() || di6Var.b().i()) {
                return false;
            }
            return true;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public final long a;
        public final di6 b;
        public final gk6 c;
        public Date d;
        public String e;
        public Date f;
        public String g;
        public Date h;
        public long i;
        public long j;
        public String k;
        public int l;

        public b(long j, di6 di6Var, gk6 gk6Var) {
            cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
            this.a = j;
            this.b = di6Var;
            this.c = gk6Var;
            this.l = -1;
            if (gk6Var != null) {
                this.i = gk6Var.d0();
                this.j = gk6Var.Y();
                b23 t = gk6Var.t();
                int size = t.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    String b = t.b(i);
                    String g = t.g(i);
                    if (wq7.x(b, "Date", true)) {
                        this.d = sd1.a(g);
                        this.e = g;
                    } else if (wq7.x(b, "Expires", true)) {
                        this.h = sd1.a(g);
                    } else if (wq7.x(b, "Last-Modified", true)) {
                        this.f = sd1.a(g);
                        this.g = g;
                    } else if (wq7.x(b, Command.HTTP_HEADER_ETAG, true)) {
                        this.k = g;
                    } else if (wq7.x(b, "Age", true)) {
                        this.l = si8.Y(g, -1);
                    }
                    i = i2;
                }
            }
        }

        public final long a() {
            Date date = this.d;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.j - date.getTime());
            }
            int i = this.l;
            if (i != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(i));
            }
            long j2 = this.j;
            return j + (j2 - this.i) + (this.a - j2);
        }

        public final sf0 b() {
            sf0 c = c();
            if (c.b() != null && this.b.b().k()) {
                return new sf0(null, null);
            }
            return c;
        }

        public final sf0 c() {
            long j;
            String str;
            if (this.c == null) {
                return new sf0(this.b, null);
            }
            if (this.b.g() && this.c.k() == null) {
                return new sf0(this.b, null);
            }
            if (!sf0.c.a(this.c, this.b)) {
                return new sf0(this.b, null);
            }
            gf0 b = this.b.b();
            if (!b.h() && !e(this.b)) {
                gf0 b2 = this.c.b();
                long a = a();
                long d = d();
                if (b.d() != -1) {
                    d = Math.min(d, TimeUnit.SECONDS.toMillis(b.d()));
                }
                long j2 = 0;
                if (b.f() != -1) {
                    j = TimeUnit.SECONDS.toMillis(b.f());
                } else {
                    j = 0;
                }
                if (!b2.g() && b.e() != -1) {
                    j2 = TimeUnit.SECONDS.toMillis(b.e());
                }
                if (!b2.h()) {
                    long j3 = j + a;
                    if (j3 < j2 + d) {
                        gk6.a x = this.c.x();
                        if (j3 >= d) {
                            x.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (a > SignalManager.TWENTY_FOUR_HOURS_MILLIS && f()) {
                            x.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new sf0(null, x.c());
                    }
                }
                String str2 = this.k;
                if (str2 != null) {
                    str = "If-None-Match";
                } else {
                    if (this.f != null) {
                        str2 = this.g;
                    } else if (this.d != null) {
                        str2 = this.e;
                    } else {
                        return new sf0(this.b, null);
                    }
                    str = "If-Modified-Since";
                }
                b23.a d2 = this.b.f().d();
                cr3.c(str2);
                d2.d(str, str2);
                return new sf0(this.b.i().i(d2.f()).b(), this.c);
            }
            return new sf0(this.b, null);
        }

        public final long d() {
            long longValue;
            long longValue2;
            gk6 gk6Var = this.c;
            cr3.c(gk6Var);
            gf0 b = gk6Var.b();
            if (b.d() != -1) {
                return TimeUnit.SECONDS.toMillis(b.d());
            }
            Date date = this.h;
            Long l = null;
            if (date != null) {
                Date date2 = this.d;
                if (date2 != null) {
                    l = Long.valueOf(date2.getTime());
                }
                if (l == null) {
                    longValue2 = this.j;
                } else {
                    longValue2 = l.longValue();
                }
                long time = date.getTime() - longValue2;
                if (time <= 0) {
                    return 0L;
                }
                return time;
            } else if (this.f == null || this.c.Z().k().p() != null) {
                return 0L;
            } else {
                Date date3 = this.d;
                if (date3 != null) {
                    l = Long.valueOf(date3.getTime());
                }
                if (l == null) {
                    longValue = this.i;
                } else {
                    longValue = l.longValue();
                }
                Date date4 = this.f;
                cr3.c(date4);
                long time2 = longValue - date4.getTime();
                if (time2 <= 0) {
                    return 0L;
                }
                return time2 / 10;
            }
        }

        public final boolean e(di6 di6Var) {
            if (di6Var.d("If-Modified-Since") == null && di6Var.d("If-None-Match") == null) {
                return false;
            }
            return true;
        }

        public final boolean f() {
            gk6 gk6Var = this.c;
            cr3.c(gk6Var);
            if (gk6Var.b().d() == -1 && this.h == null) {
                return true;
            }
            return false;
        }
    }

    public sf0(di6 di6Var, gk6 gk6Var) {
        this.a = di6Var;
        this.b = gk6Var;
    }

    public final gk6 a() {
        return this.b;
    }

    public final di6 b() {
        return this.a;
    }
}
