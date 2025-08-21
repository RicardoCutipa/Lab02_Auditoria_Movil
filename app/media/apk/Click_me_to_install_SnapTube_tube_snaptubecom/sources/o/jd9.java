package o;

import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.sdk.component.dZO.EW.EW;
import com.bytedance.sdk.component.dZO.seu;
import com.bytedance.sdk.component.utils.rkJ;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.aj9;
import o.vz1;
/* loaded from: classes.dex */
public class jd9 implements vz1, aj9.a, aj9.b, aj9.c, aj9.d, aj9.e, aj9.f, aj9.g, rkJ.EW {
    private static final SparseIntArray fH = new SparseIntArray();
    private boolean AJB;
    private SurfaceTexture EW;
    private SurfaceHolder NP;
    private int Zd;
    private rkJ dms;
    private boolean fg;
    private volatile boolean jio;
    private ArrayList<Runnable> phC;
    private boolean rkJ;
    private boolean seu;
    private int lc = 0;
    private boolean oA = false;
    private volatile aj9 bTk = null;
    private final boolean oIF = false;
    private boolean dZO = false;
    private volatile int YB = 201;
    private long ypP = -1;
    private boolean Wd = false;
    private long Jjt = 0;
    private long Mw = Long.MIN_VALUE;
    private long PS = 0;
    private long UtC = 0;
    private long du = 0;
    private int Ps = 0;
    private String rHn = MBridgeConstans.ENDCARD_URL_TYPE_PL;
    private final List<WeakReference<vz1.a>> XiW = new CopyOnWriteArrayList();
    private com.bykv.vk.openvk.EW.EW.EW.lc.lc PVN = null;
    private boolean MsH = false;
    private CountDownLatch KW = new CountDownLatch(1);
    private volatile int nY = 200;
    private AtomicBoolean DF = new AtomicBoolean(false);
    private Surface MP = null;
    private final Runnable xW = new n();
    private final o WDI = new o();
    private long Uo = 0;
    private long vWG = 0;
    private boolean uZU = false;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (jd9.this.bTk == null) {
                try {
                    jd9.this.bTk = new a05();
                } catch (Throwable th) {
                    th.getMessage();
                }
                if (jd9.this.bTk != null) {
                    aj9 unused = jd9.this.bTk;
                    jd9.this.rHn = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                    jd9.this.bTk.j(jd9.this);
                    jd9.this.bTk.g(jd9.this);
                    jd9.this.bTk.c(jd9.this);
                    jd9.this.bTk.f(jd9.this);
                    jd9.this.bTk.e(jd9.this);
                    jd9.this.bTk.d(jd9.this);
                    jd9.this.bTk.a(jd9.this);
                    try {
                        jd9.this.bTk.lc(false);
                    } catch (Throwable unused2) {
                    }
                    jd9.this.dZO = false;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (jd9.this.oIF() && jd9.this.bTk != null) {
                try {
                    jd9.this.bTk.oA();
                    for (WeakReference weakReference : jd9.this.XiW) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((vz1.a) weakReference.get()).oA(jd9.this);
                        }
                    }
                    jd9.this.YB = Sdk.SDKError.Reason.AD_ALREADY_FAILED_VALUE;
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (jd9.this.dms != null) {
                jd9.this.dms.sendEmptyMessage(101);
            }
        }
    }

    /* loaded from: classes.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (jd9.this.dms != null) {
                jd9.this.dms.sendEmptyMessage(101);
            }
        }
    }

    /* loaded from: classes.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (jd9.this.dms != null) {
                jd9.this.dms.sendEmptyMessage(104);
            }
        }
    }

    /* loaded from: classes.dex */
    public class f implements Runnable {
        public final /* synthetic */ long a;

        public f(long j) {
            this.a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (jd9.this.dms != null) {
                jd9.this.dms.obtainMessage(106, Long.valueOf(this.a)).sendToTarget();
            }
        }
    }

    /* loaded from: classes.dex */
    public class g implements Runnable {
        public final /* synthetic */ SurfaceTexture a;

        public g(SurfaceTexture surfaceTexture) {
            this.a = surfaceTexture;
        }

        @Override // java.lang.Runnable
        public void run() {
            jd9.this.r();
            if (jd9.this.dms != null) {
                jd9.this.dms.obtainMessage(111, this.a).sendToTarget();
            }
        }
    }

    /* loaded from: classes.dex */
    public class h implements Runnable {
        public final /* synthetic */ SurfaceHolder a;

        public h(SurfaceHolder surfaceHolder) {
            this.a = surfaceHolder;
        }

        @Override // java.lang.Runnable
        public void run() {
            jd9.this.r();
            if (jd9.this.dms != null) {
                jd9.this.dms.obtainMessage(110, this.a).sendToTarget();
            }
        }
    }

    /* loaded from: classes.dex */
    public class i implements Runnable {
        public final /* synthetic */ com.bykv.vk.openvk.EW.EW.EW.lc.lc a;

        public i(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
            this.a = lcVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            jd9.this.r();
            if (jd9.this.dms != null) {
                jd9.this.dms.obtainMessage(107, this.a).sendToTarget();
            }
        }
    }

    /* loaded from: classes.dex */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (jd9.this.dms != null && jd9.this.dms.getLooper() != null) {
                try {
                    EW.EW().EW(jd9.this.dms);
                    jd9.this.dms = null;
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                jd9.this.bTk.oIF();
                jd9.this.YB = Sdk.SDKError.Reason.PLACEMENT_AD_TYPE_MISMATCH_VALUE;
                jd9.this.jio = false;
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class l implements Runnable {
        public final /* synthetic */ boolean a;

        public l(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!jd9.this.dZO() && jd9.this.bTk != null) {
                try {
                    jd9.this.MsH = this.a;
                    jd9.this.bTk.Zd(this.a);
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class m implements Runnable {
        public final /* synthetic */ boolean a;

        public m(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (jd9.this.bTk != null) {
                jd9.this.bTk.EW(this.a);
            }
        }
    }

    /* loaded from: classes.dex */
    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (jd9.this.bTk == null) {
                return;
            }
            long PS = jd9.this.PS();
            if (PS > 0 && Build.VERSION.SDK_INT >= 23 && jd9.this.bTk() && jd9.this.Mw != Long.MIN_VALUE) {
                try {
                    if (jd9.this.Mw == PS) {
                        if (!jd9.this.Wd && jd9.this.PS >= 400) {
                            jd9.this.g(701, 800);
                            jd9.this.Wd = true;
                        }
                        jd9.this.PS += jd9.this.nY;
                    } else {
                        if (jd9.this.Wd) {
                            jd9.this.Jjt += jd9.this.PS;
                            jd9.this.g(702, 800);
                            long unused = jd9.this.Jjt;
                            int unused2 = jd9.this.lc;
                        }
                        jd9.this.PS = 0L;
                        jd9.this.Wd = false;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            if (jd9.this.Mw() > 0) {
                if (jd9.this.Mw != PS) {
                    if (bj9.j()) {
                        long unused3 = jd9.this.Mw;
                    }
                    jd9 jd9Var = jd9.this;
                    jd9Var.a(PS, jd9Var.Mw());
                }
                jd9.this.Mw = PS;
            }
            if (!jd9.this.NP()) {
                if (jd9.this.dms != null) {
                    jd9.this.dms.postDelayed(this, jd9.this.nY);
                    return;
                }
                return;
            }
            jd9 jd9Var2 = jd9.this;
            jd9Var2.a(jd9Var2.Mw(), jd9.this.Mw());
        }
    }

    /* loaded from: classes.dex */
    public class o implements Runnable {
        public long a;
        public boolean b;

        public o() {
        }

        public void a(long j) {
            this.a = j;
        }

        public void b(boolean z) {
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (jd9.this.bTk != null) {
                try {
                    if (!this.b) {
                        long seu = jd9.this.bTk.seu();
                        jd9.this.ypP = Math.max(this.a, seu);
                    }
                    long unused = jd9.this.ypP;
                } catch (Throwable th) {
                    th.toString();
                }
            }
            if (jd9.this.dms != null) {
                jd9.this.dms.sendEmptyMessageDelayed(100, 0L);
            }
        }
    }

    public jd9() {
        c("SSMediaPlayerWrapper");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j2, long j3) {
        for (WeakReference<vz1.a> weakReference : this.XiW) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().EW(this, j2, j3);
            }
        }
    }

    private void b(Runnable runnable) {
        try {
            if (this.phC == null) {
                this.phC = new ArrayList<>();
            }
            this.phC.add(runnable);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void c(String str) {
        this.Ps = 0;
        this.dms = EW.EW().EW(this, seu.THREAD_NAME_PRE.concat(String.valueOf(str)));
        this.uZU = true;
        r();
    }

    private void e() {
        ArrayList<Runnable> arrayList = this.phC;
        if (arrayList != null && !arrayList.isEmpty()) {
            f();
        }
    }

    private void f() {
        if (this.seu) {
            return;
        }
        this.seu = true;
        Iterator it2 = new ArrayList(this.phC).iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        this.phC.clear();
        this.seu = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i2, int i3) {
        if (i2 == 701) {
            this.Uo = SystemClock.elapsedRealtime();
            this.lc++;
            for (WeakReference<vz1.a> weakReference : this.XiW) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().EW(this, Integer.MAX_VALUE, 0, 0);
                }
            }
        } else if (i2 == 702) {
            if (this.Uo > 0) {
                this.vWG += SystemClock.elapsedRealtime() - this.Uo;
                this.Uo = 0L;
            }
            for (WeakReference<vz1.a> weakReference2 : this.XiW) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    weakReference2.get().EW((vz1) this, Integer.MAX_VALUE);
                }
            }
        } else if (this.uZU && i2 == 3) {
            e();
            n();
            NP(this.MsH);
        }
    }

    private void h(long j2) {
        this.WDI.a(j2);
        if (this.rkJ) {
            i(this.WDI);
        } else if (k(this.PVN)) {
            i(this.WDI);
        } else {
            b(this.WDI);
        }
    }

    private void i(Runnable runnable) {
        if (runnable != null && !dZO()) {
            if (!this.AJB) {
                runnable.run();
            } else {
                b(runnable);
            }
        }
    }

    private void j(String str) {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.bTk.b(fileInputStream.getFD());
        fileInputStream.close();
    }

    private void l() {
        rkJ rkj = this.dms;
        if (rkj != null) {
            rkj.post(new k());
        }
    }

    private void m() {
        i(new e());
    }

    private void n() {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.du;
        for (WeakReference<vz1.a> weakReference : this.XiW) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().EW(this, elapsedRealtime);
            }
        }
        this.oA = true;
    }

    private void p() {
        this.Jjt = 0L;
        this.lc = 0;
        this.PS = 0L;
        this.Wd = false;
        this.Mw = Long.MIN_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        rkJ rkj = this.dms;
        if (rkj != null) {
            rkj.post(new a());
        }
    }

    private void s() {
        if (this.bTk == null) {
            return;
        }
        try {
            this.bTk.ypP();
        } catch (Throwable unused) {
        }
        this.bTk.g(null);
        this.bTk.a(null);
        this.bTk.f(null);
        this.bTk.d(null);
        this.bTk.c(null);
        this.bTk.j(null);
        this.bTk.e(null);
        try {
            this.bTk.YB();
        } catch (Throwable unused2) {
        }
    }

    public int Jjt() {
        return this.lc;
    }

    public long Mw() {
        long j2 = this.UtC;
        if (j2 != 0) {
            return j2;
        }
        if (this.YB == 206 || this.YB == 207) {
            try {
                this.UtC = this.bTk.AJB();
            } catch (Throwable unused) {
            }
        }
        return this.UtC;
    }

    public long PS() {
        if (dZO()) {
            return 0L;
        }
        if (this.YB == 206 || this.YB == 207) {
            try {
                return this.bTk.seu();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    public SurfaceHolder UtC() {
        return this.NP;
    }

    public long Wd() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (this.Wd) {
                long j2 = this.PS;
                if (j2 > 0) {
                    return this.Jjt + j2;
                }
            }
            return this.Jjt;
        }
        return this.vWG;
    }

    public final boolean d(int i2, int i3) {
        boolean z;
        if (i2 != -1010 && i2 != -1007 && i2 != -1004 && i2 != -110 && i2 != 100 && i2 != 200) {
            z = false;
        } else {
            z = true;
        }
        if (i3 == 1 || i3 == 700 || i3 == 800) {
            return true;
        }
        return z;
    }

    public boolean dms() {
        if (this.YB == 205) {
            return true;
        }
        return false;
    }

    public SurfaceTexture du() {
        return this.EW;
    }

    public final boolean k(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        if (lcVar != null && lcVar.Zd()) {
            return true;
        }
        return false;
    }

    public final void o() {
        rkJ rkj = this.dms;
        if (rkj != null && rkj.getLooper() != null) {
            this.dms.post(new j());
        }
    }

    public final void q() {
        ArrayList<Runnable> arrayList = this.phC;
        if (arrayList != null && !arrayList.isEmpty()) {
            this.phC.clear();
        }
    }

    public final void t() {
        SparseIntArray sparseIntArray = fH;
        sparseIntArray.put(this.Ps, sparseIntArray.get(this.Ps) + 1);
    }

    public void ypP() {
        if (dZO()) {
            return;
        }
        this.AJB = true;
        q();
        rkJ rkj = this.dms;
        if (rkj != null) {
            try {
                rkj.removeCallbacksAndMessages(null);
                if (this.bTk != null) {
                    this.dms.sendEmptyMessage(103);
                }
                o();
            } catch (Throwable unused) {
                o();
            }
        }
    }

    public void AJB() {
        if (dZO() || this.dms == null) {
            return;
        }
        this.DF.set(true);
        this.dms.post(new b());
    }

    public void YB() {
        rkJ rkj;
        if (dZO() || (rkj = this.dms) == null) {
            return;
        }
        rkj.removeMessages(100);
        this.jio = true;
        if (!this.uZU) {
            if (!this.fg && !k(this.PVN)) {
                b(new c());
                return;
            }
            rkJ rkj2 = this.dms;
            if (rkj2 != null) {
                rkj2.sendEmptyMessage(101);
            }
        } else if (!this.oA && !k(this.PVN)) {
            b(new d());
        } else {
            rkJ rkj3 = this.dms;
            if (rkj3 != null) {
                rkj3.sendEmptyMessage(101);
            }
        }
    }

    @Override // o.vz1
    public boolean bTk() {
        rkJ rkj;
        return (this.YB == 206 || ((rkj = this.dms) != null && rkj.hasMessages(100))) && !this.jio;
    }

    @Override // o.vz1
    public boolean dZO() {
        return this.AJB;
    }

    @Override // o.vz1
    public int oA() {
        if (this.bTk == null || dZO()) {
            return 0;
        }
        return this.bTk.Wd();
    }

    @Override // o.vz1
    public boolean oIF() {
        rkJ rkj;
        return ((this.YB != 207 && !this.jio) || (rkj = this.dms) == null || rkj.hasMessages(100)) ? false : true;
    }

    public void seu() {
        if (dZO() || this.bTk == null) {
            return;
        }
        this.DF.set(true);
        if (this.YB != 206) {
            p();
            this.jio = false;
            this.WDI.b(true);
            h(0L);
            rkJ rkj = this.dms;
            if (rkj != null) {
                rkj.removeCallbacks(this.xW);
                this.dms.postDelayed(this.xW, this.nY);
            }
        }
        this.KW.countDown();
    }

    @Override // o.vz1
    public boolean NP() {
        return this.YB == 209;
    }

    @Override // o.vz1
    public int Zd() {
        if (this.bTk == null || dZO()) {
            return 0;
        }
        return this.bTk.dms();
    }

    @Override // o.vz1
    public boolean lc() {
        return dms() || bTk() || oIF();
    }

    @Override // o.aj9.c
    public boolean NP(aj9 aj9Var, int i2, int i3) {
        if (this.bTk != aj9Var) {
            return false;
        }
        if (i3 == -1004) {
            i02 i02Var = new i02(i2, i3);
            for (WeakReference<vz1.a> weakReference : this.XiW) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().EW(this, i02Var);
                }
            }
        }
        g(i2, i3);
        return false;
    }

    @Override // o.aj9.d
    public void lc(aj9 aj9Var) {
        for (WeakReference<vz1.a> weakReference : this.XiW) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().EW((vz1) this, true);
            }
        }
    }

    public void EW(boolean z) {
        if (dZO()) {
            return;
        }
        this.rkJ = z;
        if (this.bTk != null) {
            this.bTk.EW(z);
            return;
        }
        rkJ rkj = this.dms;
        if (rkj != null) {
            rkj.post(new m(z));
        }
    }

    @Override // o.aj9.f
    public void NP(aj9 aj9Var) {
        if (dZO()) {
            return;
        }
        this.YB = Sdk.SDKError.Reason.AD_IS_PLAYING_VALUE;
        try {
            com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar = this.PVN;
            if (lcVar != null) {
                float ypP = lcVar.ypP();
                if (ypP > 0.0f) {
                    j05 j05Var = new j05();
                    j05Var.b(ypP);
                    this.bTk.i(j05Var);
                }
            }
        } catch (Throwable unused) {
        }
        if (this.dms != null) {
            if (this.jio) {
                l();
            } else {
                rkJ rkj = this.dms;
                rkj.sendMessage(rkj.obtainMessage(100, -1, -1));
            }
        }
        fH.delete(this.Ps);
        boolean z = this.uZU;
        boolean z2 = this.fg;
        if (!z && !z2) {
            n();
            this.fg = true;
        }
        for (WeakReference<vz1.a> weakReference : this.XiW) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().NP(this);
            }
        }
    }

    public void EW(boolean z, long j2, boolean z2) {
        if (dZO()) {
            return;
        }
        r();
        this.MsH = z2;
        this.DF.set(true);
        this.jio = false;
        NP(z2);
        if (z) {
            this.ypP = j2;
            m();
        } else {
            h(j2);
        }
        rkJ rkj = this.dms;
        if (rkj != null) {
            rkj.removeCallbacks(this.xW);
            this.dms.postDelayed(this.xW, this.nY);
        }
        this.KW.countDown();
    }

    public void EW(long j2) {
        if (dZO()) {
            return;
        }
        if (this.YB == 207 || this.YB == 206 || this.YB == 209) {
            i(new f(j2));
        }
    }

    public void NP(boolean z) {
        rkJ rkj;
        if (dZO() || (rkj = this.dms) == null) {
            return;
        }
        rkj.post(new l(z));
    }

    @Override // o.vz1
    public boolean EW() {
        return this.oA;
    }

    public void NP(int i2) {
        this.Zd = i2;
    }

    public void EW(SurfaceTexture surfaceTexture) {
        if (dZO()) {
            return;
        }
        this.EW = surfaceTexture;
        EW(true);
        i(new g(surfaceTexture));
    }

    public void EW(SurfaceHolder surfaceHolder) {
        if (dZO()) {
            return;
        }
        this.NP = surfaceHolder;
        EW(true);
        i(new h(surfaceHolder));
    }

    public void EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        if (dZO()) {
            return;
        }
        this.PVN = lcVar;
        if (lcVar != null) {
            this.uZU = this.uZU && !lcVar.Zd();
        }
        i(new i(lcVar));
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        int i2 = this.YB;
        int i3 = message.what;
        if (this.bTk != null) {
            try {
                switch (message.what) {
                    case 100:
                        if (this.YB == 205 || this.YB == 207 || this.YB == 209) {
                            this.bTk.oA();
                            this.du = SystemClock.elapsedRealtime();
                            this.YB = Sdk.SDKError.Reason.AD_ALREADY_FAILED_VALUE;
                            if (this.ypP > 0) {
                                this.bTk.EW(this.ypP, this.Zd);
                                this.ypP = -1L;
                            }
                            if (this.PVN != null) {
                                NP(this.MsH);
                                return;
                            }
                            return;
                        }
                        break;
                    case 101:
                        if (this.Wd) {
                            this.Jjt += this.PS;
                        }
                        this.Wd = false;
                        this.PS = 0L;
                        this.Mw = Long.MIN_VALUE;
                        if (this.YB == 206 || this.YB == 207 || this.YB == 209) {
                            this.bTk.oIF();
                            this.YB = Sdk.SDKError.Reason.PLACEMENT_AD_TYPE_MISMATCH_VALUE;
                            this.jio = false;
                            for (WeakReference<vz1.a> weakReference : this.XiW) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get().Zd(this);
                                }
                            }
                            return;
                        }
                        break;
                    case 102:
                        this.bTk.ypP();
                        this.YB = 201;
                        return;
                    case 103:
                        try {
                            s();
                        } catch (Throwable unused) {
                        }
                        for (WeakReference<vz1.a> weakReference2 : this.XiW) {
                            if (weakReference2 != null && weakReference2.get() != null) {
                                weakReference2.get().lc(this);
                            }
                        }
                        this.YB = Sdk.SDKError.Reason.AD_IS_LOADING_VALUE;
                        return;
                    case 104:
                        if (this.YB == 202 || this.YB == 208) {
                            this.bTk.dZO();
                            return;
                        }
                        break;
                    case 105:
                        if (this.YB == 205 || this.YB == 206 || this.YB == 208 || this.YB == 207 || this.YB == 209) {
                            this.bTk.bTk();
                            this.YB = Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE;
                            return;
                        }
                        break;
                    case 106:
                        if (this.YB == 206 || this.YB == 207 || this.YB == 209) {
                            this.bTk.EW(((Long) message.obj).longValue(), this.Zd);
                            return;
                        }
                        break;
                    case 107:
                        p();
                        if (this.YB == 201 || this.YB == 203) {
                            com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar = (com.bykv.vk.openvk.EW.EW.EW.lc.lc) message.obj;
                            if (TextUtils.isEmpty(lcVar.NP())) {
                                lcVar.EW(bj9.f());
                            }
                            File file = new File(lcVar.NP(), lcVar.Wd());
                            if (file.exists()) {
                                file.getAbsolutePath();
                                if (bj9.i()) {
                                    j(file.getAbsolutePath());
                                } else {
                                    this.bTk.EW(file.getAbsolutePath());
                                }
                            } else {
                                lcVar.dms();
                                if (lcVar.NP == 1 && Build.VERSION.SDK_INT < 23) {
                                    this.bTk.EW(lcVar.dms());
                                    lcVar.dms();
                                } else if (Build.VERSION.SDK_INT >= 23) {
                                    this.bTk.EW(lcVar);
                                    lcVar.dms();
                                } else {
                                    String c2 = zz1.a().c(lcVar);
                                    if (c2 != null && bj9.i() && c2.startsWith("file")) {
                                        j(Uri.parse(c2).getPath());
                                    } else {
                                        this.bTk.EW(c2);
                                    }
                                }
                            }
                            this.YB = Sdk.SDKError.Reason.AD_CONSUMED_VALUE;
                            return;
                        }
                        break;
                    case 108:
                    case 109:
                    default:
                        return;
                    case 110:
                        this.bTk.EW((SurfaceHolder) message.obj);
                        this.bTk.NP(true);
                        this.KW.await(1L, TimeUnit.SECONDS);
                        e();
                        return;
                    case 111:
                        this.MP = new Surface((SurfaceTexture) message.obj);
                        this.bTk.h(this.MP);
                        this.bTk.NP(true);
                        this.KW.await(1L, TimeUnit.SECONDS);
                        e();
                        return;
                }
                this.YB = 200;
                if (this.dZO) {
                    return;
                }
                i02 i02Var = new i02(308, i3);
                i02Var.b(i2 + RequestTimeModel.DELIMITER + i3);
                for (WeakReference<vz1.a> weakReference3 : this.XiW) {
                    if (weakReference3 != null && weakReference3.get() != null) {
                        weakReference3.get().EW(this, i02Var);
                    }
                }
                this.dZO = true;
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // o.aj9.a
    public void EW(aj9 aj9Var, int i2) {
        if (this.bTk != aj9Var) {
            return;
        }
        for (WeakReference<vz1.a> weakReference : this.XiW) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().NP(this, i2);
            }
        }
    }

    @Override // o.aj9.b
    public void EW(aj9 aj9Var) {
        this.YB = Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE;
        fH.delete(this.Ps);
        rkJ rkj = this.dms;
        if (rkj != null) {
            rkj.removeCallbacks(this.xW);
        }
        for (WeakReference<vz1.a> weakReference : this.XiW) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().EW(this);
            }
        }
    }

    @Override // o.aj9.e
    public boolean EW(aj9 aj9Var, int i2, int i3) {
        t();
        this.YB = 200;
        rkJ rkj = this.dms;
        if (rkj != null) {
            rkj.removeCallbacks(this.xW);
        }
        if (d(i2, i3)) {
            o();
        }
        if (this.DF.get()) {
            this.DF.set(false);
            i02 i02Var = new i02(i2, i3);
            for (WeakReference<vz1.a> weakReference : this.XiW) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().EW(this, i02Var);
                }
            }
            return true;
        }
        return true;
    }

    @Override // o.aj9.g
    public void EW(aj9 aj9Var, int i2, int i3, int i4, int i5) {
        for (WeakReference<vz1.a> weakReference : this.XiW) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().EW((vz1) this, i2, i3);
            }
        }
    }

    public void EW(vz1.a aVar) {
        if (aVar == null) {
            return;
        }
        for (WeakReference<vz1.a> weakReference : this.XiW) {
            if (weakReference != null && weakReference.get() == aVar) {
                return;
            }
        }
        this.XiW.add(new WeakReference<>(aVar));
    }

    public void EW(int i2) {
        if (dZO()) {
            return;
        }
        this.nY = i2;
    }
}
