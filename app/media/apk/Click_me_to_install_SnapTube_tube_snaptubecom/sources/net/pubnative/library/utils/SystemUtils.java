package net.pubnative.library.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.location.Location;
import android.location.LocationManager;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.util.ProductionEnv;
import java.lang.reflect.Method;
import java.util.Iterator;
/* loaded from: classes5.dex */
public class SystemUtils {
    private static final String TAG = "SystemUtils";
    private static String sWebViewUserAgent;

    private static boolean getGlobalVisibleRect(View view, Rect rect) {
        try {
            return view.getGlobalVisibleRect(rect);
        } catch (Exception unused) {
            return false;
        }
    }

    public static Location getLastLocation(Context context) {
        ProductionEnv.v(TAG, "getLastLocation");
        Location location = null;
        if (isLocationPermissionGranted(context)) {
            LocationManager locationManager = (LocationManager) context.getSystemService(SnapAdConstants.VALUE_FEATURE_LOCATION);
            Iterator<String> it2 = locationManager.getProviders(true).iterator();
            while (it2.hasNext() && (location = locationManager.getLastKnownLocation(it2.next())) == null) {
            }
        }
        return location;
    }

    private static PackageInfo getPackageInfo(Context context) {
        ProductionEnv.v(TAG, "getPackageInfo");
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            ProductionEnv.v("E:", "Error in getting package info");
            return null;
        }
    }

    public static String getPackageName(Context context) {
        ProductionEnv.v(TAG, "getPackageName");
        PackageInfo packageInfo = getPackageInfo(context);
        if (packageInfo != null) {
            return packageInfo.packageName;
        }
        return "";
    }

    private static String getUserAgent(Context context) {
        try {
            Method declaredMethod = Class.forName("com.snaptube.premium.webview.utils.WebViewUserAgentUtils").getDeclaredMethod("getUserAgent", null);
            declaredMethod.setAccessible(true);
            String str = (String) declaredMethod.invoke(null, null);
            String str2 = TAG;
            ProductionEnv.d(str2, "SystemUtils 反射获取 UserAgent 成功=" + str);
            return str;
        } catch (Exception e) {
            String str3 = TAG;
            ProductionEnv.d(str3, "SystemUtils 反射获取 UserAgent 失败=" + e.getMessage());
            return WebSettings.getDefaultUserAgent(context);
        }
    }

    public static String getWebViewUserAgent(Context context) {
        ProductionEnv.v(TAG, "getWebViewUserAgent");
        if (sWebViewUserAgent == null) {
            String userAgentQuick = StorageUtils.getUserAgentQuick(context);
            sWebViewUserAgent = userAgentQuick;
            if (!TextUtils.isEmpty(userAgentQuick)) {
                return sWebViewUserAgent;
            }
            try {
                String userAgent = getUserAgent(context);
                sWebViewUserAgent = userAgent;
                StorageUtils.saveUserAgent(context, userAgent);
            } catch (Exception unused) {
                ProductionEnv.w(TAG, "getWebViewUserAgent - Error: cannot inject user agent");
            }
        }
        return sWebViewUserAgent;
    }

    public static boolean isLocationPermissionGranted(Context context) {
        ProductionEnv.v(TAG, "isLocationPermissionGranted");
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
            return true;
        }
        return false;
    }

    private static boolean isShowAreaValid(View view, float f) {
        if (view.getVisibility() == 0) {
            Rect rect = new Rect();
            if (getGlobalVisibleRect(view, rect)) {
                return visibleAreaLargeEnough(view, rect, f);
            }
            return false;
        }
        return false;
    }

    public static boolean isTablet(Context context) {
        boolean z;
        boolean z2;
        ProductionEnv.v(TAG, "isTablet");
        if ((context.getResources().getConfiguration().screenLayout & 15) == 4) {
            z = true;
        } else {
            z = false;
        }
        if ((context.getResources().getConfiguration().screenLayout & 15) == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public static boolean isVisibleOnScreen(View view, float f) {
        ProductionEnv.v(TAG, "isVisibleOnScreen");
        return isShowAreaValid(view, f);
    }

    private static boolean visibleAreaLargeEnough(View view, Rect rect, float f) {
        if ((rect.right - rect.left) * (rect.bottom - rect.top) > f * view.getWidth() * view.getHeight()) {
            return true;
        }
        return false;
    }
}
