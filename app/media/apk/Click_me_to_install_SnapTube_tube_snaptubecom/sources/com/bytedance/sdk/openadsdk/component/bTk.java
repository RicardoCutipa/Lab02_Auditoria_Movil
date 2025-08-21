package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.oA.Mw;
import com.bytedance.sdk.component.oA.YB;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.EW;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.core.model.Jjt;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.fg;
import com.bytedance.sdk.openadsdk.core.model.rkJ;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.Wd;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.bytedance.sdk.openadsdk.utils.xW;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import o.bj9;
import o.e05;
import o.j02;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk {
    private static volatile bTk EW;
    private final com.bytedance.sdk.openadsdk.NP.NP NP;
    private final Context Zd;
    private final du<com.bytedance.sdk.openadsdk.Zd.EW> lc;
    private final Map<String, AtomicInteger> oA = new ConcurrentHashMap();

    /* loaded from: classes.dex */
    public class EW extends dZO {
        private final com.bytedance.sdk.openadsdk.component.oA.EW NP;

        public EW(com.bytedance.sdk.openadsdk.component.oA.EW ew) {
            super("App Open Ad Write Cache");
            this.NP = ew;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (com.bytedance.sdk.openadsdk.common.EW.EW()) {
                    com.bytedance.sdk.openadsdk.common.EW.EW("tt_openad_materialMeta").EW(this.NP.NP().DF(), this.NP.lc());
                    return;
                }
                String jSONObject = com.bytedance.sdk.component.utils.EW.EW(this.NP.NP().Xlf()).toString();
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad_materialMeta", "material" + this.NP.EW(), jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface NP {
        void EW();

        void EW(@Nullable com.bytedance.sdk.openadsdk.PS.EW.NP np);
    }

    /* loaded from: classes.dex */
    public interface Zd {
        void EW(Bitmap bitmap);
    }

    /* loaded from: classes.dex */
    public interface lc {
        void EW();

        void EW(int i, String str);
    }

    private bTk(Context context) {
        if (context != null) {
            this.Zd = context.getApplicationContext();
        } else {
            this.Zd = PS.EW();
        }
        this.NP = new com.bytedance.sdk.openadsdk.NP.NP(10, 8, true);
        this.lc = PS.lc();
        com.bytedance.sdk.openadsdk.common.EW.EW("tt_openad_materialMeta", new EW.NP("tt_openad_materialMeta") { // from class: com.bytedance.sdk.openadsdk.component.bTk.1
            @Override // com.bytedance.sdk.openadsdk.common.EW.NP
            public String EW(String str) {
                return "tt_openad_materialMeta";
            }

            @Override // com.bytedance.sdk.openadsdk.common.EW.NP
            public String NP(String str) {
                return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("tt_openad_materialMeta", "material".concat(String.valueOf(str)), null);
            }

            @Override // com.bytedance.sdk.openadsdk.common.EW.NP
            public String Zd(String str) {
                return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("tt_openad_materialMeta", "ad_slot".concat(String.valueOf(str)), null);
            }

            @Override // com.bytedance.sdk.openadsdk.common.EW.NP
            public void EW(AdSlot adSlot, String str, String str2) {
                String codeId = adSlot.getCodeId();
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad_materialMeta", "material".concat(String.valueOf(codeId)), str);
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad_materialMeta", "ad_slot".concat(String.valueOf(codeId)), adSlot.toJsonObj().toString());
            }
        });
    }

    public boolean Zd(int i) {
        return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad", "image_has_cached".concat(String.valueOf(i)), false);
    }

    @Nullable
    public UtC bTk(int i) {
        String NP2 = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("tt_openad_materialMeta", "material".concat(String.valueOf(i)), null);
        if (!TextUtils.isEmpty(NP2)) {
            try {
                JSONObject EW2 = PS.lc().EW(new JSONObject(NP2));
                if (EW2.has("creatives")) {
                    return com.bytedance.sdk.openadsdk.core.model.EW.NP(EW2).oA();
                }
                return com.bytedance.sdk.openadsdk.core.NP.EW(EW2);
            } catch (Exception e) {
                ypP.EW("TTAppOpenAdCacheManager", e.getMessage());
            }
        }
        return null;
    }

    public void lc(int i) {
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad", "image_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    @Nullable
    public UtC oA(int i) {
        UtC bTk;
        if (com.bytedance.sdk.openadsdk.common.EW.EW()) {
            com.bytedance.sdk.openadsdk.core.model.EW EW2 = com.bytedance.sdk.openadsdk.common.EW.EW("tt_openad_materialMeta").EW(String.valueOf(i), false);
            if (EW2 != null) {
                bTk = EW2.oA();
            } else {
                bTk = null;
            }
        } else {
            bTk = bTk(i);
        }
        long EW3 = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad", "material_expiration_time".concat(String.valueOf(i)), -1L);
        if (System.currentTimeMillis() / 1000 < EW3 && bTk != null) {
            return bTk;
        }
        if (bTk != null || EW3 != -1) {
            oIF(i);
            if (bTk != null) {
                com.bytedance.sdk.openadsdk.component.Zd.EW.EW(bTk);
            }
        }
        return null;
    }

    public void oIF(int i) {
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad_materialMeta", "material".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad", "material_expiration_time".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad", "video_has_cached".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad", "image_has_cached".concat(String.valueOf(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.oA.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.oA.put(adSlot.getCodeId(), atomicInteger);
    }

    private int lc(AdSlot adSlot) {
        StringBuilder sb = new StringBuilder("material_expiration_time");
        sb.append(adSlot.getCodeId());
        return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad", sb.toString(), -1L) == -1 ? 0 : 1;
    }

    public static bTk EW(Context context) {
        if (EW == null) {
            synchronized (bTk.class) {
                try {
                    if (EW == null) {
                        EW = new bTk(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(@NonNull final UtC utC, final AdSlot adSlot, final rkJ rkj, final com.bytedance.sdk.openadsdk.core.model.EW ew) {
        final int KO = utC.KO();
        EW(utC, rkj, new NP() { // from class: com.bytedance.sdk.openadsdk.component.bTk.6
            @Override // com.bytedance.sdk.openadsdk.component.bTk.NP
            public void EW(com.bytedance.sdk.openadsdk.PS.EW.NP np) {
                com.bytedance.sdk.openadsdk.component.oA.EW ew2 = new com.bytedance.sdk.openadsdk.component.oA.EW(KO, utC, ew);
                bTk.this.EW(ew2);
                com.bytedance.sdk.openadsdk.component.Zd.EW.EW(ew2.NP(), 1, rkj);
                bTk.this.NP(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.bTk.NP
            public void EW() {
                bTk.this.NP(adSlot);
            }
        });
    }

    public boolean NP(int i) {
        return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad", "video_has_cached".concat(String.valueOf(i)), false);
    }

    public static void EW(UtC utC, Zd zd) {
        EW(utC, zd, 0);
    }

    private void NP(com.bytedance.sdk.openadsdk.component.oA.EW ew) {
        MP.EW(new EW(ew), 5);
    }

    public static void EW(UtC utC, final Zd zd, final int i) {
        String a = utC.kso().a();
        if (TextUtils.isEmpty(a)) {
            return;
        }
        com.bytedance.sdk.openadsdk.seu.Zd.EW(a).EW(utC.kso().C()).NP(utC.kso().j()).oA(jio.Zd(PS.EW())).Zd(jio.lc(PS.EW())).lc(2).EW(new com.bytedance.sdk.component.oA.dZO() { // from class: com.bytedance.sdk.openadsdk.component.bTk.3
            @Override // com.bytedance.sdk.component.oA.dZO
            public Bitmap EW(Bitmap bitmap) {
                if (i <= 0) {
                    return bitmap;
                }
                return com.bytedance.sdk.component.adexpress.Zd.EW.EW(PS.EW(), bitmap, i);
            }
        }).EW(new com.bytedance.sdk.openadsdk.seu.NP(utC, a, new Mw<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.component.bTk.2
            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(int i2, String str, @Nullable Throwable th) {
            }

            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(YB<Bitmap> yb) {
                Zd zd2;
                if (yb == null || yb.NP() == null || yb.lc() == null || (zd2 = Zd.this) == null) {
                    return;
                }
                zd2.EW(yb.NP());
            }
        }));
    }

    public boolean NP(UtC utC) {
        if (utC == null || utC.FEW() == null || utC.FEW().size() == 0 || TextUtils.isEmpty(utC.FEW().get(0).EW())) {
            return false;
        }
        Jjt jjt = utC.FEW().get(0);
        return EW(jjt.EW(), jjt.oIF());
    }

    public String NP() {
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            return name + "/openad_image_cache/";
        }
        return name + "//openad_image_cache/";
    }

    public void EW(final AdSlot adSlot) {
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        AtomicInteger atomicInteger = this.oA.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        }
        if (atomicInteger.get() + lc(adSlot) > 0) {
            return;
        }
        atomicInteger.incrementAndGet();
        this.oA.put(adSlot.getCodeId(), atomicInteger);
        final rkJ rkj = new rkJ();
        rkj.EW(xW.EW());
        fg fgVar = new fg();
        fgVar.AJB = rkj;
        fgVar.Zd = 2;
        fgVar.dZO = 2;
        this.lc.EW(adSlot, fgVar, 3, new du.EW() { // from class: com.bytedance.sdk.openadsdk.component.bTk.4
            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(int i, String str) {
                bTk.this.NP(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(com.bytedance.sdk.openadsdk.core.model.EW ew, com.bytedance.sdk.openadsdk.core.model.NP np) {
                if (ew != null && ew.lc() != null && ew.lc().size() != 0) {
                    UtC utC = ew.lc().get(0);
                    if (utC != null && utC.nt()) {
                        com.bytedance.sdk.openadsdk.component.oA.EW ew2 = new com.bytedance.sdk.openadsdk.component.oA.EW(utC.KO(), utC, ew);
                        bTk.this.EW(ew2);
                        com.bytedance.sdk.openadsdk.component.Zd.EW.EW(ew2.NP(), 1, rkj);
                        bTk.this.NP(adSlot);
                        return;
                    } else if (!UtC.oA(utC)) {
                        bTk.this.NP(utC, adSlot, rkj, ew);
                        return;
                    } else {
                        bTk.this.EW(utC, adSlot, rkj, ew);
                        return;
                    }
                }
                np.EW(-3);
                com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(@NonNull final UtC utC, final AdSlot adSlot, final rkJ rkj, final com.bytedance.sdk.openadsdk.core.model.EW ew) {
        final int KO = utC.KO();
        EW(utC, adSlot, rkj, new lc() { // from class: com.bytedance.sdk.openadsdk.component.bTk.5
            @Override // com.bytedance.sdk.openadsdk.component.bTk.lc
            public void EW() {
                com.bytedance.sdk.openadsdk.component.oA.EW ew2 = new com.bytedance.sdk.openadsdk.component.oA.EW(KO, utC, ew);
                bTk.this.EW(ew2);
                com.bytedance.sdk.openadsdk.component.Zd.EW.EW(ew2.NP(), 1, rkj);
                bTk.this.NP(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.bTk.lc
            public void EW(int i, String str) {
                bTk.this.NP(adSlot);
            }
        });
    }

    public void EW(@NonNull final UtC utC, AdSlot adSlot, final rkJ rkj, final lc lcVar) {
        final xW EW2 = xW.EW();
        final int KO = utC.KO();
        e05 kso = utC.kso();
        String q = kso.q();
        String p = kso.p();
        if (TextUtils.isEmpty(p)) {
            p = com.bytedance.sdk.component.utils.oA.EW(q);
        }
        final File EW3 = com.bytedance.sdk.openadsdk.component.oIF.EW.EW(p);
        if (EW3.exists()) {
            com.bytedance.sdk.openadsdk.component.oIF.EW.EW(EW3);
            EW(KO);
            long lc2 = EW2.lc();
            if (rkj != null) {
                rkj.EW(lc2);
                rkj.EW(1);
            }
            lcVar.EW();
            EW(utC, (Zd) null);
        } else if (PS.Zd().XiW(String.valueOf(KO)) && !com.bytedance.sdk.component.utils.Jjt.Zd(PS.EW())) {
            lcVar.EW(100, "OnlyWifi");
        } else {
            com.bytedance.sdk.openadsdk.core.Wd.EW.NP EW4 = UtC.EW(EW3.getParent(), utC);
            EW4.EW("material_meta", utC);
            EW4.EW("ad_slot", adSlot);
            com.bytedance.sdk.openadsdk.core.Wd.oA.EW.EW(EW4, new j02.a() { // from class: com.bytedance.sdk.openadsdk.component.bTk.7
                @Override // o.j02.a
                public void EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar2, int i) {
                    bTk.this.EW(KO);
                    long lc3 = EW2.lc();
                    com.bytedance.sdk.openadsdk.component.Zd.EW.NP(utC, lc3, true);
                    rkJ rkj2 = rkj;
                    if (rkj2 != null) {
                        rkj2.EW(lc3);
                        rkj.EW(2);
                    }
                    lcVar.EW();
                    bTk.EW(utC, (Zd) null);
                }

                @Override // o.j02.a
                public void NP(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar2, int i) {
                }

                @Override // o.j02.a
                public void EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar2, int i, String str) {
                    long lc3 = EW2.lc();
                    com.bytedance.sdk.openadsdk.component.Zd.EW.NP(utC, lc3, false);
                    rkJ rkj2 = rkj;
                    if (rkj2 != null) {
                        rkj2.EW(lc3);
                    }
                    lcVar.EW(i, str);
                    try {
                        if (EW3.exists() && EW3.isFile()) {
                            com.bytedance.sdk.component.utils.bTk.lc(EW3);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
            if (Build.VERSION.SDK_INT < 23) {
                EW(new File(bj9.a().getCacheDir(), "proxy_cache"));
                EW(KO);
                long lc3 = EW2.lc();
                com.bytedance.sdk.openadsdk.component.Zd.EW.NP(utC, lc3, true);
                if (rkj != null) {
                    rkj.EW(lc3);
                    rkj.EW(2);
                }
                lcVar.EW();
                EW(utC, (Zd) null);
            }
        }
    }

    public void EW(final UtC utC, final rkJ rkj, final NP np) {
        final xW EW2 = xW.EW();
        final int KO = utC.KO();
        Jjt jjt = utC.FEW().get(0);
        String oIF = jjt.oIF();
        String EW3 = jjt.EW();
        int NP2 = jjt.NP();
        int lc2 = jjt.lc();
        String EW4 = TextUtils.isEmpty(oIF) ? com.bytedance.sdk.component.utils.oA.EW(EW3) : oIF;
        if (TextUtils.isEmpty(EW4)) {
            if (np != null) {
                np.EW();
                return;
            }
            return;
        }
        File NP3 = com.bytedance.sdk.openadsdk.component.oIF.EW.NP(EW4);
        if (EW(EW3, oIF)) {
            lc(KO);
            long lc3 = EW2.lc();
            if (rkj != null) {
                rkj.EW(lc3);
                rkj.EW(1);
            }
            np.EW(null);
            return;
        }
        Wd.EW(new com.bytedance.sdk.openadsdk.PS.EW(EW3, jjt.oIF()), NP2, lc2, new Wd.EW() { // from class: com.bytedance.sdk.openadsdk.component.bTk.8
            @Override // com.bytedance.sdk.openadsdk.utils.Wd.EW
            @MainThread
            public void EW(@NonNull com.bytedance.sdk.openadsdk.PS.EW.NP np2) {
                if (np2.Zd()) {
                    bTk.this.lc(KO);
                    long lc4 = EW2.lc();
                    com.bytedance.sdk.openadsdk.component.Zd.EW.EW(utC, lc4, true);
                    rkJ rkj2 = rkj;
                    if (rkj2 != null) {
                        rkj2.EW(lc4);
                        rkj.EW(2);
                    }
                    np.EW(np2);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.Zd.EW.EW(utC, EW2.lc(), false);
                np.EW();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.Wd.EW
            @MainThread
            public void EW() {
                com.bytedance.sdk.openadsdk.component.Zd.EW.EW(utC, EW2.lc(), false);
                np.EW();
            }
        }, NP3.getParent());
    }

    public void EW(int i) {
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad", "video_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    public void EW(com.bytedance.sdk.openadsdk.component.oA.EW ew) {
        if (ew.NP() == null || UtC.bTk(ew.NP())) {
            return;
        }
        long oKG = ew.NP().oKG();
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad", "material_expiration_time" + ew.EW(), Long.valueOf(oKG));
        NP(ew);
    }

    @Nullable
    public String EW(UtC utC) {
        if (utC != null && utC.kso() != null && !TextUtils.isEmpty(utC.kso().q())) {
            String q = utC.kso().q();
            String p = utC.kso().p();
            if (TextUtils.isEmpty(p)) {
                p = com.bytedance.sdk.component.utils.oA.EW(q);
            }
            File EW2 = com.bytedance.sdk.openadsdk.component.oIF.EW.EW(p);
            if (EW2.exists() && EW2.isFile()) {
                return EW2.getAbsolutePath();
            }
        }
        return null;
    }

    public boolean EW(String str, String str2) {
        boolean z;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = com.bytedance.sdk.component.utils.oA.EW(str);
            }
            File NP2 = com.bytedance.sdk.openadsdk.component.oIF.EW.NP(str2);
            InputStream EW2 = com.bytedance.sdk.openadsdk.seu.Zd.EW(str, str2);
            if (EW2 != null) {
                try {
                    EW2.close();
                } catch (IOException e) {
                    ypP.EW("TTAppOpenAdCacheManager", e.getMessage());
                }
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (com.bytedance.sdk.openadsdk.seu.Zd.EW(str, str2, NP2.getParent())) {
                    return true;
                }
                if (new File(NP2.getPath() + ".0").exists()) {
                    return true;
                }
            }
            return z;
        } catch (Exception e2) {
            ypP.EW("TTAppOpenAdCacheManager", e2.getMessage());
            return false;
        }
    }

    public void EW(File file) {
        try {
            this.NP.EW(file);
        } catch (IOException e) {
            ypP.EW("TTAppOpenAdCacheManager", "trimFileCache fail", e);
        }
    }

    public void EW() {
        File[] listFiles;
        try {
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad_materialMeta");
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tt_openad");
        } catch (Throwable unused) {
        }
        try {
            File cacheDir = this.Zd.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (listFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.bTk.9
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file == null) {
                        return false;
                    }
                    String name = file.getName();
                    if (!name.contains("openad_image_cache") && !name.contains("openad_video_cache")) {
                        return false;
                    }
                    return true;
                }
            })) == null) {
                return;
            }
            for (File file : listFiles) {
                try {
                    com.bytedance.sdk.component.utils.bTk.lc(file);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
