package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class l0 extends i3<l0, a> implements p4 {
    private static final l0 zzl;
    private static volatile z4<l0> zzm;
    private int zzc;
    private long zzd;
    private String zze = "";
    private int zzf;
    private q3<m0> zzg;
    private q3<k0> zzh;
    private q3<b0> zzi;
    private String zzj;
    private boolean zzk;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<l0, a> implements p4 {
        public a() {
            super(l0.zzl);
        }
    }

    static {
        l0 l0Var = new l0();
        zzl = l0Var;
        i3.r(l0.class, l0Var);
    }

    public l0() {
        b5<Object> b5Var = b5.f2751d;
        this.zzg = b5Var;
        this.zzh = b5Var;
        this.zzi = b5Var;
        this.zzj = "";
    }

    public static a F() {
        return zzl.s();
    }

    public static l0 G() {
        return zzl;
    }

    public static void v(l0 l0Var) {
        l0Var.getClass();
        l0Var.zzi = b5.f2751d;
    }

    public static void w(l0 l0Var, int i6, k0 k0Var) {
        l0Var.getClass();
        if (!l0Var.zzh.a()) {
            l0Var.zzh = i3.p(l0Var.zzh);
        }
        l0Var.zzh.set(i6, k0Var);
    }

    public final String A() {
        return this.zze;
    }

    public final q3 B() {
        return this.zzg;
    }

    public final int C() {
        return this.zzh.size();
    }

    public final q3 D() {
        return this.zzi;
    }

    public final boolean E() {
        return this.zzk;
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (j0.f2886a[i6 - 1]) {
            case 1:
                return new l0();
            case 2:
                return new a();
            case 3:
                return new d5(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", m0.class, "zzh", k0.class, "zzi", b0.class, "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                z4<l0> z4Var = zzm;
                if (z4Var == null) {
                    synchronized (l0.class) {
                        z4Var = zzm;
                        if (z4Var == null) {
                            z4Var = new i3.c<>();
                            zzm = z4Var;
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

    public final k0 u(int i6) {
        return this.zzh.get(i6);
    }

    public final boolean x() {
        if ((this.zzc & 1) != 0) {
            return true;
        }
        return false;
    }

    public final long y() {
        return this.zzd;
    }

    public final boolean z() {
        if ((this.zzc & 2) != 0) {
            return true;
        }
        return false;
    }
}
