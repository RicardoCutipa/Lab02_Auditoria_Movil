package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class g0 extends i3<g0, a> implements p4 {
    private static final g0 zzh;
    private static volatile z4<g0> zzi;
    private int zzc;
    private int zzd;
    private boolean zzf;
    private String zze = "";
    private q3<String> zzg = b5.f2751d;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<g0, a> implements p4 {
        public a() {
            super(g0.zzh);
        }
    }

    static {
        g0 g0Var = new g0();
        zzh = g0Var;
        i3.r(g0.class, g0Var);
    }

    public static g0 C() {
        return zzh;
    }

    public final q3 A() {
        return this.zzg;
    }

    public final int B() {
        return this.zzg.size();
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (a0.f2700a[i6 - 1]) {
            case 1:
                return new g0();
            case 2:
                return new a();
            case 3:
                return new d5(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzc", "zzd", i0.f2867a, "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                z4<g0> z4Var = zzi;
                if (z4Var == null) {
                    synchronized (g0.class) {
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

    public final boolean u() {
        if ((this.zzc & 1) != 0) {
            return true;
        }
        return false;
    }

    public final int v() {
        int a6 = c.b.a(this.zzd);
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

    public final String x() {
        return this.zze;
    }

    public final boolean y() {
        if ((this.zzc & 4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean z() {
        return this.zzf;
    }
}
