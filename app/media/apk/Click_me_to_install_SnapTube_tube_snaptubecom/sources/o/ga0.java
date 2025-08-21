package o;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import coil.decode.DataSource;
import coil.size.Size;
import kotlin.coroutines.Continuation;
import o.vg2;
/* loaded from: classes.dex */
public final class ga0 implements vg2 {
    @Override // o.vg2
    /* renamed from: d */
    public Object b(ma0 ma0Var, Bitmap bitmap, Size size, rj5 rj5Var, Continuation continuation) {
        Resources resources = rj5Var.e().getResources();
        cr3.e(resources, "context.resources");
        return new vw1(new BitmapDrawable(resources, bitmap), false, DataSource.MEMORY);
    }

    @Override // o.vg2
    /* renamed from: e */
    public boolean a(Bitmap bitmap) {
        return vg2.a.a(this, bitmap);
    }

    @Override // o.vg2
    /* renamed from: f */
    public String c(Bitmap bitmap) {
        cr3.f(bitmap, "data");
        return null;
    }
}
