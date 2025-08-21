package o;

import android.app.ActivityManager;
import android.content.Context;
import java.text.NumberFormat;
import java.util.Locale;
/* loaded from: classes4.dex */
public final class pl1 {
    public static final pl1 a = new pl1();
    public static long b;
    public static float c;

    public final float a(Context context) {
        cr3.f(context, "context");
        float f = c;
        float f2 = 0.0f;
        if (f > 0.0f) {
            return f;
        }
        try {
            NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
            numberFormat.setMinimumFractionDigits(2);
            numberFormat.setMaximumFractionDigits(2);
            numberFormat.setGroupingUsed(false);
            Number parse = numberFormat.parse(numberFormat.format(Float.valueOf(((float) b(context)) / 1.07374182E9f)));
            if (parse != null) {
                f2 = parse.floatValue();
            }
            c = f2;
        } catch (Exception unused) {
        }
        return c;
    }

    public final long b(Context context) {
        cr3.f(context, "context");
        long j = b;
        if (0 != j) {
            return j;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        Object systemService = context.getSystemService("activity");
        cr3.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        long j2 = memoryInfo.totalMem;
        b = j2;
        return j2;
    }
}
