package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$drawable;
import androidx.appcompat.R$id;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import o.du8;
import o.gu8;
import o.k4;
import o.ln;
import o.pe1;
import o.x38;
/* loaded from: classes.dex */
public class p implements pe1 {
    public Toolbar a;
    public int b;
    public View c;
    public Spinner d;
    public View e;
    public Drawable f;
    public Drawable g;
    public Drawable h;
    public boolean i;
    public CharSequence j;
    public CharSequence k;
    public CharSequence l;
    public Window.Callback m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public ActionMenuPresenter f16o;
    public int p;
    public int q;
    public Drawable r;

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public final k4 a;

        public a() {
            this.a = new k4(p.this.a.getContext(), 0, 16908332, 0, 0, p.this.j);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p pVar = p.this;
            Window.Callback callback = pVar.m;
            if (callback != null && pVar.n) {
                callback.onMenuItemSelected(0, this.a);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends gu8 {
        public boolean a = false;
        public final /* synthetic */ int b;

        public b(int i) {
            this.b = i;
        }

        @Override // o.gu8, o.fu8
        public void a(View view) {
            this.a = true;
        }

        @Override // o.gu8, o.fu8
        public void b(View view) {
            if (!this.a) {
                p.this.a.setVisibility(this.b);
            }
        }

        @Override // o.gu8, o.fu8
        public void c(View view) {
            p.this.a.setVisibility(0);
        }
    }

    public p(Toolbar toolbar, boolean z) {
        this(toolbar, z, R$string.abc_action_bar_up_description, R$drawable.abc_ic_ab_back_material);
    }

    @Override // o.pe1
    public void A(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.a;
            if (parent == toolbar) {
                toolbar.removeView(this.c);
            }
        }
        this.c = scrollingTabContainerView;
        if (scrollingTabContainerView != null && this.p == 2) {
            this.a.addView(scrollingTabContainerView, 0);
            Toolbar.g gVar = (Toolbar.g) this.c.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) gVar).width = -2;
            ((ViewGroup.MarginLayoutParams) gVar).height = -2;
            gVar.a = 8388691;
            scrollingTabContainerView.setAllowCollapse(true);
        }
    }

    @Override // o.pe1
    public void B(Drawable drawable) {
        this.g = drawable;
        R();
    }

    @Override // o.pe1
    public void C(int i) {
        Drawable drawable;
        if (i != 0) {
            drawable = ln.b(getContext(), i);
        } else {
            drawable = null;
        }
        B(drawable);
    }

    @Override // o.pe1
    public void D(int i) {
        Drawable drawable;
        if (i != 0) {
            drawable = ln.b(getContext(), i);
        } else {
            drawable = null;
        }
        K(drawable);
    }

    @Override // o.pe1
    public void E(g.a aVar, MenuBuilder.a aVar2) {
        this.a.setMenuCallbacks(aVar, aVar2);
    }

    @Override // o.pe1
    public void F(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        M();
        this.d.setAdapter(spinnerAdapter);
        this.d.setOnItemSelectedListener(onItemSelectedListener);
    }

    @Override // o.pe1
    public boolean G() {
        if (this.g != null) {
            return true;
        }
        return false;
    }

    @Override // o.pe1
    public int H() {
        return this.b;
    }

    @Override // o.pe1
    public void I(View view) {
        View view2 = this.e;
        if (view2 != null && (this.b & 16) != 0) {
            this.a.removeView(view2);
        }
        this.e = view;
        if (view != null && (this.b & 16) != 0) {
            this.a.addView(view);
        }
    }

    @Override // o.pe1
    public void J() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // o.pe1
    public void K(Drawable drawable) {
        this.h = drawable;
        Q();
    }

    public final int L() {
        if (this.a.getNavigationIcon() != null) {
            this.r = this.a.getNavigationIcon();
            return 15;
        }
        return 11;
    }

    public final void M() {
        if (this.d == null) {
            this.d = new AppCompatSpinner(getContext(), null, R$attr.actionDropDownStyle);
            this.d.setLayoutParams(new Toolbar.g(-2, -2, 8388627));
        }
    }

    public void N(int i) {
        if (i == this.q) {
            return;
        }
        this.q = i;
        if (TextUtils.isEmpty(this.a.getNavigationContentDescription())) {
            u(this.q);
        }
    }

    public final void O(CharSequence charSequence) {
        this.j = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setTitle(charSequence);
            if (this.i) {
                ViewCompat.setAccessibilityPaneTitle(this.a.getRootView(), charSequence);
            }
        }
    }

    public final void P() {
        if ((this.b & 4) != 0) {
            if (TextUtils.isEmpty(this.l)) {
                this.a.setNavigationContentDescription(this.q);
            } else {
                this.a.setNavigationContentDescription(this.l);
            }
        }
    }

    public final void Q() {
        if ((this.b & 4) != 0) {
            Toolbar toolbar = this.a;
            Drawable drawable = this.h;
            if (drawable == null) {
                drawable = this.r;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.a.setNavigationIcon((Drawable) null);
    }

    public final void R() {
        Drawable drawable;
        int i = this.b;
        if ((i & 2) != 0) {
            if ((i & 1) != 0) {
                drawable = this.g;
                if (drawable == null) {
                    drawable = this.f;
                }
            } else {
                drawable = this.f;
            }
        } else {
            drawable = null;
        }
        this.a.setLogo(drawable);
    }

    @Override // o.pe1
    public boolean a() {
        return this.a.canShowOverflowMenu();
    }

    @Override // o.pe1
    public boolean b() {
        return this.a.hideOverflowMenu();
    }

    @Override // o.pe1
    public void c(Drawable drawable) {
        ViewCompat.setBackground(this.a, drawable);
    }

    @Override // o.pe1
    public void collapseActionView() {
        this.a.collapseActionView();
    }

    @Override // o.pe1
    public boolean d() {
        return this.a.showOverflowMenu();
    }

    @Override // o.pe1
    public boolean e() {
        return this.a.isOverflowMenuShowing();
    }

    @Override // o.pe1
    public boolean f() {
        return this.a.isOverflowMenuShowPending();
    }

    @Override // o.pe1
    public boolean g() {
        return this.a.hasExpandedActionView();
    }

    @Override // o.pe1
    public Context getContext() {
        return this.a.getContext();
    }

    @Override // o.pe1
    public int getHeight() {
        return this.a.getHeight();
    }

    @Override // o.pe1
    public CharSequence getSubtitle() {
        return this.a.getSubtitle();
    }

    @Override // o.pe1
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // o.pe1
    public int getVisibility() {
        return this.a.getVisibility();
    }

    @Override // o.pe1
    public boolean h() {
        return this.a.isTitleTruncated();
    }

    @Override // o.pe1
    public void i(int i) {
        View view;
        int i2 = this.b ^ i;
        this.b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    P();
                }
                Q();
            }
            if ((i2 & 3) != 0) {
                R();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.a.setTitle(this.j);
                    this.a.setSubtitle(this.k);
                } else {
                    this.a.setTitle((CharSequence) null);
                    this.a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) != 0 && (view = this.e) != null) {
                if ((i & 16) != 0) {
                    this.a.addView(view);
                } else {
                    this.a.removeView(view);
                }
            }
        }
    }

    @Override // o.pe1
    public void j(CharSequence charSequence) {
        this.l = charSequence;
        P();
    }

    @Override // o.pe1
    public void k(CharSequence charSequence) {
        this.k = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setSubtitle(charSequence);
        }
    }

    @Override // o.pe1
    public void l(int i) {
        Spinner spinner = this.d;
        if (spinner != null) {
            spinner.setSelection(i);
            return;
        }
        throw new IllegalStateException("Can't set dropdown selected position without an adapter");
    }

    @Override // o.pe1
    public Menu m() {
        return this.a.getMenu();
    }

    @Override // o.pe1
    public int n() {
        return this.p;
    }

    @Override // o.pe1
    public du8 o(int i, long j) {
        float f;
        du8 animate = ViewCompat.animate(this.a);
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        return animate.b(f).f(j).h(new b(i));
    }

    @Override // o.pe1
    public void p(int i) {
        View view;
        int i2 = this.p;
        if (i != i2) {
            if (i2 != 1) {
                if (i2 == 2 && (view = this.c) != null) {
                    ViewParent parent = view.getParent();
                    Toolbar toolbar = this.a;
                    if (parent == toolbar) {
                        toolbar.removeView(this.c);
                    }
                }
            } else {
                Spinner spinner = this.d;
                if (spinner != null) {
                    ViewParent parent2 = spinner.getParent();
                    Toolbar toolbar2 = this.a;
                    if (parent2 == toolbar2) {
                        toolbar2.removeView(this.d);
                    }
                }
            }
            this.p = i;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        View view2 = this.c;
                        if (view2 != null) {
                            this.a.addView(view2, 0);
                            Toolbar.g gVar = (Toolbar.g) this.c.getLayoutParams();
                            ((ViewGroup.MarginLayoutParams) gVar).width = -2;
                            ((ViewGroup.MarginLayoutParams) gVar).height = -2;
                            gVar.a = 8388691;
                            return;
                        }
                        return;
                    }
                    throw new IllegalArgumentException("Invalid navigation mode " + i);
                }
                M();
                this.a.addView(this.d, 0);
            }
        }
    }

    @Override // o.pe1
    public boolean q() {
        if (this.f != null) {
            return true;
        }
        return false;
    }

    @Override // o.pe1
    public ViewGroup r() {
        return this.a;
    }

    @Override // o.pe1
    public void s(boolean z) {
    }

    @Override // o.pe1
    public void setIcon(int i) {
        setIcon(i != 0 ? ln.b(getContext(), i) : null);
    }

    @Override // o.pe1
    public void setMenu(Menu menu, g.a aVar) {
        if (this.f16o == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.a.getContext());
            this.f16o = actionMenuPresenter;
            actionMenuPresenter.s(R$id.action_menu_presenter);
        }
        this.f16o.e(aVar);
        this.a.setMenu((MenuBuilder) menu, this.f16o);
    }

    @Override // o.pe1
    public void setMenuPrepared() {
        this.n = true;
    }

    @Override // o.pe1
    public void setTitle(CharSequence charSequence) {
        this.i = true;
        O(charSequence);
    }

    @Override // o.pe1
    public void setVisibility(int i) {
        this.a.setVisibility(i);
    }

    @Override // o.pe1
    public void setWindowCallback(Window.Callback callback) {
        this.m = callback;
    }

    @Override // o.pe1
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.i) {
            O(charSequence);
        }
    }

    @Override // o.pe1
    public int t() {
        Spinner spinner = this.d;
        if (spinner != null) {
            return spinner.getSelectedItemPosition();
        }
        return 0;
    }

    @Override // o.pe1
    public void u(int i) {
        String string;
        if (i == 0) {
            string = null;
        } else {
            string = getContext().getString(i);
        }
        j(string);
    }

    @Override // o.pe1
    public void v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // o.pe1
    public int w() {
        Spinner spinner = this.d;
        if (spinner != null) {
            return spinner.getCount();
        }
        return 0;
    }

    @Override // o.pe1
    public void x(boolean z) {
        this.a.setCollapsible(z);
    }

    @Override // o.pe1
    public void y() {
        this.a.dismissPopupMenus();
    }

    @Override // o.pe1
    public View z() {
        return this.e;
    }

    public p(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.p = 0;
        this.q = 0;
        this.a = toolbar;
        this.j = toolbar.getTitle();
        this.k = toolbar.getSubtitle();
        this.i = this.j != null;
        this.h = toolbar.getNavigationIcon();
        x38 v = x38.v(toolbar.getContext(), null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        this.r = v.g(R$styleable.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence p = v.p(R$styleable.ActionBar_title);
            if (!TextUtils.isEmpty(p)) {
                setTitle(p);
            }
            CharSequence p2 = v.p(R$styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(p2)) {
                k(p2);
            }
            Drawable g = v.g(R$styleable.ActionBar_logo);
            if (g != null) {
                B(g);
            }
            Drawable g2 = v.g(R$styleable.ActionBar_icon);
            if (g2 != null) {
                setIcon(g2);
            }
            if (this.h == null && (drawable = this.r) != null) {
                K(drawable);
            }
            i(v.k(R$styleable.ActionBar_displayOptions, 0));
            int n = v.n(R$styleable.ActionBar_customNavigationLayout, 0);
            if (n != 0) {
                I(LayoutInflater.from(this.a.getContext()).inflate(n, (ViewGroup) this.a, false));
                i(this.b | 16);
            }
            int m = v.m(R$styleable.ActionBar_height, 0);
            if (m > 0) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.height = m;
                this.a.setLayoutParams(layoutParams);
            }
            int e = v.e(R$styleable.ActionBar_contentInsetStart, -1);
            int e2 = v.e(R$styleable.ActionBar_contentInsetEnd, -1);
            if (e >= 0 || e2 >= 0) {
                this.a.setContentInsetsRelative(Math.max(e, 0), Math.max(e2, 0));
            }
            int n2 = v.n(R$styleable.ActionBar_titleTextStyle, 0);
            if (n2 != 0) {
                Toolbar toolbar2 = this.a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), n2);
            }
            int n3 = v.n(R$styleable.ActionBar_subtitleTextStyle, 0);
            if (n3 != 0) {
                Toolbar toolbar3 = this.a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), n3);
            }
            int n4 = v.n(R$styleable.ActionBar_popupTheme, 0);
            if (n4 != 0) {
                this.a.setPopupTheme(n4);
            }
        } else {
            this.b = L();
        }
        v.w();
        N(i);
        this.l = this.a.getNavigationContentDescription();
        this.a.setNavigationOnClickListener(new a());
    }

    @Override // o.pe1
    public void setIcon(Drawable drawable) {
        this.f = drawable;
        R();
    }
}
