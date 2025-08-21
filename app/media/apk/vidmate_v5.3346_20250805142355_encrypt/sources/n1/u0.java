package n1;

import com.bytedance.boost_multidex.Constants;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.crashlytics.internal.proto.CodedOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n1.i3;
import n1.q0;
import n1.y0;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class u0 extends i3<u0, a> implements p4 {
    private static final u0 zzav;
    private static volatile z4<u0> zzaw;
    private int zzaa;
    private String zzab;
    private String zzac;
    private boolean zzad;
    private q3<o0> zzae;
    private String zzaf;
    private int zzag;
    private int zzah;
    private int zzai;
    private String zzaj;
    private long zzak;
    private long zzal;
    private String zzam;
    private String zzan;
    private int zzao;
    private String zzap;
    private v0 zzaq;
    private o3 zzar;
    private long zzas;
    private long zzat;
    private String zzau;
    private int zzc;
    private int zzd;
    private int zze;
    private q3<q0> zzf;
    private q3<y0> zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private String zzm;
    private String zzn;
    private String zzo;
    private String zzp;
    private int zzq;
    private String zzr;
    private String zzs;
    private String zzt;
    private long zzu;
    private long zzv;
    private String zzw;
    private boolean zzx;
    private String zzy;
    private long zzz;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
    /* loaded from: classes.dex */
    public static final class a extends i3.a<u0, a> implements p4 {
        public a() {
            super(u0.zzav);
        }

        public final void A() {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.J0((u0) this.f2874b);
        }

        public final String B() {
            return ((u0) this.f2874b).r0();
        }

        public final void n(int i6, q0.a aVar) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.w((u0) this.f2874b, i6, (q0) aVar.m());
        }

        public final void o(y0.a aVar) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.B((u0) this.f2874b, (y0) aVar.m());
        }

        public final void p(ArrayList arrayList) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.z((u0) this.f2874b, arrayList);
        }

        public final void q(int i6) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.j0((u0) this.f2874b, i6);
        }

        public final void r(ArrayList arrayList) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.H0((u0) this.f2874b, arrayList);
        }

        public final void s(int i6) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.y0((u0) this.f2874b, i6);
        }

        public final void t() {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.i0((u0) this.f2874b);
        }

        public final void u() {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.x0((u0) this.f2874b);
        }

        public final String v() {
            return ((u0) this.f2874b).z1();
        }

        public final void w(long j6) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.d1((u0) this.f2874b, j6);
        }

        public final void x(String str) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.e1((u0) this.f2874b, str);
        }

        public final void y() {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.D0((u0) this.f2874b);
        }

        public final void z(String str) {
            if (this.f2875c) {
                k();
                this.f2875c = false;
            }
            u0.l1((u0) this.f2874b, str);
        }
    }

    static {
        u0 u0Var = new u0();
        zzav = u0Var;
        i3.r(u0.class, u0Var);
    }

    public u0() {
        b5<Object> b5Var = b5.f2751d;
        this.zzf = b5Var;
        this.zzg = b5Var;
        this.zzm = "";
        this.zzn = "";
        this.zzo = "";
        this.zzp = "";
        this.zzr = "";
        this.zzs = "";
        this.zzt = "";
        this.zzw = "";
        this.zzy = "";
        this.zzab = "";
        this.zzac = "";
        this.zzae = b5Var;
        this.zzaf = "";
        this.zzaj = "";
        this.zzam = "";
        this.zzan = "";
        this.zzap = "";
        this.zzar = j3.f2888d;
        this.zzau = "";
    }

    public static void A(u0 u0Var, q0 q0Var) {
        u0Var.getClass();
        u0Var.u0();
        u0Var.zzf.add(q0Var);
    }

    public static void A0(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzc |= 256;
        u0Var.zzo = str;
    }

    public static void B(u0 u0Var, y0 y0Var) {
        u0Var.getClass();
        u0Var.v0();
        u0Var.zzg.add(y0Var);
    }

    public static void B0(u0 u0Var, ArrayList arrayList) {
        if (!u0Var.zzae.a()) {
            u0Var.zzae = i3.p(u0Var.zzae);
        }
        f2.i(arrayList, u0Var.zzae);
    }

    public static void C(u0 u0Var, boolean z5) {
        u0Var.zzc |= 131072;
        u0Var.zzx = z5;
    }

    public static void D0(u0 u0Var) {
        u0Var.zzc &= -2097153;
        u0Var.zzab = zzav.zzab;
    }

    public static void E(u0 u0Var) {
        u0Var.getClass();
        u0Var.zzf = b5.f2751d;
    }

    public static void E0(u0 u0Var, int i6) {
        u0Var.zzc |= 1024;
        u0Var.zzq = i6;
    }

    public static void F(u0 u0Var) {
        u0Var.getClass();
        u0Var.zzc |= 64;
        u0Var.zzm = AbstractSpiCall.ANDROID_CLIENT_TYPE;
    }

    public static void F0(u0 u0Var, long j6) {
        u0Var.zzc |= 16;
        u0Var.zzk = j6;
    }

    public static void G0(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzc |= 512;
        u0Var.zzp = str;
    }

    public static void H0(u0 u0Var, ArrayList arrayList) {
        int i6;
        o3 o3Var = u0Var.zzar;
        if (!((j2) o3Var).f2887a) {
            j3 j3Var = (j3) o3Var;
            int i7 = j3Var.f2890c;
            if (i7 == 0) {
                i6 = 10;
            } else {
                i6 = i7 << 1;
            }
            if (i6 >= i7) {
                u0Var.zzar = new j3(Arrays.copyOf(j3Var.f2889b, i6), j3Var.f2890c);
            } else {
                throw new IllegalArgumentException();
            }
        }
        f2.i(arrayList, u0Var.zzar);
    }

    public static void J0(u0 u0Var) {
        u0Var.getClass();
        u0Var.zzae = b5.f2751d;
    }

    public static void K0(u0 u0Var, int i6) {
        u0Var.zzc |= 1048576;
        u0Var.zzaa = i6;
    }

    public static void L0(u0 u0Var, long j6) {
        u0Var.zzc |= 32;
        u0Var.zzl = j6;
    }

    public static void M0(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzc |= 2048;
        u0Var.zzr = str;
    }

    public static void O0(u0 u0Var) {
        u0Var.zzc &= Integer.MAX_VALUE;
        u0Var.zzam = zzav.zzam;
    }

    public static void P0(u0 u0Var, int i6) {
        u0Var.zzc |= 33554432;
        u0Var.zzag = i6;
    }

    public static void Q0(u0 u0Var, long j6) {
        u0Var.zzc |= 16384;
        u0Var.zzu = j6;
    }

    public static void R0(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzc |= CodedOutputStream.DEFAULT_BUFFER_SIZE;
        u0Var.zzs = str;
    }

    public static void S0(u0 u0Var) {
        u0Var.zzc |= 32768;
        u0Var.zzv = 26001L;
    }

    public static void T0(u0 u0Var, int i6) {
        u0Var.zzd |= 2;
        u0Var.zzao = i6;
    }

    public static void U0(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzc |= Constants.BUFFER_SIZE;
        u0Var.zzt = str;
    }

    public static void X0(u0 u0Var, long j6) {
        u0Var.zzc |= 524288;
        u0Var.zzz = j6;
    }

    public static void Y0(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzc |= 65536;
        u0Var.zzw = str;
    }

    public static void Z0(u0 u0Var, long j6) {
        u0Var.zzc |= 536870912;
        u0Var.zzak = j6;
    }

    public static void a1(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzc |= 262144;
        u0Var.zzy = str;
    }

    public static void d1(u0 u0Var, long j6) {
        u0Var.zzc |= 1073741824;
        u0Var.zzal = j6;
    }

    public static void e1(u0 u0Var, String str) {
        u0Var.getClass();
        u0Var.zzc |= 2097152;
        u0Var.zzab = str;
    }

    public static void f1(u0 u0Var, long j6) {
        u0Var.zzd |= 16;
        u0Var.zzas = j6;
    }

    public static void g1(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzc |= 4194304;
        u0Var.zzac = str;
    }

    public static void i0(u0 u0Var) {
        u0Var.zzc &= -17;
        u0Var.zzk = 0L;
    }

    public static void j0(u0 u0Var, int i6) {
        u0Var.u0();
        u0Var.zzf.remove(i6);
    }

    public static void j1(u0 u0Var, long j6) {
        u0Var.zzd |= 32;
        u0Var.zzat = j6;
    }

    public static void k0(u0 u0Var, long j6) {
        u0Var.zzc |= 4;
        u0Var.zzi = j6;
    }

    public static void k1(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzc |= 16777216;
        u0Var.zzaf = str;
    }

    public static void l0(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzc |= 128;
        u0Var.zzn = str;
    }

    public static void l1(u0 u0Var, String str) {
        u0Var.getClass();
        u0Var.zzc |= 268435456;
        u0Var.zzaj = str;
    }

    public static void m0(u0 u0Var) {
        u0Var.zzc |= 8388608;
        u0Var.zzad = false;
    }

    public static void o1(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzd |= 4;
        u0Var.zzap = str;
    }

    public static void r1(u0 u0Var, String str) {
        u0Var.getClass();
        str.getClass();
        u0Var.zzd |= 64;
        u0Var.zzau = str;
    }

    public static a s0() {
        return zzav.s();
    }

    public static void v(u0 u0Var) {
        u0Var.zzc |= 1;
        u0Var.zze = 1;
    }

    public static void w(u0 u0Var, int i6, q0 q0Var) {
        u0Var.getClass();
        u0Var.u0();
        u0Var.zzf.set(i6, q0Var);
    }

    public static void x(u0 u0Var, int i6, y0 y0Var) {
        u0Var.getClass();
        u0Var.v0();
        u0Var.zzg.set(i6, y0Var);
    }

    public static void x0(u0 u0Var) {
        u0Var.zzc &= -33;
        u0Var.zzl = 0L;
    }

    public static void y(u0 u0Var, long j6) {
        u0Var.zzc |= 2;
        u0Var.zzh = j6;
    }

    public static void y0(u0 u0Var, int i6) {
        u0Var.v0();
        u0Var.zzg.remove(i6);
    }

    public static void z(u0 u0Var, ArrayList arrayList) {
        u0Var.u0();
        f2.i(arrayList, u0Var.zzf);
    }

    public static void z0(u0 u0Var, long j6) {
        u0Var.zzc |= 8;
        u0Var.zzj = j6;
    }

    public final String A1() {
        return this.zzt;
    }

    public final boolean B1() {
        if ((this.zzc & 16384) != 0) {
            return true;
        }
        return false;
    }

    public final int C0() {
        return this.zzf.size();
    }

    public final boolean D() {
        if ((this.zzc & 1) != 0) {
            return true;
        }
        return false;
    }

    public final long G() {
        return this.zzu;
    }

    public final boolean H() {
        if ((this.zzc & 32768) != 0) {
            return true;
        }
        return false;
    }

    public final long I() {
        return this.zzv;
    }

    public final q3 I0() {
        return this.zzg;
    }

    public final String J() {
        return this.zzw;
    }

    public final boolean K() {
        if ((this.zzc & 131072) != 0) {
            return true;
        }
        return false;
    }

    public final boolean L() {
        return this.zzx;
    }

    public final String M() {
        return this.zzy;
    }

    public final boolean N() {
        if ((this.zzc & 524288) != 0) {
            return true;
        }
        return false;
    }

    public final int N0() {
        return this.zzg.size();
    }

    public final long O() {
        return this.zzz;
    }

    public final boolean P() {
        if ((this.zzc & 1048576) != 0) {
            return true;
        }
        return false;
    }

    public final int Q() {
        return this.zzaa;
    }

    public final String R() {
        return this.zzab;
    }

    public final String S() {
        return this.zzac;
    }

    public final boolean T() {
        if ((this.zzc & 8388608) != 0) {
            return true;
        }
        return false;
    }

    public final boolean U() {
        return this.zzad;
    }

    public final q3 V() {
        return this.zzae;
    }

    public final boolean V0() {
        if ((this.zzc & 2) != 0) {
            return true;
        }
        return false;
    }

    public final String W() {
        return this.zzaf;
    }

    public final long W0() {
        return this.zzh;
    }

    public final boolean X() {
        if ((this.zzc & 33554432) != 0) {
            return true;
        }
        return false;
    }

    public final int Y() {
        return this.zzag;
    }

    public final String Z() {
        return this.zzaj;
    }

    public final boolean a0() {
        if ((this.zzc & 536870912) != 0) {
            return true;
        }
        return false;
    }

    public final long b0() {
        return this.zzak;
    }

    public final boolean b1() {
        if ((this.zzc & 4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean c0() {
        if ((this.zzc & 1073741824) != 0) {
            return true;
        }
        return false;
    }

    public final long c1() {
        return this.zzi;
    }

    public final long d0() {
        return this.zzal;
    }

    public final String e0() {
        return this.zzam;
    }

    public final boolean f0() {
        if ((this.zzd & 2) != 0) {
            return true;
        }
        return false;
    }

    public final int g0() {
        return this.zze;
    }

    public final y0 h0(int i6) {
        return this.zzg.get(i6);
    }

    public final boolean h1() {
        if ((this.zzc & 8) != 0) {
            return true;
        }
        return false;
    }

    public final long i1() {
        return this.zzj;
    }

    @Override // n1.i3
    public final Object m(int i6) {
        switch (n0.f2956a[i6 - 1]) {
            case 1:
                return new u0();
            case 2:
                return new a();
            case 3:
                return new d5(zzav, "\u0001+\u0000\u0002\u00012+\u0000\u0004\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&", new Object[]{"zzc", "zzd", "zze", "zzf", q0.class, "zzg", y0.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa", "zzab", "zzac", "zzk", "zzad", "zzae", o0.class, "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau"});
            case 4:
                return zzav;
            case 5:
                z4<u0> z4Var = zzaw;
                if (z4Var == null) {
                    synchronized (u0.class) {
                        z4Var = zzaw;
                        if (z4Var == null) {
                            z4Var = new i3.c<>();
                            zzaw = z4Var;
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

    public final boolean m1() {
        if ((this.zzc & 16) != 0) {
            return true;
        }
        return false;
    }

    public final int n0() {
        return this.zzao;
    }

    public final long n1() {
        return this.zzk;
    }

    public final String o0() {
        return this.zzap;
    }

    public final boolean p0() {
        if ((this.zzd & 16) != 0) {
            return true;
        }
        return false;
    }

    public final boolean p1() {
        if ((this.zzc & 32) != 0) {
            return true;
        }
        return false;
    }

    public final long q0() {
        return this.zzas;
    }

    public final long q1() {
        return this.zzl;
    }

    public final String r0() {
        return this.zzau;
    }

    public final String s1() {
        return this.zzm;
    }

    public final String t1() {
        return this.zzn;
    }

    public final q0 u(int i6) {
        return this.zzf.get(i6);
    }

    public final void u0() {
        if (!this.zzf.a()) {
            this.zzf = i3.p(this.zzf);
        }
    }

    public final String u1() {
        return this.zzo;
    }

    public final void v0() {
        if (!this.zzg.a()) {
            this.zzg = i3.p(this.zzg);
        }
    }

    public final String v1() {
        return this.zzp;
    }

    public final List<q0> w0() {
        return this.zzf;
    }

    public final boolean w1() {
        if ((this.zzc & 1024) != 0) {
            return true;
        }
        return false;
    }

    public final int x1() {
        return this.zzq;
    }

    public final String y1() {
        return this.zzr;
    }

    public final String z1() {
        return this.zzs;
    }
}
