package o;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.dayuwuxian.clean.R$drawable;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes2.dex */
public final class zx2 implements si6 {
    public final ImageView a;
    public final String b;

    public zx2(ImageView imageView, String str) {
        cr3.f(imageView, "targetView");
        this.a = imageView;
        this.b = str;
    }

    public static final void e(zx2 zx2Var) {
        cr3.f(zx2Var, "this$0");
        hi6 y = com.bumptech.glide.a.w(zx2Var.a).y(zx2Var.b);
        int i = R$drawable.ic_photo_failed;
        ((hi6) ((hi6) y.e0(i)).m(i)).H0(zx2Var.a);
    }

    public final boolean b(Throwable th) {
        String message;
        if (!(th instanceof IllegalArgumentException) || (message = th.getMessage()) == null || !StringsKt__StringsKt.R(message, "Unable to convert android.graphics.drawable.AnimatedImageDrawable", false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // o.si6
    public boolean c(GlideException glideException, Object obj, ax7 ax7Var, boolean z) {
        List<Throwable> list;
        if (glideException != null) {
            list = glideException.getRootCauses();
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            Throwable th = list.get(0);
            cr3.e(th, "rootCauses[0]");
            if (b(th)) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: o.yx2
                    @Override // java.lang.Runnable
                    public final void run() {
                        zx2.e(zx2.this);
                    }
                });
            }
        }
        return false;
    }

    @Override // o.si6
    /* renamed from: f */
    public boolean d(Drawable drawable, Object obj, ax7 ax7Var, DataSource dataSource, boolean z) {
        return false;
    }
}
