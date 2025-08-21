package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.sites.youtube.ParsingException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
/* loaded from: classes3.dex */
public final class ca9 {
    public static Map l = new ConcurrentHashMap(2);
    public static final ca9 m = new ca9(null);
    public volatile String b;
    public Integer c;
    public String d;
    public ParsingException e;
    public ParsingException f;
    public final String h;
    public final Map a = new HashMap();
    public final AtomicInteger g = new AtomicInteger();
    public final kk1 i = new kv0();
    public final ReentrantLock j = new ReentrantLock();
    public boolean k = false;

    public ca9(String str) {
        this.h = str;
    }

    public static ca9 g() {
        return h(null);
    }

    public static ca9 h(String str) {
        if (!ba9.i(str)) {
            return m;
        }
        String g = ba9.g(str);
        ca9 ca9Var = (ca9) l.get(g);
        if (ca9Var == null) {
            ca9 ca9Var2 = new ca9(ba9.a(g));
            l.put(g, ca9Var2);
            return ca9Var2;
        }
        return ca9Var;
    }

    public String a(String str, String str2) {
        ParsingException parsingException = this.e;
        if (parsingException == null) {
            if (this.d == null) {
                c(str);
                d();
            }
            try {
                String b = at3.b(this.d, "deobfuscate", str2);
                if (b != null) {
                    return b;
                }
                return "";
            } catch (Exception e) {
                throw new ParsingException("Could not run signature parameter deobfuscation JavaScript function", e);
            }
        }
        throw parsingException;
    }

    public final String b(String str) {
        String a = this.i.a(this.b, str);
        if (!TextUtils.equals(str, a)) {
            this.k = true;
            n();
            return a;
        }
        throw new ParsingException("deobfuscated param is same as obfuscated!!!");
    }

    public final void c(String str) {
        boolean isHeldByCurrentThread;
        try {
            if (this.b == null) {
                try {
                    if (this.j.tryLock(15L, TimeUnit.SECONDS)) {
                        if (this.b != null) {
                            if (isHeldByCurrentThread) {
                                return;
                            }
                            return;
                        }
                        this.b = ba9.d(str, this.h);
                        if (this.j.isHeldByCurrentThread()) {
                            this.j.unlock();
                            return;
                        }
                        return;
                    }
                    throw new ParsingException("tryLock timeout");
                } catch (InterruptedException unused) {
                    throw new ParsingException("tryLock interrupted");
                } catch (Exception e) {
                    this.g.incrementAndGet();
                    throw e;
                }
            }
        } finally {
            if (this.j.isHeldByCurrentThread()) {
                this.j.unlock();
            }
        }
    }

    public final void d() {
        if (this.d != null) {
            return;
        }
        try {
            this.d = za9.c(this.b);
            n();
        } catch (ParsingException e) {
            this.e = e;
            throw e;
        } catch (Exception e2) {
            this.e = new ParsingException("Could not get signature parameter deobfuscation JavaScript function", e2);
            throw e2;
        }
    }

    public final void e() {
        if (this.c != null) {
            return;
        }
        try {
            this.c = Integer.valueOf(za9.f(this.b));
            n();
        } catch (ParsingException e) {
            this.f = e;
            throw e;
        } catch (NumberFormatException e2) {
            this.f = new ParsingException("Could not convert signature timestamp to a number", e2);
        } catch (Exception e3) {
            this.f = new ParsingException("Could not get signature timestamp", e3);
            throw e3;
        }
    }

    public Integer f() {
        return this.c;
    }

    public Integer i(String str) {
        Integer num = this.c;
        if (num != null) {
            return num;
        }
        ParsingException parsingException = this.f;
        if (parsingException == null) {
            c(str);
            e();
            return this.c;
        }
        throw parsingException;
    }

    public String j(String str, String str2) {
        String c = eb9.c(str2);
        if (c == null) {
            return str2;
        }
        String str3 = (String) this.a.get(c);
        if (str3 != null) {
            return str2.replace(c, str3);
        }
        if (!this.k) {
            c(str);
        }
        try {
            String b = b(c);
            this.a.put(c, b);
            return str2.replace(c, b);
        } catch (Exception e) {
            throw new ParsingException("Could not run throttling parameter deobfuscation JavaScript function", e);
        }
    }

    public boolean k() {
        if (this.g.get() > 0) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if (this.g.get() >= 5) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        if (this.c != null && this.d != null && this.k) {
            return true;
        }
        return false;
    }

    public final void n() {
        if (m()) {
            this.b = null;
        }
    }
}
