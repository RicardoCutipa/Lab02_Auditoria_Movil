package com.bumptech.glide.load.engine;

import o.jj6;
import o.w16;
import o.yx3;
/* loaded from: classes.dex */
public class h implements jj6 {
    public final boolean a;
    public final boolean b;
    public final jj6 c;
    public final a d;
    public final yx3 e;
    public int f;
    public boolean g;

    /* loaded from: classes.dex */
    public interface a {
        void c(yx3 yx3Var, h hVar);
    }

    public h(jj6 jj6Var, boolean z, boolean z2, yx3 yx3Var, a aVar) {
        this.c = (jj6) w16.d(jj6Var);
        this.a = z;
        this.b = z2;
        this.e = yx3Var;
        this.d = (a) w16.d(aVar);
    }

    @Override // o.jj6
    public int a() {
        return this.c.a();
    }

    public synchronized void b() {
        if (!this.g) {
            this.f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    @Override // o.jj6
    public synchronized void c() {
        if (this.f <= 0) {
            if (!this.g) {
                this.g = true;
                if (this.b) {
                    this.c.c();
                }
            } else {
                throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
    }

    public jj6 d() {
        return this.c;
    }

    @Override // o.jj6
    public Class e() {
        return this.c.e();
    }

    public boolean f() {
        return this.a;
    }

    public void g() {
        boolean z;
        synchronized (this) {
            int i = this.f;
            if (i > 0) {
                z = true;
                int i2 = i - 1;
                this.f = i2;
                if (i2 != 0) {
                    z = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z) {
            this.d.c(this.e, this);
        }
    }

    @Override // o.jj6
    public Object get() {
        return this.c.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.c + '}';
    }
}
