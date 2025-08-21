package a1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    public static Object f56a = new Object();
    @GuardedBy("sLock")

    /* renamed from: b  reason: collision with root package name */
    public static boolean f57b;

    /* renamed from: c  reason: collision with root package name */
    public static String f58c;

    /* renamed from: d  reason: collision with root package name */
    public static int f59d;

    public static void a(Context context) {
        Bundle bundle;
        synchronized (f56a) {
            if (f57b) {
                return;
            }
            f57b = true;
            try {
                bundle = g1.c.a(context).a(context.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("MetadataValueReader", "This should never happen.", e);
            }
            if (bundle == null) {
                return;
            }
            f58c = bundle.getString("com.google.app.id");
            f59d = bundle.getInt("com.google.android.gms.version");
        }
    }
}
