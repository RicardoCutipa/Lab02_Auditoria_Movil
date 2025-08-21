package com.snaptube.premium.navigation;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.snaptube.premium.R;
import com.snaptube.premium.navigation.NavigationBarItemViewV2;
import com.snaptube.ui.anim.ViewAnimator;
import o.bh6;
import o.d88;
import o.hj;
import o.ij;
import o.jk1;
import o.jl7;
import o.lg3;
import o.ub7;
import o.v45;
import o.zw1;
/* loaded from: classes4.dex */
public class NavigationBarItemViewV2 extends ConstraintLayout {
    public ImageView A;
    public TextView B;
    public lg3 C;
    public String D;
    public Pair E;
    public String F;
    public String G;
    public String H;
    public final ub7 I;
    public TextView z;

    /* loaded from: classes4.dex */
    public class a extends ub7 {
        public a(int i, int i2) {
            super(i, i2);
        }

        @Override // o.ax7
        /* renamed from: q */
        public void i(Drawable drawable, d88 d88Var) {
            if (NavigationBarItemViewV2.this.A == null) {
                return;
            }
            Drawable mutate = drawable.getConstantState().newDrawable().mutate();
            mutate.setColorFilter(ContextCompat.getColor(NavigationBarItemViewV2.this.getContext(), R.color.text_accent_color), PorterDuff.Mode.SRC_ATOP);
            NavigationBarItemViewV2.this.A.setImageDrawable(zw1.i(drawable, mutate));
        }
    }

    public NavigationBarItemViewV2(@NonNull Context context) {
        super(context);
        this.I = new a(jk1.b(getContext(), 24), jk1.b(getContext(), 24));
        q0();
    }

    private void q0() {
        LayoutInflater.from(getContext()).inflate(R.layout.item_navigation_bar_v2, (ViewGroup) this, true);
        this.A = (ImageView) findViewById(R.id.iv_icon);
        this.z = (TextView) findViewById(R.id.tv_text);
        this.B = (TextView) findViewById(R.id.badge);
    }

    /* renamed from: A0 */
    public final void u0(String str) {
        this.D = str;
        this.B.setText(str);
    }

    public void B0(boolean z) {
        if (z) {
            AppCompatDelegate.N(2);
        }
        z0(this.E, this.H, this.F, this.G);
        AppCompatDelegate.N(v45.k());
    }

    @NonNull
    public ImageView getIconView() {
        return this.A;
    }

    @NonNull
    public TextView getTitleView() {
        return this.z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lg3 lg3Var = this.C;
        if (lg3Var != null) {
            lg3Var.cancel();
        }
    }

    public void p0() {
        u0("");
        this.B.setVisibility(8);
    }

    public boolean r0() {
        String str = this.D;
        if (str != null && !str.equals("")) {
            return true;
        }
        return false;
    }

    public boolean s0() {
        String str = this.D;
        if (str != null && str.equals("")) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        this.A.setSelected(z);
        this.z.setSelected(z);
        this.z.setTypeface(null, z ? 1 : 0);
    }

    public final void v0(final String str) {
        if (r0()) {
            ViewAnimator.i(this.B).o(1.0f, 0.0f).f(100L).m(new ij() { // from class: o.g25
                @Override // o.ij
                public final void onStop() {
                    NavigationBarItemViewV2.this.t0(str);
                }
            }).t(this.B).o(0.0f, 1.0f).f(350L).j(new jl7(0.4f)).r();
        } else {
            ViewAnimator.i(this.B).o(0.0f, 1.0f).f(350L).j(new jl7(0.4f)).l(new hj() { // from class: o.h25
                @Override // o.hj
                public final void onStart() {
                    NavigationBarItemViewV2.this.u0(str);
                }
            }).r();
        }
    }

    public void w0(int i) {
        String valueOf;
        if (i < 0) {
            i = 0;
        }
        if (i > 99) {
            valueOf = "99+";
        } else {
            valueOf = String.valueOf(i);
        }
        if (TextUtils.equals(this.D, valueOf)) {
            return;
        }
        this.B.setVisibility(0);
        v0(valueOf);
    }

    public void x0() {
        this.B.setVisibility(0);
        u0("");
        this.B.setScaleX(0.32f);
        this.B.setScaleY(0.32f);
    }

    public final void y0(Drawable drawable, String str, String str2) {
        this.z.setText(str);
        this.A.setImageDrawable(drawable);
        if (!TextUtils.isEmpty(str2)) {
            com.bumptech.glide.a.v(getContext()).y(str2).E0(this.I);
        }
    }

    public void z0(Pair pair, String str, String str2, String str3) {
        this.E = pair;
        this.H = str;
        this.F = str2;
        this.G = str3;
        this.z.setText(str);
        this.z.setTextColor(zw1.h(ContextCompat.getColor(getContext(), R.color.content_soft), ContextCompat.getColor(getContext(), R.color.content_main)));
        this.B.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.bg_tab_badge));
        Drawable drawable = ContextCompat.getDrawable(this.A.getContext(), ((Integer) pair.first).intValue());
        if (!((Integer) pair.first).equals(pair.second)) {
            drawable = zw1.i(ContextCompat.getDrawable(this.A.getContext(), ((Integer) pair.first).intValue()), ContextCompat.getDrawable(this.A.getContext(), ((Integer) pair.second).intValue()));
        }
        this.A.setImageDrawable(drawable);
        if (str2 == null) {
            return;
        }
        if (str3 == null) {
            y0(drawable, str, str2);
            return;
        }
        if (this.C == null) {
            this.C = new bh6(this.A);
        }
        this.C.a(str2, str3);
    }

    public NavigationBarItemViewV2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.I = new a(jk1.b(getContext(), 24), jk1.b(getContext(), 24));
        q0();
    }

    public NavigationBarItemViewV2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.I = new a(jk1.b(getContext(), 24), jk1.b(getContext(), 24));
        q0();
    }
}
