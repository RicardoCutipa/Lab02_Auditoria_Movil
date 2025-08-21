package n1;

import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class v0 extends i3<v0, a> implements p4 {
    private static final v0 zzf;
    private static volatile z4<v0> zzg;
    private int zzc;
    private int zzd = 1;
    private q3<r0> zze = b5.f2751d;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<v0, a> implements p4 {
        public a() {
            super(v0.zzf);
        }
    }

    static {
        v0 v0Var = new v0();
        zzf = v0Var;
        i3.r(v0.class, v0Var);
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (n0.f2956a[i6 - 1]) {
            case 1:
                return new v0();
            case 2:
                return new a();
            case 3:
                return new d5(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zzc", "zzd", z0.f3177a, "zze", r0.class});
            case 4:
                return zzf;
            case 5:
                z4<v0> z4Var = zzg;
                if (z4Var == null) {
                    synchronized (v0.class) {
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
