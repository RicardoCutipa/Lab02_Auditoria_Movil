package o;

import kotlin.time.DurationUnit;
/* loaded from: classes5.dex */
public class fy1 {
    public static final double a(double d, DurationUnit durationUnit, DurationUnit durationUnit2) {
        cr3.f(durationUnit, "sourceUnit");
        cr3.f(durationUnit2, "targetUnit");
        long convert = durationUnit2.getTimeUnit$kotlin_stdlib().convert(1L, durationUnit.getTimeUnit$kotlin_stdlib());
        if (convert > 0) {
            return d * convert;
        }
        return d / durationUnit.getTimeUnit$kotlin_stdlib().convert(1L, durationUnit2.getTimeUnit$kotlin_stdlib());
    }

    public static final long b(long j, DurationUnit durationUnit, DurationUnit durationUnit2) {
        cr3.f(durationUnit, "sourceUnit");
        cr3.f(durationUnit2, "targetUnit");
        return durationUnit2.getTimeUnit$kotlin_stdlib().convert(j, durationUnit.getTimeUnit$kotlin_stdlib());
    }

    public static final long c(long j, DurationUnit durationUnit, DurationUnit durationUnit2) {
        cr3.f(durationUnit, "sourceUnit");
        cr3.f(durationUnit2, "targetUnit");
        return durationUnit2.getTimeUnit$kotlin_stdlib().convert(j, durationUnit.getTimeUnit$kotlin_stdlib());
    }
}
