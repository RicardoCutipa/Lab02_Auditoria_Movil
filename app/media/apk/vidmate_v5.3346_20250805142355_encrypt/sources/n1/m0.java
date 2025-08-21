package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class m0 extends i3<m0, a> implements p4 {
    private static final m0 zzf;
    private static volatile z4<m0> zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<m0, a> implements p4 {
        public a() {
            super(m0.zzf);
        }
    }

    static {
        m0 m0Var = new m0();
        zzf = m0Var;
        i3.r(m0.class, m0Var);
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (j0.f2886a[i6 - 1]) {
            case 1:
                return new m0();
            case 2:
                return new a();
            case 3:
                return new d5(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                z4<m0> z4Var = zzg;
                if (z4Var == null) {
                    synchronized (m0.class) {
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

    public final String u() {
        return this.zzd;
    }

    public final String v() {
        return this.zze;
    }
}
