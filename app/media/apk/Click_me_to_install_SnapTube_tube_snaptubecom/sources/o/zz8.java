package o;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.AssetManager;
import android.os.Build;
import java.lang.reflect.Method;
/* loaded from: classes4.dex */
public class zz8 {
    public static Object a() {
        Method declaredMethod = Class.forName("android.webkit.WebViewFactory").getDeclaredMethod("getProvider", null);
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(null, null);
    }

    public static void b(Application application) {
        Object a = a();
        try {
            Class<?> cls = Class.forName("android.webkit.WebViewDelegate");
            cls.getMethod("addWebViewAssetPath", Context.class).invoke(xd8.a.d(cls), application);
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT <= 21) {
                Method method = AssetManager.class.getMethod("addAssetPath", String.class);
                PackageInfo packageInfo = (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
                if (packageInfo != null) {
                    method.invoke(application.getAssets(), packageInfo.applicationInfo.sourceDir);
                }
            } else {
                throw th;
            }
        }
        Method method2 = a.getClass().getMethod("getStatics", null);
        method2.setAccessible(true);
        method2.invoke(a, null);
    }
}
