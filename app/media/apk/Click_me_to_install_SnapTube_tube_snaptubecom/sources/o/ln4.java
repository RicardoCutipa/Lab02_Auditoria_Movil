package o;

import android.content.Context;
import android.graphics.Bitmap;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.security.MessageDigest;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public final class ln4 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Bitmap a(Context context, String str) {
            cr3.f(context, "context");
            q60 r0 = new xi6().r0(new b());
            cr3.e(r0, "RequestOptions().transform(ScaleTransformation())");
            try {
                return (Bitmap) ((hi6) com.bumptech.glide.a.v(context).c().Q0(str).a((xi6) r0).W(true)).V0().get(200L, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                ProductionEnv.toastExceptionForDebugging(e);
                return null;
            }
        }

        public final void b(String str, Context context, y91 y91Var, xi6 xi6Var) {
            if (str == null) {
                return;
            }
            kj3.i(context, str, null, xi6Var, y91Var);
        }

        public final void c(Context context, String str, y91 y91Var) {
            cr3.f(context, "context");
            cr3.f(y91Var, "target");
            q60 r0 = new xi6().r0(new b());
            cr3.e(r0, "RequestOptions().transform(ScaleTransformation())");
            b(str, context, y91Var, (xi6) r0);
        }

        public final void d(Context context, String str, y91 y91Var) {
            cr3.f(context, "context");
            cr3.f(y91Var, "target");
            q60 d0 = new xi6().d0(128, 128);
            cr3.e(d0, "RequestOptions()\n       …ON_SIZE, LARGE_ICON_SIZE)");
            b(str, context, y91Var, (xi6) d0);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements w78 {
        public final la0 b;

        public b() {
            la0 f = com.bumptech.glide.a.c(GlobalConfig.getAppContext()).f();
            cr3.e(f, "get(GlobalConfig.getAppContext()).bitmapPool");
            this.b = f;
        }

        @Override // o.w78
        public jj6 transform(Context context, jj6 jj6Var, int i, int i2) {
            cr3.f(context, "context");
            cr3.f(jj6Var, "resource");
            Object obj = jj6Var.get();
            cr3.e(obj, "resource.get()");
            Bitmap bitmap = (Bitmap) obj;
            float min = Math.min(jk1.b(GlobalConfig.getAppContext(), 200), bitmap.getWidth()) / bitmap.getWidth();
            if (min >= 1.0f) {
                return jj6Var;
            }
            qa0 f = qa0.f(z78.f(this.b, bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min)), this.b);
            if (f != null) {
                return f;
            }
            return jj6Var;
        }

        @Override // o.yx3
        public void updateDiskCacheKey(MessageDigest messageDigest) {
            cr3.f(messageDigest, "messageDigest");
        }
    }

    public static final Bitmap a(Context context, String str) {
        return a.a(context, str);
    }

    public static final void b(Context context, String str, y91 y91Var) {
        a.c(context, str, y91Var);
    }

    public static final void c(Context context, String str, y91 y91Var) {
        a.d(context, str, y91Var);
    }
}
