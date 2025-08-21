package com.bytedance.sdk.component.adexpress.EW.NP;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.EW.lc.EW;
import com.bytedance.sdk.component.utils.PS;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public class oA extends lc {
    private static File EW;
    private static volatile oA NP;
    private AtomicBoolean lc = new AtomicBoolean(true);
    private AtomicBoolean Zd = new AtomicBoolean(false);
    private boolean oA = false;
    private AtomicBoolean bTk = new AtomicBoolean(false);
    private AtomicInteger oIF = new AtomicInteger(0);
    private AtomicLong dZO = new AtomicLong();

    private oA() {
        AJB();
    }

    private void AJB() {
        com.bytedance.sdk.component.adexpress.Zd.Zd.NP(new com.bytedance.sdk.component.dZO.dZO("init") { // from class: com.bytedance.sdk.component.adexpress.EW.NP.oA.1
            @Override // java.lang.Runnable
            public void run() {
                dZO.EW();
                oA.this.lc.set(false);
                oA.this.Zd();
                oA.this.oIF();
                if (com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc() != null && PS.EW(com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().NP())) {
                    com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().lc().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.EW.NP.oA.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc() != null) {
                                com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().Zd();
                            }
                        }
                    });
                }
            }
        }, 10);
    }

    public static oA NP() {
        if (NP == null) {
            synchronized (oA.class) {
                try {
                    if (NP == null) {
                        NP = new oA();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    private void YB() {
        if (this.oIF.getAndSet(0) > 0 && System.currentTimeMillis() - this.dZO.get() > TTAdConstant.AD_MAX_EVENT_TIME) {
            oIF();
        }
    }

    public static File dZO() {
        if (EW == null) {
            try {
                File file = new File(new File(Zd.EW(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                EW = file;
            } catch (Throwable th) {
                ypP.EW("TemplateManager", "getTemplateDir error", th);
            }
        }
        return EW;
    }

    public void Zd() {
        com.bytedance.sdk.component.adexpress.EW.lc.EW NP2 = dZO.NP();
        if (NP2 != null && NP2.oIF()) {
            boolean EW2 = EW(NP2);
            if (!EW2) {
                dZO.Zd();
            }
            this.oA = EW2;
        }
    }

    public com.bytedance.sdk.component.adexpress.EW.lc.EW bTk() {
        return dZO.NP();
    }

    public void lc() {
        AJB();
    }

    public boolean oA() {
        return this.oA;
    }

    public void oIF() {
        EW(false);
    }

    public void seu() {
        this.bTk.set(true);
        this.oA = false;
        this.Zd.set(false);
    }

    public boolean EW(com.bytedance.sdk.component.adexpress.EW.lc.EW ew) {
        if (ew == null) {
            return false;
        }
        return EW(ew.EW()) || EW(ew.oA()) || EW(ew.bTk());
    }

    @Override // com.bytedance.sdk.component.adexpress.EW.NP.lc
    public File EW() {
        return dZO();
    }

    public void EW(boolean z) {
        List<EW.C0105EW> list;
        boolean z2;
        if (this.lc.get()) {
            return;
        }
        try {
            if (this.Zd.get()) {
                if (z) {
                    this.oIF.getAndIncrement();
                    return;
                }
                return;
            }
            boolean z3 = true;
            this.Zd.set(true);
            com.bytedance.sdk.component.adexpress.EW.lc.EW oA = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().oA();
            com.bytedance.sdk.component.adexpress.EW.lc.EW NP2 = dZO.NP();
            if (oA != null && oA.oIF()) {
                if (!dZO.NP(oA)) {
                    this.Zd.set(false);
                    this.dZO.set(System.currentTimeMillis());
                    return;
                }
                if (com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc() != null) {
                    com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().lc().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.EW.NP.oA.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.adexpress.oA.oA.EW().NP();
                        }
                    });
                }
                dZO.EW(oA);
                boolean EW2 = (oA.oA() == null || TextUtils.isEmpty(oA.oA().EW())) ? false : EW(oA.oA().EW());
                if (oA.EW().size() != 0) {
                    list = EW(oA, NP2);
                    z2 = list != null;
                } else {
                    list = null;
                    z2 = EW2;
                }
                if (!EW2) {
                    List<EW.C0105EW> NP3 = NP(oA, NP2);
                    if (list == null || NP3 == null) {
                        list = NP3;
                    } else {
                        list.addAll(NP3);
                    }
                    if (NP3 == null) {
                        z3 = false;
                    }
                    if (NP3 == null) {
                        this.Zd.set(false);
                    }
                    z2 = z3;
                }
                if (z2 && EW(oA)) {
                    dZO.EW(oA);
                    dZO.lc();
                    NP(list);
                }
                Zd();
                this.Zd.set(false);
                this.dZO.set(System.currentTimeMillis());
                YB();
                return;
            }
            this.Zd.set(false);
            EW(109);
        } catch (Throwable unused) {
        }
    }

    public void NP(boolean z) {
        this.bTk.set(z);
    }
}
