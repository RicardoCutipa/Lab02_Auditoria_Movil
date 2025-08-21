package o;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
/* loaded from: classes3.dex */
public abstract class ik3 {
    public static final void a(ImageView imageView, int i, int i2) {
        cr3.f(imageView, "<this>");
        if (i2 == 0) {
            imageView.setImageResource(i);
            return;
        }
        Drawable b = ln.b(imageView.getContext(), i);
        if (b != null) {
            hw1.n(b, i2);
            imageView.setImageDrawable(b);
        }
    }

    public static final void b(ImageView imageView, int i, int i2) {
        cr3.f(imageView, "<this>");
        if (i2 == 0) {
            imageView.setImageResource(i);
            return;
        }
        imageView.setImageResource(i);
        hk3.c(imageView, ln.a(imageView.getContext(), i2));
    }
}
