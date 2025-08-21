package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class y0 extends i3<y0, a> implements p4 {
    private static final y0 zzj;
    private static volatile z4<y0> zzk;
    private int zzc;
    private long zzd;
    private String zze = "";
    private String zzf = "";
    private long zzg;
    private float zzh;
    private double zzi;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<y0, a> implements p4 {
        public a() {
            super(y0.zzj);
        }

        public final void n(String str) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            y0.w((y0) this.f2874b, str);
        }

        public final void o(long j6) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            y0.v((y0) this.f2874b, j6);
        }

        public final void p(long j6) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            y0.B((y0) this.f2874b, j6);
        }
    }

    static {
        y0 y0Var = new y0();
        zzj = y0Var;
        i3.r(y0.class, y0Var);
    }

    public static void A(y0 y0Var) {
        y0Var.zzc &= -9;
        y0Var.zzg = 0L;
    }

    public static void B(y0 y0Var, long j6) {
        y0Var.zzc |= 8;
        y0Var.zzg = j6;
    }

    public static void C(y0 y0Var, String str) {
        y0Var.getClass();
        str.getClass();
        y0Var.zzc |= 4;
        y0Var.zzf = str;
    }

    public static void E(y0 y0Var) {
        y0Var.zzc &= -33;
        y0Var.zzi = 0.0d;
    }

    public static a L() {
        return zzj.s();
    }

    public static void u(y0 y0Var, double d2) {
        y0Var.zzc |= 32;
        y0Var.zzi = d2;
    }

    public static void v(y0 y0Var, long j6) {
        y0Var.zzc |= 1;
        y0Var.zzd = j6;
    }

    public static void w(y0 y0Var, String str) {
        y0Var.getClass();
        str.getClass();
        y0Var.zzc |= 2;
        y0Var.zze = str;
    }

    public static void y(y0 y0Var) {
        y0Var.zzc &= -5;
        y0Var.zzf = zzj.zzf;
    }

    public final String D() {
        return this.zze;
    }

    public final boolean F() {
        if ((this.zzc & 4) != 0) {
            return true;
        }
        return false;
    }

    public final String G() {
        return this.zzf;
    }

    public final boolean H() {
        if ((this.zzc & 8) != 0) {
            return true;
        }
        return false;
    }

    public final long I() {
        return this.zzg;
    }

    public final boolean J() {
        if ((this.zzc & 32) != 0) {
            return true;
        }
        return false;
    }

    public final double K() {
        return this.zzi;
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (n0.f2956a[i6 - 1]) {
            case 1:
                return new y0();
            case 2:
                return new a();
            case 3:
                return new d5(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                z4<y0> z4Var = zzk;
                if (z4Var == null) {
                    synchronized (y0.class) {
                        z4Var = zzk;
                        if (z4Var == null) {
                            z4Var = new i3.c<>();
                            zzk = z4Var;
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

    public final boolean x() {
        if ((this.zzc & 1) != 0) {
            return true;
        }
        return false;
    }

    public final long z() {
        return this.zzd;
    }
}
