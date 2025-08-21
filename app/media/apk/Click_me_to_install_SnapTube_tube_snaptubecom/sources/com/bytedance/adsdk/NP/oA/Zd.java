package com.bytedance.adsdk.NP.oA;

import android.util.JsonReader;
import java.io.IOException;
import java.util.List;
/* loaded from: classes.dex */
public class Zd {
    public static com.bytedance.adsdk.NP.lc.EW.NP EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        return EW(jsonReader, oif, true);
    }

    public static com.bytedance.adsdk.NP.lc.EW.Zd NP(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        return new com.bytedance.adsdk.NP.lc.EW.Zd(EW(jsonReader, oif, UtC.EW));
    }

    public static com.bytedance.adsdk.NP.lc.EW.oIF Zd(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        return new com.bytedance.adsdk.NP.lc.EW.oIF(EW(jsonReader, oif, WDI.EW));
    }

    public static com.bytedance.adsdk.NP.lc.EW.AJB bTk(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        return new com.bytedance.adsdk.NP.lc.EW.AJB(EW(jsonReader, com.bytedance.adsdk.NP.bTk.bTk.EW(), oif, seu.EW));
    }

    public static com.bytedance.adsdk.NP.lc.EW.bTk lc(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        return new com.bytedance.adsdk.NP.lc.EW.bTk(phC.EW(jsonReader, oif, com.bytedance.adsdk.NP.bTk.bTk.EW(), KW.EW, true));
    }

    public static com.bytedance.adsdk.NP.lc.EW.dZO oA(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        return new com.bytedance.adsdk.NP.lc.EW.dZO(EW(jsonReader, com.bytedance.adsdk.NP.bTk.bTk.EW(), oif, jio.EW));
    }

    public static com.bytedance.adsdk.NP.lc.EW.EW oIF(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif) throws IOException {
        return new com.bytedance.adsdk.NP.lc.EW.EW(EW(jsonReader, oif, oIF.EW));
    }

    public static com.bytedance.adsdk.NP.lc.EW.NP EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif, boolean z) throws IOException {
        return new com.bytedance.adsdk.NP.lc.EW.NP(EW(jsonReader, z ? com.bytedance.adsdk.NP.bTk.bTk.EW() : 1.0f, oif, ypP.EW));
    }

    public static com.bytedance.adsdk.NP.lc.EW.lc EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif, int i) throws IOException {
        return new com.bytedance.adsdk.NP.lc.EW.lc(EW(jsonReader, oif, new Jjt(i)));
    }

    private static <T> List<com.bytedance.adsdk.NP.oIF.EW<T>> EW(JsonReader jsonReader, com.bytedance.adsdk.NP.oIF oif, pi<T> piVar) throws IOException {
        return phC.EW(jsonReader, oif, 1.0f, piVar, false);
    }

    private static <T> List<com.bytedance.adsdk.NP.oIF.EW<T>> EW(JsonReader jsonReader, float f, com.bytedance.adsdk.NP.oIF oif, pi<T> piVar) throws IOException {
        return phC.EW(jsonReader, oif, f, piVar, false);
    }
}
