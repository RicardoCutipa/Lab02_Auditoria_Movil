package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.mbridge.msdk.MBridgeConstans;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import o.e05;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private static final HashMap<String, EW> EW = new HashMap<>();
    private static final HashMap<String, NP> NP = new HashMap<>();
    private final NP Zd;
    private final Map<com.bytedance.sdk.openadsdk.core.model.UtC, Long> bTk = Collections.synchronizedMap(new HashMap());
    @SuppressLint({"StaticFieldLeak"})
    private final Context lc;
    private final String oA;

    /* renamed from: com.bytedance.sdk.openadsdk.common.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0142EW<T> {
        void EW(boolean z, T t);
    }

    private EW(Context context, String str) {
        this.lc = context;
        NP np = NP.get(str);
        this.Zd = np == null ? new NP(str) : np;
        this.oA = str;
    }

    private String lc() {
        return CacheDirFactory.getICacheDir(0).EW();
    }

    public void NP() {
        String str;
        File file;
        File[] listFiles;
        File dataDir;
        try {
            int i = Build.VERSION.SDK_INT;
            boolean oIF = com.bytedance.sdk.openadsdk.core.seu.oIF(this.oA);
            if (oIF) {
                str = "files";
            } else {
                str = "shared_prefs";
            }
            if (i >= 24) {
                dataDir = this.lc.getDataDir();
                file = new File(dataDir, str);
            } else {
                file = new File(this.lc.getDatabasePath("1").getParentFile().getParentFile(), str);
            }
            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.common.EW.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains(EW.this.oA);
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : listFiles) {
                    if (oIF) {
                        try {
                            com.bytedance.sdk.component.utils.bTk.lc(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        String replace = file2.getName().replace(".xml", "");
                        if (Build.VERSION.SDK_INT >= 24) {
                            this.lc.deleteSharedPreferences(replace);
                        } else {
                            this.lc.getSharedPreferences(replace, 0).edit().clear().apply();
                            com.bytedance.sdk.component.utils.bTk.lc(file2);
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File file3 = new File(lc());
            if (file3.exists() && file3.isDirectory()) {
                com.bytedance.sdk.component.utils.bTk.lc(file3);
            }
        } catch (Throwable unused3) {
        }
    }

    /* loaded from: classes.dex */
    public static class NP {
        protected final String EW;
        private final HashSet<String> dZO = new HashSet<>();
        String NP = "material_data";
        String lc = "has_played";
        String Zd = "create_time";
        String oA = "in_use_process";
        String bTk = "req_id";
        String oIF = "ad_slot";

        public NP(String str) {
            this.EW = TextUtils.isEmpty(str) ? "" : str;
        }

        public String EW(String str) {
            if (TextUtils.isEmpty(str)) {
                str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            return this.EW + "_cache_" + str;
        }

        public String NP(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP(EW(str), this.NP, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public String Zd(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP(EW(str), this.oIF, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public boolean bTk(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW(EW(str), this.lc, true);
            } catch (Throwable unused) {
                return true;
            }
        }

        public boolean dZO(String str) {
            String EW;
            String NP;
            try {
                EW = EW(str);
                NP = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP(EW, this.oA, "");
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(NP)) {
                return false;
            }
            if (NP.equals(com.bytedance.sdk.component.utils.PS.NP(com.bytedance.sdk.openadsdk.core.PS.EW())) && !this.dZO.contains(str)) {
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW(EW, this.oA, "");
                return false;
            }
            return true;
        }

        public String lc(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP(EW(str), this.bTk, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public long oA(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW(EW(str), this.Zd, 0L);
            } catch (Throwable unused) {
                return 0L;
            }
        }

        public void oIF(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW(EW(str), this.oA, com.bytedance.sdk.component.utils.PS.NP(com.bytedance.sdk.openadsdk.core.PS.EW()));
                this.dZO.add(str);
            } catch (Throwable unused) {
            }
        }

        public void seu(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW(EW(str));
                this.dZO.remove(str);
            } catch (Throwable unused) {
            }
        }

        public void EW(AdSlot adSlot, String str, String str2) {
            try {
                String codeId = adSlot.getCodeId();
                String EW = EW(codeId);
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW(EW, this.lc, Boolean.FALSE);
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW(EW, this.Zd, Long.valueOf(System.currentTimeMillis()));
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW(EW, this.NP, str);
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW(EW, this.oA, "");
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW(EW, this.bTk, str2);
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW(EW, this.oIF, adSlot.toJsonObj().toString());
                this.dZO.remove(codeId);
            } catch (Throwable unused) {
            }
        }
    }

    public boolean lc(String str) {
        return this.Zd.dZO(str);
    }

    public static boolean EW() {
        return com.bytedance.sdk.openadsdk.fg.EW.EW("material_cache_disk_format", 0) == 1;
    }

    public static EW EW(String str) {
        EW ew;
        HashMap<String, EW> hashMap = EW;
        EW ew2 = hashMap.get(str);
        if (ew2 == null) {
            synchronized (EW.class) {
                try {
                    ew = hashMap.get(str);
                    if (ew == null) {
                        ew = new EW(com.bytedance.sdk.openadsdk.core.PS.EW(), str);
                        hashMap.put(str, ew);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return ew;
        }
        return ew2;
    }

    public static void EW(String str, NP np) {
        NP.put(str, np);
    }

    public void EW(String str, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String lc = this.Zd.lc(str);
        String xU = utC != null ? utC.xU() : "";
        if (TextUtils.isEmpty(lc) || TextUtils.isEmpty(xU) || lc.equals(xU)) {
            this.Zd.seu(str);
        }
    }

    public void EW(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.EW ew) {
        if (ew == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        try {
            this.Zd.EW(adSlot, ew.dms(), ew.EW());
        } catch (Throwable unused) {
        }
    }

    public String EW(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (utC == null || utC.kso() == null || TextUtils.isEmpty(utC.kso().q())) {
            return null;
        }
        return EW(utC.kso().q(), utC.kso().p(), utC.eg());
    }

    private boolean NP(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (utC != null) {
            if (rHn.UtC(utC)) {
                return true;
            }
            e05 kso = utC.kso();
            if (kso != null) {
                return Build.VERSION.SDK_INT >= 23 || !TextUtils.isEmpty(EW(kso.q(), kso.p(), utC.eg()));
            }
        }
        return false;
    }

    public String EW(String str, String str2, int i) {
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

    public void NP(String str) {
        this.Zd.oIF(str);
    }

    public com.bytedance.sdk.openadsdk.core.model.EW EW(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.model.EW ew;
        AdSlot NP2;
        com.bytedance.sdk.openadsdk.core.model.UtC oA;
        try {
            String NP3 = this.Zd.NP(str);
            if (!TextUtils.isEmpty(NP3)) {
                JSONObject jSONObject = new JSONObject(NP3);
                if (jSONObject.has("cypher")) {
                    jSONObject = com.bytedance.sdk.openadsdk.core.PS.lc().EW(jSONObject);
                }
                if (jSONObject.has("creatives")) {
                    ew = com.bytedance.sdk.openadsdk.core.model.EW.NP(jSONObject);
                } else {
                    com.bytedance.sdk.openadsdk.core.model.UtC EW2 = com.bytedance.sdk.openadsdk.core.NP.EW(jSONObject);
                    com.bytedance.sdk.openadsdk.core.model.EW ew2 = new com.bytedance.sdk.openadsdk.core.model.EW();
                    ew2.EW(EW2);
                    ew = ew2;
                }
                if (ew != null && ew.Zd()) {
                    if (z) {
                        Iterator<com.bytedance.sdk.openadsdk.core.model.UtC> it2 = ew.lc().iterator();
                        while (it2.hasNext()) {
                            if (!NP(it2.next())) {
                                it2.remove();
                            }
                        }
                    }
                    if (ew.Zd()) {
                        String Zd = this.Zd.Zd(str);
                        if (!TextUtils.isEmpty(Zd) && (NP2 = com.bytedance.sdk.openadsdk.core.NP.NP(new JSONObject(Zd))) != null && (oA = ew.oA()) != null) {
                            oA.EW(NP2);
                        }
                        return ew;
                    }
                }
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.model.EW EW(String str, long j) {
        long oA = this.Zd.oA(str);
        boolean bTk = this.Zd.bTk(str);
        if (System.currentTimeMillis() - oA >= j || bTk) {
            return null;
        }
        return EW(str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final boolean z, final com.bytedance.sdk.openadsdk.core.model.UtC utC, final long j, String str) {
        Long remove = this.bTk.remove(utC);
        final long elapsedRealtime = remove == null ? 0L : SystemClock.elapsedRealtime() - remove.longValue();
        final String str2 = z ? "load_video_success" : "load_video_error";
        final String str3 = (z || str == null) ? null : str;
        com.bytedance.sdk.openadsdk.Wd.lc.EW(str2, false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.common.EW.2
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW(str2).NP(WDI.EW(z, utC, elapsedRealtime, j, str3).toString());
            }
        });
    }

    public void EW(final com.bytedance.sdk.openadsdk.core.model.UtC utC, final InterfaceC0142EW<Object> interfaceC0142EW) {
        this.bTk.put(utC, Long.valueOf(SystemClock.elapsedRealtime()));
        if (utC.kso() != null && !TextUtils.isEmpty(utC.kso().q())) {
            String q = utC.kso().q();
            File EW2 = EW(utC.kso().p(), utC.eg());
            com.bytedance.sdk.component.oIF.NP.EW Zd = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().Zd();
            Zd.NP(q);
            Zd.EW(EW2.getParent(), EW2.getName());
            Zd.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.common.EW.3
                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                    if (np.bTk() && np.oA() != null && np.oA().exists()) {
                        InterfaceC0142EW interfaceC0142EW2 = interfaceC0142EW;
                        if (interfaceC0142EW2 != null) {
                            interfaceC0142EW2.EW(true, null);
                        }
                        EW.this.EW(true, utC, np.EW(), np.NP());
                        return;
                    }
                    InterfaceC0142EW interfaceC0142EW3 = interfaceC0142EW;
                    if (interfaceC0142EW3 != null) {
                        interfaceC0142EW3.EW(false, null);
                    }
                    EW.this.EW(false, utC, np.EW(), np.NP());
                }

                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                    InterfaceC0142EW interfaceC0142EW2 = interfaceC0142EW;
                    if (interfaceC0142EW2 != null) {
                        interfaceC0142EW2.EW(false, null);
                    }
                    EW.this.EW(false, utC, -2L, iOException.getMessage());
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
}
