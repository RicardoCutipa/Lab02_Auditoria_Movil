package com.bytedance.sdk.openadsdk.core.Wd.EW;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.EW.EW.EW.bTk.Zd;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt;
import com.bytedance.sdk.openadsdk.Zd.oIF;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd.NP.oA;
import com.bytedance.sdk.openadsdk.core.Wd.Zd.lc;
import com.bytedance.sdk.openadsdk.core.dms.bTk;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.widget.du;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import o.c02;
import o.d02;
import o.d05;
import o.i02;
import o.ui9;
import o.vz1;
/* loaded from: classes.dex */
public abstract class EW implements ui9, rkJ.EW, com.bytedance.sdk.openadsdk.core.Wd.NP.EW {
    private long DF;
    protected long KW;
    protected bTk MsH;
    protected boolean Mw;
    protected ui9.a PVN;
    protected WeakReference<ui9.b> XiW;
    @NonNull
    protected final Context YB;
    protected SurfaceHolder Zd;
    protected lc bTk;
    @NonNull
    protected final UtC dZO;
    protected boolean fH;
    protected SurfaceTexture oA;
    protected oA oIF;
    protected boolean phC;
    protected NP rHn;
    protected final ViewGroup rkJ;
    protected String EW = "TTAD.VideoController";
    protected final int NP = 100;
    protected final rkJ lc = new rkJ(Looper.getMainLooper(), this);
    protected long seu = 0;
    protected long AJB = 0;
    protected final List<Runnable> ypP = new ArrayList();
    protected boolean dms = false;
    protected boolean Wd = false;
    protected boolean Jjt = true;
    protected boolean PS = false;
    protected boolean UtC = false;
    protected boolean du = false;
    protected AtomicBoolean fg = new AtomicBoolean(false);
    protected boolean Ps = true;
    protected Runnable nY = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.EW.EW.1
        @Override // java.lang.Runnable
        public void run() {
            boolean z = EW.this.dms;
            EW.this.phC();
        }
    };
    private long MP = 0;
    private boolean xW = true;
    private int WDI = 1;
    private final AtomicBoolean jio = new AtomicBoolean(false);

    /* renamed from: com.bytedance.sdk.openadsdk.core.Wd.EW.EW$4  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[du.EW.values().length];
            EW = iArr;
            try {
                iArr[du.EW.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[du.EW.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EW[du.EW.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public EW(Context context, @NonNull UtC utC, ViewGroup viewGroup) {
        this.dZO = utC;
        this.YB = context;
        this.rkJ = viewGroup;
        this.EW += hashCode();
    }

    private void MP() {
        oA oAVar = this.oIF;
        if (oAVar != null) {
            oAVar.Zd(0);
            this.oIF.EW(false, false);
            this.oIF.lc(false);
            this.oIF.oA();
            this.oIF.oIF();
        }
    }

    private boolean UtC() {
        oA oAVar = this.oIF;
        if (oAVar != null) {
            return oAVar.dms() instanceof Zd;
        }
        return false;
    }

    @Override // o.ui9
    public final int AJB() {
        return d02.a(this.AJB, this.KW);
    }

    public final void DF() {
        com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW(com.bytedance.sdk.openadsdk.rHn.EW.EW(this.dZO.eUA(), true, this.dZO), 5, this.dZO.QK());
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public abstract /* synthetic */ void EW(d05 d05Var, View view);

    @Override // o.ui9
    public abstract /* synthetic */ void EW(boolean z, int i);

    @Override // o.ui9
    public abstract /* synthetic */ boolean EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar);

    @Override // o.ui9
    public boolean Jjt() {
        return this.Wd;
    }

    public final void KW() {
        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(this.dZO, this.oIF, this.rHn);
    }

    public final void MsH() {
        Jjt.EW ew = new Jjt.EW();
        ew.EW(oA());
        ew.lc(dZO() / nY());
        ew.NP(bTk());
        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(this.oIF, ew);
    }

    @Override // o.ui9
    public final boolean Mw() {
        return this.fH;
    }

    @Override // o.ui9
    public abstract /* synthetic */ void NP();

    public void NP(Runnable runnable) {
        this.ypP.add(runnable);
    }

    @Override // o.ui9
    public boolean PS() {
        return true;
    }

    public final void PVN() {
        Jjt.EW ew = new Jjt.EW();
        ew.EW(oA());
        ew.lc(dZO() / nY());
        ew.NP(bTk());
        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.NP(dms(), ew);
    }

    @Override // o.ui9
    /* renamed from: Ps */
    public final oA dms() {
        return this.oIF;
    }

    @Override // o.ui9
    public boolean Wd() {
        return this.Mw;
    }

    public final boolean XiW() {
        lc lcVar = this.bTk;
        if (lcVar != null && lcVar.bTk()) {
            return true;
        }
        return false;
    }

    @Override // o.ui9
    public boolean YB() {
        return this.PS;
    }

    @Override // o.ui9
    public abstract /* synthetic */ void Zd();

    @Override // o.ui9
    public final void Zd(boolean z) {
        this.xW = z;
    }

    @Override // o.ui9
    public final long bTk() {
        lc lcVar = this.bTk;
        if (lcVar == null) {
            return 0L;
        }
        return lcVar.Wd();
    }

    @Override // o.ui9
    public final long dZO() {
        lc lcVar = this.bTk;
        if (lcVar == null) {
            return 0L;
        }
        return lcVar.Mw();
    }

    public void du() {
        if (this.bTk == null) {
            return;
        }
        if (UtC()) {
            SurfaceTexture surfaceTexture = this.oA;
            if (surfaceTexture != null && surfaceTexture != this.bTk.du()) {
                this.bTk.EW(this.oA);
                return;
            }
            return;
        }
        SurfaceHolder surfaceHolder = this.Zd;
        if (surfaceHolder != null && surfaceHolder != this.bTk.UtC()) {
            this.bTk.EW(this.Zd);
        }
    }

    public boolean fH() {
        return this.xW;
    }

    public void fg() {
        if (this.ypP.isEmpty()) {
            return;
        }
        Iterator it2 = new ArrayList(this.ypP).iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        this.ypP.clear();
    }

    @Override // o.ui9
    public abstract /* synthetic */ void lc();

    @Override // o.ui9
    public void lc(long j) {
        this.KW = j;
    }

    public int nY() {
        return this.WDI;
    }

    @Override // o.ui9
    public long oA() {
        return this.seu;
    }

    @Override // o.ui9
    public final int oIF() {
        lc lcVar = this.bTk;
        if (lcVar == null) {
            return 0;
        }
        return lcVar.Jjt();
    }

    public void phC() {
        this.lc.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.EW.EW.2
            @Override // java.lang.Runnable
            public void run() {
                EW ew = EW.this;
                if (ew.bTk != null) {
                    boolean z = ew.dms;
                    EW.this.bTk.AJB();
                }
            }
        });
    }

    public boolean rHn() {
        return this.Jjt;
    }

    public final boolean rkJ() {
        lc lcVar = this.bTk;
        if (lcVar != null && !lcVar.NP()) {
            return false;
        }
        return true;
    }

    @Override // o.ui9
    public final long seu() {
        return oA() + bTk();
    }

    @Override // o.ui9
    public vz1 ypP() {
        return this.bTk;
    }

    @Override // o.ui9
    public void EW(long j) {
        this.seu = j;
        this.AJB = Math.max(this.AJB, j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public void NP(d05 d05Var, SurfaceHolder surfaceHolder) {
        this.dms = false;
        this.Zd = null;
        lc lcVar = this.bTk;
        if (lcVar != null) {
            lcVar.EW(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public final void Zd(d05 d05Var, View view) {
        if (this.du) {
            bTk(false);
            oA oAVar = this.oIF;
            if (oAVar != null) {
                oAVar.NP(this.rkJ);
            }
            EW(1);
            return;
        }
        EW(true, 3);
    }

    public void bTk(boolean z) {
        this.du = z;
    }

    @Override // o.ui9
    public final void lc(boolean z) {
        this.Wd = z;
    }

    @Override // o.ui9
    public void oA(boolean z) {
        this.Ps = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public final void lc(d05 d05Var, View view) {
        oA oAVar = this.oIF;
        if (oAVar != null) {
            oAVar.seu();
        }
        EW(true, 3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW, o.g02
    public final void oA(d05 d05Var, View view) {
        EW(d05Var, view, false);
    }

    public void EW(Runnable runnable) {
        if (this.oIF.Ps() && this.dms) {
            runnable.run();
        } else {
            NP(runnable);
        }
    }

    private boolean lc(int i) {
        return this.oIF.NP(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public void NP(d05 d05Var, SurfaceTexture surfaceTexture) {
        this.dms = false;
        lc lcVar = this.bTk;
        if (lcVar != null) {
            lcVar.EW(false);
        }
        this.oA = null;
        fg();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public void EW(d05 d05Var, SurfaceHolder surfaceHolder) {
        this.dms = true;
        this.Zd = surfaceHolder;
        lc lcVar = this.bTk;
        if (lcVar == null) {
            return;
        }
        lcVar.EW(surfaceHolder);
        fg();
    }

    public final void Zd(long j) {
        this.seu = j;
        this.AJB = Math.max(this.AJB, j);
        oA oAVar = this.oIF;
        if (oAVar != null) {
            oAVar.EW();
        }
        lc lcVar = this.bTk;
        if (lcVar != null) {
            lcVar.EW(true, this.seu, this.Mw);
        }
    }

    @Override // o.ui9
    public void NP(long j) {
        this.MP = j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public void EW(d05 d05Var, SurfaceTexture surfaceTexture) {
        this.dms = true;
        this.oA = surfaceTexture;
        lc lcVar = this.bTk;
        if (lcVar != null) {
            lcVar.EW(surfaceTexture);
            this.bTk.EW(this.dms);
        }
        fg();
    }

    @Override // o.ui9
    public final void NP(final boolean z) {
        this.Mw = z;
        lc lcVar = this.bTk;
        if (lcVar != null) {
            lcVar.NP(z);
        }
        if (this.MsH != null) {
            if (c02.w()) {
                this.MsH.EW(z);
            } else {
                this.lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.EW.EW.3
                    @Override // java.lang.Runnable
                    public void run() {
                        EW.this.MsH.EW(z);
                    }
                });
            }
        }
    }

    @Override // o.ui9
    public void EW(boolean z) {
        this.Jjt = z;
        oA oAVar = this.oIF;
        if (oAVar != null) {
            oAVar.Zd(z);
        }
    }

    @Override // o.ui9
    public void NP(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        NP np = (NP) lcVar;
        this.rHn = np;
        this.Mw = np.dZO();
        lcVar.Zd(String.valueOf(this.dZO.KO()));
    }

    @Override // o.ui9
    public final void EW(ui9.b bVar) {
        this.XiW = new WeakReference<>(bVar);
    }

    public void EW(d05 d05Var, View view, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public final void NP(d05 d05Var, View view) {
        NP(d05Var, view, false, false);
    }

    public final void EW(int i) {
        Context context = this.YB;
        if (context == null) {
            return;
        }
        boolean z = i == 0 || i == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i);
            } catch (Throwable unused) {
            }
            if (!z) {
                activity.getWindow().setFlags(1024, 1024);
            } else {
                activity.getWindow().clearFlags(1024);
            }
        }
    }

    public final void NP(d05 d05Var, View view, boolean z, boolean z2) {
        bTk(!this.du);
        Context context = this.YB;
        if (context != null && (context instanceof Activity)) {
            if (this.du) {
                EW(z ? 8 : 0);
                oA oAVar = this.oIF;
                if (oAVar != null) {
                    oAVar.EW(this.rkJ);
                    this.oIF.lc(false);
                }
            } else {
                EW(1);
                oA oAVar2 = this.oIF;
                if (oAVar2 != null) {
                    oAVar2.NP(this.rkJ);
                    this.oIF.lc(false);
                }
            }
            WeakReference<ui9.b> weakReference = this.XiW;
            ui9.b bVar = weakReference != null ? weakReference.get() : null;
            if (bVar != null) {
                bVar.EW(this.du);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public final void EW(d05 d05Var, View view, boolean z, boolean z2) {
        if (this.Jjt) {
            EW();
        }
        if (z && !this.Jjt && !rkJ()) {
            this.oIF.NP(!XiW(), false);
            this.oIF.EW(z2, true, false);
        }
        lc lcVar = this.bTk;
        if (lcVar != null && lcVar.bTk()) {
            this.oIF.bTk();
            this.oIF.oA();
            return;
        }
        this.oIF.bTk();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public final void NP(d05 d05Var, int i) {
        oA oAVar = this.oIF;
        if (oAVar != null) {
            oAVar.bTk();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public final void EW(d05 d05Var, int i, boolean z) {
        if (this.YB == null) {
            return;
        }
        long j = this.KW;
        long j2 = (((float) (i * j)) * 1.0f) / 100.0f;
        if (j > 0) {
            this.DF = (int) j2;
        } else {
            this.DF = 0L;
        }
        oA oAVar = this.oIF;
        if (oAVar != null) {
            oAVar.EW(this.DF);
        }
    }

    public final void NP(oIF oif) {
        Jjt.EW ew = new Jjt.EW();
        ew.EW(oA());
        ew.lc(dZO() / nY());
        ew.NP(bTk());
        ew.Zd(oIF());
        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.NP(this.oIF, ew, oif);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public final void EW(d05 d05Var, int i) {
        if (this.bTk == null) {
            return;
        }
        EW(this.DF, lc(i));
    }

    public void NP(int i) {
        this.WDI = i;
    }

    private void EW(long j, boolean z) {
        if (this.bTk == null) {
            return;
        }
        if (z) {
            MP();
        }
        this.bTk.EW(j);
    }

    public final void EW(oIF oif) {
        if (this.fg.compareAndSet(false, true)) {
            bTk btk = this.MsH;
            if (btk != null) {
                btk.EW(dZO(), Wd());
            }
            Jjt.EW ew = new Jjt.EW();
            ew.EW(fH());
            ew.lc(dZO());
            com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(PS.EW(), this.oIF, ew, oif);
        }
    }

    public final void EW(i02 i02Var) {
        Jjt.EW ew = new Jjt.EW();
        ew.NP(bTk());
        ew.lc(dZO() / nY());
        ew.EW(oA());
        ew.EW(i02Var);
        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.lc(dms(), ew);
    }

    @Override // o.ui9
    public final void EW(ui9.a aVar) {
        this.PVN = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public final void EW(du.EW ew, String str) {
        int i = AnonymousClass4.EW[ew.ordinal()];
        if (i == 1) {
            EW();
        } else if (i == 2) {
            lc();
        } else if (i != 3) {
        } else {
            NP();
            this.PS = false;
            this.UtC = true;
        }
    }

    @Override // o.ui9
    public void EW(ui9.c cVar) {
    }

    @Override // o.ui9
    public final void EW() {
        lc lcVar = this.bTk;
        if (lcVar != null) {
            lcVar.YB();
        }
        if (this.phC || !this.fg.get()) {
            return;
        }
        MsH();
    }

    public void EW(long j, long j2) {
        if (!this.jio.get() && com.bytedance.sdk.openadsdk.bTk.EW.EW().lc() && (j * 1.0d) / j2 > 0.3d) {
            this.jio.set(true);
            if (this.dZO != null) {
                com.bytedance.sdk.openadsdk.bTk.NP.EW().EW("videoPercent30", this.dZO);
            }
        }
    }
}
