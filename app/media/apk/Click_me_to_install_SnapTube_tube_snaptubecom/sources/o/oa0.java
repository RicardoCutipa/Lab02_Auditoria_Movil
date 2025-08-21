package o;

import android.graphics.Bitmap;
/* loaded from: classes.dex */
public interface oa0 {
    public static final a a = a.a;

    /* loaded from: classes.dex */
    public static final class a {
        public static final /* synthetic */ a a = new a();

        public final oa0 a() {
            return new ud7();
        }
    }

    void b(Bitmap bitmap);

    Bitmap get(int i, int i2, Bitmap.Config config);

    Bitmap removeLast();
}
