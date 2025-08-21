package n1;

import java.util.Collections;
import java.util.List;
import n1.i3;
import n1.s0;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class q0 extends i3<q0, a> implements p4 {
    private static final q0 zzi;
    private static volatile z4<q0> zzj;
    private int zzc;
    private q3<s0> zzd = b5.f2751d;
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<q0, a> implements p4 {
        public a() {
            super(q0.zzi);
        }

        public final List<s0> n() {
            return Collections.unmodifiableList(((q0) this.f2874b).u());
        }

        public final void o(int i6, s0 s0Var) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            q0.z((q0) this.f2874b, i6, s0Var);
        }

        public final void p(s0.a aVar) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            q0.C((q0) this.f2874b, (s0) aVar.m());
        }

        public final void q(int i6) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            q0.w(i6, (q0) this.f2874b);
        }

        public final String r() {
            return ((q0) this.f2874b).F();
        }

        public final long s() {
            return ((q0) this.f2874b).H();
        }

        public final long t() {
            return ((q0) this.f2874b).J();
        }
    }

    static {
        q0 q0Var = new q0();
        zzi = q0Var;
        i3.r(q0.class, q0Var);
    }

    public static void A(q0 q0Var, Iterable iterable) {
        q0Var.O();
        f2.i(iterable, q0Var.zzd);
    }

    public static void B(q0 q0Var, String str) {
        q0Var.getClass();
        str.getClass();
        q0Var.zzc |= 1;
        q0Var.zze = str;
    }

    public static void C(q0 q0Var, s0 s0Var) {
        q0Var.getClass();
        q0Var.O();
        q0Var.zzd.add(s0Var);
    }

    public static void E(long j6, q0 q0Var) {
        q0Var.zzc |= 4;
        q0Var.zzg = j6;
    }

    public static a M() {
        return zzi.s();
    }

    public static void w(int i6, q0 q0Var) {
        q0Var.O();
        q0Var.zzd.remove(i6);
    }

    public static void x(long j6, q0 q0Var) {
        q0Var.zzc |= 2;
        q0Var.zzf = j6;
    }

    public static void y(q0 q0Var) {
        q0Var.getClass();
        q0Var.zzd = b5.f2751d;
    }

    public static void z(q0 q0Var, int i6, s0 s0Var) {
        q0Var.getClass();
        q0Var.O();
        q0Var.zzd.set(i6, s0Var);
    }

    public final int D() {
        return this.zzd.size();
    }

    public final String F() {
        return this.zze;
    }

    public final boolean G() {
        if ((this.zzc & 2) != 0) {
            return true;
        }
        return false;
    }

    public final long H() {
        return this.zzf;
    }

    public final boolean I() {
        if ((this.zzc & 4) != 0) {
            return true;
        }
        return false;
    }

    public final long J() {
        return this.zzg;
    }

    public final boolean K() {
        if ((this.zzc & 8) != 0) {
            return true;
        }
        return false;
    }

    public final int L() {
        return this.zzh;
    }

    public final void O() {
        if (!this.zzd.a()) {
            this.zzd = i3.p(this.zzd);
        }
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (n0.f2956a[i6 - 1]) {
            case 1:
                return new q0();
            case 2:
                return new a();
            case 3:
                return new d5(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zzc", "zzd", s0.class, "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                z4<q0> z4Var = zzj;
                if (z4Var == null) {
                    synchronized (q0.class) {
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

    public final List<s0> u() {
        return this.zzd;
    }

    public final s0 v(int i6) {
        return this.zzd.get(i6);
    }
}
