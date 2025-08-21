package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class e0 extends i3<e0, a> implements p4 {
    private static final e0 zzi;
    private static volatile z4<e0> zzj;
    private int zzc;
    private int zzd;
    private boolean zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<e0, a> implements p4 {
        public a() {
            super(e0.zzi);
        }
    }

    static {
        e0 e0Var = new e0();
        zzi = e0Var;
        i3.r(e0.class, e0Var);
    }

    public static e0 E() {
        return zzi;
    }

    public final boolean A() {
        if ((this.zzc & 8) != 0) {
            return true;
        }
        return false;
    }

    public final String B() {
        return this.zzg;
    }

    public final boolean C() {
        if ((this.zzc & 16) != 0) {
            return true;
        }
        return false;
    }

    public final String D() {
        return this.zzh;
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (a0.f2700a[i6 - 1]) {
            case 1:
                return new e0();
            case 2:
                return new a();
            case 3:
                return new d5(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzc", "zzd", h0.f2849a, "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                z4<e0> z4Var = zzj;
                if (z4Var == null) {
                    synchronized (e0.class) {
                        z4Var = zzj;
                        if (z4Var == null) {
                            z4Var = new i3.c<>();
                            zzj = z4Var;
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

    public final boolean u() {
        if ((this.zzc & 1) != 0) {
            return true;
        }
        return false;
    }

    public final int v() {
        int a6 = k3.e.a(this.zzd);
        if (a6 == 0) {
            return 1;
        }
        return a6;
    }

    public final boolean w() {
        if ((this.zzc & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean x() {
        return this.zze;
    }

    public final boolean y() {
        if ((this.zzc & 4) != 0) {
            return true;
        }
        return false;
    }

    public final String z() {
        return this.zzf;
    }
}
