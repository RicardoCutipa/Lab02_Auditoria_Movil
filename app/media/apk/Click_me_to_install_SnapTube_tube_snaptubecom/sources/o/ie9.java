package o;

import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.a;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes2.dex */
public abstract class ie9 {
    public static final int a = jk1.b(GlobalConfig.getAppContext(), 47);
    public static final int b = jk1.b(GlobalConfig.getAppContext(), 50);

    public static final float d(x xVar, float f) {
        return tb6.b(xVar.b(), f);
    }

    public static final float e(x xVar, float f) {
        if (xVar.b() > 0.1f && xVar.b() != f) {
            return tb6.b(xVar.b(), f);
        }
        return 0.0f;
    }

    public static final void f(ShapeableImageView shapeableImageView, float f) {
        x51 r = shapeableImageView.getShapeAppearanceModel().r();
        cr3.d(r, "null cannot be cast to non-null type com.google.android.material.shape.AbsoluteCornerSize");
        ((x) r).b();
        a.b v = shapeableImageView.getShapeAppearanceModel().v();
        x51 t = shapeableImageView.getShapeAppearanceModel().t();
        cr3.d(t, "null cannot be cast to non-null type com.google.android.material.shape.AbsoluteCornerSize");
        a.b I = v.I(e((x) t, f));
        x51 r2 = shapeableImageView.getShapeAppearanceModel().r();
        cr3.d(r2, "null cannot be cast to non-null type com.google.android.material.shape.AbsoluteCornerSize");
        a.b E = I.E(e((x) r2, f));
        x51 j = shapeableImageView.getShapeAppearanceModel().j();
        cr3.d(j, "null cannot be cast to non-null type com.google.android.material.shape.AbsoluteCornerSize");
        a.b v2 = E.v(e((x) j, f));
        x51 l = shapeableImageView.getShapeAppearanceModel().l();
        cr3.d(l, "null cannot be cast to non-null type com.google.android.material.shape.AbsoluteCornerSize");
        com.google.android.material.shape.a m = v2.z(e((x) l, f)).m();
        cr3.e(m, "shapeAppearanceModel.toB…tDpFloat))\n      .build()");
        shapeableImageView.setShapeAppearanceModel(m);
    }

    public static final void g(ShapeableImageView shapeableImageView, float f) {
        x51 r = shapeableImageView.getShapeAppearanceModel().r();
        cr3.d(r, "null cannot be cast to non-null type com.google.android.material.shape.AbsoluteCornerSize");
        ((x) r).b();
        a.b v = shapeableImageView.getShapeAppearanceModel().v();
        x51 t = shapeableImageView.getShapeAppearanceModel().t();
        cr3.d(t, "null cannot be cast to non-null type com.google.android.material.shape.AbsoluteCornerSize");
        a.b I = v.I(d((x) t, f));
        x51 r2 = shapeableImageView.getShapeAppearanceModel().r();
        cr3.d(r2, "null cannot be cast to non-null type com.google.android.material.shape.AbsoluteCornerSize");
        a.b E = I.E(d((x) r2, f));
        x51 j = shapeableImageView.getShapeAppearanceModel().j();
        cr3.d(j, "null cannot be cast to non-null type com.google.android.material.shape.AbsoluteCornerSize");
        a.b v2 = E.v(d((x) j, f));
        x51 l = shapeableImageView.getShapeAppearanceModel().l();
        cr3.d(l, "null cannot be cast to non-null type com.google.android.material.shape.AbsoluteCornerSize");
        com.google.android.material.shape.a m = v2.z(d((x) l, f)).m();
        cr3.e(m, "shapeAppearanceModel.toB…(dpFloat))\n      .build()");
        shapeableImageView.setShapeAppearanceModel(m);
    }
}
