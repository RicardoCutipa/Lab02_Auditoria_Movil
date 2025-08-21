package coil.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.memory.MemoryCache$Key;
import coil.size.OriginalSize;
import coil.size.PixelSize;
import coil.size.Size;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import o.ar7;
import o.b;
import o.bq4;
import o.cr3;
import o.dk3;
import o.hb4;
import o.hq3;
import o.je1;
import o.k;
import o.ma0;
import o.nf1;
import o.ow1;
import o.pa0;
import o.qu7;
import o.sc6;
import o.vg2;
import o.vu0;
import o.wl5;
import o.x78;
import o.yi6;
import o.yy0;
/* loaded from: classes.dex */
public final class EngineInterceptor implements hq3 {
    public static final a i = new a(null);
    public final yy0 a;
    public final ma0 b;
    public final pa0 c;
    public final ar7 d;
    public final bq4 e;
    public final yi6 f;
    public final qu7 g;
    public final ow1 h;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public EngineInterceptor(yy0 yy0Var, ma0 ma0Var, pa0 pa0Var, ar7 ar7Var, bq4 bq4Var, yi6 yi6Var, qu7 qu7Var, ow1 ow1Var, hb4 hb4Var) {
        cr3.f(yy0Var, "registry");
        cr3.f(ma0Var, "bitmapPool");
        cr3.f(pa0Var, "referenceCounter");
        cr3.f(ar7Var, "strongMemoryCache");
        cr3.f(bq4Var, "memoryCacheService");
        cr3.f(yi6Var, "requestService");
        cr3.f(qu7Var, "systemCallbacks");
        cr3.f(ow1Var, "drawableDecoder");
        this.a = yy0Var;
        this.b = ma0Var;
        this.c = pa0Var;
        this.d = ar7Var;
        this.e = bq4Var;
        this.f = yi6Var;
        this.g = qu7Var;
        this.h = ow1Var;
    }

    public static final /* synthetic */ hb4 d(EngineInterceptor engineInterceptor) {
        engineInterceptor.getClass();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011b  */
    @Override // o.hq3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(o.hq3.a r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.EngineInterceptor.a(o.hq3$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final MemoryCache$Key l(dk3 dk3Var, Object obj, vg2 vg2Var, Size size) {
        cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(obj, "data");
        cr3.f(vg2Var, "fetcher");
        cr3.f(size, Format.Fields.SIZE);
        String c = vg2Var.c(obj);
        if (c == null) {
            return null;
        }
        if (dk3Var.J().isEmpty()) {
            MemoryCache$Key.a aVar = MemoryCache$Key.a;
            return new MemoryCache$Key.Complex(c, vu0.j(), null, dk3Var.B().b());
        }
        MemoryCache$Key.a aVar2 = MemoryCache$Key.a;
        List J = dk3Var.J();
        wl5 B = dk3Var.B();
        ArrayList arrayList = new ArrayList(J.size());
        int size2 = J.size() - 1;
        if (size2 >= 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                arrayList.add(((x78) J.get(i2)).key());
                if (i3 > size2) {
                    break;
                }
                i2 = i3;
            }
        }
        return new MemoryCache$Key.Complex(c, arrayList, size, B.b());
    }

    public final void m(Object obj) {
        if (obj instanceof BitmapDrawable) {
            pa0 pa0Var = this.c;
            Bitmap bitmap = ((BitmapDrawable) obj).getBitmap();
            if (bitmap != null) {
                pa0Var.a(bitmap, false);
            }
        } else if (obj instanceof Bitmap) {
            this.c.a((Bitmap) obj, false);
        }
    }

    public final boolean n(MemoryCache$Key memoryCache$Key, sc6.a aVar, dk3 dk3Var, Size size) {
        cr3.f(aVar, "cacheValue");
        cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(size, Format.Fields.SIZE);
        if (!o(memoryCache$Key, aVar, dk3Var, size) || !this.f.b(dk3Var, b.c(aVar.b()))) {
            return false;
        }
        return true;
    }

    public final boolean o(MemoryCache$Key memoryCache$Key, sc6.a aVar, dk3 dk3Var, Size size) {
        MemoryCache$Key.Complex complex;
        int height;
        int i2;
        if (size instanceof OriginalSize) {
            if (aVar.a()) {
                return false;
            }
        } else if (size instanceof PixelSize) {
            Size size2 = null;
            if (memoryCache$Key instanceof MemoryCache$Key.Complex) {
                complex = (MemoryCache$Key.Complex) memoryCache$Key;
            } else {
                complex = null;
            }
            if (complex != null) {
                size2 = complex.a();
            }
            if (size2 instanceof PixelSize) {
                PixelSize pixelSize = (PixelSize) size2;
                i2 = pixelSize.getWidth();
                height = pixelSize.getHeight();
            } else if (cr3.a(size2, OriginalSize.a) || size2 == null) {
                Bitmap b = aVar.b();
                int width = b.getWidth();
                height = b.getHeight();
                i2 = width;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            PixelSize pixelSize2 = (PixelSize) size;
            if (Math.abs(i2 - pixelSize2.getWidth()) <= 1 && Math.abs(height - pixelSize2.getHeight()) <= 1) {
                return true;
            }
            double d = je1.d(i2, height, pixelSize2.getWidth(), pixelSize2.getHeight(), dk3Var.G());
            if (d != 1.0d && !k.b(dk3Var)) {
                return false;
            }
            if (d > 1.0d && aVar.a()) {
                return false;
            }
        }
        return true;
    }

    public final void p(Drawable drawable) {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap = null;
        if (drawable instanceof BitmapDrawable) {
            bitmapDrawable = (BitmapDrawable) drawable;
        } else {
            bitmapDrawable = null;
        }
        if (bitmapDrawable != null) {
            bitmap = bitmapDrawable.getBitmap();
        }
        if (bitmap != null) {
            this.c.a(bitmap, true);
            this.c.c(bitmap);
        }
    }

    public final boolean q(dk3 dk3Var, MemoryCache$Key memoryCache$Key, Drawable drawable, boolean z) {
        BitmapDrawable bitmapDrawable;
        if (dk3Var.z().getWriteEnabled() && memoryCache$Key != null) {
            Bitmap bitmap = null;
            if (drawable instanceof BitmapDrawable) {
                bitmapDrawable = (BitmapDrawable) drawable;
            } else {
                bitmapDrawable = null;
            }
            if (bitmapDrawable != null) {
                bitmap = bitmapDrawable.getBitmap();
            }
            if (bitmap != null) {
                this.d.d(memoryCache$Key, bitmap, z);
                return true;
            }
        }
        return false;
    }
}
