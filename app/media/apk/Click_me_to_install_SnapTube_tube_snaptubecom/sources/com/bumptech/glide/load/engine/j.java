package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.c;
import java.io.File;
import java.util.List;
import o.cv4;
import o.dy2;
import o.lj6;
import o.qc1;
import o.yx3;
/* loaded from: classes.dex */
public class j implements c, qc1.a {
    public final c.a a;
    public final d b;
    public int c;
    public int d = -1;
    public yx3 e;
    public List f;
    public int g;
    public volatile cv4.a h;
    public File i;
    public lj6 j;

    public j(d dVar, c.a aVar) {
        this.b = dVar;
        this.a = aVar;
    }

    private boolean a() {
        if (this.g < this.f.size()) {
            return true;
        }
        return false;
    }

    @Override // o.qc1.a
    public void c(Exception exc) {
        this.a.b(this.j, exc, this.h.c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.c
    public void cancel() {
        cv4.a aVar = this.h;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.c
    public boolean d() {
        dy2.a("ResourceCacheGenerator.startNext");
        try {
            List c = this.b.c();
            boolean z = false;
            if (c.isEmpty()) {
                dy2.e();
                return false;
            }
            List m = this.b.m();
            if (m.isEmpty()) {
                if (File.class.equals(this.b.r())) {
                    dy2.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.b.i() + " to " + this.b.r());
            }
            while (true) {
                if (this.f != null && a()) {
                    this.h = null;
                    while (!z && a()) {
                        List list = this.f;
                        int i = this.g;
                        this.g = i + 1;
                        this.h = ((cv4) list.get(i)).b(this.i, this.b.t(), this.b.f(), this.b.k());
                        if (this.h != null && this.b.u(this.h.c.a())) {
                            this.h.c.d(this.b.l(), this);
                            z = true;
                        }
                    }
                    dy2.e();
                    return z;
                }
                int i2 = this.d + 1;
                this.d = i2;
                if (i2 >= m.size()) {
                    int i3 = this.c + 1;
                    this.c = i3;
                    if (i3 >= c.size()) {
                        dy2.e();
                        return false;
                    }
                    this.d = 0;
                }
                yx3 yx3Var = (yx3) c.get(this.c);
                Class cls = (Class) m.get(this.d);
                this.j = new lj6(this.b.b(), yx3Var, this.b.p(), this.b.t(), this.b.f(), this.b.s(cls), cls, this.b.k());
                File b = this.b.d().b(this.j);
                this.i = b;
                if (b != null) {
                    this.e = yx3Var;
                    this.f = this.b.j(b);
                    this.g = 0;
                }
            }
        } catch (Throwable th) {
            dy2.e();
            throw th;
        }
    }

    @Override // o.qc1.a
    public void f(Object obj) {
        this.a.a(this.e, obj, this.h.c, DataSource.RESOURCE_DISK_CACHE, this.j);
    }
}
