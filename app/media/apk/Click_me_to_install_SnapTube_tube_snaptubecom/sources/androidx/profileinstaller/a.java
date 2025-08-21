package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.File;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: androidx.profileinstaller.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0037a {
        public static File a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public static File a(Context context) {
            Context createDeviceProtectedStorageContext;
            createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
            return createDeviceProtectedStorageContext.getCodeCacheDir();
        }
    }

    public static boolean a(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return false;
            }
            boolean z = true;
            for (File file2 : listFiles) {
                if (a(file2) && z) {
                    z = true;
                } else {
                    z = false;
                }
            }
            return z;
        }
        file.delete();
        return true;
    }

    public static void b(Context context, ProfileInstallReceiver.a aVar) {
        File cacheDir;
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            cacheDir = b.a(context);
        } else if (i >= 23) {
            cacheDir = C0037a.a(context);
        } else {
            cacheDir = context.getCacheDir();
        }
        if (a(cacheDir)) {
            aVar.a(14, null);
        } else {
            aVar.a(15, null);
        }
    }
}
