package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class k0 extends i3<k0, a> implements p4 {
    private static final k0 zzh;
    private static volatile z4<k0> zzi;
    private int zzc;
    private String zzd = "";
    private boolean zze;
    private boolean zzf;
    private int zzg;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<k0, a> implements p4 {
        public a() {
            super(k0.zzh);
        }

        public final String n() {
            return ((k0) this.f2874b).u();
        }
    }

    static {
        k0 k0Var = new k0();
        zzh = k0Var;
        i3.r(k0.class, k0Var);
    }

    public static void v(k0 k0Var, String str) {
        k0Var.getClass();
        str.getClass();
        k0Var.zzc |= 1;
        k0Var.zzd = str;
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (j0.f2886a[i6 - 1]) {
            case 1:
                return new k0();
            case 2:
                return new a();
            case 3:
                return new d5(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                z4<k0> z4Var = zzi;
                if (z4Var == null) {
                    synchronized (k0.class) {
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

    public final String u() {
        return this.zzd;
    }

    public final boolean w() {
        return this.zze;
    }

    public final boolean x() {
        return this.zzf;
    }

    public final boolean y() {
        if ((this.zzc & 8) != 0) {
            return true;
        }
        return false;
    }

    public final int z() {
        return this.zzg;
    }
}
