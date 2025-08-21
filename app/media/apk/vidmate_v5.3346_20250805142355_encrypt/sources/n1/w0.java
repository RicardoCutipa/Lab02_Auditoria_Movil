package n1;

import java.util.ArrayList;
import java.util.List;
import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class w0 extends i3<w0, a> implements p4 {
    private static final w0 zzg;
    private static volatile z4<w0> zzh;
    private n3 zzc;
    private n3 zzd;
    private q3<p0> zze;
    private q3<x0> zzf;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<w0, a> implements p4 {
        public a() {
            super(w0.zzg);
        }

        public final void n(int i6) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            w0.x((w0) this.f2874b, i6);
        }

        public final void o() {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            w0.w((w0) this.f2874b);
        }

        public final void p(int i6) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            w0.C((w0) this.f2874b, i6);
        }
    }

    static {
        w0 w0Var = new w0();
        zzg = w0Var;
        i3.r(w0.class, w0Var);
    }

    public w0() {
        c4 c4Var = c4.f2768d;
        this.zzc = c4Var;
        this.zzd = c4Var;
        b5<Object> b5Var = b5.f2751d;
        this.zze = b5Var;
        this.zzf = b5Var;
    }

    public static void B(w0 w0Var) {
        w0Var.getClass();
        w0Var.zzd = c4.f2768d;
    }

    public static void C(w0 w0Var, int i6) {
        if (!w0Var.zzf.a()) {
            w0Var.zzf = i3.p(w0Var.zzf);
        }
        w0Var.zzf.remove(i6);
    }

    public static void D(w0 w0Var, List list) {
        n3 n3Var = w0Var.zzd;
        if (!((j2) n3Var).f2887a) {
            w0Var.zzd = i3.q(n3Var);
        }
        f2.i(list, w0Var.zzd);
    }

    public static void F(w0 w0Var, ArrayList arrayList) {
        if (!w0Var.zze.a()) {
            w0Var.zze = i3.p(w0Var.zze);
        }
        f2.i(arrayList, w0Var.zze);
    }

    public static void H(w0 w0Var, List list) {
        if (!w0Var.zzf.a()) {
            w0Var.zzf = i3.p(w0Var.zzf);
        }
        f2.i(list, w0Var.zzf);
    }

    public static a M() {
        return zzg.s();
    }

    public static w0 N() {
        return zzg;
    }

    public static void w(w0 w0Var) {
        w0Var.getClass();
        w0Var.zzc = c4.f2768d;
    }

    public static void x(w0 w0Var, int i6) {
        if (!w0Var.zze.a()) {
            w0Var.zze = i3.p(w0Var.zze);
        }
        w0Var.zze.remove(i6);
    }

    public static void y(w0 w0Var, List list) {
        n3 n3Var = w0Var.zzc;
        if (!((j2) n3Var).f2887a) {
            w0Var.zzc = i3.q(n3Var);
        }
        f2.i(list, w0Var.zzc);
    }

    public final x0 A(int i6) {
        return this.zzf.get(i6);
    }

    public final List<Long> E() {
        return this.zzd;
    }

    public final int G() {
        return ((c4) this.zzd).f2770c;
    }

    public final q3 I() {
        return this.zze;
    }

    public final int J() {
        return this.zze.size();
    }

    public final q3 K() {
        return this.zzf;
    }

    public final int L() {
        return this.zzf.size();
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (n0.f2956a[i6 - 1]) {
            case 1:
                return new w0();
            case 2:
                return new a();
            case 3:
                return new d5(zzg, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzc", "zzd", "zze", p0.class, "zzf", x0.class});
            case 4:
                return zzg;
            case 5:
                z4<w0> z4Var = zzh;
                if (z4Var == null) {
                    synchronized (w0.class) {
                        z4Var = zzh;
                        if (z4Var == null) {
                            z4Var = new i3.c<>();
                            zzh = z4Var;
                        }
                    }
                }
                return z4Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final List<Long> u() {
        return this.zzc;
    }

    public final p0 v(int i6) {
        return this.zze.get(i6);
    }

    public final int z() {
        return ((c4) this.zzc).f2770c;
    }
}
