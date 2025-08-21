package com.bykv.vk.openvk.EW.EW.NP.NP;

import android.util.Log;
import androidx.fragment.app.FragmentTransaction;
import com.bykv.vk.openvk.EW.EW.NP.NP.b;
import com.bykv.vk.openvk.EW.EW.NP.NP.dZO;
import com.bykv.vk.openvk.EW.EW.NP.NP.e;
import com.bykv.vk.openvk.EW.EW.NP.NP.lc.EW;
import com.bykv.vk.openvk.EW.EW.NP.NP.lc.NP;
import com.bykv.vk.openvk.EW.EW.NP.NP.lc.lc;
import com.bykv.vk.openvk.EW.EW.NP.NP.seu;
import com.bytedance.sdk.component.dZO.bTk;
import com.bytedance.sdk.component.dZO.oIF;
import com.google.firebase.perf.FirebasePerformance;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import o.a02;
import o.c02;
import o.ri9;
import o.si9;
import o.tj9;
import o.xz1;
import o.yz1;
/* loaded from: classes.dex */
public class d extends com.bykv.vk.openvk.EW.EW.NP.NP.a {

    /* renamed from: o  reason: collision with root package name */
    public final Socket f82o;
    public final e p;
    public final Zd q;
    public volatile com.bykv.vk.openvk.EW.EW.NP.NP.b r;
    public volatile boolean s;

    /* loaded from: classes.dex */
    public class a implements b.InterfaceC0075b {
        public a() {
        }

        @Override // com.bykv.vk.openvk.EW.EW.NP.NP.b.InterfaceC0075b
        public void a(com.bykv.vk.openvk.EW.EW.NP.NP.b bVar) {
            d.this.c.addAndGet(bVar.c.get());
            d.this.d.addAndGet(bVar.d.get());
            synchronized (bVar.q) {
                bVar.q.notifyAll();
            }
            if (bVar.e()) {
                d.this.q.h(d.this.i(), null);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends com.bytedance.sdk.component.dZO.dZO {
        public final /* synthetic */ oIF a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, oIF oif) {
            super(str);
            this.a = oif;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        public xz1 a;
        public si9 b;
        public Socket c;
        public e d;

        public c a(e eVar) {
            this.d = eVar;
            return this;
        }

        public c b(Socket socket) {
            if (socket != null) {
                this.c = socket;
                return this;
            }
            throw new IllegalArgumentException("socket == null");
        }

        public c c(si9 si9Var) {
            if (si9Var != null) {
                this.b = si9Var;
                return this;
            }
            throw new IllegalArgumentException("db == null");
        }

        public d d() {
            if (this.b != null && this.c != null) {
                return new d(this);
            }
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: com.bykv.vk.openvk.EW.EW.NP.NP.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0077d {
        public final OutputStream a;
        public int b;
        public boolean c;

        public C0077d(OutputStream outputStream, int i) {
            this.a = outputStream;
            this.b = i;
        }

        public void a(byte[] bArr, int i, int i2) {
            if (!this.c) {
                try {
                    this.a.write(bArr, i, i2);
                    this.c = true;
                } catch (IOException e) {
                    throw new com.bykv.vk.openvk.EW.EW.NP.NP.lc.Zd(e);
                }
            }
        }

        public boolean b() {
            return this.c;
        }

        public int c() {
            return this.b;
        }

        public void d(byte[] bArr, int i, int i2) {
            try {
                this.a.write(bArr, i, i2);
                this.b += i2;
            } catch (IOException e) {
                throw new com.bykv.vk.openvk.EW.EW.NP.NP.lc.Zd(e);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a(d dVar);

        void b(d dVar);
    }

    public d(c cVar) {
        super(cVar.a, cVar.b);
        this.s = true;
        this.f82o = cVar.c;
        this.p = cVar.d;
        this.q = Zd.o();
    }

    @Override // com.bykv.vk.openvk.EW.EW.NP.NP.a
    public void b() {
        super.b();
        s();
    }

    public final void k(C0077d c0077d, e.a aVar) {
        if (FirebasePerformance.HttpMethod.HEAD.equalsIgnoreCase(this.h.a.a)) {
            o(c0077d, aVar);
        } else {
            r(c0077d, aVar);
        }
    }

    public final void l(yz1 yz1Var, File file, C0077d c0077d, e.a aVar) {
        oIF oif;
        dZO dzo;
        int i;
        com.bykv.vk.openvk.EW.EW.NP.NP.b bVar;
        if (!c0077d.b()) {
            byte[] n = n(yz1Var, c0077d, aVar);
            h();
            if (n == null) {
                return;
            }
            c0077d.a(n, 0, n.length);
        }
        dZO dzo2 = null;
        if (yz1Var == null && (yz1Var = this.b.c(this.g, this.h.c.a)) == null) {
            if (tj9.c) {
                Log.e("TAG_PROXY_ProxyTask", "failed to get video header info from db");
            }
            n(null, c0077d, aVar);
            yz1Var = this.b.c(this.g, this.h.c.a);
            if (yz1Var == null) {
                throw new lc("failed to get header, rawKey: " + this.f + ", url: " + aVar);
            }
        }
        if (file.length() < yz1Var.c && ((bVar = this.r) == null || bVar.d() || bVar.e())) {
            com.bykv.vk.openvk.EW.EW.NP.NP.b j = new b.a().h(this.a).i(this.b).f(this.f).k(this.g).d(new com.bykv.vk.openvk.EW.EW.NP.NP.e(aVar.a)).g(this.e).c(this.h).b(new a()).j();
            this.r = j;
            oif = new oIF(j, null, 10, 1);
            bTk.NP(new b("processCacheNetWorkConcurrent", oif));
            if (tj9.c) {
                Log.e("TAG_PROXY_ProxyTask", "fire download in process cache task");
            }
        } else {
            oif = null;
        }
        byte[] bArr = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
        try {
            dzo = new dZO(file, CampaignEx.JSON_KEY_AD_R);
        } catch (Throwable th) {
            th = th;
        }
        try {
            dzo.c(c0077d.c());
            if (this.h.c.e > 0) {
                i = Math.min(yz1Var.c, this.h.c.e);
            } else {
                i = yz1Var.c;
            }
            while (c0077d.c() < i) {
                h();
                int a2 = dzo.a(bArr);
                if (a2 <= 0) {
                    com.bykv.vk.openvk.EW.EW.NP.NP.b bVar2 = this.r;
                    if (bVar2 != null) {
                        NP m = bVar2.m();
                        if (m == null) {
                            dZO.EW l = bVar2.l();
                            if (l != null) {
                                throw l;
                            }
                        } else {
                            throw m;
                        }
                    }
                    if (bVar2 != null && !bVar2.d() && !bVar2.e()) {
                        h();
                        synchronized (bVar2.q) {
                            try {
                                bVar2.q.wait(1000L);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                    if (tj9.c) {
                        Log.e("TAG_PROXY_ProxyTask", "download task has finished!!!");
                    }
                    throw new lc("illegal state download task has finished, rawKey: " + this.f + ", url: " + aVar);
                }
                c0077d.d(bArr, 0, a2);
                h();
            }
            if (tj9.c) {
                Log.i("TAG_PROXY_ProxyTask", "read cache file complete: " + c0077d.c() + ", " + i);
            }
            g();
            dzo.b();
            if (oif != null) {
                try {
                    oif.get();
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            dzo2 = dzo;
            if (dzo2 != null) {
                dzo2.b();
            }
            if (oif != null) {
                try {
                    oif.get();
                } catch (Throwable unused3) {
                }
            }
            throw th;
        }
    }

    public final boolean m(C0077d c0077d) {
        while (this.i.a()) {
            h();
            e.a b2 = this.i.b();
            try {
                k(c0077d, b2);
                return true;
            } catch (dZO.EW e2) {
                if (tj9.c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
                }
                this.s = false;
                i();
            } catch (NP e3) {
                if (tj9.c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e3));
                }
                return false;
            } catch (com.bykv.vk.openvk.EW.EW.NP.NP.lc.Zd e4) {
                if (tj9.c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e4));
                }
                return true;
            } catch (lc unused) {
                b2.a();
                i();
            } catch (IOException e5) {
                if (e5 instanceof SocketTimeoutException) {
                    b2.b();
                }
                if (d()) {
                    if (tj9.c) {
                        if ("Canceled".equalsIgnoreCase(e5.getMessage())) {
                            Log.w("TAG_PROXY_ProxyTask", "okhttp call canceled");
                        } else {
                            Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e5));
                        }
                    }
                } else {
                    i();
                }
            } catch (Exception e6) {
                if (tj9.c) {
                    Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e6));
                }
            }
        }
        return false;
    }

    public final byte[] n(yz1 yz1Var, C0077d c0077d, e.a aVar) {
        if (yz1Var != null) {
            if (tj9.c) {
                Log.i("TAG_PROXY_ProxyTask", "get header from db");
            }
            return c02.e(yz1Var, c0077d.c()).getBytes(c02.b);
        }
        a02 a2 = a(aVar, 0, -1, FirebasePerformance.HttpMethod.HEAD);
        if (a2 == null) {
            return null;
        }
        try {
            String g = c02.g(a2, false, false);
            if (g == null) {
                yz1 k = c02.k(a2, this.b, this.g, this.h.c.a);
                if (tj9.c) {
                    Log.w("TAG_PROXY_ProxyTask", "get header from network");
                }
                byte[] bytes = c02.e(k, c0077d.c()).getBytes(c02.b);
                c02.m(a2.f());
                return bytes;
            }
            throw new lc(g + ", rawKey: " + this.f + ", url: " + aVar);
        } catch (Throwable th) {
            c02.m(a2.f());
            throw th;
        }
    }

    public final void o(C0077d c0077d, e.a aVar) {
        byte[] n = n(this.b.c(this.g, this.h.c.a), c0077d, aVar);
        if (n == null) {
            return;
        }
        c0077d.a(n, 0, n.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(com.bykv.vk.openvk.EW.EW.NP.NP.d.C0077d r13, com.bykv.vk.openvk.EW.EW.NP.NP.e.a r14) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.EW.EW.NP.NP.d.p(com.bykv.vk.openvk.EW.EW.NP.NP.d$d, com.bykv.vk.openvk.EW.EW.NP.NP.e$a):void");
    }

    public final C0077d q() {
        ri9 ri9Var;
        try {
            this.h = seu.a(this.f82o.getInputStream());
            OutputStream outputStream = this.f82o.getOutputStream();
            if (this.h.c.a == 1) {
                ri9 ri9Var2 = tj9.a;
                ri9Var = null;
            } else {
                ri9Var = tj9.a;
            }
            if (ri9Var == null) {
                if (tj9.c) {
                    Log.e("TAG_PROXY_ProxyTask", "cache is null");
                }
                return null;
            }
            this.a = ri9Var;
            this.f = this.h.c.b;
            this.g = this.h.c.c;
            this.i = new com.bykv.vk.openvk.EW.EW.NP.NP.e(this.h.c.g);
            this.e = this.h.b;
            if (tj9.c) {
                Log.i("TAG_PROXY_ProxyTask", "request from MediaPlayer:    " + this.h.toString());
            }
            return new C0077d(outputStream, this.h.c.d);
        } catch (seu.Zd e2) {
            c02.q(this.f82o);
            if (tj9.c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
            }
            if (this.a != null) {
                i();
            }
            return null;
        } catch (IOException e3) {
            c02.q(this.f82o);
            if (tj9.c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e3));
            }
            if (this.a != null) {
                i();
            }
            return null;
        }
    }

    public final void r(C0077d c0077d, e.a aVar) {
        if (this.s) {
            File d = this.a.d(this.g);
            long length = d.length();
            yz1 c2 = this.b.c(this.g, this.h.c.a);
            int c3 = c0077d.c();
            if (length > c0077d.c()) {
                if (tj9.c) {
                    Log.i("TAG_PROXY_ProxyTask", "cache hit, remainSize: " + (length - c3));
                }
                l(c2, d, c0077d, aVar);
                return;
            }
        } else {
            c0077d.c();
        }
        p(c0077d, aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        yz1 c2;
        C0077d q = q();
        if (q == null) {
            return;
        }
        e eVar = this.p;
        if (eVar != null) {
            eVar.b(this);
        }
        this.a.a(this.g);
        if (tj9.i != 0 && ((c2 = this.b.c(this.g, this.h.c.a)) == null || this.a.d(this.g).length() < c2.c)) {
            this.q.h(i(), this.g);
        }
        try {
            m(q);
        } catch (EW e2) {
            if (tj9.c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
            }
        } catch (Throwable th) {
            if (tj9.c) {
                Log.e("TAG_PROXY_ProxyTask", Log.getStackTraceString(th));
            }
        }
        this.a.b(this.g);
        this.q.h(i(), null);
        b();
        c02.q(this.f82o);
        e eVar2 = this.p;
        if (eVar2 != null) {
            eVar2.a(this);
        }
    }

    public final void s() {
        com.bykv.vk.openvk.EW.EW.NP.NP.b bVar = this.r;
        this.r = null;
        if (bVar != null) {
            bVar.b();
        }
    }
}
