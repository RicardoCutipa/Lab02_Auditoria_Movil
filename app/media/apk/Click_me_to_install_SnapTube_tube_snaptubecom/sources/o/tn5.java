package o;
/* loaded from: classes5.dex */
public final class tn5 implements bi7 {
    public final ud0 a;
    public final qd0 b;
    public k17 c;
    public int d;
    public boolean e;
    public long f;

    public tn5(ud0 ud0Var) {
        int i;
        cr3.f(ud0Var, "upstream");
        this.a = ud0Var;
        qd0 A = ud0Var.A();
        this.b = A;
        k17 k17Var = A.a;
        this.c = k17Var;
        if (k17Var == null) {
            i = -1;
        } else {
            i = k17Var.b;
        }
        this.d = i;
    }

    @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        if (r5 == r6.b) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    @Override // o.bi7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long read(o.qd0 r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            o.cr3.f(r9, r0)
            r0 = 0
            r1 = 1
            r2 = 0
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r4 < 0) goto Lf
            r5 = 1
            goto L10
        Lf:
            r5 = 0
        L10:
            if (r5 == 0) goto L87
            boolean r5 = r8.e
            r5 = r5 ^ r1
            if (r5 == 0) goto L7b
            o.k17 r5 = r8.c
            if (r5 == 0) goto L2a
            o.qd0 r6 = r8.b
            o.k17 r6 = r6.a
            if (r5 != r6) goto L2b
            int r5 = r8.d
            o.cr3.c(r6)
            int r6 = r6.b
            if (r5 != r6) goto L2b
        L2a:
            r0 = 1
        L2b:
            if (r0 == 0) goto L6f
            if (r4 != 0) goto L30
            return r2
        L30:
            o.ud0 r0 = r8.a
            long r1 = r8.f
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.request(r1)
            if (r0 != 0) goto L40
            r9 = -1
            return r9
        L40:
            o.k17 r0 = r8.c
            if (r0 != 0) goto L53
            o.qd0 r0 = r8.b
            o.k17 r0 = r0.a
            if (r0 == 0) goto L53
            r8.c = r0
            o.cr3.c(r0)
            int r0 = r0.b
            r8.d = r0
        L53:
            o.qd0 r0 = r8.b
            long r0 = r0.x()
            long r2 = r8.f
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            o.qd0 r2 = r8.b
            long r4 = r8.f
            r3 = r9
            r6 = r10
            r2.g(r3, r4, r6)
            long r0 = r8.f
            long r0 = r0 + r10
            r8.f = r0
            return r10
        L6f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L7b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L87:
            java.lang.Long r9 = java.lang.Long.valueOf(r10)
            java.lang.String r10 = "byteCount < 0: "
            java.lang.String r9 = o.cr3.o(r10, r9)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: o.tn5.read(o.qd0, long):long");
    }

    @Override // o.bi7
    public l38 timeout() {
        return this.a.timeout();
    }
}
