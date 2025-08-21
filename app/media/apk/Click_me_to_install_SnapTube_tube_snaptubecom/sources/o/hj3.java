package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.snaptube.imageloader.media.MediaFirstFrameModel;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import java.io.File;
/* loaded from: classes4.dex */
public class hj3 {
    public static final int a = (int) PhoenixApplication.y().getResources().getDimension(R.dimen.default_round_corner);

    public static Drawable a(int i) {
        return b(null, i);
    }

    public static Drawable b(View view, int i) {
        Context c;
        if (view == null) {
            c = PhoenixApplication.y();
        } else {
            c = c(view);
        }
        try {
            return ln.b(c, i);
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("AppCompatResources getDrawable fail, view = " + view + ", id = " + i, e));
            try {
                return androidx.core.content.res.a.f(c.getResources(), i, null);
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging(new RuntimeException("resource getDrawable fail, view = " + view + ", id = " + i, e2));
                return null;
            }
        }
    }

    public static Context c(View view) {
        return view.getContext().getApplicationContext();
    }

    public static Bitmap d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Uri parse = Uri.parse(str);
        if (TextUtils.isEmpty(parse.getScheme())) {
            return null;
        }
        return (Bitmap) com.bumptech.glide.a.v(PhoenixApplication.y()).c().M0(parse).V0().get();
    }

    public static void e(ImageView imageView, int i) {
        if (imageView != null && i != 0) {
            imageView.setImageResource(i);
        }
    }

    public static void f(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        lj3.b(imageView).u(str).q(imageView);
    }

    public static void g(ImageView imageView, String str, int i) {
        h(imageView, str, i, false);
    }

    public static void h(ImageView imageView, String str, int i, boolean z) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i);
            return;
        }
        ui6 w = lj3.b(imageView).u(str).w(i);
        if (z) {
            w.b();
        }
        w.q(imageView);
    }

    public static void i(ImageView imageView, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i);
            return;
        }
        com.bumptech.glide.a.w(imageView).x(new MediaFirstFrameModel(1, str)).a((xi6) new xi6().f0(b(imageView, i))).H0(imageView);
    }

    public static Bitmap j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (Bitmap) com.bumptech.glide.a.v(PhoenixApplication.y()).c().M0(Uri.fromFile(new File(str))).V0().get();
    }

    public static void k(ImageView imageView, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i);
        } else {
            lj3.a(c(imageView)).t(Uri.fromFile(new File(str))).x(b(imageView, i)).q(imageView);
        }
    }
}
