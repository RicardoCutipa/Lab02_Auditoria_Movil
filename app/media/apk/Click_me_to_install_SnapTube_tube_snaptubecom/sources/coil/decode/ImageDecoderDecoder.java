package coil.decode;

import android.content.Context;
import android.graphics.ImageDecoder;
import android.graphics.PostProcessor;
import android.os.Build;
import coil.size.PixelSize;
import coil.size.Size;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.File;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import o.bj4;
import o.cr3;
import o.i;
import o.je1;
import o.me1;
import o.nf1;
import o.rj5;
import o.tx2;
import o.ud0;
import o.yi;
/* loaded from: classes.dex */
public final class ImageDecoderDecoder implements me1 {
    public static final a c = new a(null);
    public final boolean a;
    public final Context b;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements ImageDecoder.OnHeaderDecodedListener {
        public final /* synthetic */ Ref$ObjectRef a;
        public final /* synthetic */ Size b;
        public final /* synthetic */ rj5 c;
        public final /* synthetic */ Ref$BooleanRef d;

        public b(Ref$ObjectRef ref$ObjectRef, Size size, rj5 rj5Var, Ref$BooleanRef ref$BooleanRef) {
            this.a = ref$ObjectRef;
            this.b = size;
            this.c = rj5Var;
            this.d = ref$BooleanRef;
        }

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            int i;
            PostProcessor d;
            android.util.Size size;
            boolean z;
            cr3.f(imageDecoder, "decoder");
            cr3.f(imageInfo, "info");
            cr3.f(source, "source");
            File file = (File) this.a.element;
            if (file != null) {
                file.delete();
            }
            if (this.b instanceof PixelSize) {
                size = imageInfo.getSize();
                cr3.e(size, Format.Fields.SIZE);
                int width = size.getWidth();
                int height = size.getHeight();
                je1 je1Var = je1.a;
                double d2 = je1.d(width, height, ((PixelSize) this.b).getWidth(), ((PixelSize) this.b).getHeight(), this.c.k());
                Ref$BooleanRef ref$BooleanRef = this.d;
                if (d2 < 1.0d) {
                    z = true;
                } else {
                    z = false;
                }
                ref$BooleanRef.element = z;
                if (z || !this.c.a()) {
                    imageDecoder.setTargetSize(bj4.a(width * d2), bj4.a(d2 * height));
                }
            }
            if (i.g(this.c.d())) {
                i = 3;
            } else {
                i = 1;
            }
            imageDecoder.setAllocator(i);
            imageDecoder.setMemorySizePolicy(!this.c.b());
            if (this.c.c() != null) {
                imageDecoder.setTargetColorSpace(this.c.c());
            }
            imageDecoder.setUnpremultipliedRequired(!this.c.j());
            yi a = tx2.a(this.c.i());
            if (a == null) {
                d = null;
            } else {
                d = i.d(a);
            }
            imageDecoder.setPostProcessor(d);
        }
    }

    public ImageDecoderDecoder(boolean z, Context context) {
        this.a = z;
        this.b = context;
    }

    @Override // o.me1
    public boolean a(ud0 ud0Var, String str) {
        cr3.f(ud0Var, "source");
        if (!je1.g(ud0Var) && !je1.f(ud0Var) && (Build.VERSION.SDK_INT < 30 || !je1.e(ud0Var))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0149  */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.io.File] */
    @Override // o.me1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(o.ma0 r11, o.ud0 r12, coil.size.Size r13, o.rj5 r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.decode.ImageDecoderDecoder.b(o.ma0, o.ud0, coil.size.Size, o.rj5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Deprecated(message = "Migrate to the constructor that accepts a Context.", replaceWith = @ReplaceWith(expression = "ImageDecoderDecoder(context)", imports = {}))
    public ImageDecoderDecoder() {
        this(false, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageDecoderDecoder(Context context) {
        this(false, context);
        cr3.f(context, "context");
    }
}
