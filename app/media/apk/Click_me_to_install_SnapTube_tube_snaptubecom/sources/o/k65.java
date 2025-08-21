package o;

import android.graphics.Bitmap;
/* loaded from: classes4.dex */
public class k65 {
    public final je4 a = new a(2097152);

    /* loaded from: classes4.dex */
    public class a extends je4 {
        public a(int i) {
            super(i);
        }

        @Override // o.je4
        /* renamed from: b */
        public int sizeOf(String str, b bVar) {
            if (bVar == null) {
                return 0;
            }
            return bVar.a;
        }
    }

    /* loaded from: classes4.dex */
    public static class b {
        public final int a;
        public final Bitmap b;

        public b(int i, Bitmap bitmap) {
            this.a = i;
            this.b = bitmap;
        }

        public static b a(Bitmap bitmap) {
            return new b(x90.a(bitmap), bitmap);
        }
    }

    public synchronized void a(String str, Bitmap bitmap) {
        if (str != null && bitmap != null) {
            if (b(str) == null) {
                this.a.put(str, b.a(bitmap));
            }
        }
    }

    public synchronized Bitmap b(String str) {
        b bVar = (b) this.a.get(str);
        if (bVar == null) {
            return null;
        }
        if (bVar.b.isRecycled()) {
            this.a.remove(str);
            return null;
        }
        return bVar.b;
    }
}
