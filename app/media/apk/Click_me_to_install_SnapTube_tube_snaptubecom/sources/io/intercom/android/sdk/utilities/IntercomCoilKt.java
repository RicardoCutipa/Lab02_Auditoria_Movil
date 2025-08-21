package io.intercom.android.sdk.utilities;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import coil.ImageLoader;
import coil.ImageLoaders;
import coil.decode.ImageDecoderDecoder;
import kotlin.Metadata;
import o.cr3;
import o.dd8;
import o.dk3;
import o.hx2;
import o.yy0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroid/content/Context;", "context", "Lo/dk3;", "imageRequest", "Lo/dd8;", "loadIntercomImage", "(Landroid/content/Context;Lo/dk3;)V", "Landroid/graphics/drawable/Drawable;", "loadIntercomImageBlocking", "(Landroid/content/Context;Lo/dk3;)Landroid/graphics/drawable/Drawable;", "Landroid/widget/ImageView;", "imageView", "clearIntercomImage", "(Landroid/widget/ImageView;)V", "cleanUp", "()V", "Lcoil/ImageLoader;", "getImageLoader", "(Landroid/content/Context;)Lcoil/ImageLoader;", "imageLoader", "Lcoil/ImageLoader;", "intercom-sdk-base_release"}, k = 2, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class IntercomCoilKt {
    @Nullable
    private static ImageLoader imageLoader;

    public static final void cleanUp() {
    }

    public static final void clearIntercomImage(@NotNull ImageView imageView) {
        cr3.f(imageView, "imageView");
        Context context = imageView.getContext();
        cr3.e(context, "imageView.context");
        dk3 a = new dk3.a(context).d(null).a();
        Context context2 = imageView.getContext();
        cr3.e(context2, "imageView.context");
        getImageLoader(context2).b(a);
    }

    private static final ImageLoader getImageLoader(Context context) {
        if (imageLoader == null) {
            ImageLoader.Builder b = new ImageLoader.Builder(context).b(Bitmap.Config.ARGB_8888);
            yy0.a aVar = new yy0.a();
            if (Build.VERSION.SDK_INT >= 28) {
                aVar.a(new ImageDecoderDecoder(context));
            } else {
                aVar.a(new hx2(false, 1, null));
            }
            dd8 dd8Var = dd8.a;
            imageLoader = b.f(aVar.d()).c();
        }
        ImageLoader imageLoader2 = imageLoader;
        cr3.c(imageLoader2);
        return imageLoader2;
    }

    public static final void loadIntercomImage(@NotNull Context context, @NotNull dk3 dk3Var) {
        cr3.f(context, "context");
        cr3.f(dk3Var, "imageRequest");
        getImageLoader(context).b(dk3Var);
    }

    @Nullable
    public static final Drawable loadIntercomImageBlocking(@NotNull Context context, @NotNull dk3 dk3Var) {
        cr3.f(context, "context");
        cr3.f(dk3Var, "imageRequest");
        return ImageLoaders.a(getImageLoader(context), dk3Var).a();
    }
}
