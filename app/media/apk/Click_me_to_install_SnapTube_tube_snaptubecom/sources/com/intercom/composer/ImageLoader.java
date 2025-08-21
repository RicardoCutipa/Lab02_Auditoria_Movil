package com.intercom.composer;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.intercom.input.gallery.GalleryImage;
/* loaded from: classes2.dex */
public interface ImageLoader {
    void clear(ImageView imageView);

    @Nullable
    Bitmap getBitmapFromView(ImageView imageView);

    void loadImageIntoView(GalleryImage galleryImage, ImageView imageView);
}
