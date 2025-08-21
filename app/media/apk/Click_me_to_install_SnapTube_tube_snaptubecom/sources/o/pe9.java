package o;

import okio.SegmentedByteString;
/* loaded from: classes5.dex */
public abstract class pe9 {
    public static final int a(int[] iArr, int i, int i2, int i3) {
        cr3.f(iArr, "<this>");
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else if (i6 > i) {
                i4 = i5 - 1;
            } else {
                return i5;
            }
        }
        return (-i2) - 1;
    }

    public static final int b(SegmentedByteString segmentedByteString, int i) {
        cr3.f(segmentedByteString, "<this>");
        int a = a(segmentedByteString.getDirectory$okio(), i + 1, 0, segmentedByteString.getSegments$okio().length);
        if (a < 0) {
            return ~a;
        }
        return a;
    }
}
