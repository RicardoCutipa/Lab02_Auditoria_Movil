package o;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentTransaction;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class q60 implements Cloneable {
    public int a;
    public Drawable e;
    public int f;
    public Drawable g;
    public int h;
    public boolean m;

    /* renamed from: o  reason: collision with root package name */
    public Drawable f637o;
    public int p;
    public boolean t;
    public Resources.Theme u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean z;
    public float b = 1.0f;
    public xm1 c = xm1.e;
    public Priority d = Priority.NORMAL;
    public boolean i = true;
    public int j = -1;
    public int k = -1;
    public yx3 l = w22.a();
    public boolean n = true;
    public pj5 q = new pj5();
    public Map r = new xf0();
    public Class s = Object.class;
    public boolean y = true;

    public static boolean Q(int i, int i2) {
        if ((i & i2) != 0) {
            return true;
        }
        return false;
    }

    public final int A() {
        return this.k;
    }

    public final Drawable B() {
        return this.g;
    }

    public final int C() {
        return this.h;
    }

    public final Priority D() {
        return this.d;
    }

    public final Class E() {
        return this.s;
    }

    public final yx3 F() {
        return this.l;
    }

    public final float G() {
        return this.b;
    }

    public final Resources.Theme H() {
        return this.u;
    }

    public final Map I() {
        return this.r;
    }

    public final boolean J() {
        return this.z;
    }

    public final boolean K() {
        return this.w;
    }

    public final boolean L() {
        return this.v;
    }

    public final boolean M() {
        return this.i;
    }

    public final boolean N() {
        return P(8);
    }

    public boolean O() {
        return this.y;
    }

    public final boolean P(int i) {
        return Q(this.a, i);
    }

    public final boolean R() {
        return this.n;
    }

    public final boolean S() {
        return this.m;
    }

    public final boolean T() {
        return P(2048);
    }

    public final boolean U() {
        return oi8.u(this.k, this.j);
    }

    public q60 V() {
        this.t = true;
        return j0();
    }

    public q60 W(boolean z) {
        if (this.v) {
            return clone().W(z);
        }
        this.x = z;
        this.a |= 524288;
        return k0();
    }

    public q60 X() {
        return b0(DownsampleStrategy.e, new rj0());
    }

    public q60 Y() {
        return a0(DownsampleStrategy.d, new sj0());
    }

    public q60 Z() {
        return a0(DownsampleStrategy.c, new lm2());
    }

    public q60 a(q60 q60Var) {
        if (this.v) {
            return clone().a(q60Var);
        }
        if (Q(q60Var.a, 2)) {
            this.b = q60Var.b;
        }
        if (Q(q60Var.a, 262144)) {
            this.w = q60Var.w;
        }
        if (Q(q60Var.a, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES)) {
            this.z = q60Var.z;
        }
        if (Q(q60Var.a, 4)) {
            this.c = q60Var.c;
        }
        if (Q(q60Var.a, 8)) {
            this.d = q60Var.d;
        }
        if (Q(q60Var.a, 16)) {
            this.e = q60Var.e;
            this.f = 0;
            this.a &= -33;
        }
        if (Q(q60Var.a, 32)) {
            this.f = q60Var.f;
            this.e = null;
            this.a &= -17;
        }
        if (Q(q60Var.a, 64)) {
            this.g = q60Var.g;
            this.h = 0;
            this.a &= -129;
        }
        if (Q(q60Var.a, 128)) {
            this.h = q60Var.h;
            this.g = null;
            this.a &= -65;
        }
        if (Q(q60Var.a, 256)) {
            this.i = q60Var.i;
        }
        if (Q(q60Var.a, 512)) {
            this.k = q60Var.k;
            this.j = q60Var.j;
        }
        if (Q(q60Var.a, 1024)) {
            this.l = q60Var.l;
        }
        if (Q(q60Var.a, 4096)) {
            this.s = q60Var.s;
        }
        if (Q(q60Var.a, FragmentTransaction.TRANSIT_EXIT_MASK)) {
            this.f637o = q60Var.f637o;
            this.p = 0;
            this.a &= -16385;
        }
        if (Q(q60Var.a, 16384)) {
            this.p = q60Var.p;
            this.f637o = null;
            this.a &= -8193;
        }
        if (Q(q60Var.a, 32768)) {
            this.u = q60Var.u;
        }
        if (Q(q60Var.a, 65536)) {
            this.n = q60Var.n;
        }
        if (Q(q60Var.a, 131072)) {
            this.m = q60Var.m;
        }
        if (Q(q60Var.a, 2048)) {
            this.r.putAll(q60Var.r);
            this.y = q60Var.y;
        }
        if (Q(q60Var.a, 524288)) {
            this.x = q60Var.x;
        }
        if (!this.n) {
            this.r.clear();
            int i = this.a;
            this.m = false;
            this.a = i & (-133121);
            this.y = true;
        }
        this.a |= q60Var.a;
        this.q.b(q60Var.q);
        return k0();
    }

    public final q60 a0(DownsampleStrategy downsampleStrategy, w78 w78Var) {
        return i0(downsampleStrategy, w78Var, false);
    }

    public q60 b() {
        if (this.t && !this.v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.v = true;
        return V();
    }

    public final q60 b0(DownsampleStrategy downsampleStrategy, w78 w78Var) {
        if (this.v) {
            return clone().b0(downsampleStrategy, w78Var);
        }
        l(downsampleStrategy);
        return s0(w78Var, false);
    }

    public q60 c() {
        return p0(DownsampleStrategy.e, new rj0());
    }

    public q60 c0(int i) {
        return d0(i, i);
    }

    public q60 d0(int i, int i2) {
        if (this.v) {
            return clone().d0(i, i2);
        }
        this.k = i;
        this.j = i2;
        this.a |= 512;
        return k0();
    }

    public q60 e() {
        return h0(DownsampleStrategy.d, new sj0());
    }

    public q60 e0(int i) {
        if (this.v) {
            return clone().e0(i);
        }
        this.h = i;
        this.g = null;
        this.a = (this.a | 128) & (-65);
        return k0();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q60)) {
            return false;
        }
        q60 q60Var = (q60) obj;
        if (Float.compare(q60Var.b, this.b) != 0 || this.f != q60Var.f || !oi8.d(this.e, q60Var.e) || this.h != q60Var.h || !oi8.d(this.g, q60Var.g) || this.p != q60Var.p || !oi8.d(this.f637o, q60Var.f637o) || this.i != q60Var.i || this.j != q60Var.j || this.k != q60Var.k || this.m != q60Var.m || this.n != q60Var.n || this.w != q60Var.w || this.x != q60Var.x || !this.c.equals(q60Var.c) || this.d != q60Var.d || !this.q.equals(q60Var.q) || !this.r.equals(q60Var.r) || !this.s.equals(q60Var.s) || !oi8.d(this.l, q60Var.l) || !oi8.d(this.u, q60Var.u)) {
            return false;
        }
        return true;
    }

    public q60 f() {
        return p0(DownsampleStrategy.d, new po0());
    }

    public q60 f0(Drawable drawable) {
        if (this.v) {
            return clone().f0(drawable);
        }
        this.g = drawable;
        this.h = 0;
        this.a = (this.a | 64) & (-129);
        return k0();
    }

    @Override // 
    /* renamed from: g */
    public q60 clone() {
        try {
            q60 q60Var = (q60) super.clone();
            pj5 pj5Var = new pj5();
            q60Var.q = pj5Var;
            pj5Var.b(this.q);
            xf0 xf0Var = new xf0();
            q60Var.r = xf0Var;
            xf0Var.putAll(this.r);
            q60Var.t = false;
            q60Var.v = false;
            return q60Var;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public q60 g0(Priority priority) {
        if (this.v) {
            return clone().g0(priority);
        }
        this.d = (Priority) w16.d(priority);
        this.a |= 8;
        return k0();
    }

    public q60 h(Class cls) {
        if (this.v) {
            return clone().h(cls);
        }
        this.s = (Class) w16.d(cls);
        this.a |= 4096;
        return k0();
    }

    public final q60 h0(DownsampleStrategy downsampleStrategy, w78 w78Var) {
        return i0(downsampleStrategy, w78Var, true);
    }

    public int hashCode() {
        return oi8.p(this.u, oi8.p(this.l, oi8.p(this.s, oi8.p(this.r, oi8.p(this.q, oi8.p(this.d, oi8.p(this.c, oi8.q(this.x, oi8.q(this.w, oi8.q(this.n, oi8.q(this.m, oi8.o(this.k, oi8.o(this.j, oi8.q(this.i, oi8.p(this.f637o, oi8.o(this.p, oi8.p(this.g, oi8.o(this.h, oi8.p(this.e, oi8.o(this.f, oi8.l(this.b)))))))))))))))))))));
    }

    public q60 i(xm1 xm1Var) {
        if (this.v) {
            return clone().i(xm1Var);
        }
        this.c = (xm1) w16.d(xm1Var);
        this.a |= 4;
        return k0();
    }

    public final q60 i0(DownsampleStrategy downsampleStrategy, w78 w78Var, boolean z) {
        q60 b0;
        if (z) {
            b0 = p0(downsampleStrategy, w78Var);
        } else {
            b0 = b0(downsampleStrategy, w78Var);
        }
        b0.y = true;
        return b0;
    }

    public q60 j() {
        return l0(sx2.b, Boolean.TRUE);
    }

    public q60 k() {
        if (this.v) {
            return clone().k();
        }
        this.r.clear();
        int i = this.a;
        this.m = false;
        this.n = false;
        this.a = (i & (-133121)) | 65536;
        this.y = true;
        return k0();
    }

    public final q60 k0() {
        if (!this.t) {
            return j0();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    public q60 l(DownsampleStrategy downsampleStrategy) {
        return l0(DownsampleStrategy.h, w16.d(downsampleStrategy));
    }

    public q60 l0(ej5 ej5Var, Object obj) {
        if (this.v) {
            return clone().l0(ej5Var, obj);
        }
        w16.d(ej5Var);
        w16.d(obj);
        this.q.c(ej5Var, obj);
        return k0();
    }

    public q60 m(int i) {
        if (this.v) {
            return clone().m(i);
        }
        this.f = i;
        this.e = null;
        this.a = (this.a | 32) & (-17);
        return k0();
    }

    public q60 m0(yx3 yx3Var) {
        if (this.v) {
            return clone().m0(yx3Var);
        }
        this.l = (yx3) w16.d(yx3Var);
        this.a |= 1024;
        return k0();
    }

    public q60 n(Drawable drawable) {
        if (this.v) {
            return clone().n(drawable);
        }
        this.e = drawable;
        this.f = 0;
        this.a = (this.a | 16) & (-33);
        return k0();
    }

    public q60 n0(float f) {
        if (this.v) {
            return clone().n0(f);
        }
        if (f >= 0.0f && f <= 1.0f) {
            this.b = f;
            this.a |= 2;
            return k0();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    public q60 o(int i) {
        if (this.v) {
            return clone().o(i);
        }
        this.p = i;
        this.f637o = null;
        this.a = (this.a | 16384) & (-8193);
        return k0();
    }

    public q60 o0(boolean z) {
        if (this.v) {
            return clone().o0(true);
        }
        this.i = !z;
        this.a |= 256;
        return k0();
    }

    public q60 p(Drawable drawable) {
        if (this.v) {
            return clone().p(drawable);
        }
        this.f637o = drawable;
        int i = this.a | FragmentTransaction.TRANSIT_EXIT_MASK;
        this.p = 0;
        this.a = i & (-16385);
        return k0();
    }

    public final q60 p0(DownsampleStrategy downsampleStrategy, w78 w78Var) {
        if (this.v) {
            return clone().p0(downsampleStrategy, w78Var);
        }
        l(downsampleStrategy);
        return r0(w78Var);
    }

    public q60 q() {
        return h0(DownsampleStrategy.c, new lm2());
    }

    public q60 q0(Class cls, w78 w78Var, boolean z) {
        if (this.v) {
            return clone().q0(cls, w78Var, z);
        }
        w16.d(cls);
        w16.d(w78Var);
        this.r.put(cls, w78Var);
        int i = this.a;
        this.n = true;
        this.a = 67584 | i;
        this.y = false;
        if (z) {
            this.a = i | 198656;
            this.m = true;
        }
        return k0();
    }

    public q60 r(DecodeFormat decodeFormat) {
        w16.d(decodeFormat);
        return l0(com.bumptech.glide.load.resource.bitmap.a.f, decodeFormat).l0(sx2.a, decodeFormat);
    }

    public q60 r0(w78 w78Var) {
        return s0(w78Var, true);
    }

    public final xm1 s() {
        return this.c;
    }

    public q60 s0(w78 w78Var, boolean z) {
        if (this.v) {
            return clone().s0(w78Var, z);
        }
        xw1 xw1Var = new xw1(w78Var, z);
        q0(Bitmap.class, w78Var, z);
        q0(Drawable.class, xw1Var, z);
        q0(BitmapDrawable.class, xw1Var.a(), z);
        q0(ix2.class, new mx2(w78Var), z);
        return k0();
    }

    public final int t() {
        return this.f;
    }

    public q60 t0(w78... w78VarArr) {
        if (w78VarArr.length > 1) {
            return s0(new hy4(w78VarArr), true);
        }
        if (w78VarArr.length == 1) {
            return r0(w78VarArr[0]);
        }
        return k0();
    }

    public final Drawable u() {
        return this.e;
    }

    public q60 u0(boolean z) {
        if (this.v) {
            return clone().u0(z);
        }
        this.z = z;
        this.a |= ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        return k0();
    }

    public final Drawable v() {
        return this.f637o;
    }

    public final int w() {
        return this.p;
    }

    public final boolean x() {
        return this.x;
    }

    public final pj5 y() {
        return this.q;
    }

    public final int z() {
        return this.j;
    }

    public final q60 j0() {
        return this;
    }
}
