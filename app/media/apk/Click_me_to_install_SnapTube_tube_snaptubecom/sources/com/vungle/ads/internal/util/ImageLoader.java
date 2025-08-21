package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.vungle.ads.internal.util.ImageLoader;
import com.vungle.ads.internal.util.Logger;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import o.cr3;
import o.jv2;
import o.nf1;
import o.vu2;
import o.wq7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ:\u0010\u0011\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u0011\u0010\u0012JO\u0010\u0018\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t26\u0010\u0017\u001a2\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/vungle/ads/internal/util/ImageLoader;", "", "<init>", "()V", "Ljava/util/concurrent/Executor;", "ioExecutor", "Lo/dd8;", "init", "(Ljava/util/concurrent/Executor;)V", "", "uri", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "Lkotlin/ParameterName;", "name", "bitmap", "onImageLoaded", "displayImage", "(Ljava/lang/String;Lo/vu2;)V", "Lkotlin/Function2;", "", "width", "height", "onImageSizeLoaded", "getImageSize", "(Ljava/lang/String;Lo/jv2;)V", "Ljava/util/concurrent/Executor;", "Companion", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class ImageLoader {
    @NotNull
    private static final String FILE_SCHEME = "file://";
    @Nullable
    private Executor ioExecutor;
    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final String TAG = ImageLoader.class.getSimpleName();
    @NotNull
    private static final ImageLoader instance = new ImageLoader();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0006*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/vungle/ads/internal/util/ImageLoader$Companion;", "", "()V", "FILE_SCHEME", "", "TAG", "kotlin.jvm.PlatformType", "instance", "Lcom/vungle/ads/internal/util/ImageLoader;", QuickDownloadConfigProvider.METHOD_GET_INSTANCE, "()Lcom/vungle/ads/internal/util/ImageLoader;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ImageLoader getInstance() {
            return ImageLoader.instance;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    private ImageLoader() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: displayImage$lambda-0  reason: not valid java name */
    public static final void m354displayImage$lambda0(String str, vu2 vu2Var) {
        cr3.f(vu2Var, "$onImageLoaded");
        if (!wq7.M(str, "file://", false, 2, null)) {
            return;
        }
        String substring = str.substring(7);
        cr3.e(substring, "this as java.lang.String).substring(startIndex)");
        Bitmap decodeFile = BitmapFactory.decodeFile(substring);
        if (decodeFile != null) {
            vu2Var.invoke(decodeFile);
            return;
        }
        Logger.Companion companion = Logger.Companion;
        String str2 = TAG;
        cr3.e(str2, "TAG");
        companion.w(str2, "decode bitmap failed.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getImageSize$lambda-1  reason: not valid java name */
    public static final void m355getImageSize$lambda1(String str, jv2 jv2Var) {
        cr3.f(jv2Var, "$onImageSizeLoaded");
        if (!wq7.M(str, "file://", false, 2, null)) {
            return;
        }
        String substring = str.substring(7);
        cr3.e(substring, "this as java.lang.String).substring(startIndex)");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(substring, options);
        jv2Var.invoke(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    public final void displayImage(@Nullable final String str, @NotNull final vu2 vu2Var) {
        cr3.f(vu2Var, "onImageLoaded");
        if (this.ioExecutor == null) {
            Logger.Companion companion = Logger.Companion;
            String str2 = TAG;
            cr3.e(str2, "TAG");
            companion.w(str2, "ImageLoader not initialized.");
        } else if (str != null && str.length() != 0) {
            Executor executor = this.ioExecutor;
            if (executor != null) {
                executor.execute(new Runnable() { // from class: o.jj3
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageLoader.m354displayImage$lambda0(str, vu2Var);
                    }
                });
            }
        } else {
            Logger.Companion companion2 = Logger.Companion;
            String str3 = TAG;
            cr3.e(str3, "TAG");
            companion2.w(str3, "the uri is required.");
        }
    }

    public final void getImageSize(@Nullable final String str, @NotNull final jv2 jv2Var) {
        cr3.f(jv2Var, "onImageSizeLoaded");
        if (this.ioExecutor == null) {
            Logger.Companion companion = Logger.Companion;
            String str2 = TAG;
            cr3.e(str2, "TAG");
            companion.w(str2, "ImageLoader not initialized.");
        } else if (str != null && str.length() != 0) {
            Executor executor = this.ioExecutor;
            if (executor != null) {
                executor.execute(new Runnable() { // from class: o.ij3
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageLoader.m355getImageSize$lambda1(str, jv2Var);
                    }
                });
            }
        } else {
            Logger.Companion companion2 = Logger.Companion;
            String str3 = TAG;
            cr3.e(str3, "TAG");
            companion2.w(str3, "the uri is required.");
        }
    }

    public final void init(@NotNull Executor executor) {
        cr3.f(executor, "ioExecutor");
        this.ioExecutor = executor;
    }
}
