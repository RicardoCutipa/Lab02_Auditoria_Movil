package com.wandoujia.download.rpc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.LongSparseArray;
import com.snaptube.premium.configs.Config;
import com.snaptube.taskManager.task.TaskTrace;
import com.snaptube.util.DeviceUtil;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.download.listener.NetworkStatusStub;
import com.wandoujia.download.rpc.DownloadConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import o.cg0;
import o.fq1;
import o.it1;
import o.jg4;
import o.nm3;
import o.vd7;
import o.vr1;
import o.vu;
/* loaded from: classes4.dex */
public class d {
    public static final int n;
    public final it1 a;
    public final jg4 b;
    public final NetworkStatusStub c;
    public final vd7 d;
    public final LongSparseArray e = new LongSparseArray();
    public final Context f;
    public final cg0 g;
    public final ExecutorService h;
    public final vu i;
    public final com.wandoujia.download.rpc.b j;
    public final SharedPreferences.OnSharedPreferenceChangeListener k;
    public final Set l;
    public final fq1 m;

    /* loaded from: classes4.dex */
    public class a implements SharedPreferences.OnSharedPreferenceChangeListener {
        public a() {
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (TextUtils.equals(str, "wifi_download_thread") || TextUtils.equals(str, "data_download_thread")) {
                int max = Math.max(Config.x2(), Config.u());
                d.this.g.h(max);
                d.this.i.o(max);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements fq1 {
        public b() {
        }

        @Override // o.fq1
        public void a(long j) {
            synchronized (d.this.e) {
                d.this.e.remove(j);
            }
        }
    }

    static {
        int i;
        if (DeviceUtil.f()) {
            i = Config.G();
        } else {
            i = 2;
        }
        n = i;
    }

    public d(Context context, it1 it1Var, jg4 jg4Var, NetworkStatusStub networkStatusStub, vd7 vd7Var) {
        int i = n;
        cg0 cg0Var = new cg0(i, 10000L, "Download visible");
        this.g = cg0Var;
        this.h = new cg0(2, 10000L, "Download Invisible");
        vu vuVar = new vu("download-queue", i);
        this.i = vuVar;
        a aVar = new a();
        this.k = aVar;
        this.l = new HashSet();
        this.m = new b();
        this.f = context;
        this.a = it1Var;
        this.b = jg4Var;
        this.c = networkStatusStub;
        this.d = vd7Var;
        int max = Math.max(Config.x2(), Config.u());
        cg0Var.h(max);
        vuVar.o(max);
        this.j = com.wandoujia.download.rpc.b.e(context);
        Config.c0().registerOnSharedPreferenceChangeListener(aVar);
    }

    public static void h(h hVar, String str) {
        if (hVar == null) {
            ProductionEnv.debugLog("download-task", "downloadInfo is null. " + str);
            return;
        }
        ProductionEnv.debugLog("download-task", str + ", id=" + hVar.a + ", identity=" + hVar.h + ", title=" + hVar.d + ", path=" + hVar.m + ", status=" + hVar.d());
    }

    public final h d(InnerDownloadRequest innerDownloadRequest) {
        h hVar = new h();
        hVar.h = innerDownloadRequest.c;
        return hVar;
    }

    public synchronized boolean e(long j) {
        f fVar;
        synchronized (this.e) {
            fVar = (f) this.e.get(j);
        }
        if (fVar != null) {
            return fVar.B();
        }
        h b2 = this.j.b(j);
        if (b2 == null) {
            return false;
        }
        if (!this.j.f(j)) {
            return false;
        }
        h clone = b2.clone();
        if (clone.d() == 196 || clone.d() == 197 || clone.d() == 193) {
            b2.f(299);
            vr1.b().f(b2);
        }
        clone.f(300);
        vr1.b().f(clone);
        return true;
    }

    public final f f(long j, String str, String str2) {
        h b2 = this.j.b(j);
        if (b2 == null) {
            ProductionEnv.errorLog("DownloadClient", "There is no download info found.");
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            b2.b = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            b2.i = str2;
        }
        return g(b2);
    }

    public final f g(h hVar) {
        ExecutorService executorService;
        if (hVar.p) {
            executorService = this.g;
        } else {
            executorService = this.h;
        }
        f fVar = new f(this.f, hVar, this.m, executorService, this.i, this.a, this.b, this.j, this.c, this.d);
        Map map = hVar.K;
        if (map != null) {
            fVar.d0(map);
        }
        synchronized (this.e) {
            this.e.put(hVar.a, fVar);
        }
        return fVar;
    }

    public h i(long j) {
        return this.j.b(j);
    }

    public h j(String str) {
        return this.j.c(str);
    }

    public List k(InnerDownloadFilter innerDownloadFilter) {
        return this.j.d(innerDownloadFilter, 0, 0, null, true);
    }

    public boolean l(long j) {
        return m(j, DownloadConstants.PauseReason.PAUSE_BY_APP);
    }

    public final boolean m(long j, DownloadConstants.PauseReason pauseReason) {
        f fVar;
        synchronized (this.e) {
            fVar = (f) this.e.get(j);
        }
        if (fVar == null) {
            return false;
        }
        return fVar.Y(pauseReason);
    }

    public boolean n(long j, String str, String str2) {
        synchronized (this.e) {
            try {
                if (this.e.get(j) != null) {
                    return true;
                }
                f f = f(j, str, str2);
                if (f == null) {
                    return false;
                }
                return f.a0();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean o(InnerDownloadFilter innerDownloadFilter) {
        List<h> d = this.j.d(innerDownloadFilter, 0, 0, null, true);
        ArrayList<f> arrayList = new ArrayList();
        synchronized (this.e) {
            try {
                for (h hVar : d) {
                    if (this.e.get(hVar.a) != null) {
                        ProductionEnv.w("DownloadClient", "Cannot resume running tasks.");
                    } else {
                        arrayList.add(g(hVar));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            boolean z = true;
            for (f fVar : arrayList) {
                if (!fVar.a0() || !z) {
                    z = false;
                }
            }
            return z;
        }
    }

    public boolean p(long j, String str) {
        synchronized (this.e) {
            try {
                if (this.e.get(j) != null) {
                    return false;
                }
                f f = f(j, null, null);
                if (f == null) {
                    return false;
                }
                return f.b0(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q(nm3 nm3Var) {
        vr1.b().g(nm3Var);
    }

    public h r(InnerDownloadRequest innerDownloadRequest) {
        String str;
        if (!TextUtils.isEmpty(innerDownloadRequest.c)) {
            str = innerDownloadRequest.c;
        } else {
            str = innerDownloadRequest.a;
        }
        try {
            synchronized (this.l) {
                while (!this.l.add(str)) {
                    try {
                        this.l.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            h c = this.j.c(str);
            if (c != null) {
                if (c.d() != 189) {
                    if (c.d() != 191) {
                        if (c.d() != 192) {
                            if (c.d() != 193) {
                                if (c.d() != 196) {
                                    if (c.d() == 197) {
                                    }
                                }
                            }
                        }
                    }
                }
                boolean z = c.p;
                boolean z2 = innerDownloadRequest.r;
                if (z != z2 && (z2 || !z)) {
                    h(c, "ERROR! DownloadInfo already existed! Cancel existing invisible task.");
                    e(c.a);
                }
                h(c, "ERROR! DownloadInfo already existed! Returning empty DownloadInfo.");
                TaskTrace.log(innerDownloadRequest.a, "ERROR! DownloadInfo already existed! Returning empty DownloadInfo.");
                h d = d(innerDownloadRequest);
                synchronized (this.l) {
                    this.l.remove(str);
                    this.l.notifyAll();
                }
                return d;
            }
            h a2 = this.j.a(innerDownloadRequest);
            h(a2, "downloadInfo added into DB.");
            synchronized (this.l) {
                this.l.remove(str);
                this.l.notifyAll();
            }
            if (a2 != null) {
                h clone = a2.clone();
                vr1.b().f(clone);
                g(a2).e0();
                return clone;
            }
            h(null, "ERROR! DownloadInfo already existed! Returning empty DownloadInfo.");
            TaskTrace.log(innerDownloadRequest.a, "ERROR! DownloadInfo already existed! Returning empty DownloadInfo.", "pos-2");
            return d(innerDownloadRequest);
        } catch (Throwable th) {
            synchronized (this.l) {
                this.l.remove(str);
                this.l.notifyAll();
                throw th;
            }
        }
    }
}
