package n1;

import java.util.List;
import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class c0 extends i3<c0, a> implements p4 {
    private static final c0 zzl;
    private static volatile z4<c0> zzm;
    private int zzc;
    private int zzd;
    private String zze = "";
    private q3<d0> zzf = b5.f2751d;
    private boolean zzg;
    private e0 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<c0, a> implements p4 {
        public a() {
            super(c0.zzl);
        }
    }

    static {
        c0 c0Var = new c0();
        zzl = c0Var;
        i3.r(c0.class, c0Var);
    }

    public static a I() {
        return zzl.s();
    }

    public static void v(c0 c0Var, int i6, d0 d0Var) {
        c0Var.getClass();
        if (!c0Var.zzf.a()) {
            c0Var.zzf = i3.p(c0Var.zzf);
        }
        c0Var.zzf.set(i6, d0Var);
    }

    public static void w(c0 c0Var, String str) {
        c0Var.getClass();
        c0Var.zzc |= 2;
        c0Var.zze = str;
    }

    public final List<d0> A() {
        return this.zzf;
    }

    public final int B() {
        return this.zzf.size();
    }

    public final boolean C() {
        if ((this.zzc & 8) != 0) {
            return true;
        }
        return false;
    }

    public final e0 D() {
        e0 e0Var = this.zzh;
        if (e0Var == null) {
            return e0.E();
        }
        return e0Var;
    }

    public final boolean E() {
        return this.zzi;
    }

    public final boolean F() {
        return this.zzj;
    }

    public final boolean G() {
        if ((this.zzc & 64) != 0) {
            return true;
        }
        return false;
    }

    public final boolean H() {
        return this.zzk;
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (a0.f2700a[i6 - 1]) {
            case 1:
                return new c0();
            case 2:
                return new a();
            case 3:
                return new d5(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", d0.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                z4<c0> z4Var = zzm;
                if (z4Var == null) {
                    synchronized (c0.class) {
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

    public final d0 u(int i6) {
        return this.zzf.get(i6);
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

    public final String z() {
        return this.zze;
    }
}
