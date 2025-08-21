package n1;

import java.util.ArrayList;
import n1.i3;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class s0 extends i3<s0, a> implements p4 {
    private static final s0 zzj;
    private static volatile z4<s0> zzk;
    private int zzc;
    private long zzf;
    private float zzg;
    private double zzh;
    private String zzd = "";
    private String zze = "";
    private q3<s0> zzi = b5.f2751d;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<s0, a> implements p4 {
        public a() {
            super(s0.zzj);
        }

        public final void n(double d2) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            s0.u((s0) this.f2874b, d2);
        }

        public final void o(long j6) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            s0.v((s0) this.f2874b, j6);
        }

        public final void p(String str) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            s0.w((s0) this.f2874b, str);
        }

        public final void q(String str) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            s0.D((s0) this.f2874b, str);
        }
    }

    static {
        s0 s0Var = new s0();
        zzj = s0Var;
        i3.r(s0.class, s0Var);
    }

    public static void A(s0 s0Var) {
        s0Var.zzc &= -3;
        s0Var.zze = zzj.zze;
    }

    public static void C(s0 s0Var) {
        s0Var.zzc &= -5;
        s0Var.zzf = 0L;
    }

    public static void D(s0 s0Var, String str) {
        s0Var.getClass();
        str.getClass();
        s0Var.zzc |= 2;
        s0Var.zze = str;
    }

    public static void E(s0 s0Var) {
        s0Var.zzc &= -17;
        s0Var.zzh = 0.0d;
    }

    public static void H(s0 s0Var) {
        s0Var.getClass();
        s0Var.zzi = b5.f2751d;
    }

    public static a O() {
        return zzj.s();
    }

    public static void u(s0 s0Var, double d2) {
        s0Var.zzc |= 16;
        s0Var.zzh = d2;
    }

    public static void v(s0 s0Var, long j6) {
        s0Var.zzc |= 4;
        s0Var.zzf = j6;
    }

    public static void w(s0 s0Var, String str) {
        s0Var.getClass();
        str.getClass();
        s0Var.zzc |= 1;
        s0Var.zzd = str;
    }

    public static void x(s0 s0Var, ArrayList arrayList) {
        if (!s0Var.zzi.a()) {
            s0Var.zzi = i3.p(s0Var.zzi);
        }
        f2.i(arrayList, s0Var.zzi);
    }

    public static void y(s0 s0Var, s0 s0Var2) {
        s0Var.getClass();
        if (!s0Var.zzi.a()) {
            s0Var.zzi = i3.p(s0Var.zzi);
        }
        s0Var.zzi.add(s0Var2);
    }

    public final String B() {
        return this.zzd;
    }

    public final boolean F() {
        if ((this.zzc & 2) != 0) {
            return true;
        }
        return false;
    }

    public final String G() {
        return this.zze;
    }

    public final boolean I() {
        if ((this.zzc & 4) != 0) {
            return true;
        }
        return false;
    }

    public final long J() {
        return this.zzf;
    }

    public final boolean K() {
        if ((this.zzc & 16) != 0) {
            return true;
        }
        return false;
    }

    public final double L() {
        return this.zzh;
    }

    public final q3 M() {
        return this.zzi;
    }

    public final int N() {
        return this.zzi.size();
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (n0.f2956a[i6 - 1]) {
            case 1:
                return new s0();
            case 2:
                return new a();
            case 3:
                return new d5(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", s0.class});
            case 4:
                return zzj;
            case 5:
                z4<s0> z4Var = zzk;
                if (z4Var == null) {
                    synchronized (s0.class) {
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

    public final boolean z() {
        if ((this.zzc & 1) != 0) {
            return true;
        }
        return false;
    }
}
