package n1;

import java.util.List;
import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class t0 extends i3<t0, a> implements p4 {
    private static final t0 zzd;
    private static volatile z4<t0> zze;
    private q3<u0> zzc = b5.f2751d;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<t0, a> implements p4 {
        public a() {
            super(t0.zzd);
        }
    }

    static {
        t0 t0Var = new t0();
        zzd = t0Var;
        i3.r(t0.class, t0Var);
    }

    public static void w(t0 t0Var, u0 u0Var) {
        t0Var.getClass();
        if (!t0Var.zzc.a()) {
            t0Var.zzc = i3.p(t0Var.zzc);
        }
        t0Var.zzc.add(u0Var);
    }

    public static a x() {
        return zzd.s();
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (n0.f2956a[i6 - 1]) {
            case 1:
                return new t0();
            case 2:
                return new a();
            case 3:
                return new d5(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", u0.class});
            case 4:
                return zzd;
            case 5:
                z4<t0> z4Var = zze;
                if (z4Var == null) {
                    synchronized (t0.class) {
                        z4Var = zze;
                        if (z4Var == null) {
                            z4Var = new i3.c<>();
                            zze = z4Var;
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

    public final List<u0> u() {
        return this.zzc;
    }

    public final u0 v() {
        return this.zzc.get(0);
    }
}
