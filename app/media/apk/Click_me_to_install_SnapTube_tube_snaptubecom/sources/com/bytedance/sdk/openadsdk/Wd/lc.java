package com.bytedance.sdk.openadsdk.Wd;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.Wd.EW.Zd;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.fg;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.File;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    private static volatile lc EW;

    private lc() {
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

    public static void NP(final UtC utC) {
        if (WDI.EW(utC) == null || TextUtils.isEmpty(utC.Dz())) {
            return;
        }
        EW("download_gecko_start", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.18
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", UtC.this.eZ());
                jSONObject.put(BaseYoutubeDataAdapter.YTB_CHANNEL_TITLE, UtC.this.Dz());
                return Zd.NP().EW("download_gecko_start").EW(UtC.this.Jr()).NP(jSONObject.toString());
            }
        });
    }

    public static void Zd() {
        EW("disk_log", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.11
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                File[] listFiles;
                JSONObject jSONObject = new JSONObject();
                File file = new File(CacheDirFactory.getRootDir());
                long j = 0;
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        long EW2 = lc.EW(file2);
                        j += EW2;
                        jSONObject.put(file2.getName(), EW2);
                    }
                }
                if (j < 524288000) {
                    return null;
                }
                return Zd.NP().EW("disk_log").NP(jSONObject.toString());
            }
        });
    }

    private boolean lc(Zd zd) {
        return zd == null;
    }

    public void lc() {
        EW("blind_mode_status", true, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.9
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                return Zd.NP().EW("blind_mode_status");
            }
        });
    }

    public static void lc(final String str, final String str2) {
        EW("playable_url_mime", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.16
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    String str3 = str;
                    Object obj = "not validate";
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "not validate";
                    }
                    jSONObject.put("original_mime", str3);
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str2));
                    if (!TextUtils.isEmpty(mimeTypeFromExtension)) {
                        obj = mimeTypeFromExtension;
                    }
                    jSONObject.put("new_mime", obj);
                    jSONObject.put("url", str2);
                    jSONObject.put("is_same", str3.equals(obj) ? 1 : 0);
                } catch (Throwable unused) {
                }
                return Zd.NP().EW("playable_url_mime").NP(jSONObject.toString());
            }
        });
    }

    public void NP(final Zd zd) {
        if (lc(zd)) {
            return;
        }
        zd.EW("show_backup_endcard");
        PS.oA().EW(new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.21
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                return zd;
            }
        });
    }

    public static void EW(final UtC utC) {
        if (utC == null) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        EW("bidding_receive", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.1
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reveice_ts", currentTimeMillis);
                if (utC.Jr() == 3) {
                    jSONObject.put("is_icon_only", utC.nt() ? 1 : 0);
                }
                return Zd.NP().EW("bidding_receive").NP(jSONObject.toString());
            }
        });
    }

    public void NP(final String str) {
        EW("close_playable_test_tool", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.3
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return Zd.NP().EW("close_playable_test_tool").NP(jSONObject.toString());
            }
        });
    }

    public static void NP() {
        MP.lc(new dZO("showFailLog") { // from class: com.bytedance.sdk.openadsdk.Wd.lc.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    lc.EW().EW("show_fail_log", new JSONObject());
                } catch (Throwable th) {
                    ypP.EW("StatsLogManager", th.getMessage());
                }
            }
        });
    }

    public static void EW(UtC utC, final long j) {
        if (utC == null) {
            return;
        }
        EW("bidding_load", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.12
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IntentUtil.DURATION, j);
                return Zd.NP().EW("bidding_load").NP(jSONObject.toString());
            }
        });
    }

    public static void NP(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                final Zd NP = Zd.NP().EW(str).NP(str2);
                PS.oA().EW(new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.13
                    @Override // com.bytedance.sdk.openadsdk.Wd.NP
                    public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                        return Zd.this;
                    }
                }, false);
            }
        } catch (Throwable th) {
            ypP.EW("StatsLogManager", th.getMessage());
        }
    }

    public static void EW(final String str, final com.bytedance.sdk.openadsdk.Zd.oA.NP.EW ew) {
        if (ew == null) {
            return;
        }
        EW(str, false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.17
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject lc = com.bytedance.sdk.openadsdk.Zd.oA.NP.EW.this.lc();
                if (lc == null) {
                    lc = new JSONObject();
                }
                com.bytedance.sdk.openadsdk.Zd.oA.NP.lc Zd = com.bytedance.sdk.openadsdk.Zd.oA.NP.EW.this.Zd();
                if (Zd != null) {
                    Zd.EW(lc);
                }
                return Zd.NP().EW(str).EW(com.bytedance.sdk.openadsdk.Zd.oA.NP.EW.this.EW().Jr()).NP(lc.toString());
            }
        });
    }

    public static void EW(final UtC utC, final JSONObject jSONObject) {
        if (WDI.EW(utC) == null || TextUtils.isEmpty(utC.Dz())) {
            return;
        }
        EW("download_gecko_end", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.19
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", UtC.this.eZ());
                jSONObject2.put(BaseYoutubeDataAdapter.YTB_CHANNEL_TITLE, UtC.this.Dz());
                jSONObject2.put("data", jSONObject);
                return Zd.NP().EW("download_gecko_end").EW(UtC.this.Jr()).NP(jSONObject2.toString());
            }
        });
    }

    public void EW(final Zd zd) {
        if (lc(zd)) {
            return;
        }
        zd.EW("express_ad_render");
        PS.oA().EW(new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.20
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                return zd;
            }
        });
    }

    public void EW(final String str) {
        EW("click_playable_test_tool", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.2
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return Zd.NP().EW("click_playable_test_tool").NP(jSONObject.toString());
            }
        });
    }

    public void EW(final String str, final int i, final String str2) {
        EW("use_playable_test_tool_error", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.4
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                    jSONObject.put("error_code", i);
                    jSONObject.put("error_message", str2);
                } catch (Throwable unused) {
                }
                return Zd.NP().EW("use_playable_test_tool_error").NP(jSONObject.toString());
            }
        });
    }

    public void EW(final long j, final long j2) {
        final long j3 = j2 - j;
        EW("general_label", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.5
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                int i = !Wd.NP.get();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j);
                    jSONObject.put("endtime", j2);
                    jSONObject.put("start_type", i);
                } catch (Throwable unused) {
                }
                return Zd.NP().EW("general_label").dZO(String.valueOf(j3)).NP(jSONObject.toString());
            }
        });
    }

    public void EW(final String str, final JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            return;
        }
        EW(str, false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.7
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                return Zd.NP().EW(str).NP(jSONObject.toString());
            }
        });
    }

    public void EW(final String str, final String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        EW(str, false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.8
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                return Zd.NP().EW(str).NP(str2);
            }
        });
    }

    public void EW(final JSONObject jSONObject) {
        if (jSONObject == null) {
            fg.EW("adRevenuePangle", "You must pass adRevenue json to pangle");
            return;
        }
        Object opt = jSONObject.opt("device_ad_mediation_platform");
        if (!(opt instanceof String) || TextUtils.isEmpty((String) opt)) {
            fg.EW("adRevenuePangle", "You must pass device_ad_mediation_platform to pangle");
            return;
        }
        fg.EW("adRevenuePangle", "pangle", "You successfully passed the parameters to pangle. The parameters are:", jSONObject);
        EW("ad_revenue", true, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.10
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                try {
                    jSONObject.put(NotificationCompat.CATEGORY_EVENT, 272);
                    jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.ypP.lc(PS.EW()));
                    String str = "";
                    if (com.bytedance.sdk.openadsdk.core.ypP.EW(PS.EW()) != null) {
                        str = com.bytedance.sdk.openadsdk.core.ypP.EW(PS.EW());
                    }
                    jSONObject.put("device_id", str);
                    jSONObject.put("platform", "android");
                    jSONObject.put("partner", "PangleSDK");
                } catch (Throwable th) {
                    th.getMessage();
                }
                return Zd.NP().EW("ad_revenue").NP(jSONObject.toString());
            }
        });
    }

    public static long EW(File file) {
        if (file.isFile()) {
            return file.length();
        }
        long j = 0;
        for (File file2 : file.listFiles()) {
            j += EW(file2);
        }
        return j;
    }

    public static void EW(String str, boolean z, NP np) {
        int NP = dms.YeO().NP(str);
        if (TextUtils.isEmpty(str) || NP == 0 || np == null) {
            return;
        }
        boolean z2 = NP == 100;
        if (!z2) {
            z2 = ((int) ((Math.random() * 100.0d) + 1.0d)) <= NP;
        }
        if (z2) {
            PS.oA().EW(np, z);
        }
    }

    public static void EW(long j, long j2, final String str, final int i) {
        if (j == 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        final long j3 = elapsedRealtime - j;
        final long j4 = elapsedRealtime - j2;
        final long j5 = j2 - j;
        EW("ad_show_cost_time", false, new NP() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.14
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IntentUtil.DURATION, j3);
                jSONObject.put("renderDuration", j4);
                jSONObject.put("showToRenderDuration", j5);
                jSONObject.put(Format.Fields.TAG, str);
                jSONObject.put("renderType", i);
                return Zd.NP().EW("ad_show_cost_time").NP(jSONObject.toString());
            }
        });
    }

    public static void EW(int i, String str) {
        EW(i, str, 0, (String) null);
    }

    public static void EW(final int i, final String str, final int i2, final String str2) {
        EW("ipv6_req", false, (NP) new NP<com.bytedance.sdk.openadsdk.Wd.EW.lc>() { // from class: com.bytedance.sdk.openadsdk.Wd.lc.15
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                String str3;
                JSONObject jSONObject = new JSONObject();
                int i3 = i;
                if (i3 == 1) {
                    str3 = "success";
                } else if (i3 == -1) {
                    jSONObject.put("error_code", i2);
                    jSONObject.put("error_msg", str2);
                    str3 = "fail";
                } else {
                    str3 = "start";
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("url", str);
                }
                jSONObject.put("status", str3);
                return Zd.NP().EW("ipv6_req").NP(jSONObject.toString());
            }
        });
    }
}
