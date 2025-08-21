package n1;

import java.util.List;
import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class x0 extends i3<x0, a> implements p4 {
    private static final x0 zzf;
    private static volatile z4<x0> zzg;
    private int zzc;
    private int zzd;
    private n3 zze = c4.f2768d;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<x0, a> implements p4 {
        public a() {
            super(x0.zzf);
        }
    }

    static {
        x0 x0Var = new x0();
        zzf = x0Var;
        i3.r(x0.class, x0Var);
    }

    public static a B() {
        return zzf.s();
    }

    public static void v(x0 x0Var, int i6) {
        x0Var.zzc |= 1;
        x0Var.zzd = i6;
    }

    public static void w(x0 x0Var, List list) {
        n3 n3Var = x0Var.zze;
        if (!((j2) n3Var).f2887a) {
            x0Var.zze = i3.q(n3Var);
        }
        f2.i(list, x0Var.zze);
    }

    public final int A() {
        return ((c4) this.zze).f2770c;
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (n0.f2956a[i6 - 1]) {
            case 1:
                return new x0();
            case 2:
                return new a();
            case 3:
                return new d5(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                z4<x0> z4Var = zzg;
                if (z4Var == null) {
                    synchronized (x0.class) {
                        z4Var = zzg;
                        if (z4Var == null) {
                            z4Var = new i3.c<>();
                            zzg = z4Var;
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

    public final long u(int i6) {
        c4 c4Var = (c4) this.zze;
        c4Var.j(i6);
        return c4Var.f2769b[i6];
    }

    public final boolean x() {
        if ((this.zzc & 1) != 0) {
            return true;
        }
        return false;
    }

    public final int y() {
        return this.zzd;
    }

    public final List<Long> z() {
        return this.zze;
    }
}
