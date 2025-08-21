package n1;

import java.util.Iterator;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class t4<T> implements e5<T> {

    /* renamed from: a  reason: collision with root package name */
    public final n4 f3071a;

    /* renamed from: b  reason: collision with root package name */
    public final p5<?, ?> f3072b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f3073c;

    /* renamed from: d  reason: collision with root package name */
    public final x2<?> f3074d;

    public t4(p5<?, ?> p5Var, x2<?> x2Var, n4 n4Var) {
        this.f3072b = p5Var;
        this.f3073c = x2Var.e(n4Var);
        this.f3074d = x2Var;
        this.f3071a = n4Var;
    }

    @Override // n1.e5
    public final boolean a(T t6, T t7) {
        if (!this.f3072b.e(t6).equals(this.f3072b.e(t7))) {
            return false;
        }
        if (this.f3073c) {
            return this.f3074d.b(t6).equals(this.f3074d.b(t7));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0091 A[EDGE_INSN: B:57:0x0091->B:34:0x0091 ?: BREAK  , SYNTHETIC] */
    @Override // n1.e5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(T r10, byte[] r11, int r12, int r13, n1.k2 r14) {
        /*
            r9 = this;
            r0 = r10
            n1.i3 r0 = (n1.i3) r0
            n1.o5 r1 = r0.zzb
            n1.o5 r2 = n1.o5.f2981f
            if (r1 != r2) goto L10
            n1.o5 r1 = new n1.o5
            r1.<init>()
            r0.zzb = r1
        L10:
            n1.i3$b r10 = (n1.i3.b) r10
            r10.u()
            r10 = 0
            r0 = r10
        L17:
            if (r12 >= r13) goto L9c
            int r4 = n1.l2.i(r11, r12, r14)
            int r2 = r14.f2912a
            r12 = 11
            r3 = 2
            if (r2 == r12) goto L4c
            r12 = r2 & 7
            if (r12 != r3) goto L47
            n1.x2<?> r12 = r9.f3074d
            n1.v2 r0 = r14.f2915d
            n1.n4 r3 = r9.f3071a
            int r5 = r2 >>> 3
            n1.i3$d r0 = r12.c(r0, r3, r5)
            if (r0 != 0) goto L3f
            r3 = r11
            r5 = r13
            r6 = r1
            r7 = r14
            int r12 = n1.l2.c(r2, r3, r4, r5, r6, r7)
            goto L17
        L3f:
            n1.c5 r10 = n1.c5.f2771c
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L47:
            int r12 = n1.l2.a(r2, r11, r4, r13, r14)
            goto L17
        L4c:
            r12 = 0
            r2 = r10
        L4e:
            if (r4 >= r13) goto L91
            int r4 = n1.l2.i(r11, r4, r14)
            int r5 = r14.f2912a
            int r6 = r5 >>> 3
            r7 = r5 & 7
            if (r6 == r3) goto L75
            r8 = 3
            if (r6 == r8) goto L60
            goto L88
        L60:
            if (r0 != 0) goto L6d
            if (r7 != r3) goto L88
            int r4 = n1.l2.q(r11, r4, r14)
            java.lang.Object r2 = r14.f2914c
            n1.o2 r2 = (n1.o2) r2
            goto L4e
        L6d:
            n1.c5 r10 = n1.c5.f2771c
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L75:
            if (r7 != 0) goto L88
            int r4 = n1.l2.i(r11, r4, r14)
            int r12 = r14.f2912a
            n1.x2<?> r0 = r9.f3074d
            n1.v2 r5 = r14.f2915d
            n1.n4 r6 = r9.f3071a
            n1.i3$d r0 = r0.c(r5, r6, r12)
            goto L4e
        L88:
            r6 = 12
            if (r5 == r6) goto L91
            int r4 = n1.l2.a(r5, r11, r4, r13, r14)
            goto L4e
        L91:
            if (r2 == 0) goto L99
            int r12 = r12 << 3
            r12 = r12 | r3
            r1.a(r12, r2)
        L99:
            r12 = r4
            goto L17
        L9c:
            if (r12 != r13) goto L9f
            return
        L9f:
            n1.p3 r10 = n1.p3.c()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.t4.b(java.lang.Object, byte[], int, int, n1.k2):void");
    }

    @Override // n1.e5
    public final T c() {
        return (T) this.f3071a.g().l();
    }

    @Override // n1.e5
    public final void d(Object obj, t2 t2Var) {
        Iterator<Map.Entry<?, Object>> j6 = this.f3074d.b(obj).j();
        while (j6.hasNext()) {
            Map.Entry<?, Object> next = j6.next();
            a3 a3Var = (a3) next.getKey();
            if (a3Var.c() == f6.f2825j && !a3Var.d() && !a3Var.e()) {
                if (next instanceof v3) {
                    t2Var.e(a3Var.a(), ((v3) next).f3104a.getValue().c());
                } else {
                    t2Var.e(a3Var.a(), next.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        p5<?, ?> p5Var = this.f3072b;
        p5Var.f(p5Var.e(obj), t2Var);
    }

    @Override // n1.e5
    public final void e(T t6, T t7) {
        p5<?, ?> p5Var = this.f3072b;
        Class<?> cls = g5.f2836a;
        p5Var.c(t6, p5Var.g(p5Var.e(t6), p5Var.e(t7)));
        if (this.f3073c) {
            g5.k(this.f3074d, t6, t7);
        }
    }

    @Override // n1.e5
    public final int g(T t6) {
        int hashCode = this.f3072b.e(t6).hashCode();
        if (this.f3073c) {
            return (hashCode * 53) + this.f3074d.b(t6).hashCode();
        }
        return hashCode;
    }

    @Override // n1.e5
    public final boolean h(T t6) {
        return this.f3074d.b(t6).k();
    }

    @Override // n1.e5
    public final void i(T t6) {
        this.f3072b.h(t6);
        this.f3074d.g(t6);
    }

    @Override // n1.e5
    public final int j(T t6) {
        p5<?, ?> p5Var = this.f3072b;
        int i6 = p5Var.i(p5Var.e(t6)) + 0;
        if (this.f3073c) {
            y2<?> b6 = this.f3074d.b(t6);
            int i7 = 0;
            for (int i8 = 0; i8 < b6.f3167a.e(); i8++) {
                i7 += y2.i(b6.f3167a.d(i8));
            }
            for (Map.Entry<?, Object> entry : b6.f3167a.g()) {
                i7 += y2.i(entry);
            }
            return i6 + i7;
        }
        return i6;
    }
}
