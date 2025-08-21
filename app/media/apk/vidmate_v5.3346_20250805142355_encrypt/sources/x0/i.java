package x0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f4650a = false;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f4651b = false;

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicBoolean f4652c = new AtomicBoolean();

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicBoolean f4653d = new AtomicBoolean();

    public static boolean a(Context context) {
        try {
            if (!f4651b) {
                PackageInfo b6 = g1.c.a(context).b("com.google.android.gms", 64);
                j.a(context);
                if (b6 != null && !j.d(b6, false) && j.d(b6, true)) {
                    f4650a = true;
                } else {
                    f4650a = false;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);
        } finally {
            f4651b = true;
        }
        if (!f4650a && "user".equals(Build.TYPE)) {
            return false;
        }
        return true;
    }
}
