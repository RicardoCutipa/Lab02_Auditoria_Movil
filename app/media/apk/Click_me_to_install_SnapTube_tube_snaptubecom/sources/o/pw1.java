package o;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import coil.size.Size;
import kotlin.coroutines.Continuation;
import o.vg2;
/* loaded from: classes.dex */
public final class pw1 implements vg2 {
    public final ow1 a;

    public pw1(ow1 ow1Var) {
        cr3.f(ow1Var, "drawableDecoder");
        this.a = ow1Var;
    }

    @Override // o.vg2
    /* renamed from: d */
    public Object b(ma0 ma0Var, Drawable drawable, Size size, rj5 rj5Var, Continuation continuation) {
        boolean k = f.k(drawable);
        if (k) {
            Bitmap a = this.a.a(drawable, rj5Var.d(), size, rj5Var.k(), rj5Var.a());
            Resources resources = rj5Var.e().getResources();
            cr3.e(resources, "context.resources");
            drawable = new BitmapDrawable(resources, a);
        }
        return new vw1(drawable, k, DataSource.MEMORY);
    }

    @Override // o.vg2
    /* renamed from: e */
    public boolean a(Drawable drawable) {
        return vg2.a.a(this, drawable);
    }

    @Override // o.vg2
    /* renamed from: f */
    public String c(Drawable drawable) {
        cr3.f(drawable, "data");
        return null;
    }
}
