package com.bytedance.sdk.openadsdk.core.Zd;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.bTk;
import com.bytedance.sdk.component.utils.oA;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.Wd.EW.Zd;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd.lc.lc;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.multipro.NP;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private final List<String> EW = new CopyOnWriteArrayList();
    private final lc NP = new lc(5, 5, true);
    private final ConcurrentHashMap<String, Long> lc = new ConcurrentHashMap<>();

    /* renamed from: com.bytedance.sdk.openadsdk.core.Zd.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0153EW {
        private static final EW EW = new EW();
    }

    private boolean lc(String str) {
        return !this.EW.contains(str);
    }

    public File NP(String str) {
        String str2;
        String EW = oA.EW(str);
        if (EW == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (NP.lc()) {
            str2 = name + "/music/";
        } else {
            str2 = name + "//music/";
        }
        return bTk.EW(PS.EW(), NP.lc(), str2, EW);
    }

    public void lc() {
        com.bytedance.sdk.openadsdk.Wd.lc.EW("music_preload_start", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.core.Zd.EW.2
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                Zd EW = Zd.NP().EW("music_preload_start");
                EW.EW();
                return EW;
            }
        });
    }

    public static EW EW() {
        return C0153EW.EW;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.model.EW ew) {
        List<UtC> lc = ew.lc();
        if (lc == null || lc.size() == 0) {
            return;
        }
        for (int i = 0; i < lc.size(); i++) {
            UtC utC = lc.get(i);
            if (utC != null) {
                EW(utC);
            }
        }
    }

    public InputStream EW(String str) {
        File NP = NP(str);
        if (NP != null && EW(NP)) {
            try {
                return new FileInputStream(NP);
            } catch (Exception e) {
                ypP.EW("MusicCacheManager", e.getMessage());
            }
        }
        return null;
    }

    public void NP() {
        File EW = EW(PS.EW(), NP.lc());
        EW.getAbsolutePath();
        try {
            this.NP.EW(EW);
        } catch (IOException e) {
            ypP.EW("MusicCacheManager", "trimFileCache fail", e);
        }
    }

    private void EW(UtC utC) {
        UtC.EW Uo;
        String YB;
        if (utC == null || (Uo = utC.Uo()) == null || (YB = Uo.YB()) == null || !YB.contains("music_url")) {
            return;
        }
        lc();
        String Zd = Uo.Zd();
        if (TextUtils.isEmpty(Zd)) {
            try {
                new JSONObject().put(DbParams.KEY_CHANNEL_RESULT, 0);
            } catch (JSONException e) {
                ypP.EW("MusicCacheManager", e.getMessage());
            }
            EW(0, -1L, Sdk.SDKError.Reason.AD_NO_FILL_VALUE, "music url string is null");
            return;
        }
        File NP = NP(Zd);
        if (NP == null) {
            return;
        }
        NP.getPath();
        if (EW(NP)) {
            EW(2, -1L, -1, null);
        } else {
            EW(utC, Zd, NP);
        }
    }

    private boolean EW(File file) {
        return file.exists() && file.length() != 0;
    }

    private void EW(UtC utC, String str, File file) {
        if (lc(str)) {
            this.lc.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            com.bytedance.sdk.component.oIF.NP.EW Zd = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().Zd();
            Zd.NP(str);
            Zd.EW(file.getParent(), file.getName());
            Zd.lc(str);
            this.EW.add(str);
            Zd.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.Zd.EW.1
                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                    np.lc();
                    np.EW();
                    String lc = lcVar.lc();
                    Long l = (Long) EW.this.lc.get(lc);
                    if (np.bTk() && np.oA() != null && np.oA().exists()) {
                        np.oA();
                        if (l != null) {
                            EW.this.lc.remove(lc);
                            EW.this.EW(1, SystemClock.elapsedRealtime() - l.longValue(), -1, null);
                        }
                        try {
                            bTk.NP(np.oA());
                        } catch (IOException e) {
                            ypP.EW("MusicCacheManager", e.getMessage());
                        }
                    }
                    if (np.bTk() || l == null) {
                        return;
                    }
                    EW.this.EW(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                }

                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                    Long l = (Long) EW.this.lc.get(lcVar.lc());
                    if (l != null) {
                        EW.this.EW(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                    }
                }
            });
        }
    }

    private File EW(Context context, boolean z) {
        String str;
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (NP.lc()) {
            str = name + "/music";
        } else {
            str = name + "//music";
        }
        return bTk.EW(context, z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final int i, final long j, final int i2, final String str) {
        com.bytedance.sdk.openadsdk.Wd.lc.EW("music_preload_finish", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.core.Zd.EW.3
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(DbParams.KEY_CHANNEL_RESULT, i);
                long j2 = j;
                if (j2 != -1) {
                    jSONObject.put("load_duration", j2);
                }
                Zd NP = Zd.NP().EW("music_preload_finish").NP(jSONObject.toString());
                if (!TextUtils.isEmpty(str)) {
                    NP.NP(i2);
                    NP.bTk(str);
                }
                NP.EW();
                return NP;
            }
        });
    }

    public void EW(final boolean z) {
        com.bytedance.sdk.openadsdk.Wd.lc.EW("music_cache", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.core.Zd.EW.4
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(DbParams.KEY_CHANNEL_RESULT, z);
                Zd NP = Zd.NP().EW("music_cache").NP(jSONObject.toString());
                NP.EW();
                return NP;
            }
        });
    }
}
