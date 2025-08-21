package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.EW;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import o.e05;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class Zd {
    @SuppressLint({"StaticFieldLeak"})
    private static volatile Zd EW;
    private final Context NP;
    private final Map<UtC, Long> Zd = Collections.synchronizedMap(new HashMap());
    private final EW.NP lc;

    private Zd(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = PS.EW();
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.NP = applicationContext;
        this.lc = new EW.NP("sp_full_screen_video");
    }

    private boolean NP(UtC utC) {
        if (utC != null) {
            if (rHn.lc(utC)) {
                return true;
            }
            e05 kso = utC.kso();
            if (kso != null) {
                if (Build.VERSION.SDK_INT < 23 && TextUtils.isEmpty(EW(kso.q(), kso.p(), utC.eg()))) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public void EW(String str, UtC utC) {
        if (com.bytedance.sdk.openadsdk.common.EW.EW()) {
            com.bytedance.sdk.openadsdk.common.EW.EW("sp_full_screen_video").EW(str, utC);
        } else if (TextUtils.isEmpty(str)) {
        } else {
            String lc = this.lc.lc(str);
            String xU = utC != null ? utC.xU() : "";
            if (TextUtils.isEmpty(lc) || TextUtils.isEmpty(xU) || lc.equals(xU)) {
                this.lc.seu(str);
            }
        }
    }

    public void EW() {
        File[] listFiles;
        String str;
        File file;
        File[] listFiles2;
        File dataDir;
        if (com.bytedance.sdk.openadsdk.common.EW.EW()) {
            com.bytedance.sdk.openadsdk.common.EW.EW("sp_full_screen_video").NP();
            return;
        }
        try {
            int i = Build.VERSION.SDK_INT;
            boolean oIF = com.bytedance.sdk.openadsdk.core.seu.oIF("sp_full_screen_video");
            if (oIF) {
                str = "files";
            } else {
                str = "shared_prefs";
            }
            if (i >= 24) {
                dataDir = this.NP.getDataDir();
                file = new File(dataDir, str);
            } else {
                file = new File(this.NP.getDatabasePath("1").getParentFile().getParentFile(), str);
            }
            if (file.exists() && file.isDirectory() && (listFiles2 = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.Zd.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains("sp_full_screen_video");
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : listFiles2) {
                    if (oIF) {
                        try {
                            com.bytedance.sdk.component.utils.bTk.lc(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        String replace = file2.getName().replace(".xml", "");
                        if (Build.VERSION.SDK_INT >= 24) {
                            this.NP.deleteSharedPreferences(replace);
                        } else {
                            this.NP.getSharedPreferences(replace, 0).edit().clear().apply();
                            com.bytedance.sdk.component.utils.bTk.lc(file2);
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File cacheDir = this.NP.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (listFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.Zd.2
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains("full_screen_video_cache");
                    }
                    return false;
                }
            })) == null) {
                return;
            }
            for (File file3 : listFiles) {
                try {
                    com.bytedance.sdk.component.utils.bTk.lc(file3);
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void EW(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.EW ew) {
        if (com.bytedance.sdk.openadsdk.common.EW.EW()) {
            com.bytedance.sdk.openadsdk.common.EW.EW("sp_full_screen_video").EW(adSlot, ew);
        } else if (ew == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
        } else {
            try {
                this.lc.EW(adSlot, ew.ypP().toString(), ew.EW());
            } catch (Throwable unused) {
            }
        }
    }

    public static Zd EW(Context context) {
        if (EW == null) {
            synchronized (Zd.class) {
                try {
                    if (EW == null) {
                        EW = new Zd(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public String EW(UtC utC) {
        if (com.bytedance.sdk.openadsdk.common.EW.EW()) {
            return com.bytedance.sdk.openadsdk.common.EW.EW("sp_full_screen_video").EW(utC);
        }
        if (utC == null || utC.kso() == null || TextUtils.isEmpty(utC.kso().q())) {
            return null;
        }
        return EW(utC.kso().q(), utC.kso().p(), utC.eg());
    }

    public String EW(String str, String str2, int i) {
        if (com.bytedance.sdk.openadsdk.common.EW.EW()) {
            return com.bytedance.sdk.openadsdk.common.EW.EW("sp_full_screen_video").EW(str, str2, i);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.component.utils.oA.EW(str);
        }
        File EW2 = EW(str2, i);
        if (EW2 == null || !EW2.exists() || !EW2.isFile() || EW2.length() <= 0) {
            return null;
        }
        return EW2.getAbsolutePath();
    }

    public com.bytedance.sdk.openadsdk.core.model.EW EW(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.model.EW ew;
        if (com.bytedance.sdk.openadsdk.common.EW.EW()) {
            com.bytedance.sdk.openadsdk.common.EW EW2 = com.bytedance.sdk.openadsdk.common.EW.EW("sp_full_screen_video");
            com.bytedance.sdk.openadsdk.core.model.EW EW3 = EW2.EW(str, 10500000L);
            if (z && EW3 != null && oA.NP() == 2 && EW2.lc(str)) {
                return null;
            }
            return EW3;
        }
        long oA = this.lc.oA(str);
        boolean bTk = this.lc.bTk(str);
        boolean dZO = this.lc.dZO(str);
        int NP = oA.NP();
        if (System.currentTimeMillis() - oA < 10500000 && !bTk && (!z || NP != 2 || !dZO)) {
            try {
                String NP2 = this.lc.NP(str);
                if (!TextUtils.isEmpty(NP2)) {
                    JSONObject jSONObject = new JSONObject(NP2);
                    if (jSONObject.has("cypher")) {
                        jSONObject = PS.lc().EW(jSONObject);
                    }
                    if (jSONObject.has("creatives")) {
                        ew = com.bytedance.sdk.openadsdk.core.model.EW.NP(jSONObject);
                    } else {
                        UtC EW4 = com.bytedance.sdk.openadsdk.core.NP.EW(jSONObject);
                        com.bytedance.sdk.openadsdk.core.model.EW ew2 = new com.bytedance.sdk.openadsdk.core.model.EW();
                        ew2.EW(EW4);
                        ew = ew2;
                    }
                    if (ew != null && ew.Zd()) {
                        Iterator<UtC> it2 = ew.lc().iterator();
                        while (it2.hasNext()) {
                            if (!NP(it2.next())) {
                                it2.remove();
                            }
                        }
                        if (ew.Zd()) {
                            return ew;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final boolean z, final UtC utC, final long j, String str) {
        Long remove = this.Zd.remove(utC);
        final long elapsedRealtime = remove == null ? 0L : SystemClock.elapsedRealtime() - remove.longValue();
        final String str2 = z ? "load_video_success" : "load_video_error";
        final String str3 = (z || str == null) ? null : str;
        com.bytedance.sdk.openadsdk.Wd.lc.EW(str2, false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.component.reward.Zd.3
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW(str2).NP(WDI.EW(z, utC, elapsedRealtime, j, str3).toString());
            }
        });
    }

    public void EW(final UtC utC, final EW.InterfaceC0142EW<Object> interfaceC0142EW) {
        if (com.bytedance.sdk.openadsdk.common.EW.EW()) {
            com.bytedance.sdk.openadsdk.common.EW.EW("sp_full_screen_video").EW(utC, interfaceC0142EW);
            return;
        }
        this.Zd.put(utC, Long.valueOf(SystemClock.elapsedRealtime()));
        if (utC.kso() != null && !TextUtils.isEmpty(utC.kso().q())) {
            String q = utC.kso().q();
            File EW2 = EW(utC.kso().p(), utC.eg());
            com.bytedance.sdk.component.oIF.NP.EW Zd = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().Zd();
            Zd.NP(q);
            Zd.EW(EW2.getParent(), EW2.getName());
            Zd.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.Zd.4
                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                    if (np.bTk() && np.oA() != null && np.oA().exists()) {
                        EW.InterfaceC0142EW interfaceC0142EW2 = interfaceC0142EW;
                        if (interfaceC0142EW2 != null) {
                            interfaceC0142EW2.EW(true, null);
                        }
                        Zd.this.EW(true, utC, np.EW(), np.NP());
                        return;
                    }
                    EW.InterfaceC0142EW interfaceC0142EW3 = interfaceC0142EW;
                    if (interfaceC0142EW3 != null) {
                        interfaceC0142EW3.EW(false, null);
                    }
                    Zd.this.EW(false, utC, np.EW(), np.NP());
                }

                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                    EW.InterfaceC0142EW interfaceC0142EW2 = interfaceC0142EW;
                    if (interfaceC0142EW2 != null) {
                        interfaceC0142EW2.EW(false, null);
                    }
                    Zd.this.EW(false, utC, -2L, iOException.getMessage());
                }
            });
            return;
        }
        if (interfaceC0142EW != null) {
            interfaceC0142EW.EW(false, null);
        }
        EW(false, utC, -1L, null);
    }

    private File EW(String str, int i) {
        return new File(CacheDirFactory.getICacheDir(i).EW(), str);
    }

    public void EW(String str) {
        if (com.bytedance.sdk.openadsdk.common.EW.EW()) {
            com.bytedance.sdk.openadsdk.common.EW.EW("sp_full_screen_video").NP(str);
        } else {
            this.lc.oIF(str);
        }
    }
}
