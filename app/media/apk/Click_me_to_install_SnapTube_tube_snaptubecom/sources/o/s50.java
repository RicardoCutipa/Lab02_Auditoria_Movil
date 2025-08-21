package o;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public abstract class s50 implements com.google.android.material.floatingactionbutton.b {
    public final Context a;
    public final ExtendedFloatingActionButton b;
    public final ArrayList c = new ArrayList();
    public final tj d;
    public rv4 e;
    public rv4 f;

    /* loaded from: classes2.dex */
    public class a extends Property {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(nj.a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.D.getColorForState(extendedFloatingActionButton.getDrawableState(), s50.this.b.D.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f) {
            int colorForState = extendedFloatingActionButton.D.getColorForState(extendedFloatingActionButton.getDrawableState(), s50.this.b.D.getDefaultColor());
            ColorStateList valueOf = ColorStateList.valueOf(Color.argb((int) (nj.a(0.0f, Color.alpha(colorForState) / 255.0f, f.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f.floatValue() == 1.0f) {
                extendedFloatingActionButton.I(extendedFloatingActionButton.D);
            } else {
                extendedFloatingActionButton.I(valueOf);
            }
        }
    }

    public s50(ExtendedFloatingActionButton extendedFloatingActionButton, tj tjVar) {
        this.b = extendedFloatingActionButton;
        this.a = extendedFloatingActionButton.getContext();
        this.d = tjVar;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public rv4 b() {
        return this.f;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public void d() {
        this.d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public void f() {
        this.d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public final void g(rv4 rv4Var) {
        this.f = rv4Var;
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public AnimatorSet h() {
        return l(m());
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public final List i() {
        return this.c;
    }

    public AnimatorSet l(rv4 rv4Var) {
        ArrayList arrayList = new ArrayList();
        if (rv4Var.j("opacity")) {
            arrayList.add(rv4Var.f("opacity", this.b, View.ALPHA));
        }
        if (rv4Var.j("scale")) {
            arrayList.add(rv4Var.f("scale", this.b, View.SCALE_Y));
            arrayList.add(rv4Var.f("scale", this.b, View.SCALE_X));
        }
        if (rv4Var.j("width")) {
            arrayList.add(rv4Var.f("width", this.b, ExtendedFloatingActionButton.F));
        }
        if (rv4Var.j("height")) {
            arrayList.add(rv4Var.f("height", this.b, ExtendedFloatingActionButton.G));
        }
        if (rv4Var.j("paddingStart")) {
            arrayList.add(rv4Var.f("paddingStart", this.b, ExtendedFloatingActionButton.H));
        }
        if (rv4Var.j("paddingEnd")) {
            arrayList.add(rv4Var.f("paddingEnd", this.b, ExtendedFloatingActionButton.I));
        }
        if (rv4Var.j("labelOpacity")) {
            arrayList.add(rv4Var.f("labelOpacity", this.b, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        sj.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final rv4 m() {
        rv4 rv4Var = this.f;
        if (rv4Var != null) {
            return rv4Var;
        }
        if (this.e == null) {
            this.e = rv4.d(this.a, e());
        }
        return (rv4) e26.g(this.e);
    }

    @Override // com.google.android.material.floatingactionbutton.b
    public void onAnimationStart(Animator animator) {
        this.d.c(animator);
    }
}
