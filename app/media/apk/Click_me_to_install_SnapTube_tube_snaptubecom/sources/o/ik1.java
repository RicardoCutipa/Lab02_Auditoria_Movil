package o;

import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
public final class ik1 implements d37 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final jv2 d;

    /* loaded from: classes5.dex */
    public static final class a implements Iterator, ix3 {
        public int a = -1;
        public int b;
        public int c;
        public pp3 d;
        public int e;

        public a() {
            int j = tb6.j(ik1.this.b, 0, ik1.this.a.length());
            this.b = j;
            this.c = j;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
            if (r0 < r6.f.c) goto L13;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void a() {
            /*
                r6 = this;
                int r0 = r6.c
                r1 = 0
                if (r0 >= 0) goto Lc
                r6.a = r1
                r0 = 0
                r6.d = r0
                goto L9e
            Lc:
                o.ik1 r0 = o.ik1.this
                int r0 = o.ik1.d(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L23
                int r0 = r6.e
                int r0 = r0 + r3
                r6.e = r0
                o.ik1 r4 = o.ik1.this
                int r4 = o.ik1.d(r4)
                if (r0 >= r4) goto L31
            L23:
                int r0 = r6.c
                o.ik1 r4 = o.ik1.this
                java.lang.CharSequence r4 = o.ik1.c(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L47
            L31:
                o.pp3 r0 = new o.pp3
                int r1 = r6.b
                o.ik1 r4 = o.ik1.this
                java.lang.CharSequence r4 = o.ik1.c(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.W(r4)
                r0.<init>(r1, r4)
                r6.d = r0
                r6.c = r2
                goto L9c
            L47:
                o.ik1 r0 = o.ik1.this
                o.jv2 r0 = o.ik1.b(r0)
                o.ik1 r4 = o.ik1.this
                java.lang.CharSequence r4 = o.ik1.c(r4)
                int r5 = r6.c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L77
                o.pp3 r0 = new o.pp3
                int r1 = r6.b
                o.ik1 r4 = o.ik1.this
                java.lang.CharSequence r4 = o.ik1.c(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.W(r4)
                r0.<init>(r1, r4)
                r6.d = r0
                r6.c = r2
                goto L9c
            L77:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.b
                o.pp3 r4 = o.tb6.p(r4, r2)
                r6.d = r4
                int r2 = r2 + r0
                r6.b = r2
                if (r0 != 0) goto L99
                r1 = 1
            L99:
                int r2 = r2 + r1
                r6.c = r2
            L9c:
                r6.a = r3
            L9e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: o.ik1.a.a():void");
        }

        @Override // java.util.Iterator
        /* renamed from: b */
        public pp3 next() {
            if (this.a == -1) {
                a();
            }
            if (this.a != 0) {
                pp3 pp3Var = this.d;
                cr3.d(pp3Var, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.d = null;
                this.a = -1;
                return pp3Var;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == -1) {
                a();
            }
            if (this.a == 1) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ik1(CharSequence charSequence, int i, int i2, jv2 jv2Var) {
        cr3.f(charSequence, MetricTracker.Object.INPUT);
        cr3.f(jv2Var, "getNextMatch");
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = jv2Var;
    }

    @Override // o.d37
    public Iterator iterator() {
        return new a();
    }
}
