package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.Priority;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class hi6 extends q60 implements Cloneable {
    public static final xi6 O = (xi6) ((xi6) ((xi6) new xi6().i(xm1.c)).g0(Priority.LOW)).o0(true);
    public final Context A;
    public final ti6 B;
    public final Class C;
    public final com.bumptech.glide.a D;
    public final com.bumptech.glide.c E;
    public g88 F;
    public Object G;
    public List H;
    public hi6 I;
    public hi6 J;
    public Float K;
    public boolean L = true;
    public boolean M;
    public boolean N;

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Priority.values().length];
            b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public hi6(com.bumptech.glide.a aVar, ti6 ti6Var, Class cls, Context context) {
        this.D = aVar;
        this.B = ti6Var;
        this.C = cls;
        this.A = context;
        this.F = ti6Var.q(cls);
        this.E = aVar.i();
        D0(ti6Var.m());
        a(ti6Var.o());
    }

    @Override // o.q60
    /* renamed from: A0 */
    public hi6 g() {
        hi6 hi6Var = (hi6) super.clone();
        hi6Var.F = hi6Var.F.clone();
        if (hi6Var.H != null) {
            hi6Var.H = new ArrayList(hi6Var.H);
        }
        hi6 hi6Var2 = hi6Var.I;
        if (hi6Var2 != null) {
            hi6Var.I = hi6Var2.g();
        }
        hi6 hi6Var3 = hi6Var.J;
        if (hi6Var3 != null) {
            hi6Var.J = hi6Var3.g();
        }
        return hi6Var;
    }

    public hi6 B0(hi6 hi6Var) {
        if (L()) {
            return g().B0(hi6Var);
        }
        this.J = hi6Var;
        return (hi6) k0();
    }

    public final Priority C0(Priority priority) {
        int i = a.b[priority.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    throw new IllegalArgumentException("unknown priority: " + D());
                }
                return Priority.IMMEDIATE;
            }
            return Priority.HIGH;
        }
        return Priority.NORMAL;
    }

    public final void D0(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            v0((si6) it2.next());
        }
    }

    public ax7 E0(ax7 ax7Var) {
        return F0(ax7Var, null, r62.b());
    }

    public ax7 F0(ax7 ax7Var, si6 si6Var, Executor executor) {
        return G0(ax7Var, si6Var, this, executor);
    }

    public final ax7 G0(ax7 ax7Var, si6 si6Var, q60 q60Var, Executor executor) {
        w16.d(ax7Var);
        if (this.M) {
            ei6 x0 = x0(ax7Var, si6Var, q60Var, executor);
            ei6 b = ax7Var.b();
            if (x0.d(b) && !I0(q60Var, b)) {
                if (!((ei6) w16.d(b)).isRunning()) {
                    b.j();
                }
                return ax7Var;
            }
            this.B.j(ax7Var);
            ax7Var.k(x0);
            this.B.E(ax7Var, x0);
            return ax7Var;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    public mu8 H0(ImageView imageView) {
        q60 q60Var;
        oi8.b();
        w16.d(imageView);
        if (!T() && R() && imageView.getScaleType() != null) {
            switch (a.a[imageView.getScaleType().ordinal()]) {
                case 1:
                    q60Var = clone().X();
                    break;
                case 2:
                    q60Var = clone().Y();
                    break;
                case 3:
                case 4:
                case 5:
                    q60Var = clone().Z();
                    break;
                case 6:
                    q60Var = clone().Y();
                    break;
            }
            return (mu8) G0(this.E.a(imageView, this.C), null, q60Var, r62.b());
        }
        q60Var = this;
        return (mu8) G0(this.E.a(imageView, this.C), null, q60Var, r62.b());
    }

    public final boolean I0(q60 q60Var, ei6 ei6Var) {
        if (!q60Var.M() && ei6Var.h()) {
            return true;
        }
        return false;
    }

    public hi6 J0(si6 si6Var) {
        if (L()) {
            return g().J0(si6Var);
        }
        this.H = null;
        return v0(si6Var);
    }

    public hi6 K0(Bitmap bitmap) {
        return R0(bitmap).a(xi6.z0(xm1.b));
    }

    public hi6 L0(Drawable drawable) {
        return R0(drawable).a(xi6.z0(xm1.b));
    }

    public hi6 M0(Uri uri) {
        return R0(uri);
    }

    public hi6 N0(File file) {
        return R0(file);
    }

    public hi6 O0(Integer num) {
        return R0(num).a(xi6.E0(uh.a(this.A)));
    }

    public hi6 P0(Object obj) {
        return R0(obj);
    }

    public hi6 Q0(String str) {
        return R0(str);
    }

    public final hi6 R0(Object obj) {
        if (L()) {
            return g().R0(obj);
        }
        this.G = obj;
        this.M = true;
        return (hi6) k0();
    }

    public final ei6 S0(Object obj, ax7 ax7Var, si6 si6Var, q60 q60Var, RequestCoordinator requestCoordinator, g88 g88Var, Priority priority, int i, int i2, Executor executor) {
        Context context = this.A;
        com.bumptech.glide.c cVar = this.E;
        return SingleRequest.y(context, cVar, obj, this.G, this.C, q60Var, i, i2, priority, ax7Var, si6Var, this.H, requestCoordinator, cVar.f(), g88Var.b(), executor);
    }

    public ax7 T0() {
        return U0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public ax7 U0(int i, int i2) {
        return E0(a36.d(this.B, i, i2));
    }

    public aw2 V0() {
        return W0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public aw2 W0(int i, int i2) {
        ni6 ni6Var = new ni6(i, i2);
        return (aw2) F0(ni6Var, ni6Var, r62.a());
    }

    public hi6 X0(hi6 hi6Var) {
        if (L()) {
            return g().X0(hi6Var);
        }
        this.I = hi6Var;
        return (hi6) k0();
    }

    public hi6 Y0(g88 g88Var) {
        if (L()) {
            return g().Y0(g88Var);
        }
        this.F = (g88) w16.d(g88Var);
        this.L = false;
        return (hi6) k0();
    }

    @Override // o.q60
    public boolean equals(Object obj) {
        if (!(obj instanceof hi6)) {
            return false;
        }
        hi6 hi6Var = (hi6) obj;
        if (!super.equals(hi6Var) || !Objects.equals(this.C, hi6Var.C) || !this.F.equals(hi6Var.F) || !Objects.equals(this.G, hi6Var.G) || !Objects.equals(this.H, hi6Var.H) || !Objects.equals(this.I, hi6Var.I) || !Objects.equals(this.J, hi6Var.J) || !Objects.equals(this.K, hi6Var.K) || this.L != hi6Var.L || this.M != hi6Var.M) {
            return false;
        }
        return true;
    }

    @Override // o.q60
    public int hashCode() {
        return oi8.q(this.M, oi8.q(this.L, oi8.p(this.K, oi8.p(this.J, oi8.p(this.I, oi8.p(this.H, oi8.p(this.G, oi8.p(this.F, oi8.p(this.C, super.hashCode())))))))));
    }

    public hi6 v0(si6 si6Var) {
        if (L()) {
            return g().v0(si6Var);
        }
        if (si6Var != null) {
            if (this.H == null) {
                this.H = new ArrayList();
            }
            this.H.add(si6Var);
        }
        return (hi6) k0();
    }

    @Override // o.q60
    /* renamed from: w0 */
    public hi6 a(q60 q60Var) {
        w16.d(q60Var);
        return (hi6) super.a(q60Var);
    }

    public final ei6 x0(ax7 ax7Var, si6 si6Var, q60 q60Var, Executor executor) {
        return y0(new Object(), ax7Var, si6Var, null, this.F, q60Var.D(), q60Var.A(), q60Var.z(), q60Var, executor);
    }

    public final ei6 y0(Object obj, ax7 ax7Var, si6 si6Var, RequestCoordinator requestCoordinator, g88 g88Var, Priority priority, int i, int i2, q60 q60Var, Executor executor) {
        com.bumptech.glide.request.a aVar;
        com.bumptech.glide.request.a aVar2;
        if (this.J != null) {
            com.bumptech.glide.request.a aVar3 = new com.bumptech.glide.request.a(obj, requestCoordinator);
            aVar = aVar3;
            aVar2 = aVar3;
        } else {
            aVar = null;
            aVar2 = requestCoordinator;
        }
        ei6 z0 = z0(obj, ax7Var, si6Var, aVar2, g88Var, priority, i, i2, q60Var, executor);
        if (aVar == null) {
            return z0;
        }
        int A = this.J.A();
        int z = this.J.z();
        if (oi8.u(i, i2) && !this.J.U()) {
            A = q60Var.A();
            z = q60Var.z();
        }
        hi6 hi6Var = this.J;
        com.bumptech.glide.request.a aVar4 = aVar;
        aVar4.o(z0, hi6Var.y0(obj, ax7Var, si6Var, aVar4, hi6Var.F, hi6Var.D(), A, z, this.J, executor));
        return aVar4;
    }

    public final ei6 z0(Object obj, ax7 ax7Var, si6 si6Var, RequestCoordinator requestCoordinator, g88 g88Var, Priority priority, int i, int i2, q60 q60Var, Executor executor) {
        g88 g88Var2;
        Priority C0;
        hi6 hi6Var = this.I;
        if (hi6Var != null) {
            if (!this.N) {
                g88 g88Var3 = hi6Var.F;
                if (hi6Var.L) {
                    g88Var2 = g88Var;
                } else {
                    g88Var2 = g88Var3;
                }
                if (hi6Var.N()) {
                    C0 = this.I.D();
                } else {
                    C0 = C0(priority);
                }
                Priority priority2 = C0;
                int A = this.I.A();
                int z = this.I.z();
                if (oi8.u(i, i2) && !this.I.U()) {
                    A = q60Var.A();
                    z = q60Var.z();
                }
                com.bumptech.glide.request.b bVar = new com.bumptech.glide.request.b(obj, requestCoordinator);
                ei6 S0 = S0(obj, ax7Var, si6Var, q60Var, bVar, g88Var, priority, i, i2, executor);
                this.N = true;
                hi6 hi6Var2 = this.I;
                ei6 y0 = hi6Var2.y0(obj, ax7Var, si6Var, bVar, g88Var2, priority2, A, z, hi6Var2, executor);
                this.N = false;
                bVar.n(S0, y0);
                return bVar;
            }
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        } else if (this.K != null) {
            com.bumptech.glide.request.b bVar2 = new com.bumptech.glide.request.b(obj, requestCoordinator);
            bVar2.n(S0(obj, ax7Var, si6Var, q60Var, bVar2, g88Var, priority, i, i2, executor), S0(obj, ax7Var, si6Var, q60Var.clone().n0(this.K.floatValue()), bVar2, g88Var, C0(priority), i, i2, executor));
            return bVar2;
        } else {
            return S0(obj, ax7Var, si6Var, q60Var, requestCoordinator, g88Var, priority, i, i2, executor);
        }
    }
}
