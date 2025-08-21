package com.mbridge.msdk.newreward.a;

import com.mbridge.msdk.newout.RewardVideoListener;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
/* loaded from: classes3.dex */
public final class e {
    private RewardVideoListener I;
    public b a;
    int b;
    private String c;
    private boolean d;
    private int e;
    private int f;
    private int g;
    private int h;
    private boolean k;
    private long m;
    private long n;
    private String s;
    private String t;
    private int u;
    private String v;
    private String w;
    private int y;
    private long z;
    private int i = 2;
    private int j = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
    private boolean l = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f312o = false;
    private int p = 0;
    private int q = 0;
    private boolean r = false;
    private String x = "";
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    private com.mbridge.msdk.newreward.function.f.a D = new com.mbridge.msdk.newreward.function.f.a();
    private com.mbridge.msdk.newreward.function.f.d E = new com.mbridge.msdk.newreward.function.f.d();
    private com.mbridge.msdk.newreward.function.f.e F = new com.mbridge.msdk.newreward.function.f.e();
    private com.mbridge.msdk.newreward.function.f.c G = new com.mbridge.msdk.newreward.function.f.c();
    private int H = 25000;

    public e(boolean z, int i, String str, String str2, boolean z2) {
        this.d = z;
        this.u = i;
        this.s = str;
        this.t = str2;
        this.k = z2;
    }

    public final String A() {
        return this.s;
    }

    public final RewardVideoListener B() {
        return this.I;
    }

    public final int C() {
        return this.f;
    }

    public final int D() {
        if (this.d) {
            return 2;
        }
        return 3;
    }

    public final int E() {
        return this.e;
    }

    public final int F() {
        return this.i;
    }

    public final int G() {
        int i = this.H;
        if (i <= 0) {
            return 25000;
        }
        return i;
    }

    public final int H() {
        return this.j;
    }

    public final boolean I() {
        return this.k;
    }

    public final long J() {
        long f;
        com.mbridge.msdk.newreward.function.f.a aVar = this.D;
        if (aVar != null && aVar.b() != null && this.D.b().n() > 0) {
            return this.D.b().n();
        }
        long currentTimeMillis = System.currentTimeMillis();
        com.mbridge.msdk.videocommon.d.a a = this.F.a();
        if (a == null) {
            f = 3600000;
        } else {
            f = a.f();
        }
        return f + currentTimeMillis;
    }

    public final void a() {
        this.p++;
    }

    public final void b() {
        this.q++;
    }

    public final boolean c() {
        return this.f312o;
    }

    public final long d() {
        return this.n;
    }

    public final long e() {
        return this.m;
    }

    public final boolean f() {
        return this.l;
    }

    public final boolean g() {
        return this.r;
    }

    public final int h() {
        return this.g;
    }

    public final int i() {
        return this.h;
    }

    public final boolean j() {
        return this.C;
    }

    public final boolean k() {
        return this.B;
    }

    public final boolean l() {
        return this.A;
    }

    public final long m() {
        return this.z;
    }

    public final int n() {
        return this.u;
    }

    public final String o() {
        return this.x;
    }

    public final com.mbridge.msdk.newreward.function.f.e p() {
        return this.F;
    }

    public final int q() {
        return this.y;
    }

    public final com.mbridge.msdk.newreward.function.f.c r() {
        return this.G;
    }

    public final int s() {
        return this.b;
    }

    public final String t() {
        return this.v;
    }

    public final String u() {
        return this.w;
    }

    public final com.mbridge.msdk.newreward.function.f.a v() {
        return this.D;
    }

    public final com.mbridge.msdk.newreward.function.f.d w() {
        return this.E;
    }

    public final String x() {
        return this.c;
    }

    public final String y() {
        return this.t;
    }

    public final boolean z() {
        return this.d;
    }

    public final void a(boolean z) {
        this.f312o = z;
    }

    public final void b(long j) {
        this.m = j;
    }

    public final void c(boolean z) {
        this.r = z;
    }

    public final void d(boolean z) {
        this.C = z;
    }

    public final void e(boolean z) {
        this.B = z;
    }

    public final void f(boolean z) {
        this.A = z;
    }

    public final void a(long j) {
        this.n = j;
    }

    public final void b(boolean z) {
        this.l = z;
    }

    public final void c(long j) {
        this.z = j;
    }

    public final void d(String str) {
        this.c = str;
    }

    public final void e(int i) {
        this.H = i;
    }

    public final void f(int i) {
        this.j = i;
    }

    public final void a(int i) {
        this.e = i;
    }

    public final void b(int i) {
        this.y = i;
    }

    public final void c(int i) {
        this.b = i;
    }

    public final void d(int i) {
        this.i = i;
    }

    public final void a(String str) {
        this.x = str;
    }

    public final void b(String str) {
        this.v = str;
    }

    public final void c(String str) {
        this.w = str;
    }

    public final void a(com.mbridge.msdk.newreward.function.f.e eVar) {
        this.F = eVar;
    }

    public final void a(com.mbridge.msdk.newreward.function.f.a aVar) {
        this.D = aVar;
    }

    public final void a(RewardVideoListener rewardVideoListener) {
        this.I = rewardVideoListener;
    }

    public final void a(int i, int i2, int i3) {
        this.f = i;
        this.g = i2;
        this.h = i3;
    }
}
