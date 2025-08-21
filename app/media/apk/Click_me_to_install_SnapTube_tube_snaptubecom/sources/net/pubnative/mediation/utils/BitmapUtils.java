package net.pubnative.mediation.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import o.ib8;
/* loaded from: classes5.dex */
public class BitmapUtils {
    @Nullable
    public static Drawable copyDrawable(ImageView imageView) {
        Resources resources;
        Bitmap copyDrawbleToBitmap;
        if (imageView == null) {
            return null;
        }
        Context context = imageView.getContext();
        if (context == null) {
            resources = null;
        } else {
            resources = context.getResources();
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable == null || (copyDrawbleToBitmap = copyDrawbleToBitmap(context, drawable)) == null || copyDrawbleToBitmap.isRecycled()) {
            return null;
        }
        if (resources == null) {
            return new BitmapDrawable(copyDrawbleToBitmap);
        }
        return new BitmapDrawable(resources, copyDrawbleToBitmap);
    }

    @Nullable
    public static Bitmap copyDrawbleToBitmap(Context context, Drawable drawable) {
        try {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int d = ib8.d(context);
            int c = ib8.c(context);
            if (d > c) {
                d = c;
            }
            if (intrinsicWidth > d) {
                intrinsicHeight = (int) (((intrinsicHeight * d) * 1.0f) / intrinsicWidth);
                intrinsicWidth = d;
            }
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }
}
