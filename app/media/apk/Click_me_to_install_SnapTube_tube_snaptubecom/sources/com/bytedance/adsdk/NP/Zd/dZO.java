package com.bytedance.adsdk.NP.Zd;

import android.content.Context;
import android.util.Pair;
import com.bytedance.adsdk.NP.ypP;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class dZO {
    private final oIF EW;
    private final bTk NP;

    public dZO(oIF oif, bTk btk) {
        this.EW = oif;
        this.NP = btk;
    }

    @WorkerThread
    private com.bytedance.adsdk.NP.oIF NP(Context context, String str, String str2) {
        oIF oif;
        Pair<lc, InputStream> EW;
        ypP<com.bytedance.adsdk.NP.oIF> NP;
        if (str2 == null || (oif = this.EW) == null || (EW = oif.EW(str)) == null) {
            return null;
        }
        lc lcVar = (lc) EW.first;
        InputStream inputStream = (InputStream) EW.second;
        if (lcVar == lc.ZIP) {
            NP = com.bytedance.adsdk.NP.dZO.EW(context, new ZipInputStream(inputStream), str2);
        } else {
            NP = com.bytedance.adsdk.NP.dZO.NP(inputStream, str2);
        }
        if (NP.EW() != null) {
            return NP.EW();
        }
        return null;
    }

    @WorkerThread
    private ypP<com.bytedance.adsdk.NP.oIF> lc(Context context, String str, String str2) {
        Closeable closeable = null;
        try {
            try {
                Zd EW = this.NP.EW(str);
                if (EW.EW()) {
                    ypP<com.bytedance.adsdk.NP.oIF> EW2 = EW(context, str, EW.NP(), EW.lc(), str2);
                    EW2.EW();
                    try {
                        EW.close();
                    } catch (IOException unused) {
                    }
                    return EW2;
                }
                ypP<com.bytedance.adsdk.NP.oIF> ypp = new ypP<>(new IllegalArgumentException(EW.Zd()));
                try {
                    EW.close();
                } catch (IOException unused2) {
                }
                return ypp;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            ypP<com.bytedance.adsdk.NP.oIF> ypp2 = new ypP<>(e);
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException unused4) {
                }
            }
            return ypp2;
        }
    }

    @WorkerThread
    public ypP<com.bytedance.adsdk.NP.oIF> EW(Context context, String str, String str2) {
        com.bytedance.adsdk.NP.oIF NP = NP(context, str, str2);
        if (NP != null) {
            return new ypP<>(NP);
        }
        return lc(context, str, str2);
    }

    private ypP<com.bytedance.adsdk.NP.oIF> EW(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        ypP<com.bytedance.adsdk.NP.oIF> EW;
        lc lcVar;
        oIF oif;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (!str2.contains("application/zip") && !str2.contains("application/x-zip") && !str2.contains("application/x-zip-compressed") && !str.split("\\?")[0].endsWith(".lottie")) {
            lcVar = lc.JSON;
            EW = EW(str, inputStream, str3);
        } else {
            lc lcVar2 = lc.ZIP;
            EW = EW(context, str, inputStream, str3);
            lcVar = lcVar2;
        }
        if (str3 != null && EW.EW() != null && (oif = this.EW) != null) {
            oif.EW(str, lcVar);
        }
        return EW;
    }

    private ypP<com.bytedance.adsdk.NP.oIF> EW(Context context, String str, InputStream inputStream, String str2) throws IOException {
        oIF oif;
        if (str2 != null && (oif = this.EW) != null) {
            return com.bytedance.adsdk.NP.dZO.EW(context, new ZipInputStream(new FileInputStream(oif.EW(str, inputStream, lc.ZIP))), str);
        }
        return com.bytedance.adsdk.NP.dZO.EW(context, new ZipInputStream(inputStream), (String) null);
    }

    private ypP<com.bytedance.adsdk.NP.oIF> EW(String str, InputStream inputStream, String str2) throws IOException {
        oIF oif;
        if (str2 != null && (oif = this.EW) != null) {
            return com.bytedance.adsdk.NP.dZO.NP(new FileInputStream(oif.EW(str, inputStream, lc.JSON).getAbsolutePath()), str);
        }
        return com.bytedance.adsdk.NP.dZO.NP(inputStream, (String) null);
    }
}
