package com.sensorsdata.analytics.android.sdk.util;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
/* loaded from: classes3.dex */
public class NetworkUtils {
    private static final int HTTP_307 = 307;
    private static final String TAG = "SA.NetworkUtils";
    private static SABroadcastReceiver mReceiver;
    private static SANetworkCallbackImpl networkCallback;
    private static String networkType;

    /* loaded from: classes3.dex */
    public static class SABroadcastReceiver extends BroadcastReceiver {
        private SABroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                NetworkUtils.cleanNetworkTypeCache();
                SensorsDataAPI.sharedInstance().flush();
                SALog.i(NetworkUtils.TAG, "SABroadcastReceiver is receiving ConnectivityManager.CONNECTIVITY_ACTION broadcast");
            }
        }
    }

    @TargetApi(21)
    /* loaded from: classes3.dex */
    public static class SANetworkCallbackImpl extends ConnectivityManager.NetworkCallback {
        private SANetworkCallbackImpl() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            NetworkUtils.cleanNetworkTypeCache();
            SensorsDataAPI.sharedInstance().flush();
            SALog.i(NetworkUtils.TAG, "onAvailable is calling");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
            NetworkUtils.cleanNetworkTypeCache();
            SALog.i(NetworkUtils.TAG, "onCapabilitiesChanged is calling");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            NetworkUtils.cleanNetworkTypeCache();
            SALog.i(NetworkUtils.TAG, "onLost is calling");
        }
    }

    public static void cleanNetworkTypeCache() {
        networkType = null;
    }

    public static boolean compareMainDomain(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str2.contains(".")) {
            return str.substring(str.indexOf(".") + 1).equals(str2.substring(str2.indexOf(".") + 1));
        }
        return false;
    }

    public static String getHost(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith(Format.DOWNLOAD_HTTP) || str.startsWith(Format.DOWNLOAD_HTTPS)) {
                return Uri.parse(str).getHost();
            }
            return "";
        }
        return "";
    }

    public static String getLocation(HttpURLConnection httpURLConnection, String str) throws MalformedURLException {
        if (httpURLConnection == null || TextUtils.isEmpty(str)) {
            return null;
        }
        String headerField = httpURLConnection.getHeaderField("Location");
        if (TextUtils.isEmpty(headerField)) {
            headerField = httpURLConnection.getHeaderField(SnapAdConstants.VALUE_FEATURE_LOCATION);
        }
        if (TextUtils.isEmpty(headerField)) {
            return null;
        }
        if (!headerField.startsWith(Format.DOWNLOAD_HTTP) && !headerField.startsWith(Format.DOWNLOAD_HTTPS)) {
            URL url = new URL(str);
            return url.getProtocol() + "://" + url.getHost() + headerField;
        }
        return headerField;
    }

    public static String getRequestUrl(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith(Format.DOWNLOAD_HTTP) || str.startsWith(Format.DOWNLOAD_HTTPS)) {
                Uri parse = Uri.parse(str);
                try {
                    return new URI(parse.getScheme(), parse.getUserInfo(), parse.getHost(), parse.getPort(), null, null, null) + "/" + str2;
                } catch (URISyntaxException e) {
                    SALog.printStackTrace(e);
                    return "";
                }
            }
            return "";
        }
        return "";
    }

    @SuppressLint({"WrongConstant"})
    public static boolean isNetworkAvailable(Context context) {
        if (SensorsDataUtils.checkHasPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
            try {
                return isNetworkAvailable((ConnectivityManager) context.getSystemService("connectivity"));
            } catch (Exception e) {
                SALog.printStackTrace(e);
                return false;
            }
        }
        return false;
    }

    @SuppressLint({"WrongConstant"})
    public static boolean isNetworkValid(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities == null) {
            return false;
        }
        if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0) && !networkCapabilities.hasTransport(3) && !networkCapabilities.hasTransport(7) && !networkCapabilities.hasTransport(4) && !networkCapabilities.hasCapability(16)) {
            return false;
        }
        return true;
    }

    public static boolean isShouldFlush(String str, int i) {
        if ((toNetworkType(str) & i) != 0) {
            return true;
        }
        return false;
    }

    private static boolean isWiFiNetwork(ConnectivityManager connectivityManager) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        if (Build.VERSION.SDK_INT >= 23) {
            activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(1);
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        if (networkInfo == null || !networkInfo.isConnectedOrConnecting()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:3|(6:5|(1:7)|9|10|(2:12|(1:14)(1:(1:19)))|20)|26|27|10|(0)|20) */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
        com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
        if (r2 != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0047 A[RETURN] */
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String mobileNetworkType(android.content.Context r2, android.telephony.TelephonyManager r3, android.net.ConnectivityManager r4) {
        /*
            r0 = 30
            if (r3 == 0) goto L24
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 < r0) goto L1b
            java.lang.String r1 = "android.permission.READ_PHONE_STATE"
            boolean r2 = com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils.checkHasPermission(r2, r1)
            if (r2 != 0) goto L16
            boolean r2 = o.c45.a(r3)
            if (r2 == 0) goto L1b
        L16:
            int r2 = o.d45.a(r3)
            goto L25
        L1b:
            int r2 = r3.getNetworkType()     // Catch: java.lang.Exception -> L20
            goto L25
        L20:
            r2 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r2)
        L24:
            r2 = 0
        L25:
            java.lang.String r3 = "NULL"
            if (r2 != 0) goto L3a
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 < r0) goto L2e
            return r3
        L2e:
            if (r4 == 0) goto L3a
            android.net.NetworkInfo r4 = r4.getActiveNetworkInfo()
            if (r4 == 0) goto L3a
            int r2 = r4.getSubtype()
        L3a:
            switch(r2) {
                case 1: goto L47;
                case 2: goto L47;
                case 3: goto L44;
                case 4: goto L47;
                case 5: goto L44;
                case 6: goto L44;
                case 7: goto L47;
                case 8: goto L44;
                case 9: goto L44;
                case 10: goto L44;
                case 11: goto L47;
                case 12: goto L44;
                case 13: goto L41;
                case 14: goto L44;
                case 15: goto L44;
                case 16: goto L3d;
                case 17: goto L3d;
                case 18: goto L41;
                case 19: goto L41;
                case 20: goto L3e;
                default: goto L3d;
            }
        L3d:
            return r3
        L3e:
            java.lang.String r2 = "5G"
            return r2
        L41:
            java.lang.String r2 = "4G"
            return r2
        L44:
            java.lang.String r2 = "3G"
            return r2
        L47:
            java.lang.String r2 = "2G"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.util.NetworkUtils.mobileNetworkType(android.content.Context, android.telephony.TelephonyManager, android.net.ConnectivityManager):java.lang.String");
    }

    public static boolean needRedirects(int i) {
        return i == 301 || i == 302 || i == 307;
    }

    public static String networkType(Context context) {
        try {
            if (!TextUtils.isEmpty(networkType) && !"NULL".equals(networkType)) {
                return networkType;
            }
            if (!SensorsDataUtils.checkHasPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
                networkType = "NULL";
                return "NULL";
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                if (!isNetworkAvailable(connectivityManager)) {
                    networkType = "NULL";
                    return "NULL";
                } else if (isWiFiNetwork(connectivityManager)) {
                    networkType = "WIFI";
                    return "WIFI";
                }
            }
            String mobileNetworkType = mobileNetworkType(context, (TelephonyManager) context.getSystemService(AttributeType.PHONE), connectivityManager);
            networkType = mobileNetworkType;
            return mobileNetworkType;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            networkType = "NULL";
            return "NULL";
        }
    }

    public static void registerNetworkListener(Context context) {
        try {
            if (networkCallback == null) {
                networkCallback = new SANetworkCallbackImpl();
            }
            NetworkRequest build = new NetworkRequest.Builder().build();
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                connectivityManager.registerNetworkCallback(build, networkCallback);
                SALog.i(TAG, "Register ConnectivityManager");
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    private static int toNetworkType(String str) {
        if ("NULL".equals(str)) {
            return 255;
        }
        if ("WIFI".equals(str)) {
            return 8;
        }
        if ("2G".equals(str)) {
            return 1;
        }
        if ("3G".equals(str)) {
            return 2;
        }
        if ("4G".equals(str)) {
            return 4;
        }
        if (!"5G".equals(str)) {
            return 255;
        }
        return 16;
    }

    public static void unregisterNetworkListener(Context context) {
        ConnectivityManager connectivityManager;
        try {
            if (networkCallback != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
                connectivityManager.unregisterNetworkCallback(networkCallback);
                SALog.i(TAG, "unregister ConnectivityManager");
            }
        } catch (Exception e) {
            SALog.printStackTrace(e);
        }
    }

    private static boolean isNetworkAvailable(ConnectivityManager connectivityManager) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        if (connectivityManager != null) {
            if (Build.VERSION.SDK_INT >= 23) {
                activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                    return false;
                }
                return isNetworkValid(networkCapabilities);
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        }
        return false;
    }
}
