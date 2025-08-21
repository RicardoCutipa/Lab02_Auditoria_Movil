package o;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
/* loaded from: classes.dex */
public final class ej {
    public final List a;
    public final nt b;

    /* loaded from: classes.dex */
    public static final class a implements jj6 {
        public final AnimatedImageDrawable a;

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.a = animatedImageDrawable;
        }

        @Override // o.jj6
        public int a() {
            int intrinsicWidth;
            int intrinsicHeight;
            intrinsicWidth = this.a.getIntrinsicWidth();
            intrinsicHeight = this.a.getIntrinsicHeight();
            return intrinsicWidth * intrinsicHeight * oi8.i(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // o.jj6
        /* renamed from: b */
        public AnimatedImageDrawable get() {
            return this.a;
        }

        @Override // o.jj6
        public void c() {
            this.a.stop();
            this.a.clearAnimationCallbacks();
        }

        @Override // o.jj6
        public Class e() {
            return Drawable.class;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements oj6 {
        public final ej a;

        public b(ej ejVar) {
            this.a = ejVar;
        }

        @Override // o.oj6
        /* renamed from: c */
        public jj6 a(ByteBuffer byteBuffer, int i, int i2, pj5 pj5Var) {
            ImageDecoder.Source createSource;
            createSource = ImageDecoder.createSource(byteBuffer);
            return this.a.b(createSource, i, i2, pj5Var);
        }

        @Override // o.oj6
        /* renamed from: d */
        public boolean b(ByteBuffer byteBuffer, pj5 pj5Var) {
            return this.a.d(byteBuffer);
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements oj6 {
        public final ej a;

        public c(ej ejVar) {
            this.a = ejVar;
        }

        @Override // o.oj6
        /* renamed from: c */
        public jj6 a(InputStream inputStream, int i, int i2, pj5 pj5Var) {
            ImageDecoder.Source createSource;
            createSource = ImageDecoder.createSource(se0.b(inputStream));
            return this.a.b(createSource, i, i2, pj5Var);
        }

        @Override // o.oj6
        /* renamed from: d */
        public boolean b(InputStream inputStream, pj5 pj5Var) {
            return this.a.c(inputStream);
        }
    }

    public ej(List list, nt ntVar) {
        this.a = list;
        this.b = ntVar;
    }

    public static oj6 a(List list, nt ntVar) {
        return new b(new ej(list, ntVar));
    }

    public static oj6 f(List list, nt ntVar) {
        return new c(new ej(list, ntVar));
    }

    public jj6 b(ImageDecoder.Source source, int i, int i2, pj5 pj5Var) {
        Drawable decodeDrawable;
        decodeDrawable = ImageDecoder.decodeDrawable(source, new bh1(i, i2, pj5Var));
        if (qi3.a(decodeDrawable)) {
            return new a(ri3.a(decodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated webp, failing: " + decodeDrawable);
    }

    public boolean c(InputStream inputStream) {
        return e(com.bumptech.glide.load.a.f(this.a, inputStream, this.b));
    }

    public boolean d(ByteBuffer byteBuffer) {
        return e(com.bumptech.glide.load.a.g(this.a, byteBuffer));
    }

    public final boolean e(ImageHeaderParser.ImageType imageType) {
        if (imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return true;
        }
        return false;
    }
}
