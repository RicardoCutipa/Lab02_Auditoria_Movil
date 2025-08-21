package o;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import o.an1;
import o.vm1;
/* loaded from: classes.dex */
public class dn1 implements vm1 {
    public final File b;
    public final long c;
    public an1 e;
    public final ym1 d = new ym1();
    public final wq6 a = new wq6();

    public dn1(File file, long j) {
        this.b = file;
        this.c = j;
    }

    public static vm1 c(File file, long j) {
        return new dn1(file, j);
    }

    @Override // o.vm1
    public void a(yx3 yx3Var, vm1.b bVar) {
        an1 d;
        String b = this.a.b(yx3Var);
        this.d.a(b);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + b + " for for Key: " + yx3Var);
            }
            try {
                d = d();
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            if (d.y(b) != null) {
                return;
            }
            an1.c v = d.v(b);
            if (v != null) {
                try {
                    if (bVar.a(v.f(0))) {
                        v.e();
                    }
                    v.b();
                    return;
                } catch (Throwable th) {
                    v.b();
                    throw th;
                }
            }
            throw new IllegalStateException("Had two simultaneous puts for: " + b);
        } finally {
            this.d.b(b);
        }
    }

    @Override // o.vm1
    public File b(yx3 yx3Var) {
        String b = this.a.b(yx3Var);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + b + " for for Key: " + yx3Var);
        }
        try {
            an1.e y = d().y(b);
            if (y == null) {
                return null;
            }
            return y.a(0);
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    public final synchronized an1 d() {
        try {
            if (this.e == null) {
                this.e = an1.Y(this.b, 1, 1, this.c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }
}
