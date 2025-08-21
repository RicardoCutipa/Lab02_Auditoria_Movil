package q4;
/* compiled from: KotlinVersion.kt */
/* loaded from: classes.dex */
public final class b implements Comparable<b> {
    public static final b e = new b();

    /* renamed from: a  reason: collision with root package name */
    public final int f4118a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final int f4119b = 9;

    /* renamed from: c  reason: collision with root package name */
    public final int f4120c = 20;

    /* renamed from: d  reason: collision with root package name */
    public final int f4121d;

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        if (r1 != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b() {
        /*
            r6 = this;
            r6.<init>()
            r0 = 1
            r6.f4118a = r0
            r1 = 9
            r6.f4119b = r1
            r2 = 20
            r6.f4120c = r2
            b5.c r3 = new b5.c
            r4 = 0
            r5 = 255(0xff, float:3.57E-43)
            r3.<init>(r4, r5)
            int r3 = r3.f334b
            if (r0 > r3) goto L1c
            r3 = 1
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L3c
            b5.c r3 = new b5.c
            r3.<init>(r4, r5)
            int r3 = r3.f334b
            if (r1 > r3) goto L2a
            r1 = 1
            goto L2b
        L2a:
            r1 = 0
        L2b:
            if (r1 == 0) goto L3c
            b5.c r1 = new b5.c
            r1.<init>(r4, r5)
            int r1 = r1.f334b
            if (r2 > r1) goto L38
            r1 = 1
            goto L39
        L38:
            r1 = 0
        L39:
            if (r1 == 0) goto L3c
            goto L3d
        L3c:
            r0 = 0
        L3d:
            if (r0 == 0) goto L45
            r0 = 67860(0x10914, float:9.5092E-41)
            r6.f4121d = r0
            return
        L45:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Version components are out of range: 1.9.20"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q4.b.<init>():void");
    }

    @Override // java.lang.Comparable
    public final int compareTo(b bVar) {
        b bVar2 = bVar;
        y4.f.f(bVar2, "other");
        return this.f4121d - bVar2.f4121d;
    }

    public final boolean equals(Object obj) {
        b bVar;
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            bVar = (b) obj;
        } else {
            bVar = null;
        }
        if (bVar != null && this.f4121d == bVar.f4121d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4121d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4118a);
        sb.append('.');
        sb.append(this.f4119b);
        sb.append('.');
        sb.append(this.f4120c);
        return sb.toString();
    }
}
