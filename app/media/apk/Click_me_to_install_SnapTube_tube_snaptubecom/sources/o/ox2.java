package o;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.gifdecoder.GifDecoder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class ox2 {
    public final GifDecoder a;
    public final Handler b;
    public final List c;
    public final ti6 d;
    public final la0 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public hi6 i;
    public a j;
    public boolean k;
    public a l;
    public Bitmap m;
    public w78 n;

    /* renamed from: o  reason: collision with root package name */
    public a f624o;
    public int p;
    public int q;
    public int r;

    /* loaded from: classes.dex */
    public static class a extends y91 {
        public final Handler d;
        public final int e;
        public final long f;
        public Bitmap g;

        public a(Handler handler, int i, long j) {
            this.d = handler;
            this.e = i;
            this.f = j;
        }

        public Bitmap a() {
            return this.g;
        }

        @Override // o.ax7
        /* renamed from: d */
        public void i(Bitmap bitmap, d88 d88Var) {
            this.g = bitmap;
            this.d.sendMessageAtTime(this.d.obtainMessage(1, this), this.f);
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
            this.g = null;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    /* loaded from: classes.dex */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                ox2.this.m((a) message.obj);
                return true;
            } else if (i == 2) {
                ox2.this.d.j((a) message.obj);
                return false;
            } else {
                return false;
            }
        }
    }

    public ox2(com.bumptech.glide.a aVar, GifDecoder gifDecoder, int i, int i2, w78 w78Var, Bitmap bitmap) {
        this(aVar.f(), com.bumptech.glide.a.v(aVar.h()), gifDecoder, null, i(com.bumptech.glide.a.v(aVar.h()), i, i2), w78Var, bitmap);
    }

    public static yx3 g() {
        return new tc5(Double.valueOf(Math.random()));
    }

    public static hi6 i(ti6 ti6Var, int i, int i2) {
        return ti6Var.c().a(((xi6) ((xi6) xi6.z0(xm1.b).u0(true)).o0(true)).d0(i, i2));
    }

    public void a() {
        this.c.clear();
        n();
        q();
        a aVar = this.j;
        if (aVar != null) {
            this.d.j(aVar);
            this.j = null;
        }
        a aVar2 = this.l;
        if (aVar2 != null) {
            this.d.j(aVar2);
            this.l = null;
        }
        a aVar3 = this.f624o;
        if (aVar3 != null) {
            this.d.j(aVar3);
            this.f624o = null;
        }
        this.a.clear();
        this.k = true;
    }

    public ByteBuffer b() {
        return this.a.getData().asReadOnlyBuffer();
    }

    public Bitmap c() {
        a aVar = this.j;
        if (aVar != null) {
            return aVar.a();
        }
        return this.m;
    }

    public int d() {
        a aVar = this.j;
        if (aVar != null) {
            return aVar.e;
        }
        return -1;
    }

    public Bitmap e() {
        return this.m;
    }

    public int f() {
        return this.a.c();
    }

    public int h() {
        return this.r;
    }

    public int j() {
        return this.a.h() + this.p;
    }

    public int k() {
        return this.q;
    }

    public final void l() {
        boolean z;
        if (this.f && !this.g) {
            if (this.h) {
                if (this.f624o == null) {
                    z = true;
                } else {
                    z = false;
                }
                w16.a(z, "Pending target must be null when starting from the first frame");
                this.a.f();
                this.h = false;
            }
            a aVar = this.f624o;
            if (aVar != null) {
                this.f624o = null;
                m(aVar);
                return;
            }
            this.g = true;
            long uptimeMillis = SystemClock.uptimeMillis() + this.a.e();
            this.a.b();
            this.l = new a(this.b, this.a.g(), uptimeMillis);
            this.i.a(xi6.E0(g())).P0(this.a).E0(this.l);
        }
    }

    public void m(a aVar) {
        this.g = false;
        if (this.k) {
            this.b.obtainMessage(2, aVar).sendToTarget();
        } else if (!this.f) {
            if (this.h) {
                this.b.obtainMessage(2, aVar).sendToTarget();
            } else {
                this.f624o = aVar;
            }
        } else {
            if (aVar.a() != null) {
                n();
                a aVar2 = this.j;
                this.j = aVar;
                for (int size = this.c.size() - 1; size >= 0; size--) {
                    ((b) this.c.get(size)).a();
                }
                if (aVar2 != null) {
                    this.b.obtainMessage(2, aVar2).sendToTarget();
                }
            }
            l();
        }
    }

    public final void n() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.e.b(bitmap);
            this.m = null;
        }
    }

    public void o(w78 w78Var, Bitmap bitmap) {
        this.n = (w78) w16.d(w78Var);
        this.m = (Bitmap) w16.d(bitmap);
        this.i = this.i.a(new xi6().r0(w78Var));
        this.p = oi8.h(bitmap);
        this.q = bitmap.getWidth();
        this.r = bitmap.getHeight();
    }

    public final void p() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.k = false;
        l();
    }

    public final void q() {
        this.f = false;
    }

    public void r(b bVar) {
        if (!this.k) {
            if (!this.c.contains(bVar)) {
                boolean isEmpty = this.c.isEmpty();
                this.c.add(bVar);
                if (isEmpty) {
                    p();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
    }

    public void s(b bVar) {
        this.c.remove(bVar);
        if (this.c.isEmpty()) {
            q();
        }
    }

    public ox2(la0 la0Var, ti6 ti6Var, GifDecoder gifDecoder, Handler handler, hi6 hi6Var, w78 w78Var, Bitmap bitmap) {
        this.c = new ArrayList();
        this.d = ti6Var;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.e = la0Var;
        this.b = handler;
        this.i = hi6Var;
        this.a = gifDecoder;
        o(w78Var, bitmap);
    }
}
