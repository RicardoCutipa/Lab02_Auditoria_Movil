package y;

import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.HashMap;
/* compiled from: WorkDatabasePathHelper.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4709a = x.h.b("WrkDbPathHelper");

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f4710b = {"-journal", "-shm", "-wal"};

    public static void a(Context context) {
        File file;
        String[] strArr;
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 23 && databasePath.exists()) {
            x.h.a().getClass();
            HashMap hashMap = new HashMap();
            if (i6 >= 23) {
                File databasePath2 = context.getDatabasePath("androidx.work.workdb");
                if (i6 < 23) {
                    file = context.getDatabasePath("androidx.work.workdb");
                } else {
                    file = new File(context.getNoBackupFilesDir(), "androidx.work.workdb");
                }
                hashMap.put(databasePath2, file);
                for (String str : f4710b) {
                    hashMap.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
                }
            }
            for (File file2 : hashMap.keySet()) {
                File file3 = (File) hashMap.get(file2);
                if (file2.exists() && file3 != null) {
                    if (file3.exists()) {
                        x.h.a().c(f4709a, String.format("Over-writing contents of %s", file3), new Throwable[0]);
                    }
                    if (file2.renameTo(file3)) {
                        String.format("Migrated %s to %s", file2, file3);
                    } else {
                        String.format("Renaming %s to %s failed", file2, file3);
                    }
                    x.h.a().getClass();
                }
            }
        }
    }
}
