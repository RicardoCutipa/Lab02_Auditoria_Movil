package o;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Looper;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import coil.base.R$id;
import coil.decode.DataSource;
import coil.size.Scale;
import java.io.Closeable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import o.b23;
import o.ek3;
import o.ig0;
/* loaded from: classes.dex */
public abstract class f {
    public static final b23 a = new b23.a().f();

    /* loaded from: classes.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[DataSource.values().length];
            iArr[DataSource.MEMORY_CACHE.ordinal()] = 1;
            iArr[DataSource.MEMORY.ordinal()] = 2;
            iArr[DataSource.DISK.ordinal()] = 3;
            iArr[DataSource.NETWORK.ordinal()] = 4;
            a = iArr;
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 1;
            iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
            iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
            b = iArr2;
        }
    }

    public static final void b(Closeable closeable) {
        cr3.f(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final String c(Uri uri) {
        cr3.f(uri, "<this>");
        List<String> pathSegments = uri.getPathSegments();
        cr3.e(pathSegments, "pathSegments");
        return (String) CollectionsKt___CollectionsKt.a0(pathSegments);
    }

    public static final int d(Drawable drawable) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        cr3.f(drawable, "<this>");
        Integer num = null;
        if (drawable instanceof BitmapDrawable) {
            bitmapDrawable = (BitmapDrawable) drawable;
        } else {
            bitmapDrawable = null;
        }
        if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            num = Integer.valueOf(bitmap.getHeight());
        }
        if (num == null) {
            return drawable.getIntrinsicHeight();
        }
        return num.intValue();
    }

    public static final String e(MimeTypeMap mimeTypeMap, String str) {
        cr3.f(mimeTypeMap, "<this>");
        if (str == null || wq7.A(str)) {
            return null;
        }
        return mimeTypeMap.getMimeTypeFromExtension(StringsKt__StringsKt.O0(StringsKt__StringsKt.Q0(StringsKt__StringsKt.X0(StringsKt__StringsKt.X0(str, '#', null, 2, null), '?', null, 2, null), '/', null, 2, null), '.', ""));
    }

    public static final int f(Configuration configuration) {
        cr3.f(configuration, "<this>");
        return configuration.uiMode & 48;
    }

    public static final pu8 g(View view) {
        pu8 pu8Var;
        cr3.f(view, "<this>");
        int i = R$id.coil_request_manager;
        Object tag = view.getTag(i);
        pu8 pu8Var2 = null;
        if (tag instanceof pu8) {
            pu8Var = (pu8) tag;
        } else {
            pu8Var = null;
        }
        if (pu8Var == null) {
            synchronized (view) {
                try {
                    Object tag2 = view.getTag(i);
                    if (tag2 instanceof pu8) {
                        pu8Var2 = (pu8) tag2;
                    }
                    if (pu8Var2 == null) {
                        pu8Var = new pu8();
                        view.addOnAttachStateChangeListener(pu8Var);
                        view.setTag(i, pu8Var);
                    } else {
                        pu8Var = pu8Var2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return pu8Var;
    }

    public static final Scale h(ImageView imageView) {
        int i;
        cr3.f(imageView, "<this>");
        ImageView.ScaleType scaleType = imageView.getScaleType();
        if (scaleType == null) {
            i = -1;
        } else {
            i = a.b[scaleType.ordinal()];
        }
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            return Scale.FILL;
        }
        return Scale.FIT;
    }

    public static final int i(Drawable drawable) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        cr3.f(drawable, "<this>");
        Integer num = null;
        if (drawable instanceof BitmapDrawable) {
            bitmapDrawable = (BitmapDrawable) drawable;
        } else {
            bitmapDrawable = null;
        }
        if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            num = Integer.valueOf(bitmap.getWidth());
        }
        if (num == null) {
            return drawable.getIntrinsicWidth();
        }
        return num.intValue();
    }

    public static final boolean j() {
        return cr3.a(Looper.myLooper(), Looper.getMainLooper());
    }

    public static final boolean k(Drawable drawable) {
        cr3.f(drawable, "<this>");
        if (!(drawable instanceof gl8) && !(drawable instanceof VectorDrawable)) {
            return false;
        }
        return true;
    }

    public static final ig0.a l(tu2 tu2Var) {
        cr3.f(tu2Var, "initializer");
        final i14 b = kotlin.b.b(tu2Var);
        return new ig0.a() { // from class: o.e
            @Override // o.ig0.a
            public final ig0 a(di6 di6Var) {
                ig0 m;
                m = f.m(i14.this, di6Var);
                return m;
            }
        };
    }

    public static final ig0 m(i14 i14Var, di6 di6Var) {
        cr3.f(i14Var, "$lazy");
        return ((ig0.a) i14Var.getValue()).a(di6Var);
    }

    public static final b23 n(b23 b23Var) {
        if (b23Var == null) {
            return a;
        }
        return b23Var;
    }

    public static final wl5 o(wl5 wl5Var) {
        if (wl5Var == null) {
            return wl5.c;
        }
        return wl5Var;
    }

    public static final void p(cx7 cx7Var, ek3.a aVar) {
        nu8 nu8Var;
        cr3.f(cx7Var, "<this>");
        zw7 d = cx7Var.d();
        View view = null;
        if (d instanceof nu8) {
            nu8Var = (nu8) d;
        } else {
            nu8Var = null;
        }
        if (nu8Var != null) {
            view = nu8Var.getView();
        }
        if (view != null) {
            g(view).e(aVar);
        }
    }
}
