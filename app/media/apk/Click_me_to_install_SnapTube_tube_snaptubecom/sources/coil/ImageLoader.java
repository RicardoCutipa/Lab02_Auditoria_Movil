package coil;

import android.content.Context;
import android.graphics.Bitmap;
import coil.ImageLoader;
import kotlin.coroutines.Continuation;
import o.ar7;
import o.bd6;
import o.c32;
import o.cr3;
import o.cy8;
import o.dk3;
import o.do1;
import o.ee5;
import o.f;
import o.gu0;
import o.i22;
import o.ig0;
import o.j22;
import o.jc6;
import o.kj8;
import o.lc6;
import o.ma0;
import o.mj3;
import o.pa0;
import o.sc6;
import o.tu2;
import o.vh1;
import o.y42;
import o.yy0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public interface ImageLoader {

    /* loaded from: classes.dex */
    public static final class Builder {
        public final Context a;
        public vh1 b;
        public ig0.a c;
        public y42.d d;
        public yy0 e;
        public mj3 f;
        public sc6 g;
        public double h;
        public double i;
        public boolean j;
        public boolean k;

        public Builder(Context context) {
            cr3.f(context, "context");
            Context applicationContext = context.getApplicationContext();
            cr3.e(applicationContext, "context.applicationContext");
            this.a = applicationContext;
            this.b = vh1.n;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = new mj3(false, false, false, 7, null);
            this.g = null;
            kj8 kj8Var = kj8.a;
            this.h = kj8Var.e(applicationContext);
            this.i = kj8Var.f();
            this.j = true;
            this.k = true;
        }

        public final Builder b(Bitmap.Config config) {
            vh1 a;
            cr3.f(config, "bitmapConfig");
            a = r2.a((r26 & 1) != 0 ? r2.a : null, (r26 & 2) != 0 ? r2.b : null, (r26 & 4) != 0 ? r2.c : null, (r26 & 8) != 0 ? r2.d : config, (r26 & 16) != 0 ? r2.e : false, (r26 & 32) != 0 ? r2.f : false, (r26 & 64) != 0 ? r2.g : null, (r26 & 128) != 0 ? r2.h : null, (r26 & 256) != 0 ? r2.i : null, (r26 & 512) != 0 ? r2.j : null, (r26 & 1024) != 0 ? r2.k : null, (r26 & 2048) != 0 ? this.b.l : null);
            this.b = a;
            return this;
        }

        public final ImageLoader c() {
            sc6 sc6Var = this.g;
            if (sc6Var == null) {
                sc6Var = e();
            }
            sc6 sc6Var2 = sc6Var;
            Context context = this.a;
            vh1 vh1Var = this.b;
            ma0 a = sc6Var2.a();
            ig0.a aVar = this.c;
            if (aVar == null) {
                aVar = d();
            }
            ig0.a aVar2 = aVar;
            y42.d dVar = this.d;
            if (dVar == null) {
                dVar = y42.d.b;
            }
            y42.d dVar2 = dVar;
            yy0 yy0Var = this.e;
            if (yy0Var == null) {
                yy0Var = new yy0();
            }
            return new RealImageLoader(context, vh1Var, a, sc6Var2, aVar2, dVar2, yy0Var, this.f, null);
        }

        public final ig0.a d() {
            return f.l(new tu2() { // from class: coil.ImageLoader$Builder$buildDefaultCallFactory$1
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final ig0.a invoke() {
                    Context context;
                    ee5.a aVar = new ee5.a();
                    context = ImageLoader.Builder.this.a;
                    ee5 c = aVar.d(gu0.a(context)).c();
                    cr3.e(c, "Builder()\n                .cache(CoilUtils.createDefaultCache(applicationContext))\n                .build()");
                    return c;
                }
            });
        }

        public final sc6 e() {
            double d;
            ma0 jc6Var;
            cy8 cy8Var;
            pa0 pa0Var;
            long b = kj8.a.b(this.a, this.h);
            if (this.j) {
                d = this.i;
            } else {
                d = 0.0d;
            }
            int i = (int) (d * b);
            int i2 = (int) (b - i);
            if (i == 0) {
                jc6Var = new i22();
            } else {
                jc6Var = new jc6(i, null, null, null, 6, null);
            }
            if (this.k) {
                cy8Var = new bd6(null);
            } else {
                cy8Var = c32.a;
            }
            if (this.j) {
                pa0Var = new lc6(cy8Var, jc6Var, null);
            } else {
                pa0Var = j22.a;
            }
            return new sc6(ar7.a.a(cy8Var, pa0Var, i2, null), cy8Var, pa0Var, jc6Var);
        }

        public final Builder f(yy0 yy0Var) {
            cr3.f(yy0Var, "registry");
            this.e = yy0Var;
            return this;
        }
    }

    Object a(dk3 dk3Var, Continuation continuation);

    do1 b(dk3 dk3Var);
}
