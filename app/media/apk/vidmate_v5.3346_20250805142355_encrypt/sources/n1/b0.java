package n1;

import java.util.List;
import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class b0 extends i3<b0, a> implements p4 {
    private static final b0 zzi;
    private static volatile z4<b0> zzj;
    private int zzc;
    private int zzd;
    private q3<f0> zze;
    private q3<c0> zzf;
    private boolean zzg;
    private boolean zzh;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<b0, a> implements p4 {
        public a() {
            super(b0.zzi);
        }
    }

    static {
        b0 b0Var = new b0();
        zzi = b0Var;
        i3.r(b0.class, b0Var);
    }

    public b0() {
        b5<Object> b5Var = b5.f2751d;
        this.zze = b5Var;
        this.zzf = b5Var;
    }

    public static void v(b0 b0Var, int i6, c0 c0Var) {
        b0Var.getClass();
        if (!b0Var.zzf.a()) {
            b0Var.zzf = i3.p(b0Var.zzf);
        }
        b0Var.zzf.set(i6, c0Var);
    }

    public static void w(b0 b0Var, int i6, f0 f0Var) {
        b0Var.getClass();
        if (!b0Var.zze.a()) {
            b0Var.zze = i3.p(b0Var.zze);
        }
        b0Var.zze.set(i6, f0Var);
    }

    public final List<f0> A() {
        return this.zze;
    }

    public final int B() {
        return this.zze.size();
    }

    public final q3 C() {
        return this.zzf;
    }

    public final int D() {
        return this.zzf.size();
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (a0.f2700a[i6 - 1]) {
            case 1:
                return new b0();
            case 2:
                return new a();
            case 3:
                return new d5(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzc", "zzd", "zze", f0.class, "zzf", c0.class, "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                z4<b0> z4Var = zzj;
                if (z4Var == null) {
                    synchronized (b0.class) {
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

    public final f0 u(int i6) {
        return this.zze.get(i6);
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

    public final c0 z(int i6) {
        return this.zzf.get(i6);
    }
}
