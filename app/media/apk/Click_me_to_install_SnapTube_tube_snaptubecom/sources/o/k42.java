package o;

import android.graphics.drawable.Drawable;
import com.vungle.ads.internal.ui.AdActivity;
/* loaded from: classes.dex */
public final class k42 extends ek3 {
    public final Drawable a;
    public final dk3 b;
    public final Throwable c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k42(Drawable drawable, dk3 dk3Var, Throwable th) {
        super(null);
        cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(th, "throwable");
        this.a = drawable;
        this.b = dk3Var;
        this.c = th;
    }

    @Override // o.ek3
    public Drawable a() {
        return this.a;
    }

    @Override // o.ek3
    public dk3 b() {
        return this.b;
    }

    public final Throwable c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k42)) {
            return false;
        }
        k42 k42Var = (k42) obj;
        if (cr3.a(a(), k42Var.a()) && cr3.a(b(), k42Var.b()) && cr3.a(this.c, k42Var.c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        if (a() == null) {
            hashCode = 0;
        } else {
            hashCode = a().hashCode();
        }
        return (((hashCode * 31) + b().hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "ErrorResult(drawable=" + a() + ", request=" + b() + ", throwable=" + this.c + ')';
    }
}
