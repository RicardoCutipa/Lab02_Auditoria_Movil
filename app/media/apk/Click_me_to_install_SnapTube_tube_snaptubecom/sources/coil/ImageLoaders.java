package coil;

import com.vungle.ads.internal.ui.AdActivity;
import o.cr3;
import o.dk3;
import o.ek3;
import o.yd0;
/* loaded from: classes.dex */
public abstract class ImageLoaders {
    public static final ek3 a(ImageLoader imageLoader, dk3 dk3Var) {
        Object b;
        cr3.f(imageLoader, "<this>");
        cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        b = yd0.b(null, new ImageLoaders$executeBlocking$1(imageLoader, dk3Var, null), 1, null);
        return (ek3) b;
    }
}
