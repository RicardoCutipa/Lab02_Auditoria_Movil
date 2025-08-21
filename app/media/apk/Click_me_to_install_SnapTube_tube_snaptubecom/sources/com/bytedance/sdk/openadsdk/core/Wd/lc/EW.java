package com.bytedance.sdk.openadsdk.core.Wd.lc;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.PVN;
import com.bytedance.sdk.component.utils.Wd;
import com.bytedance.sdk.component.utils.bTk;
import com.bytedance.sdk.component.utils.oA;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.du.EW.Zd;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private static volatile EW EW;
    private String NP;
    private final Map<UtC, NP> lc = new ConcurrentHashMap();
    private final Map<String, JSONObject> Zd = new ConcurrentHashMap();
    private final AtomicBoolean oA = new AtomicBoolean(false);
    private final Set<String> bTk = Collections.synchronizedSet(new HashSet());
    private final ConcurrentHashMap<String, com.bytedance.sdk.component.oIF.NP.EW> oIF = new ConcurrentHashMap<>();
    private final Map<String, String> dZO = new ConcurrentHashMap();

    /* renamed from: com.bytedance.sdk.openadsdk.core.Wd.lc.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0151EW {
    }

    /* loaded from: classes.dex */
    public static class NP {
        long EW;
        long NP;
        long Zd;
        long lc;

        private NP() {
        }

        public long EW() {
            return this.NP - this.EW;
        }

        public long NP() {
            return this.Zd - this.lc;
        }

        public NP Zd(long j) {
            this.Zd = j;
            return this;
        }

        public NP lc(long j) {
            this.lc = j;
            return this;
        }

        public NP EW(long j) {
            this.EW = j;
            return this;
        }

        public NP NP(long j) {
            this.NP = j;
            return this;
        }
    }

    private EW() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File Zd(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        return oA(file2) ? file2 : new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    public static void lc(File file) {
        try {
            if (!file.exists() || file.setLastModified(System.currentTimeMillis())) {
                return;
            }
            file.renameTo(file);
            file.lastModified();
        } catch (Throwable unused) {
        }
    }

    private boolean oA(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    public void NP() {
        if (this.oA.get()) {
            return;
        }
        MP.EW(new dZO("PlayableCache_init") { // from class: com.bytedance.sdk.openadsdk.core.Wd.lc.EW.1
            @Override // java.lang.Runnable
            public void run() {
                File[] listFiles;
                try {
                    String Zd = EW.this.Zd();
                    if (!TextUtils.isEmpty(Zd)) {
                        File file = new File(Zd);
                        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                            for (File file2 : listFiles) {
                                if (file2 != null) {
                                    try {
                                        File EW2 = EW.EW(file2);
                                        if (EW2 != null && EW2.exists()) {
                                            EW.this.dZO.put(file2.getName(), EW2.getAbsolutePath());
                                        }
                                        EW.this.EW(EW.this.Zd(EW2), true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                com.bytedance.sdk.openadsdk.du.EW.lc.EW().EW(EW.this.dZO);
                EW.this.oA.set(true);
            }
        });
    }

    private String oA() {
        if (TextUtils.isEmpty(this.NP)) {
            try {
                File file = new File(PS.EW().getCacheDir(), Format.Fields.PLAYABLE);
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.NP = file.getAbsolutePath();
            } catch (Throwable th) {
                ypP.EW("PlayableCache", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.NP;
    }

    public static void NP(File file) {
        lc(file);
        try {
            seu.NP().Wd().EW(file);
        } catch (Throwable unused) {
        }
    }

    public static EW EW() {
        if (EW == null) {
            synchronized (EW.class) {
                try {
                    if (EW == null) {
                        EW = new EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Zd() {
        File file = new File(oA(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public void NP(UtC utC) {
        if (utC == null || utC.kso() == null || TextUtils.isEmpty(utC.kso().z()) || !com.bytedance.sdk.openadsdk.fg.EW.EW("can_cancel_playable", false)) {
            return;
        }
        com.bytedance.sdk.component.oIF.NP.EW ew = this.oIF.get(utC.kso().z());
        if (ew != null) {
            ew.NP();
        }
    }

    public Map<String, String> lc() {
        return this.dZO;
    }

    public boolean EW(UtC utC) {
        if (this.oA.get() && utC != null && utC.kso() != null && utC.kso().z() != null) {
            try {
                if (!TextUtils.isEmpty(this.dZO.get(oA.EW(utC.kso().z())))) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject EW(File file, boolean z) {
        byte[] Zd;
        String NP2;
        try {
            if (!oA(file) || (Zd = bTk.Zd(file)) == null || Zd.length <= 0) {
                return null;
            }
            if (TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat")) {
                NP2 = com.bytedance.sdk.component.utils.EW.lc(new String(Zd));
            } else {
                NP2 = com.bytedance.sdk.component.Zd.EW.NP(new String(Zd), com.bytedance.sdk.openadsdk.core.EW.NP());
            }
            if (TextUtils.isEmpty(NP2)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(NP2);
            if (z && jSONObject.length() > 0) {
                this.Zd.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public WebResourceResponse EW(String str, String str2, String str3) {
        WebResourceResponse EW2;
        File EW3;
        try {
            EW2 = com.bytedance.sdk.openadsdk.du.EW.lc.EW().EW(str3);
        } catch (Throwable th) {
            ypP.EW("PlayableCache", "playable intercept error: ", th);
        }
        if (EW2 != null) {
            return EW2;
        }
        if (this.oA.get() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                if ((str3.startsWith(Format.DOWNLOAD_HTTP) || str3.startsWith(Format.DOWNLOAD_HTTPS)) && str3.contains("?")) {
                    str3 = str3.split("\\?")[0];
                    if (str3.endsWith("/")) {
                        str3 = str3.substring(0, str3.length() - 1);
                    }
                }
            } catch (Throwable unused) {
            }
            String EW4 = Wd.EW(PS.EW(), str3);
            com.bytedance.sdk.openadsdk.Wd.lc.lc(EW4, str3);
            if (TextUtils.isEmpty(EW4)) {
                return null;
            }
            String EW5 = oA.EW(str);
            if (TextUtils.isEmpty(EW5)) {
                return null;
            }
            String str4 = this.dZO.get(EW5);
            if (!TextUtils.isEmpty(str4)) {
                EW3 = new File(str4);
            } else {
                EW3 = EW(new File(Zd(), EW5));
                if (EW3 != null && EW3.exists()) {
                    this.dZO.put(EW5, EW3.getAbsolutePath());
                }
            }
            if (EW3 != null && EW3.exists()) {
                String EW6 = EW(str2);
                if (TextUtils.isEmpty(EW6)) {
                    return null;
                }
                String replace = str3.replace(EW6, "");
                if (!TextUtils.isEmpty(replace) && !replace.startsWith(Format.DOWNLOAD_HTTPS) && !replace.startsWith(Format.DOWNLOAD_HTTP)) {
                    File file = new File(EW3, replace);
                    if (file.exists() && EW(EW5, replace, file) && file.getCanonicalPath().startsWith(EW3.getCanonicalPath())) {
                        return new WebResourceResponse(EW4, "utf-8", new FileInputStream(file));
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static File EW(File file) {
        File[] listFiles;
        if (file != null && file.isDirectory() && (listFiles = file.listFiles()) != null && listFiles.length != 0) {
            for (File file2 : listFiles) {
                if (file2 != null && file2.isFile() && Constants.AD_INDEX_FILE_NAME.equals(file2.getName())) {
                    return file;
                }
            }
            for (File file3 : listFiles) {
                if (file3 != null && file3.isDirectory()) {
                    return EW(file3);
                }
            }
        }
        return null;
    }

    private String EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\?");
        if (split != null && split.length == 2) {
            String str2 = split[0];
            if (str2 != null && str2.endsWith("/")) {
                str = str.substring(0, split.length - 1);
            }
            String str3 = split[0];
            if (str3 != null && str3.endsWith(Constants.AD_INDEX_FILE_NAME)) {
                str = split[0];
            }
        }
        return str.replace(Constants.AD_INDEX_FILE_NAME, "");
    }

    private boolean EW(String str, String str2, File file) {
        if (file != null && file.exists()) {
            JSONObject jSONObject = this.Zd.get(str);
            if (jSONObject == null) {
                return true;
            }
            String optString = jSONObject.optString(str2);
            if (optString != null && optString.equalsIgnoreCase(oA.EW(file))) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"[ByDesign4.2]BadDomainNameVerifier"})
    public void EW(final UtC utC, final InterfaceC0151EW interfaceC0151EW) {
        File file;
        if (Zd.EW().NP() && utC != null && rHn.bTk(utC) && utC.DF() != null && !TextUtils.isEmpty(utC.DF().getBidAdm())) {
            com.bytedance.sdk.openadsdk.core.Wd.lc.NP.EW(utC, -705, "server bidding pre render");
            EW(interfaceC0151EW, false);
        } else if (utC != null && utC.kso() != null && !TextUtils.isEmpty(utC.kso().z())) {
            final String z = utC.kso().z();
            if (this.bTk.contains(z)) {
                return;
            }
            this.lc.put(utC, new NP().EW(System.currentTimeMillis()));
            com.bytedance.sdk.openadsdk.core.Wd.lc.NP.EW(utC);
            String EW2 = oA.EW(z);
            final File file2 = new File(Zd(), EW2);
            String str = this.dZO.get(EW2);
            if (TextUtils.isEmpty(str)) {
                file = EW(file2);
                if (file != null && file.exists()) {
                    this.dZO.put(EW2, file.getAbsolutePath());
                }
            } else {
                file = new File(str);
            }
            if (file != null && file.exists()) {
                com.bytedance.sdk.openadsdk.core.Wd.lc.NP.EW(utC, -702, (String) null);
                lc(file2);
                this.lc.remove(utC);
                EW(interfaceC0151EW, true);
                return;
            }
            try {
                bTk.lc(file2);
            } catch (Throwable unused) {
            }
            this.bTk.add(z);
            String oA = oA();
            File file3 = new File(oA, EW2 + ".zip");
            com.bytedance.sdk.component.oIF.NP.EW Zd = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().Zd();
            this.oIF.put(z, Zd);
            Zd.NP(z);
            Zd.EW(file3.getParent(), file3.getName());
            Zd.EW(7);
            Zd.EW("playable_download");
            Zd.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.Wd.lc.EW.2
                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, final com.bytedance.sdk.component.oIF.NP np) {
                    EW.this.bTk.remove(z);
                    EW.this.oIF.remove(z);
                    final NP np2 = (NP) EW.this.lc.remove(utC);
                    if (np2 != null) {
                        np2.NP(System.currentTimeMillis());
                    }
                    if (np.bTk() && np.oA() != null && np.oA().exists()) {
                        MP.NP(new dZO("downloadZip") { // from class: com.bytedance.sdk.openadsdk.core.Wd.lc.EW.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                boolean z2;
                                long j;
                                long j2;
                                try {
                                    NP np3 = np2;
                                    if (np3 != null) {
                                        np3.lc(System.currentTimeMillis());
                                    }
                                    PVN.EW(np.oA().getAbsolutePath(), file2.getAbsolutePath());
                                    NP np4 = np2;
                                    if (np4 != null) {
                                        np4.Zd(System.currentTimeMillis());
                                    }
                                    NP np5 = np2;
                                    if (np5 != null) {
                                        j = np5.EW();
                                        j2 = np2.NP();
                                    } else {
                                        j = 0;
                                        j2 = 0;
                                    }
                                    com.bytedance.sdk.openadsdk.core.Wd.lc.NP.EW(utC, j, j2);
                                    EW.NP(file2);
                                    z2 = true;
                                    try {
                                        File EW3 = EW.EW(file2);
                                        if (EW3 != null && EW3.exists()) {
                                            EW.this.dZO.put(file2.getName(), EW3.getAbsolutePath());
                                        }
                                        EW.this.EW(EW.this.Zd(EW3), true);
                                    } catch (Throwable unused2) {
                                    }
                                } catch (Throwable th) {
                                    ypP.EW("PlayableCache", "unzip error: ", th);
                                    com.bytedance.sdk.openadsdk.core.Wd.lc.NP.EW(utC, -704, th.getMessage());
                                    z2 = false;
                                }
                                try {
                                    np.oA().delete();
                                } catch (Throwable unused3) {
                                }
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                EW.this.EW(interfaceC0151EW, z2);
                            }
                        });
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.Wd.lc.NP.EW(utC, np.EW() != 0 ? np.EW() : -700, (String) null);
                    EW.this.EW(interfaceC0151EW, false);
                }

                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                    EW.this.bTk.remove(z);
                    EW.this.oIF.remove(z);
                    EW.this.lc.remove(utC);
                    com.bytedance.sdk.openadsdk.core.Wd.lc.NP.EW(utC, -700, iOException.getMessage());
                    EW.this.EW(interfaceC0151EW, false);
                }
            });
        } else {
            com.bytedance.sdk.openadsdk.core.Wd.lc.NP.EW(utC, -701, (String) null);
            EW(interfaceC0151EW, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final InterfaceC0151EW interfaceC0151EW, final boolean z) {
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.lc.EW.3
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }
}
