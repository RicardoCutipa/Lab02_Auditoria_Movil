package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Method;
import o.ba7;
import o.t06;
/* loaded from: classes.dex */
public class o implements ba7 {
    private static Method G;
    private static Method H;
    private static Method I;
    private Runnable A;
    final Handler B;
    private final Rect C;
    private Rect D;
    private boolean E;
    PopupWindow F;
    private Context a;
    private ListAdapter b;
    DropDownListView c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private boolean m;
    private boolean n;

    /* renamed from: o  reason: collision with root package name */
    int f15o;
    private View p;
    private int q;
    private DataSetObserver r;
    private View s;
    private Drawable t;
    private AdapterView.OnItemClickListener u;
    private AdapterView.OnItemSelectedListener v;
    final j w;
    private final i x;
    private final h y;
    private final f z;

    /* loaded from: classes.dex */
    public class a extends n {
        public a(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.n
        /* renamed from: k */
        public o b() {
            return o.this;
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View X = o.this.X();
            if (X != null && X.getWindowToken() != null) {
                o.this.a();
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements AdapterView.OnItemSelectedListener {
        public c() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            DropDownListView dropDownListView;
            if (i != -1 && (dropDownListView = o.this.c) != null) {
                dropDownListView.setListSelectionHidden(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        @DoNotInline
        public static int a(PopupWindow popupWindow, View view, int i, boolean z) {
            return popupWindow.getMaxAvailableHeight(view, i, z);
        }
    }

    /* loaded from: classes.dex */
    public static class e {
        @DoNotInline
        public static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        @DoNotInline
        public static void b(PopupWindow popupWindow, boolean z) {
            popupWindow.setIsClippedToScreen(z);
        }
    }

    /* loaded from: classes.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.T();
        }
    }

    /* loaded from: classes.dex */
    public class g extends DataSetObserver {
        public g() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (o.this.d()) {
                o.this.a();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            o.this.dismiss();
        }
    }

    /* loaded from: classes.dex */
    public class h implements AbsListView.OnScrollListener {
        public h() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i == 1 && !o.this.h0() && o.this.F.getContentView() != null) {
                o oVar = o.this;
                oVar.B.removeCallbacks(oVar.w);
                o.this.w.run();
            }
        }
    }

    /* loaded from: classes.dex */
    public class i implements View.OnTouchListener {
        public i() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = o.this.F) != null && popupWindow.isShowing() && x >= 0 && x < o.this.F.getWidth() && y >= 0 && y < o.this.F.getHeight()) {
                o oVar = o.this;
                oVar.B.postDelayed(oVar.w, 250L);
                return false;
            } else if (action == 1) {
                o oVar2 = o.this;
                oVar2.B.removeCallbacks(oVar2.w);
                return false;
            } else {
                return false;
            }
        }
    }

    /* loaded from: classes.dex */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = o.this.c;
            if (dropDownListView != null && ViewCompat.isAttachedToWindow(dropDownListView) && o.this.c.getCount() > o.this.c.getChildCount()) {
                int childCount = o.this.c.getChildCount();
                o oVar = o.this;
                if (childCount <= oVar.f15o) {
                    oVar.F.setInputMethodMode(2);
                    o.this.a();
                }
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                G = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                I = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                H = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public o(Context context) {
        this(context, null, R$attr.listPopupWindowStyle);
    }

    @Override // o.ba7
    @Nullable
    public ListView N() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int S() {
        int i2;
        int i3;
        int makeMeasureSpec;
        int i4;
        boolean z = true;
        if (this.c == null) {
            Context context = this.a;
            this.A = new b();
            DropDownListView W = W(context, !this.E);
            this.c = W;
            Drawable drawable = this.t;
            if (drawable != null) {
                W.setSelector(drawable);
            }
            this.c.setAdapter(this.b);
            this.c.setOnItemClickListener(this.u);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new c());
            this.c.setOnScrollListener(this.y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.v;
            if (onItemSelectedListener != null) {
                this.c.setOnItemSelectedListener(onItemSelectedListener);
            }
            DropDownListView dropDownListView = this.c;
            View view = this.p;
            if (view != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i5 = this.q;
                if (i5 != 0) {
                    if (i5 != 1) {
                        Log.e("ListPopupWindow", "Invalid hint position " + this.q);
                    } else {
                        linearLayout.addView(dropDownListView, layoutParams);
                        linearLayout.addView(view);
                    }
                } else {
                    linearLayout.addView(view);
                    linearLayout.addView(dropDownListView, layoutParams);
                }
                int i6 = this.e;
                if (i6 >= 0) {
                    i4 = Integer.MIN_VALUE;
                } else {
                    i6 = 0;
                    i4 = 0;
                }
                view.measure(View.MeasureSpec.makeMeasureSpec(i6, i4), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
                i2 = view.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                dropDownListView = linearLayout;
            } else {
                i2 = 0;
            }
            this.F.setContentView(dropDownListView);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.F.getContentView();
            View view2 = this.p;
            if (view2 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i2 = view2.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i2 = 0;
            }
        }
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.getPadding(this.C);
            Rect rect = this.C;
            int i7 = rect.top;
            i3 = rect.bottom + i7;
            if (!this.i) {
                this.g = -i7;
            }
        } else {
            this.C.setEmpty();
            i3 = 0;
        }
        if (this.F.getInputMethodMode() != 2) {
            z = false;
        }
        int Z = Z(X(), this.g, z);
        if (!this.m && this.d != -1) {
            int i8 = this.e;
            if (i8 != -2) {
                if (i8 != -1) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                } else {
                    int i9 = this.a.getResources().getDisplayMetrics().widthPixels;
                    Rect rect2 = this.C;
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - (rect2.left + rect2.right), 1073741824);
                }
            } else {
                int i10 = this.a.getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = this.C;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10 - (rect3.left + rect3.right), Integer.MIN_VALUE);
            }
            int d2 = this.c.d(makeMeasureSpec, 0, -1, Z - i2, -1);
            if (d2 > 0) {
                i2 += i3 + this.c.getPaddingTop() + this.c.getPaddingBottom();
            }
            return d2 + i2;
        }
        return Z + i3;
    }

    public void T() {
        DropDownListView dropDownListView = this.c;
        if (dropDownListView != null) {
            dropDownListView.setListSelectionHidden(true);
            dropDownListView.requestLayout();
        }
    }

    public View.OnTouchListener V(View view) {
        return new a(view);
    }

    @NonNull
    public DropDownListView W(Context context, boolean z) {
        return new DropDownListView(context, z);
    }

    @Nullable
    public View X() {
        return this.s;
    }

    public final int Z(View view, int i2, boolean z) {
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = H;
            if (method != null) {
                try {
                    return ((Integer) method.invoke(this.F, view, Integer.valueOf(i2), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            return this.F.getMaxAvailableHeight(view, i2);
        }
        return d.a(this.F, view, i2, z);
    }

    @Override // o.ba7
    public void a() {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int S = S();
        boolean h0 = h0();
        t06.b(this.F, this.h);
        boolean z2 = true;
        if (this.F.isShowing()) {
            if (!ViewCompat.isAttachedToWindow(X())) {
                return;
            }
            int i6 = this.e;
            if (i6 == -1) {
                i6 = -1;
            } else if (i6 == -2) {
                i6 = X().getWidth();
            }
            int i7 = this.d;
            if (i7 == -1) {
                if (!h0) {
                    S = -1;
                }
                if (h0) {
                    PopupWindow popupWindow = this.F;
                    if (this.e == -1) {
                        i5 = -1;
                    } else {
                        i5 = 0;
                    }
                    popupWindow.setWidth(i5);
                    this.F.setHeight(0);
                } else {
                    PopupWindow popupWindow2 = this.F;
                    if (this.e == -1) {
                        i4 = -1;
                    } else {
                        i4 = 0;
                    }
                    popupWindow2.setWidth(i4);
                    this.F.setHeight(-1);
                }
            } else if (i7 != -2) {
                S = i7;
            }
            this.F.setOutsideTouchable((this.n || this.m) ? false : false);
            PopupWindow popupWindow3 = this.F;
            View X = X();
            int i8 = this.f;
            int i9 = this.g;
            if (i6 < 0) {
                i2 = -1;
            } else {
                i2 = i6;
            }
            if (S < 0) {
                i3 = -1;
            } else {
                i3 = S;
            }
            popupWindow3.update(X, i8, i9, i2, i3);
            return;
        }
        int i10 = this.e;
        if (i10 == -1) {
            i10 = -1;
        } else if (i10 == -2) {
            i10 = X().getWidth();
        }
        int i11 = this.d;
        if (i11 == -1) {
            S = -1;
        } else if (i11 != -2) {
            S = i11;
        }
        this.F.setWidth(i10);
        this.F.setHeight(S);
        v0(true);
        PopupWindow popupWindow4 = this.F;
        if (!this.n && !this.m) {
            z = true;
        } else {
            z = false;
        }
        popupWindow4.setOutsideTouchable(z);
        this.F.setTouchInterceptor(this.x);
        if (this.k) {
            t06.a(this.F, this.j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = I;
            if (method != null) {
                try {
                    method.invoke(this.F, this.D);
                } catch (Exception e2) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        } else {
            e.a(this.F, this.D);
        }
        t06.c(this.F, X(), this.f, this.g, this.l);
        this.c.setSelection(-1);
        if (!this.E || this.c.isInTouchMode()) {
            T();
        }
        if (!this.E) {
            this.B.post(this.z);
        }
    }

    @Nullable
    public Object b0() {
        if (!d()) {
            return null;
        }
        return this.c.getSelectedItem();
    }

    public void c(@Nullable Drawable drawable) {
        this.F.setBackgroundDrawable(drawable);
    }

    @Override // o.ba7
    public boolean d() {
        return this.F.isShowing();
    }

    public long d0() {
        if (!d()) {
            return Long.MIN_VALUE;
        }
        return this.c.getSelectedItemId();
    }

    @Override // o.ba7
    public void dismiss() {
        this.F.dismiss();
        j0();
        this.F.setContentView(null);
        this.c = null;
        this.B.removeCallbacks(this.w);
    }

    public int e() {
        return this.f;
    }

    public int e0() {
        if (!d()) {
            return -1;
        }
        return this.c.getSelectedItemPosition();
    }

    @Nullable
    public View f0() {
        if (!d()) {
            return null;
        }
        return this.c.getSelectedView();
    }

    public void g(int i2) {
        this.f = i2;
    }

    public int g0() {
        return this.e;
    }

    public boolean h0() {
        if (this.F.getInputMethodMode() == 2) {
            return true;
        }
        return false;
    }

    @Nullable
    public Drawable i() {
        return this.F.getBackground();
    }

    public boolean i0() {
        return this.E;
    }

    public final void j0() {
        View view = this.p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.p);
            }
        }
    }

    public void k0(@Nullable View view) {
        this.s = view;
    }

    public void l0(@StyleRes int i2) {
        this.F.setAnimationStyle(i2);
    }

    public void m0(int i2) {
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.getPadding(this.C);
            Rect rect = this.C;
            this.e = rect.left + rect.right + i2;
            return;
        }
        y0(i2);
    }

    public void n0(int i2) {
        this.l = i2;
    }

    public void o(int i2) {
        this.g = i2;
        this.i = true;
    }

    public void o0(@Nullable Rect rect) {
        Rect rect2;
        if (rect != null) {
            rect2 = new Rect(rect);
        } else {
            rect2 = null;
        }
        this.D = rect2;
    }

    public void p0(int i2) {
        if (i2 < 0 && -2 != i2 && -1 != i2) {
            throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
        }
        this.d = i2;
    }

    public void q0(int i2) {
        this.F.setInputMethodMode(i2);
    }

    public void r0(boolean z) {
        this.E = z;
        this.F.setFocusable(z);
    }

    public void s0(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.F.setOnDismissListener(onDismissListener);
    }

    public int t() {
        if (!this.i) {
            return 0;
        }
        return this.g;
    }

    public void t0(@Nullable AdapterView.OnItemClickListener onItemClickListener) {
        this.u = onItemClickListener;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void u0(boolean z) {
        this.k = true;
        this.j = z;
    }

    public final void v0(boolean z) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = G;
            if (method != null) {
                try {
                    method.invoke(this.F, Boolean.valueOf(z));
                    return;
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                    return;
                }
            }
            return;
        }
        e.b(this.F, z);
    }

    public void w0(int i2) {
        this.q = i2;
    }

    public void x0(int i2) {
        DropDownListView dropDownListView = this.c;
        if (d() && dropDownListView != null) {
            dropDownListView.setListSelectionHidden(false);
            dropDownListView.setSelection(i2);
            if (dropDownListView.getChoiceMode() != 0) {
                dropDownListView.setItemChecked(i2, true);
            }
        }
    }

    public void y(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.r;
        if (dataSetObserver == null) {
            this.r = new g();
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.r);
        }
        DropDownListView dropDownListView = this.c;
        if (dropDownListView != null) {
            dropDownListView.setAdapter(this.b);
        }
    }

    public void y0(int i2) {
        this.e = i2;
    }

    public o(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0);
    }

    public o(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.d = -2;
        this.e = -2;
        this.h = 1002;
        this.l = 0;
        this.m = false;
        this.n = false;
        this.f15o = Integer.MAX_VALUE;
        this.q = 0;
        this.w = new j();
        this.x = new i();
        this.y = new h();
        this.z = new f();
        this.C = new Rect();
        this.a = context;
        this.B = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPopupWindow, i2, i3);
        this.f = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.i = true;
        }
        obtainStyledAttributes.recycle();
        androidx.appcompat.widget.g gVar = new androidx.appcompat.widget.g(context, attributeSet, i2, i3);
        this.F = gVar;
        gVar.setInputMethodMode(1);
    }
}
