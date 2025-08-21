package com.snaptube.mixed_list.view.card.immerse;

import android.graphics.Rect;
import android.view.View;
import kotlin.b;
import o.cr3;
import o.i14;
import o.kb3;
import o.lb3;
import o.nf1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class ImmersiveFocusDelegate implements lb3 {
    public static final a j = new a(null);
    public final View a;
    public final float b;
    public final float c;
    public final i14 d;
    public final i14 e;
    public final i14 f;
    public final i14 g;
    public final i14 h;
    public boolean i;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ImmersiveFocusDelegate(View view, kb3 kb3Var, float f, float f2) {
        cr3.f(view, "mImmerseTargetView");
        this.a = view;
        this.b = f;
        this.c = f2;
        this.d = b.b(new tu2() { // from class: com.snaptube.mixed_list.view.card.immerse.ImmersiveFocusDelegate$mDrawingRect$2
            @Override // o.tu2
            @NotNull
            public final Rect invoke() {
                return new Rect();
            }
        });
        this.e = b.b(new tu2() { // from class: com.snaptube.mixed_list.view.card.immerse.ImmersiveFocusDelegate$mGlobalVisibleRect$2
            @Override // o.tu2
            @NotNull
            public final Rect invoke() {
                return new Rect();
            }
        });
        this.f = b.b(new tu2() { // from class: com.snaptube.mixed_list.view.card.immerse.ImmersiveFocusDelegate$mCoordinatorDrawingRect$2
            @Override // o.tu2
            @NotNull
            public final Rect invoke() {
                return new Rect();
            }
        });
        this.g = b.b(new tu2() { // from class: com.snaptube.mixed_list.view.card.immerse.ImmersiveFocusDelegate$mCoordinatorGlobalVisibleRect$2
            @Override // o.tu2
            @NotNull
            public final Rect invoke() {
                return new Rect();
            }
        });
        this.h = b.b(new tu2() { // from class: com.snaptube.mixed_list.view.card.immerse.ImmersiveFocusDelegate$mCoordinatorHitRect$2
            @Override // o.tu2
            @NotNull
            public final Rect invoke() {
                return new Rect();
            }
        });
    }

    @Override // o.lb3
    public void E() {
        this.i = true;
    }

    @Override // o.lb3
    public boolean G() {
        return this.i;
    }

    public final Rect a() {
        return (Rect) this.d.getValue();
    }

    public final Rect b() {
        return (Rect) this.e.getValue();
    }

    public final int c(Rect rect) {
        if (rect.top >= 0) {
            return rect.height();
        }
        return 0;
    }

    public final boolean d(int i, int i2) {
        boolean z;
        boolean z2;
        this.a.getDrawingRect(a());
        boolean globalVisibleRect = this.a.getGlobalVisibleRect(b());
        int width = a().width() * a().height();
        if (!globalVisibleRect || width <= 0) {
            return false;
        }
        if ((b().width() * c(b())) / width > this.b) {
            z = true;
        } else {
            z = false;
        }
        if (c(b()) / i2 > this.c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    @Override // o.lb3
    public void l() {
        this.i = false;
    }

    @Override // o.lb3
    public boolean r(int i, int i2) {
        return d(i, i2);
    }

    public /* synthetic */ ImmersiveFocusDelegate(View view, kb3 kb3Var, float f, float f2, int i, nf1 nf1Var) {
        this(view, (i & 2) != 0 ? null : kb3Var, (i & 4) != 0 ? 0.85f : f, (i & 8) != 0 ? 0.33f : f2);
    }
}
