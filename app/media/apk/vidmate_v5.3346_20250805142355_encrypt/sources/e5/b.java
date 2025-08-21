package e5;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: Strings.kt */
/* loaded from: classes.dex */
public final class b implements Iterator<b5.c> {

    /* renamed from: a  reason: collision with root package name */
    public int f1229a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f1230b;

    /* renamed from: c  reason: collision with root package name */
    public int f1231c;

    /* renamed from: d  reason: collision with root package name */
    public b5.c f1232d;
    public int e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ c f1233f;

    public b(c cVar) {
        this.f1233f = cVar;
        int i6 = cVar.f1235b;
        int length = cVar.f1234a.length();
        if (length >= 0) {
            if (i6 < 0) {
                i6 = 0;
            } else if (i6 > length) {
                i6 = length;
            }
            this.f1230b = i6;
            this.f1231c = i6;
            return;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + length + " is less than minimum 0.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        if (r6 < r3) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r7 = this;
            int r0 = r7.f1231c
            r1 = 0
            if (r0 >= 0) goto Lc
            r7.f1229a = r1
            r0 = 0
            r7.f1232d = r0
            goto L8d
        Lc:
            e5.c r2 = r7.f1233f
            int r3 = r2.f1236c
            r4 = 1
            r5 = -1
            if (r3 <= 0) goto L1b
            int r6 = r7.e
            int r6 = r6 + r4
            r7.e = r6
            if (r6 >= r3) goto L23
        L1b:
            java.lang.CharSequence r2 = r2.f1234a
            int r2 = r2.length()
            if (r0 <= r2) goto L37
        L23:
            b5.c r0 = new b5.c
            int r1 = r7.f1230b
            e5.c r2 = r7.f1233f
            java.lang.CharSequence r2 = r2.f1234a
            int r2 = e5.i.B(r2)
            r0.<init>(r1, r2)
            r7.f1232d = r0
            r7.f1231c = r5
            goto L8b
        L37:
            e5.c r0 = r7.f1233f
            x4.p<java.lang.CharSequence, java.lang.Integer, q4.d<java.lang.Integer, java.lang.Integer>> r2 = r0.f1237d
            java.lang.CharSequence r0 = r0.f1234a
            int r3 = r7.f1231c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r2.invoke(r0, r3)
            q4.d r0 = (q4.d) r0
            if (r0 != 0) goto L5f
            b5.c r0 = new b5.c
            int r1 = r7.f1230b
            e5.c r2 = r7.f1233f
            java.lang.CharSequence r2 = r2.f1234a
            int r2 = e5.i.B(r2)
            r0.<init>(r1, r2)
            r7.f1232d = r0
            r7.f1231c = r5
            goto L8b
        L5f:
            A r2 = r0.f4122a
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            B r0 = r0.f4123b
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r7.f1230b
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 > r5) goto L78
            b5.c r3 = b5.c.f340d
            goto L80
        L78:
            b5.c r5 = new b5.c
            int r6 = r2 + (-1)
            r5.<init>(r3, r6)
            r3 = r5
        L80:
            r7.f1232d = r3
            int r2 = r2 + r0
            r7.f1230b = r2
            if (r0 != 0) goto L88
            r1 = 1
        L88:
            int r2 = r2 + r1
            r7.f1231c = r2
        L8b:
            r7.f1229a = r4
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.b.a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f1229a == -1) {
            a();
        }
        if (this.f1229a == 1) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final b5.c next() {
        if (this.f1229a == -1) {
            a();
        }
        if (this.f1229a != 0) {
            b5.c cVar = this.f1232d;
            y4.f.d(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f1232d = null;
            this.f1229a = -1;
            return cVar;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
