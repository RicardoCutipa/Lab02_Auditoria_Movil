package o;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.ArrayList;
import o.gj;
/* loaded from: classes.dex */
public abstract class zy1 implements gj.b {
    public static final p m = new f("translationX");
    public static final p n = new g("translationY");

    /* renamed from: o  reason: collision with root package name */
    public static final p f695o = new h("translationZ");
    public static final p p = new i("scaleX");
    public static final p q = new j("scaleY");
    public static final p r = new k("rotation");
    public static final p s = new l("rotationX");
    public static final p t = new m("rotationY");
    public static final p u = new n(SnapAdConstants.KEY_X);
    public static final p v = new a(SnapAdConstants.KEY_Y);
    public static final p w = new b("z");
    public static final p x = new c("alpha");
    public static final p y = new d("scrollX");
    public static final p z = new e("scrollY");
    public final Object d;
    public final sn2 e;
    public float j;
    public float a = 0.0f;
    public float b = Float.MAX_VALUE;
    public boolean c = false;
    public boolean f = false;
    public float g = Float.MAX_VALUE;
    public float h = -Float.MAX_VALUE;
    public long i = 0;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    /* loaded from: classes.dex */
    public static class a extends p {
        public a(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getY();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setY(f);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends p {
        public b(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return ViewCompat.getZ(view);
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            ViewCompat.setZ(view, f);
        }
    }

    /* loaded from: classes.dex */
    public static class c extends p {
        public c(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getAlpha();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setAlpha(f);
        }
    }

    /* loaded from: classes.dex */
    public static class d extends p {
        public d(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getScrollX();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setScrollX((int) f);
        }
    }

    /* loaded from: classes.dex */
    public static class e extends p {
        public e(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getScrollY();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setScrollY((int) f);
        }
    }

    /* loaded from: classes.dex */
    public static class f extends p {
        public f(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getTranslationX();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setTranslationX(f);
        }
    }

    /* loaded from: classes.dex */
    public static class g extends p {
        public g(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getTranslationY();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setTranslationY(f);
        }
    }

    /* loaded from: classes.dex */
    public static class h extends p {
        public h(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return ViewCompat.getTranslationZ(view);
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            ViewCompat.setTranslationZ(view, f);
        }
    }

    /* loaded from: classes.dex */
    public static class i extends p {
        public i(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getScaleX();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setScaleX(f);
        }
    }

    /* loaded from: classes.dex */
    public static class j extends p {
        public j(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getScaleY();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setScaleY(f);
        }
    }

    /* loaded from: classes.dex */
    public static class k extends p {
        public k(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getRotation();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setRotation(f);
        }
    }

    /* loaded from: classes.dex */
    public static class l extends p {
        public l(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getRotationX();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setRotationX(f);
        }
    }

    /* loaded from: classes.dex */
    public static class m extends p {
        public m(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getRotationY();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setRotationY(f);
        }
    }

    /* loaded from: classes.dex */
    public static class n extends p {
        public n(String str) {
            super(str, null);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(View view) {
            return view.getX();
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(View view, float f) {
            view.setX(f);
        }
    }

    /* loaded from: classes.dex */
    public static class o {
        public float a;
        public float b;
    }

    /* loaded from: classes.dex */
    public static abstract class p extends sn2 {
        public /* synthetic */ p(String str, f fVar) {
            this(str);
        }

        public p(String str) {
            super(str);
        }
    }

    public zy1(Object obj, sn2 sn2Var) {
        this.d = obj;
        this.e = sn2Var;
        if (sn2Var != r && sn2Var != s && sn2Var != t) {
            if (sn2Var == x) {
                this.j = 0.00390625f;
                return;
            } else if (sn2Var != p && sn2Var != q) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public static void g(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    @Override // o.gj.b
    public boolean a(long j2) {
        long j3 = this.i;
        if (j3 == 0) {
            this.i = j2;
            h(this.b);
            return false;
        }
        this.i = j2;
        boolean l2 = l(j2 - j3);
        float min = Math.min(this.b, this.g);
        this.b = min;
        float max = Math.max(min, this.h);
        this.b = max;
        h(max);
        if (l2) {
            c(false);
        }
        return l2;
    }

    public void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.f) {
                c(true);
                return;
            }
            return;
        }
        throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
    }

    public final void c(boolean z2) {
        this.f = false;
        gj.d().g(this);
        this.i = 0L;
        this.c = false;
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            if (this.k.get(i2) != null) {
                j58.a(this.k.get(i2));
                throw null;
            }
        }
        g(this.k);
    }

    public final float d() {
        return this.e.a(this.d);
    }

    public float e() {
        return this.j * 0.75f;
    }

    public boolean f() {
        return this.f;
    }

    public void h(float f2) {
        this.e.b(this.d, f2);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            if (this.l.get(i2) != null) {
                j58.a(this.l.get(i2));
                throw null;
            }
        }
        g(this.l);
    }

    public zy1 i(float f2) {
        this.b = f2;
        this.c = true;
        return this;
    }

    public void j() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (!this.f) {
                k();
                return;
            }
            return;
        }
        throw new AndroidRuntimeException("Animations may only be started on the main thread");
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            if (!this.c) {
                this.b = d();
            }
            float f2 = this.b;
            if (f2 <= this.g && f2 >= this.h) {
                gj.d().a(this, 0L);
                return;
            }
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
    }

    public abstract boolean l(long j2);
}
