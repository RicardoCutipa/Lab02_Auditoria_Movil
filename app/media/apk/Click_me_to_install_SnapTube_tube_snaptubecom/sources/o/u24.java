package o;

import coil.size.PixelSize;
import coil.size.Size;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.File;
/* loaded from: classes.dex */
public final class u24 extends l13 {
    public static volatile int d;
    public static final u24 b = new u24();
    public static final File c = new File("/proc/self/fd");
    public static volatile boolean e = true;

    public u24() {
        super(null);
    }

    @Override // o.l13
    public boolean a(Size size, hb4 hb4Var) {
        cr3.f(size, Format.Fields.SIZE);
        if (size instanceof PixelSize) {
            PixelSize pixelSize = (PixelSize) size;
            if (pixelSize.getWidth() < 75 || pixelSize.getHeight() < 75) {
                return false;
            }
        }
        return b(hb4Var);
    }

    public final synchronized boolean b(hb4 hb4Var) {
        try {
            int i = d;
            d = i + 1;
            if (i >= 50) {
                boolean z = false;
                d = 0;
                String[] list = c.list();
                if (list == null) {
                    list = new String[0];
                }
                int length = list.length;
                if (length < 750) {
                    z = true;
                }
                e = z;
                if (!e && hb4Var != null && hb4Var.b() <= 5) {
                    hb4Var.a("LimitedFileDescriptorHardwareBitmapService", 5, cr3.o("Unable to allocate more hardware bitmaps. Number of used file descriptors: ", Integer.valueOf(length)), null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }
}
