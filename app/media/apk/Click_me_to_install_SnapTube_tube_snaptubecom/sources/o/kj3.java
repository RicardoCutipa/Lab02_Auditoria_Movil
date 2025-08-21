package o;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public class kj3 {
    public static hi6 a(Activity activity, String str, ArrayList arrayList) {
        String e = e(str, arrayList);
        if (e == null) {
            return null;
        }
        return com.bumptech.glide.a.t(activity).d().B0(a(activity, e, arrayList)).Q0(e);
    }

    public static hi6 b(Context context, String str, ArrayList arrayList) {
        String e = e(str, arrayList);
        if (e == null) {
            return null;
        }
        return com.bumptech.glide.a.v(context).c().B0(b(context, e, arrayList)).Q0(e);
    }

    public static hi6 c(ImageView imageView, String str, ArrayList arrayList) {
        String e = e(str, arrayList);
        if (e == null) {
            return null;
        }
        return com.bumptech.glide.a.w(imageView).y(e).B0(c(imageView, e, arrayList));
    }

    public static void d(ImageView imageView, String str, xi6 xi6Var, g88 g88Var, si6 si6Var) {
        if (!TextUtils.isEmpty(str) && str.trim().length() != 0 && imageView != null) {
            ProductionEnv.d("ImageLoader", "doLoadImage: url=" + str);
            hi6 g = g(imageView, str, xi6Var);
            if (g == null) {
                return;
            }
            if (si6Var != null) {
                g.v0(si6Var);
            }
            if (g88Var != null) {
                g.Y0(g88Var);
            }
            g.H0(imageView);
        }
    }

    public static String e(String str, ArrayList arrayList) {
        if (!hb9.s(str)) {
            return null;
        }
        String concat = "/".concat(StringsKt__StringsKt.P0(str, "/", str));
        ProductionEnv.d("ImageLoader", "buildErrorRequestChains: suffix=" + concat);
        if (!arrayList.contains(concat)) {
            return null;
        }
        arrayList.remove(concat);
        if (arrayList.isEmpty()) {
            return null;
        }
        String concat2 = StringsKt__StringsKt.S0(str, concat, str).concat((String) arrayList.get(0));
        ProductionEnv.d("ImageLoader", "buildErrorRequestChains: url=" + concat2);
        return concat2;
    }

    public static ArrayList f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("/maxresdefault.jpg");
        arrayList.add("/sddefault.jpg");
        arrayList.add("/hqdefault.jpg");
        arrayList.add("/mqdefault.jpg");
        arrayList.add("/default.jpg");
        return arrayList;
    }

    public static hi6 g(ImageView imageView, String str, xi6 xi6Var) {
        if (imageView != null && str != null) {
            hi6 y = com.bumptech.glide.a.w(imageView).y(str);
            if (xi6Var != null) {
                y.a(xi6Var);
            }
            return y.B0(c(imageView, str, f()));
        }
        return null;
    }

    public static Bitmap h(Context context, String str) {
        return (Bitmap) ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.v(context).c().o0(true)).Q0(str).c0(200)).c()).B0(b(context, str, f())).V0().get();
    }

    public static ax7 i(Context context, String str, si6 si6Var, xi6 xi6Var, ax7 ax7Var) {
        hi6 Q0 = com.bumptech.glide.a.v(context).c().Q0(str);
        if (si6Var != null) {
            Q0.v0(si6Var);
        }
        if (xi6Var != null) {
            Q0.a(xi6Var);
        }
        return Q0.B0(b(context, str, f())).E0(ax7Var);
    }

    public static void j(Activity activity, String str, ub7 ub7Var) {
        ((hi6) com.bumptech.glide.a.t(activity).y(str).c()).B0(a(activity, str, f())).E0(ub7Var);
    }

    public static void k(ImageView imageView, String str, xi6 xi6Var, g88 g88Var, si6 si6Var) {
        d(imageView, str, xi6Var, g88Var, si6Var);
    }

    public static ax7 l(Context context, String str) {
        return com.bumptech.glide.a.v(context).c().Q0(str).B0(b(context, str, f())).T0();
    }
}
