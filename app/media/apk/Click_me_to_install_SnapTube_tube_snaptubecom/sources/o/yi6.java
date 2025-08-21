package o;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import androidx.core.view.ViewCompat;
import coil.request.CachePolicy;
import coil.request.NullRequestDataException;
import coil.size.Size;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.ui.AdActivity;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes.dex */
public final class yi6 {
    public static final a b = new a(null);
    public static final Bitmap.Config[] c;
    public final l13 a = l13.a.a();

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        Bitmap.Config[] configArr;
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT >= 26) {
            config = Bitmap.Config.RGBA_F16;
            configArr = new Bitmap.Config[]{Bitmap.Config.ARGB_8888, config};
        } else {
            configArr = new Bitmap.Config[]{Bitmap.Config.ARGB_8888};
        }
        c = configArr;
    }

    public yi6(hb4 hb4Var) {
    }

    public final k42 a(dk3 dk3Var, Throwable th) {
        Drawable s;
        cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(th, "throwable");
        if (th instanceof NullRequestDataException) {
            s = dk3Var.t();
        } else {
            s = dk3Var.s();
        }
        return new k42(s, dk3Var, th);
    }

    public final boolean b(dk3 dk3Var, Bitmap.Config config) {
        cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(config, "requestedConfig");
        if (!b.d(config)) {
            return true;
        }
        if (!dk3Var.h()) {
            return false;
        }
        zw7 I = dk3Var.I();
        if (I instanceof nu8) {
            View view = ((nu8) I).getView();
            if (ViewCompat.isAttachedToWindow(view) && !view.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    public final boolean c(dk3 dk3Var, Size size) {
        if (b(dk3Var, dk3Var.j()) && this.a.a(size, null)) {
            return true;
        }
        return false;
    }

    public final boolean d(dk3 dk3Var) {
        if (!dk3Var.J().isEmpty() && !ArraysKt___ArraysKt.s(c, dk3Var.j())) {
            return false;
        }
        return true;
    }

    public final rj5 e(dk3 dk3Var, Size size, boolean z) {
        Bitmap.Config config;
        CachePolicy cachePolicy;
        boolean z2;
        cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(size, Format.Fields.SIZE);
        if (d(dk3Var) && c(dk3Var, size)) {
            config = dk3Var.j();
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap.Config config2 = config;
        if (z) {
            cachePolicy = dk3Var.A();
        } else {
            cachePolicy = CachePolicy.DISABLED;
        }
        CachePolicy cachePolicy2 = cachePolicy;
        if (dk3Var.i() && dk3Var.J().isEmpty() && config2 != Bitmap.Config.ALPHA_8) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new rj5(dk3Var.l(), config2, dk3Var.k(), dk3Var.G(), k.b(dk3Var), z2, dk3Var.F(), dk3Var.v(), dk3Var.B(), dk3Var.z(), dk3Var.q(), cachePolicy2);
    }
}
