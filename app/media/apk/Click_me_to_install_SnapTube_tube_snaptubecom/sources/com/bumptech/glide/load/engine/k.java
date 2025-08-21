package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.c;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import o.cv4;
import o.gc1;
import o.h32;
import o.hc1;
import o.qc1;
import o.vm1;
import o.xa4;
import o.xm1;
import o.yx3;
/* loaded from: classes.dex */
public class k implements c, c.a {
    public final d a;
    public final c.a b;
    public volatile int c;
    public volatile b d;
    public volatile Object e;
    public volatile cv4.a f;
    public volatile gc1 g;

    /* loaded from: classes.dex */
    public class a implements qc1.a {
        public final /* synthetic */ cv4.a a;

        public a(cv4.a aVar) {
            this.a = aVar;
        }

        @Override // o.qc1.a
        public void c(Exception exc) {
            if (k.this.g(this.a)) {
                k.this.i(this.a, exc);
            }
        }

        @Override // o.qc1.a
        public void f(Object obj) {
            if (k.this.g(this.a)) {
                k.this.h(this.a, obj);
            }
        }
    }

    public k(d dVar, c.a aVar) {
        this.a = dVar;
        this.b = aVar;
    }

    private boolean f() {
        if (this.c < this.a.g().size()) {
            return true;
        }
        return false;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void a(yx3 yx3Var, Object obj, qc1 qc1Var, DataSource dataSource, yx3 yx3Var2) {
        this.b.a(yx3Var, obj, qc1Var, this.f.c.e(), yx3Var);
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void b(yx3 yx3Var, Exception exc, qc1 qc1Var, DataSource dataSource) {
        this.b.b(yx3Var, exc, qc1Var, this.f.c.e());
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.c
    public void cancel() {
        cv4.a aVar = this.f;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.c
    public boolean d() {
        if (this.e != null) {
            Object obj = this.e;
            this.e = null;
            try {
                if (!e(obj)) {
                    return true;
                }
            } catch (IOException e) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
                }
            }
        }
        if (this.d != null && this.d.d()) {
            return true;
        }
        this.d = null;
        this.f = null;
        boolean z = false;
        while (!z && f()) {
            List g = this.a.g();
            int i = this.c;
            this.c = i + 1;
            this.f = (cv4.a) g.get(i);
            if (this.f != null && (this.a.e().c(this.f.c.e()) || this.a.u(this.f.c.a()))) {
                j(this.f);
                z = true;
            }
        }
        return z;
    }

    public final boolean e(Object obj) {
        long b = xa4.b();
        boolean z = false;
        try {
            com.bumptech.glide.load.data.a o2 = this.a.o(obj);
            Object c = o2.c();
            h32 q = this.a.q(c);
            hc1 hc1Var = new hc1(q, c, this.a.k());
            gc1 gc1Var = new gc1(this.f.a, this.a.p());
            vm1 d = this.a.d();
            d.a(gc1Var, hc1Var);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + gc1Var + ", data: " + obj + ", encoder: " + q + ", duration: " + xa4.a(b));
            }
            if (d.b(gc1Var) != null) {
                this.g = gc1Var;
                this.d = new b(Collections.singletonList(this.f.a), this.a, this);
                this.f.c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.b.a(this.f.a, o2.c(), this.f.c, this.f.c.e(), this.f.a);
                return false;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    this.f.c.b();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean g(cv4.a aVar) {
        cv4.a aVar2 = this.f;
        if (aVar2 != null && aVar2 == aVar) {
            return true;
        }
        return false;
    }

    public void h(cv4.a aVar, Object obj) {
        xm1 e = this.a.e();
        if (obj != null && e.c(aVar.c.e())) {
            this.e = obj;
            this.b.c();
            return;
        }
        c.a aVar2 = this.b;
        yx3 yx3Var = aVar.a;
        qc1 qc1Var = aVar.c;
        aVar2.a(yx3Var, obj, qc1Var, qc1Var.e(), this.g);
    }

    public void i(cv4.a aVar, Exception exc) {
        c.a aVar2 = this.b;
        gc1 gc1Var = this.g;
        qc1 qc1Var = aVar.c;
        aVar2.b(gc1Var, exc, qc1Var, qc1Var.e());
    }

    public final void j(cv4.a aVar) {
        this.f.c.d(this.a.l(), new a(aVar));
    }
}
