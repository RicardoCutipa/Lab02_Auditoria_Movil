package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.BitSet;
/* loaded from: classes2.dex */
final class aao extends xj<BitSet> {
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
        if (r7.m() != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        if (java.lang.Integer.parseInt(r1) != 0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.BitSet a(com.google.ads.interactivemedia.v3.internal.abu r7) throws java.io.IOException {
        /*
            java.util.BitSet r0 = new java.util.BitSet
            r0.<init>()
            r7.a()
            com.google.ads.interactivemedia.v3.internal.abw r1 = r7.f()
            r2 = 0
            r3 = 0
        Le:
            com.google.ads.interactivemedia.v3.internal.abw r4 = com.google.ads.interactivemedia.v3.internal.abw.END_ARRAY
            if (r1 == r4) goto L6e
            int r4 = r1.ordinal()
            r5 = 5
            r6 = 1
            if (r4 == r5) goto L43
            r5 = 6
            if (r4 == r5) goto L39
            r5 = 7
            if (r4 != r5) goto L25
            boolean r1 = r7.i()
            goto L4e
        L25:
            com.google.ads.interactivemedia.v3.internal.xh r7 = new com.google.ads.interactivemedia.v3.internal.xh
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid bitset value type: "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L39:
            int r1 = r7.m()
            if (r1 == 0) goto L40
            goto L41
        L40:
            r6 = 0
        L41:
            r1 = r6
            goto L4e
        L43:
            java.lang.String r1 = r7.h()
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L5a
            if (r1 == 0) goto L40
            goto L41
        L4e:
            if (r1 == 0) goto L53
            r0.set(r3)
        L53:
            int r3 = r3 + 1
            com.google.ads.interactivemedia.v3.internal.abw r1 = r7.f()
            goto Le
        L5a:
            com.google.ads.interactivemedia.v3.internal.xh r7 = new com.google.ads.interactivemedia.v3.internal.xh
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error: Expecting: bitset number value (1, 0), Found: "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L6e:
            r7.b()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.aao.a(com.google.ads.interactivemedia.v3.internal.abu):java.util.BitSet");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ BitSet read(abu abuVar) throws IOException {
        return a(abuVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, BitSet bitSet) throws IOException {
        BitSet bitSet2 = bitSet;
        abxVar.b();
        int length = bitSet2.length();
        for (int i = 0; i < length; i++) {
            abxVar.a(bitSet2.get(i) ? 1L : 0L);
        }
        abxVar.c();
    }
}
