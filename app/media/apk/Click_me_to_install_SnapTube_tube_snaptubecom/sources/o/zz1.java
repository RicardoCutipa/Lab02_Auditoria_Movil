package o;

import android.text.TextUtils;
import com.bykv.vk.openvk.EW.EW.NP.NP.Zd;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
/* loaded from: classes.dex */
public class zz1 {
    public static final boolean c = vi9.e();
    public HashMap a;
    public b b;

    /* loaded from: classes.dex */
    public class b extends Thread {
        public final Queue c = new ArrayBlockingQueue(10);
        public Queue a = new LinkedBlockingQueue();
        public boolean b = true;
        public Queue d = new LinkedBlockingQueue();

        /* loaded from: classes.dex */
        public class a {
            public int a;
            public String b;
            public String[] c;
            public int d;
            public String e;
            public com.bykv.vk.openvk.EW.EW.EW.lc.lc f;

            public a() {
            }
        }

        public b() {
        }

        public final a a(int i, com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
            this.c.size();
            a aVar = (a) this.c.poll();
            if (aVar == null) {
                aVar = new a();
            }
            aVar.a = i;
            aVar.f = lcVar;
            return aVar;
        }

        public final void b() {
            while (true) {
                a aVar = (a) this.d.poll();
                if (aVar != null) {
                    aVar.b = aVar.f.dms();
                    aVar.c = new String[]{aVar.f.dms()};
                    int EW = aVar.f.EW();
                    if (EW <= 0) {
                        EW = aVar.f.lc();
                    }
                    aVar.d = EW;
                    aVar.e = aVar.f.Wd();
                    if (!TextUtils.isEmpty(aVar.f.Wd())) {
                        aVar.b = aVar.f.Wd();
                    }
                    aVar.f = null;
                    f(aVar);
                } else {
                    return;
                }
            }
        }

        public void c(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
            e(a(0, lcVar));
        }

        public final void d(a aVar) {
            aVar.c = null;
            aVar.b = null;
            aVar.a = -1;
            aVar.f = null;
            this.c.offer(aVar);
        }

        public final synchronized void e(a aVar) {
            this.d.add(aVar);
            notify();
        }

        public final void f(a aVar) {
            if (aVar == null) {
                return;
            }
            this.a.offer(aVar);
            notify();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String[] strArr;
            while (this.b) {
                synchronized (this) {
                    try {
                        if (!this.d.isEmpty()) {
                            b();
                        }
                        while (!this.a.isEmpty()) {
                            a aVar = (a) this.a.poll();
                            if (aVar != null) {
                                int i = aVar.a;
                                if (i != 0) {
                                    if (i != 1) {
                                        if (i != 2) {
                                            if (i != 3) {
                                                if (i == 4) {
                                                    Zd.o().n();
                                                    this.b = false;
                                                }
                                            } else {
                                                Zd.o().n();
                                                tj9.h();
                                                if (tj9.e() != null) {
                                                    tj9.e().g();
                                                }
                                            }
                                        } else {
                                            Zd.o().n();
                                        }
                                    } else {
                                        Zd.o().e(aVar.b);
                                    }
                                } else {
                                    String[] strArr2 = aVar.c;
                                    if (strArr2 != null && strArr2.length > 0) {
                                        ArrayList arrayList = new ArrayList();
                                        for (String str : aVar.c) {
                                            if (c02.r(str)) {
                                                arrayList.add(str);
                                            }
                                        }
                                        Zd.o().j(false, !TextUtils.isEmpty(aVar.e), aVar.d, aVar.b, (String[]) arrayList.toArray(new String[arrayList.size()]));
                                    }
                                }
                                d(aVar);
                            }
                        }
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public static final zz1 a = new zz1();
    }

    public static zz1 a() {
        return c.a;
    }

    public static ri9 e() {
        File file = new File(bj9.a().getCacheDir(), "proxy_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            ri9 ri9Var = new ri9(file);
            try {
                ri9Var.h(104857600L);
                return ri9Var;
            } catch (IOException unused) {
                return ri9Var;
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    public boolean b(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        if (d()) {
            this.b.c(lcVar);
            return true;
        }
        return false;
    }

    public String c(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        String dms;
        if (lcVar == null) {
            return null;
        }
        boolean z = !TextUtils.isEmpty(lcVar.Wd());
        if (z) {
            dms = lcVar.Wd();
        } else {
            dms = lcVar.dms();
        }
        return com.bykv.vk.openvk.EW.EW.NP.NP.c.c().d(false, z, dms, lcVar.dms());
    }

    public boolean d() {
        if (this.b != null) {
            return true;
        }
        ri9 e = e();
        if (e == null) {
            return false;
        }
        tj9.d(true);
        tj9.f(true);
        tj9.b(1);
        com.bykv.vk.openvk.EW.EW.NP.NP.c.c().m();
        try {
            this.b = new b();
            this.b.start();
            tj9.c(e, bj9.a());
            Zd.o();
            Zd.o().d(10485759);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public zz1() {
        this.a = new HashMap();
        d();
    }
}
