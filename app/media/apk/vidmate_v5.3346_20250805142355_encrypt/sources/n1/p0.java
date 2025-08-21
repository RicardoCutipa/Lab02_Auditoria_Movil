package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class p0 extends i3<p0, a> implements p4 {
    private static final p0 zzf;
    private static volatile z4<p0> zzg;
    private int zzc;
    private int zzd;
    private long zze;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<p0, a> implements p4 {
        public a() {
            super(p0.zzf);
        }
    }

    static {
        p0 p0Var = new p0();
        zzf = p0Var;
        i3.r(p0.class, p0Var);
    }

    public static a A() {
        return zzf.s();
    }

    public static void u(p0 p0Var, int i6) {
        p0Var.zzc |= 1;
        p0Var.zzd = i6;
    }

    public static void v(p0 p0Var, long j6) {
        p0Var.zzc |= 2;
        p0Var.zze = j6;
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (n0.f2956a[i6 - 1]) {
            case 1:
                return new p0();
            case 2:
                return new a();
            case 3:
                return new d5(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                z4<p0> z4Var = zzg;
                if (z4Var == null) {
                    synchronized (p0.class) {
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

    public final boolean w() {
        if ((this.zzc & 1) != 0) {
            return true;
        }
        return false;
    }

    public final int x() {
        return this.zzd;
    }

    public final boolean y() {
        if ((this.zzc & 2) != 0) {
            return true;
        }
        return false;
    }

    public final long z() {
        return this.zze;
    }
}
