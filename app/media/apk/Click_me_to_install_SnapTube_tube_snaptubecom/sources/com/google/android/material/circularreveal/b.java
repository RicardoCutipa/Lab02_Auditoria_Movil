package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.google.android.material.circularreveal.CircularRevealHelper;
import o.cj4;
/* loaded from: classes2.dex */
public interface b extends CircularRevealHelper.a {

    /* renamed from: com.google.android.material.circularreveal.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0232b implements TypeEvaluator {
        public static final TypeEvaluator b = new C0232b();
        public final e a = new e();

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public e evaluate(float f, e eVar, e eVar2) {
            this.a.b(cj4.d(eVar.a, eVar2.a, f), cj4.d(eVar.b, eVar2.b, f), cj4.d(eVar.c, eVar2.c, f));
            return this.a;
        }
    }

    /* loaded from: classes2.dex */
    public static class c extends Property {
        public static final Property a = new c("circularReveal");

        public c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public e get(b bVar) {
            return bVar.getRevealInfo();
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(b bVar, e eVar) {
            bVar.setRevealInfo(eVar);
        }
    }

    /* loaded from: classes2.dex */
    public static class d extends Property {
        public static final Property a = new d("circularRevealScrimColor");

        public d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Integer get(b bVar) {
            return Integer.valueOf(bVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(b bVar, Integer num) {
            bVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    void a();

    void d();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i);

    void setRevealInfo(e eVar);

    /* loaded from: classes2.dex */
    public static class e {
        public float a;
        public float b;
        public float c;

        public e() {
        }

        public boolean a() {
            if (this.c == Float.MAX_VALUE) {
                return true;
            }
            return false;
        }

        public void b(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }

        public void c(e eVar) {
            b(eVar.a, eVar.b, eVar.c);
        }

        public e(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }

        public e(e eVar) {
            this(eVar.a, eVar.b, eVar.c);
        }
    }
}
