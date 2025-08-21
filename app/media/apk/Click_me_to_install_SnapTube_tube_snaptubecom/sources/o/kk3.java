package o;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class kk3 {
    public mu8 a(ImageView imageView, Class cls) {
        if (Bitmap.class.equals(cls)) {
            return new ka0(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new qw1(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
