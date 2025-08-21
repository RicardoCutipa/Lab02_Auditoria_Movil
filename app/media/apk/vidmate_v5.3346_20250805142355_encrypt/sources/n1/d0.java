package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class d0 extends i3<d0, a> implements p4 {
    private static final d0 zzh;
    private static volatile z4<d0> zzi;
    private int zzc;
    private g0 zzd;
    private e0 zze;
    private boolean zzf;
    private String zzg = "";

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<d0, a> implements p4 {
        public a() {
            super(d0.zzh);
        }
    }

    static {
        d0 d0Var = new d0();
        zzh = d0Var;
        i3.r(d0.class, d0Var);
    }

    public static d0 D() {
        return zzh;
    }

    public static void u(d0 d0Var, String str) {
        d0Var.getClass();
        d0Var.zzc |= 8;
        d0Var.zzg = str;
    }

    public final boolean A() {
        return this.zzf;
    }

    public final boolean B() {
        if ((this.zzc & 8) != 0) {
            return true;
        }
        return false;
    }

    public final String C() {
        return this.zzg;
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (a0.f2700a[i6 - 1]) {
            case 1:
                return new d0();
            case 2:
                return new a();
            case 3:
                return new d5(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                z4<d0> z4Var = zzi;
                if (z4Var == null) {
                    synchronized (d0.class) {
                        z4Var = zzi;
                        if (z4Var == null) {
                            z4Var = new i3.c<>();
                            zzi = z4Var;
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

    public final boolean v() {
        if ((this.zzc & 1) != 0) {
            return true;
        }
        return false;
    }

    public final g0 w() {
        g0 g0Var = this.zzd;
        if (g0Var == null) {
            return g0.C();
        }
        return g0Var;
    }

    public final boolean x() {
        if ((this.zzc & 2) != 0) {
            return true;
        }
        return false;
    }

    public final e0 y() {
        e0 e0Var = this.zze;
        if (e0Var == null) {
            return e0.E();
        }
        return e0Var;
    }

    public final boolean z() {
        if ((this.zzc & 4) != 0) {
            return true;
        }
        return false;
    }
}
