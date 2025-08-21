package o;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.dayuwuxian.clean.guide.SettingsGuide;
import com.google.android.material.imageview.ShapeableImageView;
import com.wandoujia.base.R$bool;
import java.util.Arrays;
/* loaded from: classes2.dex */
public abstract class r92 {
    public static volatile int a = -1;
    public static float b;
    public static float c;
    public static boolean d;

    public static final boolean a(ViewPager2 viewPager2, MotionEvent motionEvent, int i) {
        Integer num;
        cr3.f(viewPager2, "<this>");
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0) {
            viewPager2.getParent().requestDisallowInterceptTouchEvent(true);
            b = motionEvent.getX();
            if (!viewPager2.f()) {
                viewPager2.a();
            }
        } else if (num != null && num.intValue() == 2) {
            float x = motionEvent.getX();
            float f = c;
            if (f <= 0.0f) {
                f = b;
            }
            float f2 = (x - f) * i;
            if (Math.abs(f2) > 20.0f) {
                if (!d && viewPager2.d(f2)) {
                    c = x;
                    b = 0.0f;
                    viewPager2.b();
                }
                d = true;
            }
            if (!viewPager2.f()) {
                d = false;
                c = 0.0f;
                viewPager2.a();
            }
            b = x;
            return true;
        } else if ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 1)) {
            viewPager2.getParent().requestDisallowInterceptTouchEvent(false);
            d = false;
            viewPager2.b();
            b = 0.0f;
        }
        return true;
    }

    public static /* synthetic */ boolean b(ViewPager2 viewPager2, MotionEvent motionEvent, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        return a(viewPager2, motionEvent, i);
    }

    public static final float c(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    public static final int d(Context context) {
        cr3.f(context, "<this>");
        return wv6.h(context);
    }

    public static final boolean e(Context context) {
        cr3.f(context, "<this>");
        if (a == -1) {
            a = context.getResources().getBoolean(R$bool.is_right_to_left) ? 1 : 0;
        }
        if (a == 1) {
            return true;
        }
        return false;
    }

    public static final void f(ShapeableImageView shapeableImageView) {
        cr3.f(shapeableImageView, "<this>");
        com.google.android.material.shape.a m = shapeableImageView.getShapeAppearanceModel().v().I(c(0.0f)).z(c(0.0f)).E(c(0.0f)).v(c(0.0f)).m();
        cr3.e(m, "shapeAppearanceModel.toB…ize(0.0F.dp)\n    .build()");
        shapeableImageView.setShapeAppearanceModel(m);
    }

    public static final void g(Fragment fragment) {
        cr3.f(fragment, "<this>");
        try {
            fr0.a.m(fragment, 1002);
            SettingsGuide.a aVar = SettingsGuide.a;
            nf3 b2 = ir0.b("all_data_auth_sys_float_windows_system_guide_popup");
            cr3.e(b2, "getCleanReporter(CleanRe…DATA_ACCESS_GUIDE_DIALOG)");
            aVar.i(fragment, sh6.a(b2));
        } catch (ActivityNotFoundException unused) {
        }
    }

    public static final void h(ViewPager2 viewPager2, int i, boolean z) {
        cr3.f(viewPager2, "<this>");
        if (!viewPager2.f()) {
            viewPager2.setCurrentItem(i, z);
        }
    }

    public static final void i(ShapeableImageView shapeableImageView) {
        com.google.android.material.shape.a m;
        cr3.f(shapeableImageView, "<this>");
        if (ib8.h(shapeableImageView)) {
            m = shapeableImageView.getShapeAppearanceModel().v().E(c(8.0f)).v(c(8.0f)).m();
        } else {
            m = shapeableImageView.getShapeAppearanceModel().v().I(c(8.0f)).z(c(8.0f)).m();
        }
        cr3.e(m, "if (UIUtil.isRTL(this)) …0F.dp)\n      .build()\n  }");
        shapeableImageView.setShapeAppearanceModel(m);
    }

    public static final void j(ShapeableImageView shapeableImageView) {
        com.google.android.material.shape.a m;
        cr3.f(shapeableImageView, "<this>");
        if (ib8.h(shapeableImageView)) {
            m = shapeableImageView.getShapeAppearanceModel().v().I(c(8.0f)).z(c(8.0f)).m();
        } else {
            m = shapeableImageView.getShapeAppearanceModel().v().E(c(8.0f)).v(c(8.0f)).m();
        }
        cr3.e(m, "if (UIUtil.isRTL(this)) …0F.dp)\n      .build()\n  }");
        shapeableImageView.setShapeAppearanceModel(m);
    }

    public static final void k(ShapeableImageView shapeableImageView, float f) {
        cr3.f(shapeableImageView, "<this>");
        com.google.android.material.shape.a m = shapeableImageView.getShapeAppearanceModel().v().I(c(f)).E(c(f)).m();
        cr3.e(m, "shapeAppearanceModel.toB…pFloat.dp)\n      .build()");
        shapeableImageView.setShapeAppearanceModel(m);
    }

    public static final void l(Rect rect) {
        cr3.f(rect, "<this>");
        int i = rect.left;
        int i2 = rect.right;
        int i3 = i ^ i2;
        int i4 = i2 ^ i3;
        rect.right = i4;
        rect.left = i3 ^ i4;
    }

    public static final String m(int i) {
        zp7 zp7Var = zp7.a;
        String format = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        cr3.e(format, "format(...)");
        return format;
    }

    public static final String n(long j) {
        zp7 zp7Var = zp7.a;
        String format = String.format("%d", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
        cr3.e(format, "format(...)");
        return format;
    }
}
