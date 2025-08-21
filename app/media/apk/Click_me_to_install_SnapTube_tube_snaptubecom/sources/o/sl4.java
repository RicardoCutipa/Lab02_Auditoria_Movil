package o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import androidx.core.content.ContextCompat;
import com.snaptube.imageloader.media.MediaFirstFrameModel;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes4.dex */
public abstract class sl4 {
    public static final int a = GlobalConfig.getAppContext().getResources().getDimensionPixelSize(R.dimen.media_cover_size_big);
    public static final int b = GlobalConfig.getAppContext().getResources().getDimensionPixelSize(R.dimen.media_cover_size_middle);
    public static final int c = GlobalConfig.getAppContext().getResources().getDimensionPixelSize(R.dimen.media_cover_size_small);

    public static final String a(String str) {
        if (!Config.n3()) {
            return str;
        }
        if (str != null && wq7.w(str, "sddefault.jpg", false, 2, null)) {
            return wq7.G(str, "sddefault.jpg", "mqdefault.jpg", false, 4, null);
        }
        if (str != null && wq7.w(str, "hqdefault.jpg", false, 2, null)) {
            return wq7.G(str, "hqdefault.jpg", "mqdefault.jpg", false, 4, null);
        }
        return str;
    }

    public static final Drawable b(Context context) {
        cr3.f(context, "context");
        return c(context, R.drawable.bg_files_default_music_cover, R.drawable.ic_music);
    }

    public static final Drawable c(Context context, int i, int i2) {
        LayerDrawable layerDrawable;
        cr3.f(context, "context");
        Drawable b2 = ln.b(context, i2);
        GradientDrawable gradientDrawable = null;
        if (b2 != null) {
            hw1.n(b2, ContextCompat.getColor(context, R.color.files_default_icon_color));
        } else {
            b2 = null;
        }
        Drawable b3 = ln.b(context, i);
        if (b3 instanceof LayerDrawable) {
            layerDrawable = (LayerDrawable) b3;
        } else {
            layerDrawable = null;
        }
        if (layerDrawable == null) {
            return null;
        }
        if (layerDrawable.getNumberOfLayers() > 1) {
            Drawable drawable = layerDrawable.getDrawable(1);
            if (drawable instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) drawable;
            }
            if (gradientDrawable != null) {
                gradientDrawable.setAlpha(128);
            }
            layerDrawable.setDrawableByLayerId(R.id.layer_icon, b2);
        }
        return layerDrawable;
    }

    public static final Drawable d(Context context) {
        cr3.f(context, "context");
        return c(context, R.drawable.bg_files_default_image_cover, R.drawable.ic_image);
    }

    public static final int e() {
        return a;
    }

    public static final int f() {
        return b;
    }

    public static final int g() {
        return c;
    }

    public static final Drawable h(Context context) {
        cr3.f(context, "context");
        return c(context, R.drawable.bg_files_default_other_cover, R.drawable.ic_more_horizontal);
    }

    public static final Drawable i(Context context) {
        cr3.f(context, "context");
        return c(context, R.drawable.bg_files_default_video_cover, R.drawable.ic_video);
    }

    public static final hi6 j(ti6 ti6Var, Context context, String str, String str2, boolean z) {
        hi6 y;
        cr3.f(ti6Var, "<this>");
        cr3.f(context, "context");
        if (str != null && str.length() != 0) {
            cr3.c(str);
            y = ti6Var.x(new MediaFirstFrameModel(1, str));
        } else if (str2 != null && str2.length() != 0) {
            y = ti6Var.y(a(str2));
        } else {
            y = ti6Var.y(str2);
        }
        Drawable b2 = b(context);
        if (z) {
            y.f0(b2);
        }
        y.n(b2);
        cr3.e(y, "when {\n  filePath.isNull… }\n  error(placeHolder)\n}");
        return y;
    }

    public static /* synthetic */ hi6 k(ti6 ti6Var, Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z = true;
        }
        return j(ti6Var, context, str, str2, z);
    }

    public static final hi6 l(ti6 ti6Var, Context context, String str, boolean z) {
        cr3.f(ti6Var, "<this>");
        cr3.f(context, "context");
        return j(ti6Var, context, null, str, z);
    }

    public static /* synthetic */ hi6 m(ti6 ti6Var, Context context, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return l(ti6Var, context, str, z);
    }

    public static final hi6 n(ti6 ti6Var, Context context, String str, boolean z) {
        cr3.f(ti6Var, "<this>");
        cr3.f(context, "context");
        hi6 y = ti6Var.y(str);
        Drawable d = d(context);
        if (z) {
            y.f0(d);
        }
        y.n(d);
        cr3.e(y, "load(thumbnailUrl).apply… }\n  error(placeHolder)\n}");
        return y;
    }

    public static final hi6 o(ti6 ti6Var, Context context, int i, String str, String str2, boolean z, boolean z2) {
        cr3.f(ti6Var, "<this>");
        cr3.f(context, "context");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return q(ti6Var, context);
                }
                if (z2) {
                    str2 = null;
                }
                return r(ti6Var, context, str, str2, z);
            }
            if (z2) {
                str = null;
            }
            return j(ti6Var, context, str, str2, z);
        }
        return n(ti6Var, context, str2, z);
    }

    public static /* synthetic */ hi6 p(ti6 ti6Var, Context context, int i, String str, String str2, boolean z, boolean z2, int i2, Object obj) {
        String str3;
        String str4;
        boolean z3;
        boolean z4;
        if ((i2 & 4) != 0) {
            str3 = null;
        } else {
            str3 = str;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i2 & 16) != 0) {
            z3 = true;
        } else {
            z3 = z;
        }
        if ((i2 & 32) != 0) {
            z4 = false;
        } else {
            z4 = z2;
        }
        return o(ti6Var, context, i, str3, str4, z3, z4);
    }

    public static final hi6 q(ti6 ti6Var, Context context) {
        cr3.f(ti6Var, "<this>");
        cr3.f(context, "context");
        hi6 t = ti6Var.t(h(context));
        cr3.e(t, "load(getOtherPlaceHolder(context))");
        return t;
    }

    public static final hi6 r(ti6 ti6Var, Context context, String str, String str2, boolean z) {
        hi6 y;
        cr3.f(ti6Var, "<this>");
        cr3.f(context, "context");
        if (str2 != null && str2.length() != 0) {
            y = ti6Var.y(a(str2));
        } else if (str != null && str.length() != 0) {
            cr3.c(str);
            y = ti6Var.x(new MediaFirstFrameModel(2, str));
        } else {
            y = ti6Var.y(str2);
        }
        Drawable i = i(context);
        if (z) {
            y.f0(i);
        }
        y.n(i);
        cr3.e(y, "when {\n  thumbnailUrl.is… }\n  error(placeHolder)\n}");
        return y;
    }
}
