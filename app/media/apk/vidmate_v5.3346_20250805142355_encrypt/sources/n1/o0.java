package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class o0 extends i3<o0, a> implements p4 {
    private static final o0 zzh;
    private static volatile z4<o0> zzi;
    private int zzc;
    private int zzd;
    private w0 zze;
    private w0 zzf;
    private boolean zzg;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<o0, a> implements p4 {
        public a() {
            super(o0.zzh);
        }
    }

    static {
        o0 o0Var = new o0();
        zzh = o0Var;
        i3.r(o0.class, o0Var);
    }

    public static a F() {
        return zzh.s();
    }

    public static void u(o0 o0Var, int i6) {
        o0Var.zzc |= 1;
        o0Var.zzd = i6;
    }

    public static void v(o0 o0Var, w0 w0Var) {
        o0Var.getClass();
        o0Var.zze = w0Var;
        o0Var.zzc |= 2;
    }

    public static void w(o0 o0Var, boolean z5) {
        o0Var.zzc |= 8;
        o0Var.zzg = z5;
    }

    public static void z(o0 o0Var, w0 w0Var) {
        o0Var.getClass();
        w0Var.getClass();
        o0Var.zzf = w0Var;
        o0Var.zzc |= 4;
    }

    public final w0 A() {
        w0 w0Var = this.zze;
        if (w0Var == null) {
            return w0.N();
        }
        return w0Var;
    }

    public final boolean B() {
        if ((this.zzc & 4) != 0) {
            return true;
        }
        return false;
    }

    public final w0 C() {
        w0 w0Var = this.zzf;
        if (w0Var == null) {
            return w0.N();
        }
        return w0Var;
    }

    public final boolean D() {
        if ((this.zzc & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean E() {
        return this.zzg;
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (n0.f2956a[i6 - 1]) {
            case 1:
                return new o0();
            case 2:
                return new a();
            case 3:
                return new d5(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                z4<o0> z4Var = zzi;
                if (z4Var == null) {
                    synchronized (o0.class) {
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

    public final boolean x() {
        if ((this.zzc & 1) != 0) {
            return true;
        }
        return false;
    }

    public final int y() {
        return this.zzd;
    }
}
