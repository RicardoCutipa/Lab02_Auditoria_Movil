package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes.dex */
public class Jjt {
    public static boolean EW(Context context) {
        return lc(context) != 0;
    }

    public static int NP(Context context) {
        int lc = lc(context);
        if (lc != 1) {
            if (lc == 4) {
                return 1;
            }
            if (lc == 5) {
                return 4;
            }
            if (lc == 6) {
                return 6;
            }
            return lc;
        }
        return 0;
    }

    public static boolean Zd(Context context) {
        if (lc(context) == 4) {
            return true;
        }
        return false;
    }

    public static boolean bTk(Context context) {
        if (lc(context) == 6) {
            return true;
        }
        return false;
    }

    public static boolean dZO(Context context) {
        if (context == null) {
            return false;
        }
        int lc = lc(context);
        if (lc != 2 && lc != 3 && lc != 4 && lc != 5 && lc != 6) {
            return false;
        }
        return true;
    }

    public static int lc(Context context) {
        return rHn.EW(context, (long) ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    }

    public static boolean oA(Context context) {
        if (lc(context) == 5) {
            return true;
        }
        return false;
    }

    public static String oIF(Context context) {
        int lc = lc(context);
        if (lc != 2) {
            if (lc != 3) {
                if (lc != 4) {
                    if (lc != 5) {
                        if (lc != 6) {
                            return "mobile";
                        }
                        return "5g";
                    }
                    return "4g";
                }
                return "wifi";
            }
            return "3g";
        }
        return "2g";
    }

    public static boolean EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(Format.DOWNLOAD_HTTP) || str.startsWith(Format.DOWNLOAD_HTTPS);
    }
}
