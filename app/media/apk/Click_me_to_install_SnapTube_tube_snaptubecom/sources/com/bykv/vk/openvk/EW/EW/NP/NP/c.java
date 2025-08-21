package com.bykv.vk.openvk.EW.EW.NP.NP;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import com.bykv.vk.openvk.EW.EW.NP.NP.d;
import com.bytedance.sdk.component.dZO.bTk;
import com.bytedance.sdk.component.dZO.oIF;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import o.c02;
import o.g05;
import o.l;
import o.ri9;
import o.si9;
import o.tj9;
import o.yi9;
/* loaded from: classes.dex */
public class c {
    public static volatile c j;
    public volatile ServerSocket a;
    public volatile int b;
    public final AtomicInteger c = new AtomicInteger(0);
    public volatile si9 d;
    public volatile ri9 e;
    public final SparseArray f;
    public final d.e g;
    public final Runnable h;
    public final AtomicBoolean i;

    /* loaded from: classes.dex */
    public class a implements d.e {
        public a() {
        }

        @Override // com.bykv.vk.openvk.EW.EW.NP.NP.d.e
        public void a(d dVar) {
            if (tj9.c) {
                Log.d("ProxyServer", "afterExecute, ProxyTask: ".concat(String.valueOf(dVar)));
            }
            int f = dVar.f();
            synchronized (c.this.f) {
                try {
                    Set set = (Set) c.this.f.get(f);
                    if (set != null) {
                        set.remove(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.bykv.vk.openvk.EW.EW.NP.NP.d.e
        public void b(d dVar) {
            synchronized (c.this.f) {
                try {
                    Set set = (Set) c.this.f.get(dVar.f());
                    if (set != null) {
                        set.add(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* loaded from: classes.dex */
        public class a extends com.bytedance.sdk.component.dZO.dZO {
            public final /* synthetic */ d a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, int i, d dVar) {
                super(str, i);
                this.a = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.run();
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int i = 0;
                c.this.a = new ServerSocket(0, 50, InetAddress.getByName(c.this.y()));
                c cVar = c.this;
                cVar.b = cVar.a.getLocalPort();
                if (c.this.b == -1) {
                    c.f("socket not bound", "");
                    c.this.u();
                    return;
                }
                l.a(c.this.y(), c.this.b);
                if (c.this.w()) {
                    AtomicInteger unused = c.this.c;
                    if (c.this.c.compareAndSet(0, 1)) {
                        AtomicInteger unused2 = c.this.c;
                        ri9 ri9Var = tj9.a;
                        while (c.this.c.get() == 1) {
                            try {
                                try {
                                    Socket accept = c.this.a.accept();
                                    si9 si9Var = c.this.d;
                                    if (si9Var != null) {
                                        bTk.lc().execute(new a("ProxyTask", 10, new d.c().c(si9Var).b(accept).a(c.this.g).d()));
                                    } else {
                                        c02.q(accept);
                                    }
                                } catch (IOException e) {
                                    c.f("accept error", Log.getStackTraceString(e));
                                    i++;
                                    if (i > 3) {
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                String stackTraceString = Log.getStackTraceString(th);
                                Log.e("ProxyServer", "proxy server crashed!  ".concat(String.valueOf(stackTraceString)));
                                c.f("error", stackTraceString);
                            }
                        }
                        ri9 ri9Var2 = tj9.a;
                        c.this.u();
                    }
                }
            } catch (IOException e2) {
                if (tj9.c) {
                    Log.e("ProxyServer", "create ServerSocket error!  " + Log.getStackTraceString(e2));
                }
                c.f("create ServerSocket error", Log.getStackTraceString(e2));
                c.this.u();
            }
        }
    }

    /* renamed from: com.bykv.vk.openvk.EW.EW.NP.NP.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class CallableC0076c implements Callable {
        public final String a;
        public final int b;

        public CallableC0076c(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            Socket socket;
            Throwable th;
            try {
                socket = new Socket(this.a, this.b);
                try {
                    socket.setSoTimeout(2000);
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write("Ping\n".getBytes(c02.b));
                    outputStream.flush();
                    if ("OK".equals(new BufferedReader(new InputStreamReader(socket.getInputStream())).readLine())) {
                        return Boolean.TRUE;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.getMessage();
                        c.f("ping error", Log.getStackTraceString(th));
                        return Boolean.FALSE;
                    } finally {
                        c02.q(socket);
                    }
                }
            } catch (Throwable th3) {
                socket = null;
                th = th3;
            }
            return Boolean.FALSE;
        }
    }

    public c() {
        SparseArray sparseArray = new SparseArray(2);
        this.f = sparseArray;
        this.g = new a();
        this.h = new b();
        this.i = new AtomicBoolean();
        sparseArray.put(0, new HashSet());
        sparseArray.put(1, new HashSet());
    }

    public static c c() {
        if (j == null) {
            synchronized (c.class) {
                try {
                    if (j == null) {
                        j = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return j;
    }

    public static /* synthetic */ void f(String str, String str2) {
    }

    public String d(boolean z, boolean z2, String str, String... strArr) {
        String a2;
        String str2;
        ri9 ri9Var = null;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return strArr[0];
        }
        if (this.d == null) {
            return strArr[0];
        }
        if (!z) {
            ri9Var = this.e;
        }
        if (ri9Var == null) {
            return strArr[0];
        }
        if (this.c.get() != 1) {
            return strArr[0];
        }
        List j2 = c02.j(strArr);
        if (j2 == null) {
            return strArr[0];
        }
        if (z2) {
            a2 = str;
        } else {
            a2 = g05.a(str);
        }
        String b2 = seu.b(str, a2, j2);
        if (b2 == null) {
            return strArr[0];
        }
        if (z) {
            str2 = Format.DOWNLOAD_HTTPS + y() + ":" + this.b + "?f=1&" + b2;
        } else {
            str2 = Format.DOWNLOAD_HTTPS + y() + ":" + this.b + "?" + b2;
        }
        return str2.replaceFirst("s", "");
    }

    public void g(ri9 ri9Var) {
        this.e = ri9Var;
    }

    public void h(si9 si9Var) {
        this.d = si9Var;
    }

    public boolean i(int i, String str) {
        if (str == null) {
            return false;
        }
        synchronized (this.f) {
            Set<d> set = (Set) this.f.get(i);
            if (set != null) {
                for (d dVar : set) {
                    if (dVar != null && str.equals(dVar.g)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public yi9 k() {
        return null;
    }

    public void m() {
        if (this.i.compareAndSet(false, true)) {
            new Thread(this.h).start();
        }
    }

    public final void n() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f) {
            try {
                int size = this.f.size();
                for (int i = 0; i < size; i++) {
                    SparseArray sparseArray = this.f;
                    Set set = (Set) sparseArray.get(sparseArray.keyAt(i));
                    if (set != null) {
                        arrayList.addAll(set);
                        set.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((d) it2.next()).b();
        }
    }

    public final void q() {
        Socket socket = null;
        try {
            socket = this.a.accept();
            socket.setSoTimeout(2000);
            if ("Ping".equals(new BufferedReader(new InputStreamReader(socket.getInputStream())).readLine())) {
                OutputStream outputStream = socket.getOutputStream();
                outputStream.write("OK\n".getBytes(c02.b));
                outputStream.flush();
            }
        } catch (IOException e) {
            Log.getStackTraceString(e);
        } finally {
            c02.q(socket);
        }
    }

    public yi9 r() {
        return null;
    }

    public final void u() {
        if (this.c.compareAndSet(1, 2) || this.c.compareAndSet(0, 2)) {
            c02.p(this.a);
            n();
        }
    }

    public final boolean w() {
        oIF oif = new oIF(new CallableC0076c(y(), this.b), 5, 1);
        bTk.lc().submit(oif);
        q();
        try {
            if (!((Boolean) oif.get()).booleanValue()) {
                Log.e("ProxyServer", "Ping error");
                u();
                return false;
            }
            ri9 ri9Var = tj9.a;
            return true;
        } catch (Throwable th) {
            Log.getStackTraceString(th);
            u();
            return false;
        }
    }

    public final String y() {
        return new String(Base64.decode("MTI3LjAuMC4x".getBytes(), 0));
    }
}
