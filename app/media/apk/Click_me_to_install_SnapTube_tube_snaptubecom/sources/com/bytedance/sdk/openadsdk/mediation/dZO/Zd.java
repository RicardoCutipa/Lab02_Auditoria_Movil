package com.bytedance.sdk.openadsdk.mediation.dZO;

import android.content.Context;
import android.net.ConnectivityManager;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.mediation.YB.UtC;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
@JProtect
/* loaded from: classes.dex */
public class Zd {
    private static int EW = -1;
    private static long NP;
    private static boolean lc;

    public static int EW(Context context) {
        if (EW != -1 && System.currentTimeMillis() - NP <= ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
            return EW;
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        EW = UtC.NP(context, connectivityManager);
        lc = UtC.EW(context, connectivityManager);
        NP = System.currentTimeMillis();
        return EW;
    }

    public static int NP(Context context) {
        return UtC.EW(EW(context));
    }

    public static boolean Zd(Context context) {
        EW(context);
        return lc;
    }

    public static String lc(Context context) {
        return UtC.NP(EW(context));
    }
}
