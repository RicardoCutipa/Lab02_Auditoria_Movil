package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class jh extends Exception {
    private final String a;
    private final boolean b;
    private final String c;
    private final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public jh(com.google.ads.interactivemedia.v3.internal.bs r12, java.lang.Throwable r13, boolean r14, int r15) {
        /*
            r11 = this;
            java.lang.String r0 = java.lang.String.valueOf(r12)
            int r1 = r0.length()
            int r1 = r1 + 36
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.String r1 = "Decoder init failed: ["
            r2.append(r1)
            r2.append(r15)
            java.lang.String r1 = "], "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r4 = r2.toString()
            java.lang.String r6 = r12.h
            if (r15 >= 0) goto L2a
            java.lang.String r12 = "neg_"
            goto L2c
        L2a:
            java.lang.String r12 = ""
        L2c:
            int r15 = java.lang.Math.abs(r15)
            int r0 = r12.length()
            int r0 = r0 + 64
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "com.google.android.exoplayer.MediaCodecTrackRenderer_"
            r1.append(r0)
            r1.append(r12)
            r1.append(r15)
            java.lang.String r9 = r1.toString()
            r10 = 0
            r8 = 0
            r3 = r11
            r5 = r13
            r7 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.jh.<init>(com.google.ads.interactivemedia.v3.internal.bs, java.lang.Throwable, boolean, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final jh a(jh jhVar) {
        return new jh(getMessage(), getCause(), this.a, this.b, this.c, this.d, jhVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public jh(com.google.ads.interactivemedia.v3.internal.bs r12, java.lang.Throwable r13, boolean r14, java.lang.String r15) {
        /*
            r11 = this;
            java.lang.String r0 = java.lang.String.valueOf(r12)
            java.lang.String r1 = java.lang.String.valueOf(r15)
            int r1 = r1.length()
            int r1 = r1 + 23
            int r2 = r0.length()
            int r1 = r1 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.String r1 = "Decoder init failed: "
            r2.append(r1)
            r2.append(r15)
            java.lang.String r1 = ", "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r4 = r2.toString()
            java.lang.String r6 = r12.h
            int r12 = com.google.ads.interactivemedia.v3.internal.vf.a
            r0 = 21
            r1 = 0
            if (r12 < r0) goto L42
            boolean r12 = r13 instanceof android.media.MediaCodec.CodecException
            if (r12 == 0) goto L42
            r12 = r13
            android.media.MediaCodec$CodecException r12 = (android.media.MediaCodec.CodecException) r12
            java.lang.String r12 = r12.getDiagnosticInfo()
            r9 = r12
            goto L43
        L42:
            r9 = r1
        L43:
            r10 = 0
            r3 = r11
            r5 = r13
            r7 = r14
            r8 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.jh.<init>(com.google.ads.interactivemedia.v3.internal.bs, java.lang.Throwable, boolean, java.lang.String):void");
    }

    private jh(String str, Throwable th, String str2, boolean z, String str3, String str4, jh jhVar) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = str3;
        this.d = str4;
    }
}
