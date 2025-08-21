package o;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.util.Log;
import android.util.SparseBooleanArray;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class rl5 {
    public static final c f = new a();
    public final List a;
    public final List b;
    public final SparseBooleanArray d = new SparseBooleanArray();
    public final Map c = new mt();
    public final e e = a();

    /* loaded from: classes.dex */
    public static class a implements c {
        @Override // o.rl5.c
        public boolean a(int i, float[] fArr) {
            if (!d(fArr) && !b(fArr) && !c(fArr)) {
                return true;
            }
            return false;
        }

        public final boolean b(float[] fArr) {
            if (fArr[2] <= 0.05f) {
                return true;
            }
            return false;
        }

        public final boolean c(float[] fArr) {
            float f = fArr[0];
            if (f < 10.0f || f > 37.0f || fArr[1] > 0.82f) {
                return false;
            }
            return true;
        }

        public final boolean d(float[] fArr) {
            if (fArr[2] >= 0.95f) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final List a;
        public final Bitmap b;
        public final List c;
        public int d;
        public int e;
        public int f;
        public final List g;
        public Rect h;

        /* loaded from: classes.dex */
        public class a extends AsyncTask {
            public final /* synthetic */ d a;

            public a(d dVar) {
                this.a = dVar;
            }

            @Override // android.os.AsyncTask
            /* renamed from: a */
            public rl5 doInBackground(Bitmap... bitmapArr) {
                try {
                    return b.this.b();
                } catch (Exception e) {
                    Log.e("Palette", "Exception thrown during async generate", e);
                    return null;
                }
            }

            @Override // android.os.AsyncTask
            /* renamed from: b */
            public void onPostExecute(rl5 rl5Var) {
                this.a.a(rl5Var);
            }
        }

        public b(Bitmap bitmap) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            this.d = 16;
            this.e = 12544;
            this.f = -1;
            ArrayList arrayList2 = new ArrayList();
            this.g = arrayList2;
            if (bitmap != null && !bitmap.isRecycled()) {
                arrayList2.add(rl5.f);
                this.b = bitmap;
                this.a = null;
                arrayList.add(bx7.e);
                arrayList.add(bx7.f);
                arrayList.add(bx7.g);
                arrayList.add(bx7.h);
                arrayList.add(bx7.i);
                arrayList.add(bx7.j);
                return;
            }
            throw new IllegalArgumentException("Bitmap is not valid");
        }

        public AsyncTask a(d dVar) {
            if (dVar != null) {
                return new a(dVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.b);
            }
            throw new IllegalArgumentException("listener can not be null");
        }

        public rl5 b() {
            List list;
            c[] cVarArr;
            Bitmap bitmap = this.b;
            if (bitmap != null) {
                Bitmap d = d(bitmap);
                Rect rect = this.h;
                if (d != this.b && rect != null) {
                    double width = d.getWidth() / this.b.getWidth();
                    rect.left = (int) Math.floor(rect.left * width);
                    rect.top = (int) Math.floor(rect.top * width);
                    rect.right = Math.min((int) Math.ceil(rect.right * width), d.getWidth());
                    rect.bottom = Math.min((int) Math.ceil(rect.bottom * width), d.getHeight());
                }
                int[] c = c(d);
                int i = this.d;
                if (this.g.isEmpty()) {
                    cVarArr = null;
                } else {
                    List list2 = this.g;
                    cVarArr = (c[]) list2.toArray(new c[list2.size()]);
                }
                dv0 dv0Var = new dv0(c, i, cVarArr);
                if (d != this.b) {
                    d.recycle();
                }
                list = dv0Var.d();
            } else {
                list = this.a;
                if (list == null) {
                    throw new AssertionError();
                }
            }
            rl5 rl5Var = new rl5(list, this.c);
            rl5Var.c();
            return rl5Var;
        }

        public final int[] c(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            Rect rect = this.h;
            if (rect == null) {
                return iArr;
            }
            int width2 = rect.width();
            int height2 = this.h.height();
            int[] iArr2 = new int[width2 * height2];
            for (int i = 0; i < height2; i++) {
                Rect rect2 = this.h;
                System.arraycopy(iArr, ((rect2.top + i) * width) + rect2.left, iArr2, i * width2, width2);
            }
            return iArr2;
        }

        public final Bitmap d(Bitmap bitmap) {
            int max;
            int i;
            double d = -1.0d;
            if (this.e > 0) {
                int width = bitmap.getWidth() * bitmap.getHeight();
                int i2 = this.e;
                if (width > i2) {
                    d = Math.sqrt(i2 / width);
                }
            } else if (this.f > 0 && (max = Math.max(bitmap.getWidth(), bitmap.getHeight())) > (i = this.f)) {
                d = i / max;
            }
            if (d <= 0.0d) {
                return bitmap;
            }
            return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * d), (int) Math.ceil(bitmap.getHeight() * d), false);
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        boolean a(int i, float[] fArr);
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(rl5 rl5Var);
    }

    /* loaded from: classes.dex */
    public static final class e {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public boolean f;
        public int g;
        public int h;
        public float[] i;

        public e(int i, int i2) {
            this.a = Color.red(i);
            this.b = Color.green(i);
            this.c = Color.blue(i);
            this.d = i;
            this.e = i2;
        }

        public final void a() {
            int p;
            int p2;
            if (!this.f) {
                int g = iv0.g(-1, this.d, 4.5f);
                int g2 = iv0.g(-1, this.d, 3.0f);
                if (g != -1 && g2 != -1) {
                    this.h = iv0.p(-1, g);
                    this.g = iv0.p(-1, g2);
                    this.f = true;
                    return;
                }
                int g3 = iv0.g(ViewCompat.MEASURED_STATE_MASK, this.d, 4.5f);
                int g4 = iv0.g(ViewCompat.MEASURED_STATE_MASK, this.d, 3.0f);
                if (g3 != -1 && g4 != -1) {
                    this.h = iv0.p(ViewCompat.MEASURED_STATE_MASK, g3);
                    this.g = iv0.p(ViewCompat.MEASURED_STATE_MASK, g4);
                    this.f = true;
                    return;
                }
                if (g != -1) {
                    p = iv0.p(-1, g);
                } else {
                    p = iv0.p(ViewCompat.MEASURED_STATE_MASK, g3);
                }
                this.h = p;
                if (g2 != -1) {
                    p2 = iv0.p(-1, g2);
                } else {
                    p2 = iv0.p(ViewCompat.MEASURED_STATE_MASK, g4);
                }
                this.g = p2;
                this.f = true;
            }
        }

        public int b() {
            a();
            return this.h;
        }

        public float[] c() {
            if (this.i == null) {
                this.i = new float[3];
            }
            iv0.b(this.a, this.b, this.c, this.i);
            return this.i;
        }

        public int d() {
            return this.e;
        }

        public int e() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            if (this.e == eVar.e && this.d == eVar.d) {
                return true;
            }
            return false;
        }

        public int f() {
            a();
            return this.g;
        }

        public int hashCode() {
            return (this.d * 31) + this.e;
        }

        public String toString() {
            return e.class.getSimpleName() + " [RGB: #" + Integer.toHexString(e()) + "] [HSL: " + Arrays.toString(c()) + "] [Population: " + this.e + "] [Title Text: #" + Integer.toHexString(f()) + "] [Body Text: #" + Integer.toHexString(b()) + ']';
        }
    }

    public rl5(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    public static b b(Bitmap bitmap) {
        return new b(bitmap);
    }

    public final e a() {
        int size = this.a.size();
        int i = Integer.MIN_VALUE;
        e eVar = null;
        for (int i2 = 0; i2 < size; i2++) {
            e eVar2 = (e) this.a.get(i2);
            if (eVar2.d() > i) {
                i = eVar2.d();
                eVar = eVar2;
            }
        }
        return eVar;
    }

    public void c() {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            bx7 bx7Var = (bx7) this.b.get(i);
            bx7Var.k();
            this.c.put(bx7Var, e(bx7Var));
        }
        this.d.clear();
    }

    public final float d(e eVar, bx7 bx7Var) {
        int i;
        float f2;
        float f3;
        float[] c2 = eVar.c();
        e eVar2 = this.e;
        if (eVar2 != null) {
            i = eVar2.d();
        } else {
            i = 1;
        }
        float f4 = 0.0f;
        if (bx7Var.g() > 0.0f) {
            f2 = bx7Var.g() * (1.0f - Math.abs(c2[1] - bx7Var.i()));
        } else {
            f2 = 0.0f;
        }
        if (bx7Var.a() > 0.0f) {
            f3 = bx7Var.a() * (1.0f - Math.abs(c2[2] - bx7Var.h()));
        } else {
            f3 = 0.0f;
        }
        if (bx7Var.f() > 0.0f) {
            f4 = bx7Var.f() * (eVar.d() / i);
        }
        return f2 + f3 + f4;
    }

    public final e e(bx7 bx7Var) {
        e h = h(bx7Var);
        if (h != null && bx7Var.j()) {
            this.d.append(h.e(), true);
        }
        return h;
    }

    public int f(bx7 bx7Var, int i) {
        e j = j(bx7Var);
        if (j != null) {
            return j.e();
        }
        return i;
    }

    public int g(int i) {
        return f(bx7.g, i);
    }

    public final e h(bx7 bx7Var) {
        int size = this.a.size();
        float f2 = 0.0f;
        e eVar = null;
        for (int i = 0; i < size; i++) {
            e eVar2 = (e) this.a.get(i);
            if (l(eVar2, bx7Var)) {
                float d2 = d(eVar2, bx7Var);
                if (eVar == null || d2 > f2) {
                    eVar = eVar2;
                    f2 = d2;
                }
            }
        }
        return eVar;
    }

    public int i(int i) {
        return f(bx7.i, i);
    }

    public e j(bx7 bx7Var) {
        return (e) this.c.get(bx7Var);
    }

    public e k() {
        return j(bx7.f);
    }

    public final boolean l(e eVar, bx7 bx7Var) {
        float[] c2 = eVar.c();
        if (c2[1] >= bx7Var.e() && c2[1] <= bx7Var.c() && c2[2] >= bx7Var.d() && c2[2] <= bx7Var.b() && !this.d.get(eVar.e())) {
            return true;
        }
        return false;
    }
}
