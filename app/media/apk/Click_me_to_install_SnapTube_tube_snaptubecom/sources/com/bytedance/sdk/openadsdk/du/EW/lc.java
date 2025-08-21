package com.bytedance.sdk.openadsdk.du.EW;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.PVN;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.settings.seu;
import com.bytedance.sdk.openadsdk.du.NP.EW;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class lc {
    private static volatile lc EW;
    private String NP;
    private String Zd;
    private String lc;
    private final Set<String> oA = Collections.synchronizedSet(new HashSet());

    private String Zd() {
        if (TextUtils.isEmpty(this.NP)) {
            try {
                File file = new File(PS.EW().getCacheDir(), Format.Fields.PLAYABLE);
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.NP = file.getAbsolutePath();
            } catch (Throwable th) {
                ypP.EW("PlayableResManager", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.NP;
    }

    private String bTk() {
        if (TextUtils.isEmpty(this.Zd)) {
            String str = Zd() + File.separator + "pregames";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.Zd = str;
        }
        return this.Zd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc() {
        MP.EW(new dZO("pag_plb_res_check") { // from class: com.bytedance.sdk.openadsdk.du.EW.lc.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.du.NP.EW NP = com.bytedance.sdk.openadsdk.du.NP.EW.NP(com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("pag_plb_config", GuardianManager.MODEL, ""));
                if (NP != null) {
                    lc.this.EW(NP, null, 0);
                }
            }
        });
    }

    private String oA() {
        if (TextUtils.isEmpty(this.lc)) {
            String str = Zd() + File.separator + "common";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.lc = str;
        }
        return this.lc;
    }

    public void NP() {
        if (seu.EW() && com.bytedance.sdk.openadsdk.fg.EW.EW("plb_res_enable", 0) == 1) {
            long currentTimeMillis = System.currentTimeMillis() - com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("pag_plb_config", "last_update_time", 0L);
            final String EW2 = com.bytedance.sdk.openadsdk.fg.EW.EW("plb_res", "");
            long EW3 = com.bytedance.sdk.openadsdk.fg.EW.EW("plb_res_fetch_interval", 3600000);
            if (currentTimeMillis < ((EW3 <= 0 || EW3 > 259200000) ? 3600000L : 3600000L) || TextUtils.isEmpty(EW2)) {
                return;
            }
            int EW4 = com.bytedance.sdk.openadsdk.fg.EW.EW("plb_res_delay_fetch_time", 0);
            if (EW4 <= 0) {
                NP(EW2);
            } else {
                Wd.NP().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.EW.lc.3
                    @Override // java.lang.Runnable
                    public void run() {
                        lc.this.NP(EW2);
                    }
                }, EW4);
            }
        }
    }

    private static String lc(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf("?");
        if (indexOf != -1) {
            str = str.substring(0, indexOf);
        }
        int lastIndexOf = str.lastIndexOf(".");
        if (lastIndexOf == -1) {
            return "";
        }
        return "." + str.substring(lastIndexOf + 1);
    }

    public static lc EW() {
        if (EW == null) {
            synchronized (lc.class) {
                try {
                    if (EW == null) {
                        EW = new lc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(final String str) {
        MP.EW(new dZO("pag_plb_update_config") { // from class: com.bytedance.sdk.openadsdk.du.EW.lc.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.oIF.NP.NP lc = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().lc();
                try {
                    lc.NP(com.bytedance.sdk.openadsdk.dZO.Zd.EW(lc, str));
                    com.bytedance.sdk.component.oIF.NP EW2 = lc.EW();
                    if (EW2 != null && EW2.bTk()) {
                        String Zd = EW2.Zd();
                        com.bytedance.sdk.openadsdk.du.NP.EW NP = com.bytedance.sdk.openadsdk.du.NP.EW.NP(Zd);
                        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("pag_plb_config", "last_update_time", Long.valueOf(System.currentTimeMillis()));
                        if (NP != null) {
                            com.bytedance.sdk.openadsdk.du.NP.EW NP2 = com.bytedance.sdk.openadsdk.du.NP.EW.NP(com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("pag_plb_config", GuardianManager.MODEL, ""));
                            if (NP2 != null && NP.EW().equals(NP2.EW())) {
                                return;
                            }
                            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("pag_plb_config", GuardianManager.MODEL, Zd);
                            lc.this.EW(NP, NP2, 1);
                        }
                    }
                } catch (Exception e) {
                    ypP.EW("PlayableResManager", e.getMessage());
                }
            }
        });
    }

    public void EW(Map<String, String> map) {
        File[] listFiles;
        if (seu.EW() && com.bytedance.sdk.openadsdk.fg.EW.EW("plb_res_enable", 0) == 1) {
            String bTk = bTk();
            if (!TextUtils.isEmpty(bTk)) {
                File file = new File(bTk);
                if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                    for (File file2 : listFiles) {
                        if (file2 != null) {
                            try {
                                File EW2 = com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW(file2);
                                if (EW2 != null && EW2.exists()) {
                                    map.put(file2.getName(), EW2.getAbsolutePath());
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
            int EW3 = com.bytedance.sdk.openadsdk.fg.EW.EW("plb_res_delay_fetch_time", 0);
            if (EW3 <= 0) {
                lc();
            } else {
                Wd.NP().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.EW.lc.1
                    @Override // java.lang.Runnable
                    public void run() {
                        lc.this.lc();
                    }
                }, EW3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void EW(com.bytedance.sdk.openadsdk.du.NP.EW ew, @Nullable com.bytedance.sdk.openadsdk.du.NP.EW ew2, int i) {
        List<EW.C0172EW> list = null;
        EW(ew.NP(), ew2 == null ? null : ew2.NP(), 1, i);
        List<EW.C0172EW> lc = ew.lc();
        if (ew2 != null) {
            list = ew2.lc();
        }
        EW(lc, list, 2, i);
    }

    private void EW(@Nullable List<EW.C0172EW> list, @Nullable List<EW.C0172EW> list2, int i, int i2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String oA = i == 1 ? oA() : bTk();
        for (EW.C0172EW c0172ew : list) {
            String EW2 = c0172ew.EW();
            String EW3 = com.bytedance.sdk.component.oA.lc.lc.lc.EW(EW2);
            if (!TextUtils.isEmpty(EW3)) {
                if (i == 1) {
                    EW3 = EW3 + lc(EW2);
                }
                String str = EW3;
                File file = new File(oA, str);
                boolean exists = file.exists();
                if (i2 == 1) {
                    if (exists && list2 != null && list2.contains(c0172ew)) {
                        com.bytedance.sdk.openadsdk.core.Wd.lc.EW.lc(file);
                    }
                    EW(EW2, oA, str, i, file, exists);
                } else if (!exists) {
                    EW(EW2, oA, str, i, file, exists);
                }
            }
        }
    }

    private void EW(final String str, final String str2, final String str3, final int i, final File file, final boolean z) {
        String concat;
        if (this.oA.contains(str)) {
            return;
        }
        if (i == 2) {
            concat = str3 + ".zip";
        } else {
            concat = z ? "tmp".concat(String.valueOf(str3)) : str3;
        }
        this.oA.add(str);
        com.bytedance.sdk.component.oIF.NP.EW Zd = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().Zd();
        Zd.NP(str);
        Zd.EW(str2, concat);
        final com.bytedance.sdk.component.oIF.NP EW2 = Zd.EW();
        this.oA.remove(str);
        if (EW2 != null && EW2.bTk() && EW2.oA() != null && EW2.oA().exists()) {
            if (i == 2) {
                MP.NP(new dZO("downloadZip") { // from class: com.bytedance.sdk.openadsdk.du.EW.lc.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (z) {
                                file.delete();
                            }
                            String str4 = str2 + File.separator + str3;
                            PVN.EW(EW2.oA().getAbsolutePath(), str4);
                            File file2 = new File(str4);
                            File EW3 = com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW(file2);
                            if (EW3 != null && EW3.exists()) {
                                com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().lc().put(file2.getName(), EW3.getAbsolutePath());
                            }
                            com.bytedance.sdk.openadsdk.core.Wd.lc.EW.NP(file2);
                        } catch (Throwable th) {
                            ypP.EW("PlayableResManager", "unzip error: ", th, "tp=", Integer.valueOf(i), ", url=", str);
                        }
                        try {
                            EW2.oA().delete();
                        } catch (Throwable unused) {
                        }
                    }
                });
                return;
            } else if (z) {
                file.delete();
                EW2.oA().renameTo(file);
                return;
            } else {
                return;
            }
        }
        File file2 = new File(str2 + File.separator + str3 + ".tmp");
        if (file2.exists()) {
            try {
                file2.delete();
            } catch (Throwable unused) {
            }
        }
    }

    public WebResourceResponse EW(String str) {
        if (seu.EW() && com.bytedance.sdk.openadsdk.fg.EW.EW("plb_res_enable", 0) == 1) {
            String EW2 = com.bytedance.sdk.component.oA.lc.lc.lc.EW(str);
            if (TextUtils.isEmpty(EW2)) {
                return null;
            }
            String oA = oA();
            File file = new File(oA, EW2 + lc(str));
            if (file.exists()) {
                try {
                    return new WebResourceResponse(com.bytedance.sdk.component.utils.Wd.EW(PS.EW(), str), "UTF-8", new FileInputStream(file));
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }
}
