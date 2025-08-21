package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class f0 extends i3<f0, a> implements p4 {
    private static final f0 zzj;
    private static volatile z4<f0> zzk;
    private int zzc;
    private int zzd;
    private String zze = "";
    private d0 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<f0, a> implements p4 {
        public a() {
            super(f0.zzj);
        }
    }

    static {
        f0 f0Var = new f0();
        zzj = f0Var;
        i3.r(f0.class, f0Var);
    }

    public static a D() {
        return zzj.s();
    }

    public static void u(f0 f0Var, String str) {
        f0Var.getClass();
        f0Var.zzc |= 2;
        f0Var.zze = str;
    }

    public final boolean A() {
        return this.zzh;
    }

    public final boolean B() {
        if ((this.zzc & 32) != 0) {
            return true;
        }
        return false;
    }

    public final boolean C() {
        return this.zzi;
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (a0.f2700a[i6 - 1]) {
            case 1:
                return new f0();
            case 2:
                return new a();
            case 3:
                return new d5(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                z4<f0> z4Var = zzk;
                if (z4Var == null) {
                    synchronized (f0.class) {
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

    public final boolean v() {
        if ((this.zzc & 1) != 0) {
            return true;
        }
        return false;
    }

    public final int w() {
        return this.zzd;
    }

    public final String x() {
        return this.zze;
    }

    public final d0 y() {
        d0 d0Var = this.zzf;
        if (d0Var == null) {
            return d0.D();
        }
        return d0Var;
    }

    public final boolean z() {
        return this.zzg;
    }
}
