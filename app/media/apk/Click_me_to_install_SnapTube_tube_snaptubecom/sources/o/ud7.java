package o;

import android.graphics.Bitmap;
import java.util.TreeMap;
/* loaded from: classes.dex */
public final class ud7 implements oa0 {
    public static final a d = new a(null);
    public final l34 b = new l34();
    public final TreeMap c = new TreeMap();

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final void a(int i) {
        int intValue = ((Number) kotlin.collections.d.h(this.c, Integer.valueOf(i))).intValue();
        if (intValue == 1) {
            this.c.remove(Integer.valueOf(i));
        } else {
            this.c.put(Integer.valueOf(i), Integer.valueOf(intValue - 1));
        }
    }

    @Override // o.oa0
    public void b(Bitmap bitmap) {
        cr3.f(bitmap, "bitmap");
        int a2 = b.a(bitmap);
        this.b.d(Integer.valueOf(a2), bitmap);
        Integer num = (Integer) this.c.get(Integer.valueOf(a2));
        TreeMap treeMap = this.c;
        Integer valueOf = Integer.valueOf(a2);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        treeMap.put(valueOf, Integer.valueOf(i));
    }

    @Override // o.oa0
    public Bitmap get(int i, int i2, Bitmap.Config config) {
        cr3.f(config, "config");
        int a2 = kj8.a.a(i, i2, config);
        Integer num = (Integer) this.c.ceilingKey(Integer.valueOf(a2));
        if (num != null) {
            if (num.intValue() > a2 * 4) {
                num = null;
            }
            if (num != null) {
                a2 = num.intValue();
            }
        }
        Bitmap bitmap = (Bitmap) this.b.g(Integer.valueOf(a2));
        if (bitmap != null) {
            a(a2);
            bitmap.reconfigure(i, i2, config);
        }
        return bitmap;
    }

    @Override // o.oa0
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.b.f();
        if (bitmap != null) {
            a(bitmap.getAllocationByteCount());
        }
        return bitmap;
    }

    public String toString() {
        return "SizeStrategy: entries=" + this.b + ", sizes=" + this.c;
    }
}
