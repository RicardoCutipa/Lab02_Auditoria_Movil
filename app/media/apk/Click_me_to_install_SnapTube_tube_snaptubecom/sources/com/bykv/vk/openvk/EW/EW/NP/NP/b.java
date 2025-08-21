package com.bykv.vk.openvk.EW.EW.NP.NP;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.EW.EW.NP.NP.dZO;
import com.bykv.vk.openvk.EW.EW.NP.NP.e;
import com.bykv.vk.openvk.EW.EW.NP.NP.lc.NP;
import com.bykv.vk.openvk.EW.EW.NP.NP.lc.lc;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.List;
import o.si9;
import o.xz1;
/* loaded from: classes.dex */
public class b extends com.bykv.vk.openvk.EW.EW.NP.NP.a {

    /* renamed from: o  reason: collision with root package name */
    public final int f81o;
    public final InterfaceC0075b p;
    public final Object q;
    public final Object r;
    public volatile dZO.EW s;
    public volatile NP t;

    /* loaded from: classes.dex */
    public static final class a {
        public String a;
        public String b;
        public e c;
        public xz1 d;
        public si9 e;
        public List f;
        public int g;
        public seu h;
        public InterfaceC0075b i;
        public Object j;

        public a a(int i) {
            this.g = i;
            return this;
        }

        public a b(InterfaceC0075b interfaceC0075b) {
            this.i = interfaceC0075b;
            return this;
        }

        public a c(seu seuVar) {
            this.h = seuVar;
            return this;
        }

        public a d(e eVar) {
            if (eVar != null) {
                this.c = eVar;
                return this;
            }
            throw new IllegalArgumentException("urls is empty");
        }

        public a e(Object obj) {
            this.j = obj;
            return this;
        }

        public a f(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.a = str;
                return this;
            }
            throw new IllegalArgumentException("rawKey == null");
        }

        public a g(List list) {
            this.f = list;
            return this;
        }

        public a h(xz1 xz1Var) {
            if (xz1Var != null) {
                this.d = xz1Var;
                return this;
            }
            throw new IllegalArgumentException("cache == null");
        }

        public a i(si9 si9Var) {
            if (si9Var != null) {
                this.e = si9Var;
                return this;
            }
            throw new IllegalArgumentException("db == null");
        }

        public b j() {
            if (this.d != null && this.e != null && !TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.b) && this.c != null) {
                return new b(this);
            }
            throw new IllegalArgumentException();
        }

        public a k(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.b = str;
                return this;
            }
            throw new IllegalArgumentException("key == null");
        }
    }

    /* renamed from: com.bykv.vk.openvk.EW.EW.NP.NP.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0075b {
        void a(b bVar);
    }

    public b(a aVar) {
        super(aVar.d, aVar.e);
        this.f81o = aVar.g;
        this.p = aVar.i;
        this.q = this;
        this.f = aVar.a;
        this.g = aVar.b;
        this.e = aVar.f;
        this.i = aVar.c;
        this.h = aVar.h;
        this.r = aVar.j;
    }

    public final boolean j() {
        while (this.i.a()) {
            h();
            e.a b = this.i.b();
            try {
                k(b);
                return true;
            } catch (dZO.EW e) {
                this.s = e;
                i();
                return false;
            } catch (NP e2) {
                this.t = e2;
                return false;
            } catch (lc unused) {
                b.a();
                i();
            } catch (IOException e3) {
                if (e3 instanceof SocketTimeoutException) {
                    b.b();
                }
                if (!d()) {
                    i();
                }
            } catch (Throwable unused2) {
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x017c, code lost:
        r13 = o.tj9.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017e, code lost:
        if (r13 == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0180, code lost:
        android.util.Log.w("TAG_PROXY_DownloadTask", "download, more data received, currentCacheFileSize: " + r5 + ", max: " + r12.f81o);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x019d, code lost:
        o.c02.m(r6.f());
        r4.b();
        b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01aa, code lost:
        if (r13 == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ac, code lost:
        android.util.Log.w("TAG_PROXY_DownloadTask", "cancel call");
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b3, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b8, code lost:
        g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bd, code lost:
        if (o.tj9.c == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01bf, code lost:
        android.util.Log.i("TAG_PROXY_DownloadTask", "download succeed, no need to cancel call");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01cb, code lost:
        o.c02.m(r6.f());
        r4.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d5, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(com.bykv.vk.openvk.EW.EW.NP.NP.e.a r13) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.EW.EW.NP.NP.b.k(com.bykv.vk.openvk.EW.EW.NP.NP.e$a):void");
    }

    public dZO.EW l() {
        return this.s;
    }

    public NP m() {
        return this.t;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.a(this.g);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            j();
        } catch (Throwable unused) {
        }
        this.d.set(SystemClock.elapsedRealtime() - elapsedRealtime);
        this.a.b(this.g);
        InterfaceC0075b interfaceC0075b = this.p;
        if (interfaceC0075b != null) {
            interfaceC0075b.a(this);
        }
    }
}
