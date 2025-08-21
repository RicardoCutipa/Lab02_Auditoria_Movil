package io.intercom.android.sdk.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.imageloader.WallpaperLoader;
import io.intercom.android.sdk.utilities.BitmapUtilsKt;
import io.intercom.android.sdk.utilities.IntercomCoilKt;
import java.io.IOException;
import o.dd8;
import o.dk3;
import o.vu2;
/* loaded from: classes5.dex */
public class WallpaperLoader {
    private final Provider<AppConfig> appConfigProvider;

    public WallpaperLoader(Provider<AppConfig> provider) {
        this.appConfigProvider = provider;
    }

    public static WallpaperLoader create(Context context, Provider<AppConfig> provider) {
        return new WallpaperLoader(provider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ dd8 lambda$loadWallpaperInto$0(Drawable drawable) {
        return dd8.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ dd8 lambda$loadWallpaperInto$1(Drawable drawable) {
        return dd8.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ dd8 lambda$loadWallpaperInto$2(ImageView imageView, Drawable drawable) {
        Bitmap drawableToBitmap = BitmapUtilsKt.drawableToBitmap(drawable, 1, 1);
        drawableToBitmap.setDensity(160);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(imageView.getContext().getResources(), drawableToBitmap);
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        bitmapDrawable.setTileModeXY(tileMode, tileMode);
        imageView.setBackground(bitmapDrawable);
        return dd8.a;
    }

    public void close() throws IOException {
        IntercomCoilKt.cleanUp();
    }

    public void loadWallpaperInto(final ImageView imageView) {
        String wallpaper = this.appConfigProvider.get().getWallpaper();
        if (TextUtils.isEmpty(wallpaper)) {
            return;
        }
        IntercomCoilKt.loadIntercomImage(imageView.getContext(), new dk3.a(imageView.getContext()).d(wallpaper).w(new vu2() { // from class: o.kx8
            @Override // o.vu2
            public final Object invoke(Object obj) {
                dd8 lambda$loadWallpaperInto$0;
                lambda$loadWallpaperInto$0 = WallpaperLoader.lambda$loadWallpaperInto$0((Drawable) obj);
                return lambda$loadWallpaperInto$0;
            }
        }, new vu2() { // from class: o.lx8
            @Override // o.vu2
            public final Object invoke(Object obj) {
                dd8 lambda$loadWallpaperInto$1;
                lambda$loadWallpaperInto$1 = WallpaperLoader.lambda$loadWallpaperInto$1((Drawable) obj);
                return lambda$loadWallpaperInto$1;
            }
        }, new vu2() { // from class: o.mx8
            @Override // o.vu2
            public final Object invoke(Object obj) {
                dd8 lambda$loadWallpaperInto$2;
                lambda$loadWallpaperInto$2 = WallpaperLoader.lambda$loadWallpaperInto$2(imageView, (Drawable) obj);
                return lambda$loadWallpaperInto$2;
            }
        }).a());
    }
}
