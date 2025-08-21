package com.bytedance.sdk.component.oA.lc;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.oA.AJB;
import com.bytedance.sdk.component.oA.Mw;
import com.bytedance.sdk.component.oA.Wd;
import com.bytedance.sdk.component.oA.YB;
import com.bytedance.sdk.component.oA.fg;
import com.bytedance.sdk.component.oA.seu;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
/* loaded from: classes.dex */
public class lc implements seu {
    private com.bytedance.sdk.component.oA.dZO AJB;
    private Wd DF;
    Future<?> EW;
    private boolean Jjt;
    private ExecutorService KW;
    private boolean MsH;
    private fg Mw;
    private String NP;
    private int PS;
    private int PVN;
    private int Ps;
    private Queue<com.bytedance.sdk.component.oA.Zd.seu> UtC;
    private boolean Wd;
    private int XiW;
    private int YB;
    private String Zd;
    private ImageView.ScaleType bTk;
    private int dZO;
    private volatile boolean dms;
    private final Handler du;
    private com.bytedance.sdk.component.oA.lc.EW fH;
    private boolean fg;
    private String lc;
    private boolean nY;
    private Mw oA;
    private Bitmap.Config oIF;
    private com.bytedance.sdk.component.oA.oIF phC;
    private bTk rHn;
    private com.bytedance.sdk.component.oA.NP rkJ;
    private int seu;
    private WeakReference<ImageView> ypP;

    /* loaded from: classes.dex */
    public class EW implements Mw {
        private Mw NP;

        public EW(Mw mw) {
            this.NP = mw;
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(final YB yb) {
            Bitmap EW;
            final ImageView imageView = (ImageView) lc.this.ypP.get();
            if (imageView != null && lc.this.YB != 3 && EW(imageView) && (yb.NP() instanceof Bitmap)) {
                final Bitmap bitmap = (Bitmap) yb.NP();
                lc.this.du.post(new Runnable() { // from class: com.bytedance.sdk.component.oA.lc.lc.EW.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (lc.this.AJB != null && (yb.NP() instanceof Bitmap) && (EW = lc.this.AJB.EW((Bitmap) yb.NP())) != null) {
                    yb.EW(EW);
                }
            } catch (Throwable unused) {
            }
            if (lc.this.PS == 5) {
                lc.this.du.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.oA.lc.lc.EW.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EW.this.NP != null) {
                            EW.this.NP.EW(yb);
                        }
                    }
                });
                return;
            }
            Mw mw = this.NP;
            if (mw != null) {
                mw.EW(yb);
            }
        }

        private boolean EW(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(lc.this.lc)) ? false : true;
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(final int i, final String str, final Throwable th) {
            if (lc.this.PS == 5) {
                lc.this.du.post(new Runnable() { // from class: com.bytedance.sdk.component.oA.lc.lc.EW.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EW.this.NP != null) {
                            EW.this.NP.EW(i, str, th);
                        }
                    }
                });
                return;
            }
            Mw mw = this.NP;
            if (mw != null) {
                mw.EW(i, str, th);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class NP implements AJB {
        private Mw EW;
        private com.bytedance.sdk.component.oA.NP Jjt;
        private bTk Mw;
        private ImageView NP;
        private com.bytedance.sdk.component.oA.dZO PS;
        private boolean Ps;
        private int UtC;
        private String Wd;
        private fg YB;
        private String Zd;
        private Bitmap.Config bTk;
        private int dZO;
        private boolean dms;
        private int du;
        private boolean fg;
        private String lc;
        private ImageView.ScaleType oA;
        private int oIF;
        private ExecutorService phC;
        private Wd rHn;
        private boolean ypP;
        private int seu = 1;
        private int AJB = 5;

        public NP(bTk btk) {
            this.Mw = btk;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB EW(String str) {
            this.lc = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB NP(int i) {
            this.dZO = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB Zd(int i) {
            this.UtC = i;
            return this;
        }

        public AJB lc(String str) {
            this.Zd = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB oA(int i) {
            this.du = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB EW(ImageView.ScaleType scaleType) {
            this.oA = scaleType;
            return this;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB NP(String str) {
            this.Wd = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB lc(int i) {
            this.seu = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB EW(Bitmap.Config config) {
            this.bTk = config;
            return this;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB EW(int i) {
            this.oIF = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB EW(fg fgVar) {
            this.YB = fgVar;
            return this;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB EW(boolean z) {
            this.dms = z;
            return this;
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public seu EW(Mw mw, int i) {
            this.AJB = i;
            return EW(mw);
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public seu EW(Mw mw) {
            this.EW = mw;
            return new lc(this).fH();
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public seu EW(ImageView imageView) {
            this.NP = imageView;
            return new lc(this).fH();
        }

        @Override // com.bytedance.sdk.component.oA.AJB
        public AJB EW(com.bytedance.sdk.component.oA.dZO dzo) {
            this.PS = dzo;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public seu fH() {
        bTk btk;
        ExecutorService executorService;
        try {
            btk = this.rHn;
            executorService = null;
        } catch (Exception e) {
            Log.e("ImageRequest", e.getMessage());
        }
        if (btk == null) {
            Mw mw = this.oA;
            if (mw != null) {
                mw.EW(1005, "not init !", null);
            }
            return this;
        }
        if (this.KW == null) {
            executorService = btk.bTk();
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.oA.lc.lc.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.oA.Zd.seu seuVar;
                while (!lc.this.dms && (seuVar = (com.bytedance.sdk.component.oA.Zd.seu) lc.this.UtC.poll()) != null) {
                    try {
                        if (lc.this.Mw != null) {
                            lc.this.Mw.EW(seuVar.EW(), lc.this);
                        }
                        seuVar.EW(lc.this);
                        if (lc.this.Mw != null) {
                            lc.this.Mw.NP(seuVar.EW(), lc.this);
                        }
                    } catch (Throwable th) {
                        lc.this.EW(2000, th.getMessage(), th);
                        if (lc.this.Mw != null) {
                            lc.this.Mw.NP("exception", lc.this);
                            return;
                        }
                        return;
                    }
                }
                if (lc.this.dms) {
                    lc.this.EW(1003, "canceled", null);
                }
            }
        };
        if (this.nY) {
            runnable.run();
        } else {
            ExecutorService executorService2 = this.KW;
            if (executorService2 != null) {
                this.EW = executorService2.submit(runnable);
            } else if (executorService != null) {
                this.EW = executorService.submit(runnable);
            }
        }
        return this;
    }

    public boolean Jjt() {
        return this.fg;
    }

    public com.bytedance.sdk.component.oA.oIF Mw() {
        return this.phC;
    }

    public int PS() {
        return this.Ps;
    }

    public Wd Ps() {
        return this.DF;
    }

    public com.bytedance.sdk.component.oA.lc.EW UtC() {
        return this.fH;
    }

    public boolean Wd() {
        return this.Jjt;
    }

    public Bitmap.Config YB() {
        return this.oIF;
    }

    public boolean dms() {
        return this.Wd;
    }

    public bTk du() {
        return this.rHn;
    }

    public com.bytedance.sdk.component.oA.NP fg() {
        return this.rkJ;
    }

    public boolean phC() {
        return this.MsH;
    }

    public String rHn() {
        return oA() + ypP();
    }

    public int ypP() {
        return this.YB;
    }

    private lc(NP np) {
        this.UtC = new LinkedBlockingQueue();
        this.du = new Handler(Looper.getMainLooper());
        this.fg = true;
        this.NP = np.Zd;
        this.oA = new EW(np.EW);
        this.ypP = new WeakReference<>(np.NP);
        this.bTk = np.oA;
        this.oIF = np.bTk;
        this.dZO = np.oIF;
        this.seu = np.dZO;
        this.YB = np.seu;
        this.PS = np.AJB;
        this.Mw = np.YB;
        this.rkJ = EW(np);
        if (!TextUtils.isEmpty(np.lc)) {
            NP(np.lc);
            EW(np.lc);
        }
        this.Wd = np.ypP;
        this.Jjt = np.dms;
        this.rHn = np.Mw;
        this.AJB = np.PS;
        this.PVN = np.du;
        this.XiW = np.UtC;
        this.KW = np.phC;
        this.MsH = np.fg;
        this.nY = np.Ps;
        this.DF = np.rHn;
        this.UtC.add(new com.bytedance.sdk.component.oA.Zd.lc());
    }

    public String AJB() {
        return this.Zd;
    }

    public void NP(String str) {
        WeakReference<ImageView> weakReference = this.ypP;
        if (weakReference != null && weakReference.get() != null) {
            this.ypP.get().setTag(1094453505, str);
        }
        this.lc = str;
    }

    @Override // com.bytedance.sdk.component.oA.seu
    public ImageView.ScaleType Zd() {
        return this.bTk;
    }

    @Override // com.bytedance.sdk.component.oA.seu
    public Bitmap.Config bTk() {
        return this.oIF;
    }

    public int dZO() {
        return this.PVN;
    }

    @Override // com.bytedance.sdk.component.oA.seu
    public int lc() {
        return this.seu;
    }

    @Override // com.bytedance.sdk.component.oA.seu
    public String oA() {
        return this.lc;
    }

    public int oIF() {
        return this.XiW;
    }

    public Mw seu() {
        return this.oA;
    }

    private com.bytedance.sdk.component.oA.NP EW(NP np) {
        if (np.Jjt != null) {
            return np.Jjt;
        }
        if (!TextUtils.isEmpty(np.Wd)) {
            return com.bytedance.sdk.component.oA.lc.EW.EW.EW(new File(np.Wd));
        }
        return com.bytedance.sdk.component.oA.lc.EW.EW.oIF();
    }

    @Override // com.bytedance.sdk.component.oA.seu
    public int NP() {
        return this.dZO;
    }

    @Override // com.bytedance.sdk.component.oA.seu
    public String EW() {
        return this.NP;
    }

    public void EW(String str) {
        this.Zd = str;
    }

    public void EW(boolean z) {
        this.fg = z;
    }

    public void EW(com.bytedance.sdk.component.oA.oIF oif) {
        this.phC = oif;
    }

    public void EW(int i) {
        this.Ps = i;
    }

    public void EW(com.bytedance.sdk.component.oA.lc.EW ew) {
        this.fH = ew;
    }

    public boolean EW(com.bytedance.sdk.component.oA.Zd.seu seuVar) {
        if (this.dms) {
            return false;
        }
        return this.UtC.add(seuVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(int i, String str, Throwable th) {
        new com.bytedance.sdk.component.oA.Zd.dZO(i, str, th).EW(this);
        this.UtC.clear();
    }
}
