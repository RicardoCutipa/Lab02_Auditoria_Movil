package com.google.ads.interactivemedia.v3.internal;

import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class agm<K, V> extends age<K, V> {
    private static final age<Object, Object> a = new agm(null, new Object[0], 0);
    private static final long serialVersionUID = 0;
    private final transient Object b;
    private final transient Object[] c;
    private final transient int d;

    private agm(Object obj, Object[] objArr, int i) {
        this.b = obj;
        this.c = objArr;
        this.d = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
        r2[r6] = (byte) r3;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0097, code lost:
        r2[r6] = (short) r3;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cc, code lost:
        r2[r7] = r3;
        r1 = r1 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <K, V> com.google.ads.interactivemedia.v3.internal.agm<K, V> a(int r10, java.lang.Object[] r11) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.agm.a(int, java.lang.Object[]):com.google.ads.interactivemedia.v3.internal.agm");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.age
    public final agg<Map.Entry<K, V>> b() {
        return new agn(this, this.c, 0, this.d);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.age
    public final agg<K> c() {
        return new agp(this, new agq(this.c, 0, this.d));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.age
    public final aga<V> d() {
        return new agq(this.c, 1, this.d);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.age
    public final boolean e() {
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.age, java.util.Map
    public final V get(Object obj) {
        Object obj2 = this.b;
        Object[] objArr = this.c;
        int i = this.d;
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (!objArr[0].equals(obj)) {
                return null;
            }
            return (V) objArr[1];
        } else if (obj2 == null) {
            return null;
        } else {
            if (obj2 instanceof byte[]) {
                byte[] bArr = (byte[]) obj2;
                int length = bArr.length - 1;
                int b = agj.b(obj.hashCode());
                while (true) {
                    int i2 = b & length;
                    int i3 = bArr[i2] & 255;
                    if (i3 == 255) {
                        return null;
                    }
                    if (objArr[i3].equals(obj)) {
                        return (V) objArr[i3 ^ 1];
                    }
                    b = i2 + 1;
                }
            } else if (obj2 instanceof short[]) {
                short[] sArr = (short[]) obj2;
                int length2 = sArr.length - 1;
                int b2 = agj.b(obj.hashCode());
                while (true) {
                    int i4 = b2 & length2;
                    int i5 = sArr[i4] & 65535;
                    if (i5 == 65535) {
                        return null;
                    }
                    if (objArr[i5].equals(obj)) {
                        return (V) objArr[i5 ^ 1];
                    }
                    b2 = i4 + 1;
                }
            } else {
                int[] iArr = (int[]) obj2;
                int length3 = iArr.length - 1;
                int b3 = agj.b(obj.hashCode());
                while (true) {
                    int i6 = b3 & length3;
                    int i7 = iArr[i6];
                    if (i7 == -1) {
                        return null;
                    }
                    if (objArr[i7].equals(obj)) {
                        return (V) objArr[i7 ^ 1];
                    }
                    b3 = i6 + 1;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.d;
    }

    private static IllegalArgumentException a(Object obj, Object obj2, Object[] objArr, int i) {
        String valueOf = String.valueOf(obj);
        String valueOf2 = String.valueOf(obj2);
        String valueOf3 = String.valueOf(objArr[i]);
        String valueOf4 = String.valueOf(objArr[i ^ 1]);
        StringBuilder sb = new StringBuilder(valueOf.length() + 39 + valueOf2.length() + valueOf3.length() + valueOf4.length());
        sb.append("Multiple entries with same key: ");
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        sb.append(" and ");
        sb.append(valueOf3);
        sb.append("=");
        sb.append(valueOf4);
        return new IllegalArgumentException(sb.toString());
    }
}
