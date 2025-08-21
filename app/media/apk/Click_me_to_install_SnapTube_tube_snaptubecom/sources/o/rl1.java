package o;

import android.webkit.CookieManager;
/* loaded from: classes3.dex */
public class rl1 {
    public static boolean a() {
        try {
            CookieManager.getInstance();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
