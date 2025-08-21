package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class r0 extends i3<r0, a> implements p4 {
    private static final r0 zzf;
    private static volatile z4<r0> zzg;
    private int zzc;
    private String zzd = "";
    private long zze;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<r0, a> implements p4 {
        public a() {
            super(r0.zzf);
        }
    }

    static {
        r0 r0Var = new r0();
        zzf = r0Var;
        i3.r(r0.class, r0Var);
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (n0.f2956a[i6 - 1]) {
            case 1:
                return new r0();
            case 2:
                return new a();
            case 3:
                return new d5(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                z4<r0> z4Var = zzg;
                if (z4Var == null) {
                    synchronized (r0.class) {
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
}
