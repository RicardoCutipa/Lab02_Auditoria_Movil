package com.bytedance.sdk.openadsdk.mediation.YB;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import io.intercom.android.sdk.views.holder.AttributeType;
/* loaded from: classes.dex */
public class UtC {
    public static int EW(int i) {
        if (i != 0) {
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        i2 = 4;
                        if (i != 4) {
                            i2 = 5;
                            if (i != 5) {
                                return i;
                            }
                        }
                    }
                }
            }
            return i2;
        }
        return 0;
    }

    public static int NP(Context context) {
        return EW(lc(context));
    }

    public static boolean Zd(Context context) {
        if (lc(context) == 3) {
            return true;
        }
        return false;
    }

    public static int lc(Context context) {
        return NP(context, null);
    }

    public static boolean oA(Context context) {
        if (lc(context) == 2) {
            return true;
        }
        return false;
    }

    public static boolean EW(Context context) {
        return EW(context, null);
    }

    public static boolean EW(Context context, ConnectivityManager connectivityManager) {
        NetworkInfo[] allNetworkInfo;
        if (connectivityManager == null) {
            try {
                connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            } catch (Throwable unused) {
            }
        }
        if (connectivityManager != null && (allNetworkInfo = connectivityManager.getAllNetworkInfo()) != null) {
            for (NetworkInfo networkInfo : allNetworkInfo) {
                if (networkInfo.getState() == NetworkInfo.State.CONNECTED || networkInfo.getState() == NetworkInfo.State.CONNECTING) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int NP(Context context, ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            try {
                connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            } catch (Throwable unused) {
            }
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
            int type = activeNetworkInfo.getType();
            if (type != 0) {
                return type != 1 ? 0 : 1;
            }
            context.getSystemService(AttributeType.PHONE);
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return 2;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    return 3;
                case 13:
                case 18:
                case 19:
                    return 4;
                case 20:
                    return 5;
                default:
                    String subtypeName = activeNetworkInfo.getSubtypeName();
                    if (!TextUtils.isEmpty(subtypeName)) {
                        if (!subtypeName.equalsIgnoreCase("TD-SCDMA") && !subtypeName.equalsIgnoreCase("WCDMA")) {
                            if (subtypeName.equalsIgnoreCase("CDMA2000")) {
                            }
                        }
                        return 3;
                    }
                    return 0;
            }
        }
        return 0;
    }

    public static String NP(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "mobile";
                        }
                        return "5g";
                    }
                    return "4g";
                }
                return "3g";
            }
            return "2g";
        }
        return "wifi";
    }
}
