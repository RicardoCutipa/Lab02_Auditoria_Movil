package q5;

import java.util.zip.Inflater;
/* compiled from: InflaterSource.java */
/* loaded from: classes.dex */
public final class l implements w {

    /* renamed from: a  reason: collision with root package name */
    public final f f4151a;

    /* renamed from: b  reason: collision with root package name */
    public final Inflater f4152b;

    /* renamed from: c  reason: collision with root package name */
    public int f4153c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4154d;

    public l(r rVar, Inflater inflater) {
        this.f4151a = rVar;
        this.f4152b = inflater;
    }

    @Override // q5.w
    public final x c() {
        return this.f4151a.c();
    }

    @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4154d) {
            return;
        }
        this.f4152b.end();
        this.f4154d = true;
        this.f4151a.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x009a, code lost:
        r8 = r6.f4153c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009c, code lost:
        if (r8 != 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009f, code lost:
        r8 = r8 - r6.f4152b.getRemaining();
        r6.f4153c -= r8;
        r6.f4151a.skip(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b5, code lost:
        if (r0.f4168b != r0.f4169c) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b7, code lost:
        r7.f4139a = r0.a();
        q5.t.a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c0, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
        return -1;
     */
    @Override // q5.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long p(q5.d r7, long r8) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.l.p(q5.d, long):long");
    }
}
