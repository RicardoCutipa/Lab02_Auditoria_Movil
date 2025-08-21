package com.bytedance.sdk.component.NP.EW.NP;

import android.support.v4.media.session.PlaybackStateCompat;
/* loaded from: classes.dex */
final class bTk {
    static oA EW;
    static long NP;

    private bTk() {
    }

    public static oA EW() {
        synchronized (bTk.class) {
            oA oAVar = EW;
            if (oAVar != null) {
                EW = oAVar.bTk;
                oAVar.bTk = null;
                NP -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                return oAVar;
            }
            return new oA();
        }
    }

    public static void EW(oA oAVar) {
        if (oAVar.bTk == null && oAVar.oIF == null) {
            if (oAVar.Zd) {
                return;
            }
            synchronized (bTk.class) {
                try {
                    long j = NP;
                    if (j + PlaybackStateCompat.ACTION_PLAY_FROM_URI > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                        return;
                    }
                    NP = j + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                    oAVar.bTk = EW;
                    oAVar.lc = 0;
                    oAVar.NP = 0;
                    EW = oAVar;
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
