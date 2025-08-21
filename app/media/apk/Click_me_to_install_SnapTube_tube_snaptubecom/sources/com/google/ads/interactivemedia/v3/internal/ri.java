package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes2.dex */
public final class ri extends rz {
    private static final int[] a = new int[0];
    private final rv b;
    private final AtomicReference<rl> c;

    /* loaded from: classes2.dex */
    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new rn();
        public final int a;
        public final int[] b;
        private final int c;

        public a(Parcel parcel) {
            this.a = parcel.readInt();
            int readByte = parcel.readByte();
            this.c = readByte;
            int[] iArr = new int[readByte];
            this.b = iArr;
            parcel.readIntArray(iArr);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a == aVar.a && Arrays.equals(this.b, aVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.a * 31) + Arrays.hashCode(this.b);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b.length);
            parcel.writeIntArray(this.b);
        }
    }

    public ri() {
        this(new rv());
    }

    public static boolean a(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        } else if (i2 == -1) {
            return 1;
        } else {
            return i - i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    private ri(rv rvVar) {
        super((byte) 0);
        this.b = rvVar;
        this.c = new AtomicReference<>(rl.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x01fe, code lost:
        if (r0 < 0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0200, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x04f6, code lost:
        if ((android.text.TextUtils.isEmpty(r12.x) || android.text.TextUtils.equals(r12.x, com.mbridge.msdk.playercommon.exoplayer2.C.LANGUAGE_UNDETERMINED)) != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x060a, code lost:
        if (r7 != 2) goto L412;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x013b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0141 A[LOOP:1: B:23:0x0049->B:63:0x0141, LOOP_END] */
    @Override // com.google.ads.interactivemedia.v3.internal.rz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair<com.google.ads.interactivemedia.v3.internal.ck[], com.google.ads.interactivemedia.v3.internal.rt[]> a(com.google.ads.interactivemedia.v3.internal.rp r36, int[][][] r37, int[] r38) throws com.google.ads.interactivemedia.v3.internal.aw {
        /*
            Method dump skipped, instructions count: 1641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ri.a(com.google.ads.interactivemedia.v3.internal.rp, int[][][], int[]):android.util.Pair");
    }

    private static boolean a(bs bsVar, String str, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9;
        if (a(i, false) && (i & i2) != 0 && ((str == null || vf.a((Object) bsVar.h, (Object) str)) && (((i7 = bsVar.m) == -1 || i7 <= i3) && ((i8 = bsVar.n) == -1 || i8 <= i4)))) {
            float f = bsVar.f133o;
            if ((f == -1.0f || f <= i5) && ((i9 = bsVar.d) == -1 || i9 <= i6)) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(bs bsVar, int i, rj rjVar, boolean z, boolean z2) {
        int i2;
        String str;
        if (a(i, false) && (i2 = bsVar.s) != -1 && i2 == rjVar.a && (z || ((str = bsVar.h) != null && TextUtils.equals(str, rjVar.c)))) {
            if (z2) {
                return true;
            }
            int i3 = bsVar.t;
            if (i3 != -1 && i3 == rjVar.b) {
                return true;
            }
        }
        return false;
    }

    public static int a(bs bsVar, String str) {
        if (str == null) {
            return 0;
        }
        if (TextUtils.equals(str, bsVar.x)) {
            return 2;
        }
        String str2 = bsVar.x;
        return (str2 == null || !str2.startsWith(str)) ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List<java.lang.Integer> a(com.google.ads.interactivemedia.v3.internal.mx r12, int r13, int r14, boolean r15) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r12.a
            r0.<init>(r1)
            r1 = 0
            r2 = 0
        L9:
            int r3 = r12.a
            if (r2 >= r3) goto L17
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0.add(r3)
            int r2 = r2 + 1
            goto L9
        L17:
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r13 == r2) goto La6
            if (r14 != r2) goto L20
            goto La6
        L20:
            r3 = 0
            r4 = 2147483647(0x7fffffff, float:NaN)
        L24:
            int r5 = r12.a
            r6 = 1
            if (r3 >= r5) goto L80
            com.google.ads.interactivemedia.v3.internal.bs r5 = r12.a(r3)
            int r7 = r5.m
            if (r7 <= 0) goto L7d
            int r8 = r5.n
            if (r8 <= 0) goto L7d
            if (r15 == 0) goto L45
            if (r7 <= r8) goto L3b
            r9 = 1
            goto L3c
        L3b:
            r9 = 0
        L3c:
            if (r13 <= r14) goto L3f
            goto L40
        L3f:
            r6 = 0
        L40:
            if (r9 == r6) goto L45
            r6 = r13
            r9 = r14
            goto L47
        L45:
            r9 = r13
            r6 = r14
        L47:
            int r10 = r7 * r6
            int r11 = r8 * r9
            if (r10 < r11) goto L57
            android.graphics.Point r6 = new android.graphics.Point
            int r7 = com.google.ads.interactivemedia.v3.internal.vf.a(r11, r7)
            r6.<init>(r9, r7)
            goto L61
        L57:
            android.graphics.Point r7 = new android.graphics.Point
            int r8 = com.google.ads.interactivemedia.v3.internal.vf.a(r10, r8)
            r7.<init>(r8, r6)
            r6 = r7
        L61:
            int r7 = r5.m
            int r5 = r5.n
            int r8 = r7 * r5
            int r9 = r6.x
            float r9 = (float) r9
            r10 = 1065017672(0x3f7ae148, float:0.98)
            float r9 = r9 * r10
            int r9 = (int) r9
            if (r7 < r9) goto L7d
            int r6 = r6.y
            float r6 = (float) r6
            float r6 = r6 * r10
            int r6 = (int) r6
            if (r5 < r6) goto L7d
            if (r8 >= r4) goto L7d
            r4 = r8
        L7d:
            int r3 = r3 + 1
            goto L24
        L80:
            if (r4 == r2) goto La6
            int r13 = r0.size()
            int r13 = r13 - r6
        L87:
            if (r13 < 0) goto La6
            java.lang.Object r14 = r0.get(r13)
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r14 = r14.intValue()
            com.google.ads.interactivemedia.v3.internal.bs r14 = r12.a(r14)
            int r14 = r14.a()
            r15 = -1
            if (r14 == r15) goto La0
            if (r14 <= r4) goto La3
        La0:
            r0.remove(r13)
        La3:
            int r13 = r13 + (-1)
            goto L87
        La6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.ri.a(com.google.ads.interactivemedia.v3.internal.mx, int, int, boolean):java.util.List");
    }
}
