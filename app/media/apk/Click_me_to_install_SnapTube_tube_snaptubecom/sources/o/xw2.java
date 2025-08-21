package o;

import android.app.ActivityManager;
import android.content.Context;
import com.google.firebase.perf.util.StorageUnit;
/* loaded from: classes2.dex */
public class xw2 {
    public static final oh e = oh.e();
    public final Runtime a;
    public final ActivityManager b;
    public final ActivityManager.MemoryInfo c;
    public final Context d;

    public xw2(Context context) {
        this(Runtime.getRuntime(), context);
    }

    public int a() {
        return fj8.c(StorageUnit.BYTES.toKilobytes(this.c.totalMem));
    }

    public int b() {
        return fj8.c(StorageUnit.BYTES.toKilobytes(this.a.maxMemory()));
    }

    public int c() {
        return fj8.c(StorageUnit.MEGABYTES.toKilobytes(this.b.getMemoryClass()));
    }

    public xw2(Runtime runtime, Context context) {
        this.a = runtime;
        this.d = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.b = activityManager;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.c = memoryInfo;
        activityManager.getMemoryInfo(memoryInfo);
    }
}
