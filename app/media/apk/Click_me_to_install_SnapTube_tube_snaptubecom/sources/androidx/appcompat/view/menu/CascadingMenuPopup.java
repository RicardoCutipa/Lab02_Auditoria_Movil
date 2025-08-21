package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import o.pz2;
import o.rq4;
import o.vq4;
/* loaded from: classes.dex */
public final class CascadingMenuPopup extends vq4 implements g, View.OnKeyListener, PopupWindow.OnDismissListener {
    public static final int B = R$layout.abc_cascading_menu_item_layout;
    public boolean A;
    public final Context b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final Handler g;

    /* renamed from: o  reason: collision with root package name */
    public View f5o;
    public View p;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public boolean w;
    public g.a x;
    public ViewTreeObserver y;
    public PopupWindow.OnDismissListener z;
    public final List h = new ArrayList();
    public final List i = new ArrayList();
    public final ViewTreeObserver.OnGlobalLayoutListener j = new a();
    public final View.OnAttachStateChangeListener k = new b();
    public final rq4 l = new c();
    public int m = 0;
    public int n = 0;
    public boolean v = false;
    public int q = E();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface HorizPosition {
    }

    /* loaded from: classes.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (CascadingMenuPopup.this.d() && CascadingMenuPopup.this.i.size() > 0 && !((d) CascadingMenuPopup.this.i.get(0)).a.i0()) {
                View view = CascadingMenuPopup.this.p;
                if (view != null && view.isShown()) {
                    for (d dVar : CascadingMenuPopup.this.i) {
                        dVar.a.a();
                    }
                    return;
                }
                CascadingMenuPopup.this.dismiss();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = CascadingMenuPopup.this.y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    CascadingMenuPopup.this.y = view.getViewTreeObserver();
                }
                CascadingMenuPopup cascadingMenuPopup = CascadingMenuPopup.this;
                cascadingMenuPopup.y.removeGlobalOnLayoutListener(cascadingMenuPopup.j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* loaded from: classes.dex */
    public class c implements rq4 {

        /* loaded from: classes.dex */
        public class a implements Runnable {
            public final /* synthetic */ d a;
            public final /* synthetic */ MenuItem b;
            public final /* synthetic */ MenuBuilder c;

            public a(d dVar, MenuItem menuItem, MenuBuilder menuBuilder) {
                this.a = dVar;
                this.b = menuItem;
                this.c = menuBuilder;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.a;
                if (dVar != null) {
                    CascadingMenuPopup.this.A = true;
                    dVar.b.e(false);
                    CascadingMenuPopup.this.A = false;
                }
                if (this.b.isEnabled() && this.b.hasSubMenu()) {
                    this.c.N(this.b, 4);
                }
            }
        }

        public c() {
        }

        @Override // o.rq4
        public void C(MenuBuilder menuBuilder, MenuItem menuItem) {
            CascadingMenuPopup.this.g.removeCallbacksAndMessages(menuBuilder);
        }

        @Override // o.rq4
        public void f(MenuBuilder menuBuilder, MenuItem menuItem) {
            d dVar = null;
            CascadingMenuPopup.this.g.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.i.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (menuBuilder == ((d) CascadingMenuPopup.this.i.get(i)).b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            if (i2 < CascadingMenuPopup.this.i.size()) {
                dVar = (d) CascadingMenuPopup.this.i.get(i2);
            }
            CascadingMenuPopup.this.g.postAtTime(new a(dVar, menuItem, menuBuilder), menuBuilder, SystemClock.uptimeMillis() + 200);
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        public final MenuPopupWindow a;
        public final MenuBuilder b;
        public final int c;

        public d(MenuPopupWindow menuPopupWindow, MenuBuilder menuBuilder, int i) {
            this.a = menuPopupWindow;
            this.b = menuBuilder;
            this.c = i;
        }

        public ListView a() {
            return this.a.N();
        }
    }

    public CascadingMenuPopup(Context context, View view, int i, int i2, boolean z) {
        this.b = context;
        this.f5o = view;
        this.d = i;
        this.e = i2;
        this.f = z;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.g = new Handler();
    }

    public final MenuPopupWindow A() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.b, null, this.d, this.e);
        menuPopupWindow.B0(this.l);
        menuPopupWindow.t0(this);
        menuPopupWindow.s0(this);
        menuPopupWindow.k0(this.f5o);
        menuPopupWindow.n0(this.n);
        menuPopupWindow.r0(true);
        menuPopupWindow.q0(2);
        return menuPopupWindow;
    }

    public final int B(MenuBuilder menuBuilder) {
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            if (menuBuilder == ((d) this.i.get(i)).b) {
                return i;
            }
        }
        return -1;
    }

    public final MenuItem C(MenuBuilder menuBuilder, MenuBuilder menuBuilder2) {
        int size = menuBuilder.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = menuBuilder.getItem(i);
            if (item.hasSubMenu() && menuBuilder2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    public final View D(d dVar, MenuBuilder menuBuilder) {
        androidx.appcompat.view.menu.c cVar;
        int i;
        int firstVisiblePosition;
        MenuItem C = C(dVar.b, menuBuilder);
        if (C == null) {
            return null;
        }
        ListView a2 = dVar.a();
        ListAdapter adapter = a2.getAdapter();
        int i2 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i = headerViewListAdapter.getHeadersCount();
            cVar = (androidx.appcompat.view.menu.c) headerViewListAdapter.getWrappedAdapter();
        } else {
            cVar = (androidx.appcompat.view.menu.c) adapter;
            i = 0;
        }
        int count = cVar.getCount();
        while (true) {
            if (i2 < count) {
                if (C == cVar.getItem(i2)) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 == -1 || (firstVisiblePosition = (i2 + i) - a2.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= a2.getChildCount()) {
            return null;
        }
        return a2.getChildAt(firstVisiblePosition);
    }

    public final int E() {
        if (ViewCompat.getLayoutDirection(this.f5o) != 1) {
            return 1;
        }
        return 0;
    }

    public final int F(int i) {
        List list = this.i;
        ListView a2 = ((d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        a2.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.p.getWindowVisibleDisplayFrame(rect);
        if (this.q == 1) {
            if (iArr[0] + a2.getWidth() + i <= rect.right) {
                return 1;
            }
            return 0;
        } else if (iArr[0] - i < 0) {
            return 1;
        } else {
            return 0;
        }
    }

    public final void G(MenuBuilder menuBuilder) {
        d dVar;
        View view;
        boolean z;
        int i;
        int i2;
        int i3;
        LayoutInflater from = LayoutInflater.from(this.b);
        androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(menuBuilder, from, this.f, B);
        if (!d() && this.v) {
            cVar.f(true);
        } else if (d()) {
            cVar.f(vq4.y(menuBuilder));
        }
        int p = vq4.p(cVar, null, this.b, this.c);
        MenuPopupWindow A = A();
        A.y(cVar);
        A.m0(p);
        A.n0(this.n);
        if (this.i.size() > 0) {
            List list = this.i;
            dVar = (d) list.get(list.size() - 1);
            view = D(dVar, menuBuilder);
        } else {
            dVar = null;
            view = null;
        }
        if (view != null) {
            A.C0(false);
            A.z0(null);
            int F = F(p);
            if (F == 1) {
                z = true;
            } else {
                z = false;
            }
            this.q = F;
            if (Build.VERSION.SDK_INT >= 26) {
                A.k0(view);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.f5o.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.n & 7) == 5) {
                    iArr[0] = iArr[0] + this.f5o.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.n & 5) == 5) {
                if (!z) {
                    p = view.getWidth();
                    i3 = i - p;
                }
                i3 = i + p;
            } else {
                if (z) {
                    p = view.getWidth();
                    i3 = i + p;
                }
                i3 = i - p;
            }
            A.g(i3);
            A.u0(true);
            A.o(i2);
        } else {
            if (this.r) {
                A.g(this.t);
            }
            if (this.s) {
                A.o(this.u);
            }
            A.o0(o());
        }
        this.i.add(new d(A, menuBuilder, this.q));
        A.a();
        ListView N = A.N();
        N.setOnKeyListener(this);
        if (dVar == null && this.w && menuBuilder.z() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) N, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(menuBuilder.z());
            N.addHeaderView(frameLayout, null, false);
            A.a();
        }
    }

    @Override // o.ba7
    public ListView N() {
        if (this.i.isEmpty()) {
            return null;
        }
        List list = this.i;
        return ((d) list.get(list.size() - 1)).a();
    }

    @Override // o.ba7
    public void a() {
        boolean z;
        if (d()) {
            return;
        }
        for (MenuBuilder menuBuilder : this.h) {
            G(menuBuilder);
        }
        this.h.clear();
        View view = this.f5o;
        this.p = view;
        if (view != null) {
            if (this.y == null) {
                z = true;
            } else {
                z = false;
            }
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.y = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.j);
            }
            this.p.addOnAttachStateChangeListener(this.k);
        }
    }

    @Override // androidx.appcompat.view.menu.g
    public void b(MenuBuilder menuBuilder, boolean z) {
        int B2 = B(menuBuilder);
        if (B2 < 0) {
            return;
        }
        int i = B2 + 1;
        if (i < this.i.size()) {
            ((d) this.i.get(i)).b.e(false);
        }
        d dVar = (d) this.i.remove(B2);
        dVar.b.Q(this);
        if (this.A) {
            dVar.a.A0(null);
            dVar.a.l0(0);
        }
        dVar.a.dismiss();
        int size = this.i.size();
        if (size > 0) {
            this.q = ((d) this.i.get(size - 1)).c;
        } else {
            this.q = E();
        }
        if (size == 0) {
            dismiss();
            g.a aVar = this.x;
            if (aVar != null) {
                aVar.b(menuBuilder, true);
            }
            ViewTreeObserver viewTreeObserver = this.y;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.y.removeGlobalOnLayoutListener(this.j);
                }
                this.y = null;
            }
            this.p.removeOnAttachStateChangeListener(this.k);
            this.z.onDismiss();
        } else if (z) {
            ((d) this.i.get(0)).b.e(false);
        }
    }

    @Override // o.ba7
    public boolean d() {
        if (this.i.size() <= 0 || !((d) this.i.get(0)).a.d()) {
            return false;
        }
        return true;
    }

    @Override // o.ba7
    public void dismiss() {
        int size = this.i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.i.toArray(new d[size]);
            for (int i = size - 1; i >= 0; i--) {
                d dVar = dVarArr[i];
                if (dVar.a.d()) {
                    dVar.a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.g
    public void e(g.a aVar) {
        this.x = aVar;
    }

    @Override // androidx.appcompat.view.menu.g
    public void f(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean g(j jVar) {
        for (d dVar : this.i) {
            if (jVar == dVar.b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (jVar.hasVisibleItems()) {
            m(jVar);
            g.a aVar = this.x;
            if (aVar != null) {
                aVar.c(jVar);
            }
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.g
    public Parcelable h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.g
    public void i(boolean z) {
        for (d dVar : this.i) {
            vq4.z(dVar.a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean j() {
        return false;
    }

    @Override // o.vq4
    public void m(MenuBuilder menuBuilder) {
        menuBuilder.c(this, this.b);
        if (d()) {
            G(menuBuilder);
        } else {
            this.h.add(menuBuilder);
        }
    }

    @Override // o.vq4
    public boolean n() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.i.size();
        int i = 0;
        while (true) {
            if (i < size) {
                dVar = (d) this.i.get(i);
                if (!dVar.a.d()) {
                    break;
                }
                i++;
            } else {
                dVar = null;
                break;
            }
        }
        if (dVar != null) {
            dVar.b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // o.vq4
    public void q(View view) {
        if (this.f5o != view) {
            this.f5o = view;
            this.n = pz2.b(this.m, ViewCompat.getLayoutDirection(view));
        }
    }

    @Override // o.vq4
    public void s(boolean z) {
        this.v = z;
    }

    @Override // o.vq4
    public void t(int i) {
        if (this.m != i) {
            this.m = i;
            this.n = pz2.b(i, ViewCompat.getLayoutDirection(this.f5o));
        }
    }

    @Override // o.vq4
    public void u(int i) {
        this.r = true;
        this.t = i;
    }

    @Override // o.vq4
    public void v(PopupWindow.OnDismissListener onDismissListener) {
        this.z = onDismissListener;
    }

    @Override // o.vq4
    public void w(boolean z) {
        this.w = z;
    }

    @Override // o.vq4
    public void x(int i) {
        this.s = true;
        this.u = i;
    }
}
