package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.lc.Zd;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.pubnative.library.request.PubnativeRequest;
import o.k02;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class seu {
    public static dms EW = null;
    public static final Set<String> NP = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.seu.1
        {
            add("8025677");
            add("5001121");
        }
    };
    private static boolean UtC = false;
    @Nullable
    private String AJB;
    private Integer Jjt;
    private Integer Mw;
    private Integer PS;
    private com.bytedance.sdk.openadsdk.core.Wd.lc.lc Ps;
    private Bitmap Wd;
    private int YB;
    @NonNull
    private String Zd;
    @NonNull
    private String bTk;
    private boolean dZO;
    private boolean dms;
    private int du;
    private boolean fg;
    private boolean lc;
    private String oA;
    private int oIF;
    private String phC;
    private volatile ConcurrentHashMap<String, Zd.EW> rHn;
    @Nullable
    private String seu;
    private boolean ypP;

    /* loaded from: classes.dex */
    public static class EW {
        private static final seu EW = new seu();
    }

    public static boolean Ps() {
        return UtC;
    }

    public static void rHn() {
        if (Build.VERSION.SDK_INT == 26 && "MI 6".equals(Build.MODEL)) {
            UtC = true;
        }
    }

    public int AJB() {
        int EW2 = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "global_coppa", -99);
        this.du = EW2;
        if (EW2 == -99) {
            this.du = dZO();
        }
        return this.du;
    }

    public boolean Jjt() {
        return true;
    }

    public Bitmap Mw() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            return com.bytedance.sdk.component.utils.Zd.EW(com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("sp_global_file", "pause_icon", null));
        }
        return this.Wd;
    }

    public boolean PS() {
        return NP.contains(this.Zd);
    }

    public boolean UtC() {
        return "com.union_test.internationad".equals(com.bytedance.sdk.openadsdk.utils.WDI.oA());
    }

    public com.bytedance.sdk.openadsdk.core.Wd.lc.lc Wd() {
        if (this.Ps == null) {
            this.Ps = new com.bytedance.sdk.openadsdk.core.Wd.lc.lc(10, 8);
        }
        return this.Ps;
    }

    public boolean YB() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_file", "is_paid", false);
        }
        return this.dZO;
    }

    @Nullable
    public String Zd() {
        if (TextUtils.isEmpty(this.Zd)) {
            String EW2 = EW("app_id", Long.MAX_VALUE);
            if (!TextUtils.isEmpty(EW2)) {
                this.Zd = EW2;
            }
        }
        return this.Zd;
    }

    @NonNull
    public String bTk() {
        if (TextUtils.isEmpty(this.bTk)) {
            this.bTk = EW(PS.EW());
        }
        return this.bTk;
    }

    public int dZO() {
        Integer num = this.Jjt;
        if (num != null) {
            return num.intValue();
        }
        return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "sdk_coppa", -1);
    }

    @Nullable
    public String dms() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("sp_global_file", "extra_data", null);
        }
        return this.AJB;
    }

    public String du() {
        if (!TextUtils.isEmpty(this.phC)) {
            return this.phC;
        }
        String EW2 = com.bytedance.sdk.openadsdk.utils.seu.EW();
        this.phC = EW2;
        if (!TextUtils.isEmpty(EW2)) {
            return this.phC;
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.utils.seu.EW(valueOf);
        this.phC = valueOf;
        return valueOf;
    }

    public int fg() {
        Integer num = this.PS;
        if (num != null) {
            return num.intValue();
        }
        return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "global_ccpa", -1);
    }

    public String oA() {
        String str = this.oA;
        if (str != null) {
            return str;
        }
        String EW2 = EW("mediation_info", Long.MAX_VALUE);
        this.oA = EW2;
        if (EW2 == null) {
            this.oA = "";
        }
        return this.oA;
    }

    public int oIF() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_icon_id", "icon_id", 0);
        }
        return this.oIF;
    }

    public void phC() {
        try {
            if (this.rHn != null && this.rHn.size() == 0) {
                this.rHn = null;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public int seu() {
        Integer num = this.Mw;
        if (num != null) {
            return num.intValue();
        }
        return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "tt_gdpr", -1);
    }

    @Nullable
    public String ypP() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("sp_global_file", PubnativeRequest.Parameters.KEYWORDS, null);
        }
        return this.seu;
    }

    private seu() {
        this.lc = false;
        this.YB = 0;
        this.ypP = true;
        this.dms = false;
        this.Wd = null;
        this.Jjt = null;
        this.Mw = null;
        this.PS = null;
        this.du = 0;
        this.rHn = null;
        try {
            k02.a(PS.EW());
        } catch (Throwable unused) {
        }
    }

    public static void EW(dms dmsVar) {
        EW = dmsVar;
    }

    @NonNull
    public static seu NP() {
        return EW.EW;
    }

    public boolean lc() {
        return com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_file", "sdk_activate_init", true);
    }

    public boolean EW() {
        return this.fg;
    }

    public void NP(boolean z) {
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_file", "sdk_activate_init", Boolean.valueOf(z));
    }

    public void lc(final int i) {
        if (i == 1) {
            i = 0;
        } else if (i == 0) {
            i = 1;
        }
        if (i == 0 || i == 1 || i == -1) {
            final Integer num = this.Mw;
            if (num == null || num.intValue() != i) {
                this.Mw = Integer.valueOf(i);
                if (!com.bytedance.sdk.openadsdk.utils.MP.oA()) {
                    NP(num, i);
                } else {
                    Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.3
                        @Override // java.lang.Runnable
                        public void run() {
                            seu.this.NP(num, i);
                        }
                    });
                }
            }
        }
    }

    private static JSONObject AJB(String str) {
        String NP2 = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("sp_global_file", str, null);
        if (TextUtils.isEmpty(NP2)) {
            return null;
        }
        try {
            return new JSONObject(NP2);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.GlobalInfo", e.getMessage());
            return null;
        }
    }

    private static void dZO(String str) {
        dms dmsVar;
        if (TextUtils.isEmpty(str) && (dmsVar = EW) != null) {
            dmsVar.fail(4000, "appid cannot be empty");
        }
        com.bytedance.sdk.component.utils.ypP.EW("TTAD.GlobalInfo", "appid cannot be empty");
    }

    public static boolean oIF(String str) {
        return (TextUtils.isEmpty(str) || !com.bytedance.sdk.openadsdk.utils.fH.EW || str.contains("sp_full_screen_video") || str.contains("sp_reward_video") || str.contains("tt_openad") || str.contains("pag_sp_bad_par")) ? false : true;
    }

    private static void seu(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 1000) {
            return;
        }
        dms dmsVar = EW;
        if (dmsVar != null) {
            dmsVar.fail(4000, "Data is very long, the longest is 1000");
        }
        com.bytedance.sdk.component.utils.ypP.EW("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
    }

    public void EW(boolean z) {
        this.fg = z;
    }

    public void NP(String str) {
        this.oA = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        EW("mediation_info", str);
    }

    public void bTk(final int i) {
        if (i == 0 || i == 1 || i == -1) {
            final Integer num = this.PS;
            if (num == null || num.intValue() != i) {
                this.PS = Integer.valueOf(i);
                if (!com.bytedance.sdk.openadsdk.utils.MP.oA()) {
                    lc(num, i);
                } else {
                    Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.5
                        @Override // java.lang.Runnable
                        public void run() {
                            seu.this.lc(num, i);
                        }
                    });
                }
            }
        }
    }

    public void EW(@NonNull String str) {
        dZO(str);
        this.Zd = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        EW("app_id", str);
        com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Zd(7);
    }

    public void oA(int i) {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_file", "title_bar_theme", Integer.valueOf(i));
        }
        this.YB = i;
    }

    public void Zd(int i) {
        if (i != 0 && i != 1) {
            i = -99;
        }
        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "global_coppa", Integer.valueOf(i));
        this.du = i;
    }

    public void NP(final int i) {
        if (i == 0 || i == 1 || i == -1) {
            final Integer num = this.Jjt;
            if (num == null || num.intValue() != i) {
                this.Jjt = Integer.valueOf(i);
                if (!com.bytedance.sdk.openadsdk.utils.MP.oA()) {
                    EW(num, i);
                } else {
                    Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.2
                        @Override // java.lang.Runnable
                        public void run() {
                            seu.this.EW(num, i);
                        }
                    });
                }
            }
        }
    }

    public static Pair<String, Long> Zd(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject AJB = AJB(str);
            if (AJB == null) {
                return null;
            }
            return new Pair<>(AJB.getString("value"), Long.valueOf(AJB.getLong(SiteExtractLog.INFO_TIME)));
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.GlobalInfo", e.getMessage());
            return null;
        }
    }

    public Zd.EW oA(String str) {
        try {
            if (this.rHn == null || str == null) {
                return null;
            }
            return this.rHn.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void lc(@Nullable final String str) {
        seu(str);
        if (com.bytedance.sdk.openadsdk.utils.MP.oA()) {
            Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.4
                @Override // java.lang.Runnable
                public void run() {
                    if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_file", "extra_data", str);
                    }
                }
            });
        } else if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_file", "extra_data", str);
        }
        this.AJB = str;
    }

    private String EW(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (Throwable unused) {
            return "";
        }
    }

    public void bTk(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                com.bytedance.sdk.openadsdk.lc.AJB.EW(6, str);
            } else if (this.rHn != null) {
                this.rHn.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(Integer num, int i) {
        if (num != null) {
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "tt_gdpr", Integer.valueOf(i));
            com.bytedance.sdk.openadsdk.core.settings.dms.YeO().EW(4, true);
        } else if (com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "tt_gdpr", -1) != i) {
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "tt_gdpr", Integer.valueOf(i));
            com.bytedance.sdk.openadsdk.core.settings.dms.YeO().EW(4, true);
        }
    }

    public void EW(int i) {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_icon_id", "icon_id", Integer.valueOf(i));
        }
        this.oIF = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc(Integer num, int i) {
        if (num != null) {
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "global_ccpa", Integer.valueOf(i));
            com.bytedance.sdk.openadsdk.core.settings.dms.YeO().EW(5, true);
        } else if (com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "global_ccpa", -1) != i) {
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "global_ccpa", Integer.valueOf(i));
            com.bytedance.sdk.openadsdk.core.settings.dms.YeO().EW(5, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(Integer num, int i) {
        if (num != null) {
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "sdk_coppa", Integer.valueOf(i));
            com.bytedance.sdk.openadsdk.core.settings.dms.YeO().EW(3, true);
        } else if (com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "sdk_coppa", -1) != i) {
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_privacy", "sdk_coppa", Integer.valueOf(i));
            com.bytedance.sdk.openadsdk.core.settings.dms.YeO().EW(3, true);
        }
    }

    public void lc(boolean z) {
        this.lc = z;
    }

    public static void EW(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put(SiteExtractLog.INFO_TIME, System.currentTimeMillis());
            com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("sp_global_file", str, jSONObject.toString());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.GlobalInfo", e.getMessage());
        }
    }

    public static String EW(String str, long j) {
        JSONObject AJB;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            AJB = AJB(str);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.GlobalInfo", e.getMessage());
        }
        if (AJB == null) {
            return null;
        }
        if (System.currentTimeMillis() - AJB.getLong(SiteExtractLog.INFO_TIME) <= j) {
            return AJB.getString("value");
        }
        return null;
    }

    public void EW(String str, Zd.EW ew) {
        try {
            if (TextUtils.isEmpty(str) || ew == null) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
                com.bytedance.sdk.openadsdk.lc.AJB.EW(6, str, ew);
                return;
            }
            if (this.rHn == null) {
                synchronized (seu.class) {
                    try {
                        if (this.rHn == null) {
                            this.rHn = new ConcurrentHashMap<>();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (this.rHn != null) {
                this.rHn.put(str, ew);
            }
        } catch (Throwable unused) {
        }
    }
}
