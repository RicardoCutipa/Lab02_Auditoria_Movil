package n1;

import java.util.Arrays;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class r5 extends p5<o5, o5> {
    @Override // n1.p5
    public final o5 a() {
        return new o5();
    }

    @Override // n1.p5
    public final /* synthetic */ void b(int i6, long j6, Object obj) {
        ((o5) obj).a(i6 << 3, Long.valueOf(j6));
    }

    @Override // n1.p5
    public final void c(Object obj, o5 o5Var) {
        ((i3) obj).zzb = o5Var;
    }

    @Override // n1.p5
    public final /* synthetic */ void d(Object obj, t2 t2Var) {
        ((o5) obj).b(t2Var);
    }

    @Override // n1.p5
    public final /* synthetic */ o5 e(Object obj) {
        return ((i3) obj).zzb;
    }

    @Override // n1.p5
    public final void f(Object obj, t2 t2Var) {
        o5 o5Var = (o5) obj;
        o5Var.getClass();
        t2Var.getClass();
        for (int i6 = 0; i6 < o5Var.f2982a; i6++) {
            t2Var.e(o5Var.f2983b[i6] >>> 3, o5Var.f2984c[i6]);
        }
    }

    @Override // n1.p5
    public final o5 g(Object obj, Object obj2) {
        o5 o5Var = (o5) obj;
        o5 o5Var2 = (o5) obj2;
        if (o5Var2.equals(o5.f2981f)) {
            return o5Var;
        }
        int i6 = o5Var.f2982a + o5Var2.f2982a;
        int[] copyOf = Arrays.copyOf(o5Var.f2983b, i6);
        System.arraycopy(o5Var2.f2983b, 0, copyOf, o5Var.f2982a, o5Var2.f2982a);
        Object[] copyOf2 = Arrays.copyOf(o5Var.f2984c, i6);
        System.arraycopy(o5Var2.f2984c, 0, copyOf2, o5Var.f2982a, o5Var2.f2982a);
        return new o5(i6, copyOf, copyOf2, true);
    }

    @Override // n1.p5
    public final void h(Object obj) {
        ((i3) obj).zzb.e = false;
    }

    @Override // n1.p5
    public final int i(o5 o5Var) {
        o5 o5Var2 = o5Var;
        int i6 = o5Var2.f2985d;
        if (i6 == -1) {
            int i7 = 0;
            for (int i8 = 0; i8 < o5Var2.f2982a; i8++) {
                int f02 = s2.f0(2, o5Var2.f2983b[i8] >>> 3);
                i7 += s2.Q(3, (o2) o5Var2.f2984c[i8]) + f02 + (s2.X(1) << 1);
            }
            o5Var2.f2985d = i7;
            return i7;
        }
        return i6;
    }

    @Override // n1.p5
    public final /* synthetic */ int j(o5 o5Var) {
        return o5Var.c();
    }
}
