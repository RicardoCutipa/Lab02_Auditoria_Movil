package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.preference.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import o.e3;
import o.l26;
import o.na8;
import o.r26;
/* loaded from: classes.dex */
public class Preference implements Comparable<Preference> {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private int E;
    private int F;
    private b G;
    private List<Preference> H;
    private PreferenceGroup I;
    private boolean J;
    private boolean K;
    private final View.OnClickListener L;
    private Context a;
    @Nullable
    private androidx.preference.c b;
    @Nullable
    private l26 c;
    private long d;
    private boolean e;
    private c f;
    private int g;
    private int h;
    private CharSequence i;
    private CharSequence j;
    private int k;
    private Drawable l;
    private String m;
    private Intent n;

    /* renamed from: o  reason: collision with root package name */
    private String f52o;
    private Bundle p;
    private boolean q;
    private boolean r;
    private boolean s;
    private String t;
    private Object u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    /* loaded from: classes.dex */
    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new a();

        /* loaded from: classes.dex */
        public static class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public BaseSavedState createFromParcel(Parcel parcel) {
                return new BaseSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public BaseSavedState[] newArray(int i) {
                return new BaseSavedState[i];
            }
        }

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }

        public BaseSavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.c0(view);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void c(Preference preference);

        void e(Preference preference);

        void f(Preference preference);
    }

    /* loaded from: classes.dex */
    public interface c {
        boolean a(Preference preference);
    }

    public Preference(Context context, AttributeSet attributeSet, int i, int i2) {
        this.g = Integer.MAX_VALUE;
        this.h = 0;
        this.q = true;
        this.r = true;
        this.s = true;
        this.v = true;
        this.w = true;
        this.x = true;
        this.y = true;
        this.z = true;
        this.B = true;
        this.D = true;
        int i3 = R$layout.preference;
        this.E = i3;
        this.L = new a();
        this.a = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, i, i2);
        this.k = na8.n(obtainStyledAttributes, R$styleable.Preference_icon, R$styleable.Preference_android_icon, 0);
        this.m = na8.o(obtainStyledAttributes, R$styleable.Preference_key, R$styleable.Preference_android_key);
        this.i = na8.p(obtainStyledAttributes, R$styleable.Preference_title, R$styleable.Preference_android_title);
        this.j = na8.p(obtainStyledAttributes, R$styleable.Preference_summary, R$styleable.Preference_android_summary);
        this.g = na8.d(obtainStyledAttributes, R$styleable.Preference_order, R$styleable.Preference_android_order, Integer.MAX_VALUE);
        this.f52o = na8.o(obtainStyledAttributes, R$styleable.Preference_fragment, R$styleable.Preference_android_fragment);
        this.E = na8.n(obtainStyledAttributes, R$styleable.Preference_layout, R$styleable.Preference_android_layout, i3);
        this.F = na8.n(obtainStyledAttributes, R$styleable.Preference_widgetLayout, R$styleable.Preference_android_widgetLayout, 0);
        this.q = na8.b(obtainStyledAttributes, R$styleable.Preference_enabled, R$styleable.Preference_android_enabled, true);
        this.r = na8.b(obtainStyledAttributes, R$styleable.Preference_selectable, R$styleable.Preference_android_selectable, true);
        this.s = na8.b(obtainStyledAttributes, R$styleable.Preference_persistent, R$styleable.Preference_android_persistent, true);
        this.t = na8.o(obtainStyledAttributes, R$styleable.Preference_dependency, R$styleable.Preference_android_dependency);
        int i4 = R$styleable.Preference_allowDividerAbove;
        this.y = na8.b(obtainStyledAttributes, i4, i4, this.r);
        int i5 = R$styleable.Preference_allowDividerBelow;
        this.z = na8.b(obtainStyledAttributes, i5, i5, this.r);
        int i6 = R$styleable.Preference_defaultValue;
        if (obtainStyledAttributes.hasValue(i6)) {
            this.u = T(obtainStyledAttributes, i6);
        } else {
            int i7 = R$styleable.Preference_android_defaultValue;
            if (obtainStyledAttributes.hasValue(i7)) {
                this.u = T(obtainStyledAttributes, i7);
            }
        }
        this.D = na8.b(obtainStyledAttributes, R$styleable.Preference_shouldDisableView, R$styleable.Preference_android_shouldDisableView, true);
        int i8 = R$styleable.Preference_singleLineTitle;
        boolean hasValue = obtainStyledAttributes.hasValue(i8);
        this.A = hasValue;
        if (hasValue) {
            this.B = na8.b(obtainStyledAttributes, i8, R$styleable.Preference_android_singleLineTitle, true);
        }
        this.C = na8.b(obtainStyledAttributes, R$styleable.Preference_iconSpaceReserved, R$styleable.Preference_android_iconSpaceReserved, false);
        int i9 = R$styleable.Preference_isPreferenceVisible;
        this.x = na8.b(obtainStyledAttributes, i9, i9, true);
        obtainStyledAttributes.recycle();
    }

    public SharedPreferences A() {
        if (this.b != null && x() == null) {
            return this.b.j();
        }
        return null;
    }

    public final void A0(SharedPreferences.Editor editor) {
        if (this.b.r()) {
            editor.apply();
        }
    }

    public CharSequence B() {
        return this.j;
    }

    public final void B0() {
        Preference i;
        String str = this.t;
        if (str != null && (i = i(str)) != null) {
            i.C0(this);
        }
    }

    public CharSequence C() {
        return this.i;
    }

    public final void C0(Preference preference) {
        List<Preference> list = this.H;
        if (list != null) {
            list.remove(preference);
        }
    }

    public final int D() {
        return this.F;
    }

    public boolean E() {
        return !TextUtils.isEmpty(this.m);
    }

    public boolean F() {
        if (this.q && this.v && this.w) {
            return true;
        }
        return false;
    }

    public boolean G() {
        return this.s;
    }

    public boolean H() {
        return this.r;
    }

    public final boolean I() {
        return this.x;
    }

    public void J() {
        b bVar = this.G;
        if (bVar != null) {
            bVar.e(this);
        }
    }

    public void K(boolean z) {
        List<Preference> list = this.H;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).R(this, z);
        }
    }

    public void L() {
        b bVar = this.G;
        if (bVar != null) {
            bVar.f(this);
        }
    }

    public void M() {
        h0();
    }

    public void N(androidx.preference.c cVar) {
        this.b = cVar;
        if (!this.e) {
            this.d = cVar.d();
        }
        h();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void O(androidx.preference.c cVar, long j) {
        this.d = j;
        this.e = true;
        try {
            N(cVar);
        } finally {
            this.e = false;
        }
    }

    public void P(r26 r26Var) {
        int i;
        r26Var.itemView.setOnClickListener(this.L);
        r26Var.itemView.setId(this.h);
        TextView textView = (TextView) r26Var.O(16908310);
        int i2 = 8;
        if (textView != null) {
            CharSequence C = C();
            if (!TextUtils.isEmpty(C)) {
                textView.setText(C);
                textView.setVisibility(0);
                if (this.A) {
                    textView.setSingleLine(this.B);
                }
            } else {
                textView.setVisibility(8);
            }
        }
        TextView textView2 = (TextView) r26Var.O(16908304);
        if (textView2 != null) {
            CharSequence B = B();
            if (!TextUtils.isEmpty(B)) {
                textView2.setText(B);
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
        }
        ImageView imageView = (ImageView) r26Var.O(16908294);
        if (imageView != null) {
            if (this.k != 0 || this.l != null) {
                if (this.l == null) {
                    this.l = ContextCompat.getDrawable(j(), this.k);
                }
                Drawable drawable = this.l;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.l != null) {
                imageView.setVisibility(0);
            } else {
                if (this.C) {
                    i = 4;
                } else {
                    i = 8;
                }
                imageView.setVisibility(i);
            }
        }
        View O = r26Var.O(R$id.icon_frame);
        if (O == null) {
            O = r26Var.O(16908350);
        }
        if (O != null) {
            if (this.l != null) {
                O.setVisibility(0);
            } else {
                if (this.C) {
                    i2 = 4;
                }
                O.setVisibility(i2);
            }
        }
        if (this.D) {
            l0(r26Var.itemView, F());
        } else {
            l0(r26Var.itemView, true);
        }
        boolean H = H();
        r26Var.itemView.setFocusable(H);
        r26Var.itemView.setClickable(H);
        r26Var.R(this.y);
        r26Var.S(this.z);
    }

    public void Q() {
    }

    public void R(Preference preference, boolean z) {
        if (this.v == z) {
            this.v = !z;
            K(y0());
            J();
        }
    }

    public void S() {
        B0();
        this.J = true;
    }

    public Object T(TypedArray typedArray, int i) {
        return null;
    }

    public void V(Preference preference, boolean z) {
        if (this.w == z) {
            this.w = !z;
            K(y0());
            J();
        }
    }

    public void W() {
        B0();
    }

    public void X(Parcelable parcelable) {
        this.K = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    public Parcelable Y() {
        this.K = true;
        return AbsSavedState.EMPTY_STATE;
    }

    public void Z(Object obj) {
    }

    public void a(@Nullable PreferenceGroup preferenceGroup) {
        this.I = preferenceGroup;
    }

    @Deprecated
    public void a0(boolean z, Object obj) {
        Z(obj);
    }

    public boolean b(Object obj) {
        return true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void b0() {
        c.InterfaceC0036c f;
        if (!F()) {
            return;
        }
        Q();
        c cVar = this.f;
        if (cVar != null && cVar.a(this)) {
            return;
        }
        androidx.preference.c y = y();
        if ((y == null || (f = y.f()) == null || !f.r2(this)) && this.n != null) {
            j().startActivity(this.n);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void c() {
        this.J = false;
    }

    public void c0(View view) {
        b0();
    }

    @Override // java.lang.Comparable
    /* renamed from: d */
    public int compareTo(@NonNull Preference preference) {
        int i = this.g;
        int i2 = preference.g;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.i;
        CharSequence charSequence2 = preference.i;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.i.toString());
    }

    public boolean d0(boolean z) {
        if (!z0()) {
            return false;
        }
        if (z == t(!z)) {
            return true;
        }
        l26 x = x();
        if (x != null) {
            x.e(this.m, z);
        } else {
            SharedPreferences.Editor c2 = this.b.c();
            c2.putBoolean(this.m, z);
            A0(c2);
        }
        return true;
    }

    public boolean e0(int i) {
        if (!z0()) {
            return false;
        }
        if (i == u(~i)) {
            return true;
        }
        l26 x = x();
        if (x != null) {
            x.f(this.m, i);
        } else {
            SharedPreferences.Editor c2 = this.b.c();
            c2.putInt(this.m, i);
            A0(c2);
        }
        return true;
    }

    public void f(Bundle bundle) {
        Parcelable parcelable;
        if (E() && (parcelable = bundle.getParcelable(this.m)) != null) {
            this.K = false;
            X(parcelable);
            if (!this.K) {
                throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
            }
        }
    }

    public boolean f0(String str) {
        if (!z0()) {
            return false;
        }
        if (TextUtils.equals(str, v(null))) {
            return true;
        }
        l26 x = x();
        if (x != null) {
            x.g(this.m, str);
        } else {
            SharedPreferences.Editor c2 = this.b.c();
            c2.putString(this.m, str);
            A0(c2);
        }
        return true;
    }

    public void g(Bundle bundle) {
        if (E()) {
            this.K = false;
            Parcelable Y = Y();
            if (this.K) {
                if (Y != null) {
                    bundle.putParcelable(this.m, Y);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
        }
    }

    public boolean g0(Set<String> set) {
        if (!z0()) {
            return false;
        }
        if (set.equals(w(null))) {
            return true;
        }
        l26 x = x();
        if (x != null) {
            x.h(this.m, set);
        } else {
            SharedPreferences.Editor c2 = this.b.c();
            c2.putStringSet(this.m, set);
            A0(c2);
        }
        return true;
    }

    public final void h() {
        if (x() != null) {
            a0(true, this.u);
        } else if (z0() && A().contains(this.m)) {
            a0(true, null);
        } else {
            Object obj = this.u;
            if (obj != null) {
                a0(false, obj);
            }
        }
    }

    public final void h0() {
        if (TextUtils.isEmpty(this.t)) {
            return;
        }
        Preference i = i(this.t);
        if (i != null) {
            i.i0(this);
            return;
        }
        throw new IllegalStateException("Dependency \"" + this.t + "\" not found for preference \"" + this.m + "\" (title: \"" + ((Object) this.i) + "\"");
    }

    public Preference i(String str) {
        androidx.preference.c cVar;
        if (!TextUtils.isEmpty(str) && (cVar = this.b) != null) {
            return cVar.a(str);
        }
        return null;
    }

    public final void i0(Preference preference) {
        if (this.H == null) {
            this.H = new ArrayList();
        }
        this.H.add(preference);
        preference.R(this, y0());
    }

    public Context j() {
        return this.a;
    }

    public void j0(Bundle bundle) {
        f(bundle);
    }

    public Bundle k() {
        if (this.p == null) {
            this.p = new Bundle();
        }
        return this.p;
    }

    public void k0(Bundle bundle) {
        g(bundle);
    }

    public StringBuilder l() {
        StringBuilder sb = new StringBuilder();
        CharSequence C = C();
        if (!TextUtils.isEmpty(C)) {
            sb.append(C);
            sb.append(' ');
        }
        CharSequence B = B();
        if (!TextUtils.isEmpty(B)) {
            sb.append(B);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb;
    }

    public final void l0(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                l0(viewGroup.getChildAt(childCount), z);
            }
        }
    }

    public String m() {
        return this.f52o;
    }

    public void m0(int i) {
        n0(ContextCompat.getDrawable(this.a, i));
        this.k = i;
    }

    public long n() {
        return this.d;
    }

    public void n0(Drawable drawable) {
        if ((drawable == null && this.l != null) || (drawable != null && this.l != drawable)) {
            this.l = drawable;
            this.k = 0;
            J();
        }
    }

    public Intent o() {
        return this.n;
    }

    public void o0(Intent intent) {
        this.n = intent;
    }

    public String p() {
        return this.m;
    }

    public void p0(int i) {
        this.E = i;
    }

    public final int q() {
        return this.E;
    }

    public final void q0(b bVar) {
        this.G = bVar;
    }

    public int r() {
        return this.g;
    }

    public void r0(c cVar) {
        this.f = cVar;
    }

    @Nullable
    public PreferenceGroup s() {
        return this.I;
    }

    public void s0(int i) {
        if (i != this.g) {
            this.g = i;
            L();
        }
    }

    public boolean t(boolean z) {
        if (!z0()) {
            return z;
        }
        l26 x = x();
        if (x != null) {
            return x.a(this.m, z);
        }
        return this.b.j().getBoolean(this.m, z);
    }

    public void t0(boolean z) {
        if (this.r != z) {
            this.r = z;
            J();
        }
    }

    public String toString() {
        return l().toString();
    }

    public int u(int i) {
        if (!z0()) {
            return i;
        }
        l26 x = x();
        if (x != null) {
            return x.b(this.m, i);
        }
        return this.b.j().getInt(this.m, i);
    }

    public void u0(CharSequence charSequence) {
        if ((charSequence == null && this.j != null) || (charSequence != null && !charSequence.equals(this.j))) {
            this.j = charSequence;
            J();
        }
    }

    public String v(String str) {
        if (!z0()) {
            return str;
        }
        l26 x = x();
        if (x != null) {
            return x.c(this.m, str);
        }
        return this.b.j().getString(this.m, str);
    }

    public void v0(int i) {
        w0(this.a.getString(i));
    }

    public Set<String> w(Set<String> set) {
        if (!z0()) {
            return set;
        }
        l26 x = x();
        if (x != null) {
            return x.d(this.m, set);
        }
        return this.b.j().getStringSet(this.m, set);
    }

    public void w0(CharSequence charSequence) {
        if ((charSequence == null && this.i != null) || (charSequence != null && !charSequence.equals(this.i))) {
            this.i = charSequence;
            J();
        }
    }

    @Nullable
    public l26 x() {
        l26 l26Var = this.c;
        if (l26Var != null) {
            return l26Var;
        }
        androidx.preference.c cVar = this.b;
        if (cVar != null) {
            return cVar.h();
        }
        return null;
    }

    public final void x0(boolean z) {
        if (this.x != z) {
            this.x = z;
            b bVar = this.G;
            if (bVar != null) {
                bVar.c(this);
            }
        }
    }

    public androidx.preference.c y() {
        return this.b;
    }

    public boolean y0() {
        return !F();
    }

    public boolean z0() {
        if (this.b != null && G() && E()) {
            return true;
        }
        return false;
    }

    @CallSuper
    public void U(e3 e3Var) {
    }

    public Preference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, na8.a(context, R$attr.preferenceStyle, 16842894));
    }

    public Preference(Context context) {
        this(context, null);
    }
}
