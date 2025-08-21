package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.XmlRes;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.preference.DialogPreference;
import androidx.preference.c;
import androidx.preference.internal.AbstractMultiSelectListPreference;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import o.p26;
import o.r26;
/* loaded from: classes.dex */
public abstract class PreferenceFragmentCompat extends Fragment implements c.InterfaceC0036c, c.a, c.b, DialogPreference.a {
    private androidx.preference.c b;
    RecyclerView c;
    private boolean d;
    private boolean e;
    private Context f;
    private int g = R$layout.preference_list_fragment;
    private final c h = new c();
    private Handler i = new a();
    private final Runnable j = new b();
    private Runnable k;

    /* loaded from: classes.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                PreferenceFragmentCompat.this.B2();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = PreferenceFragmentCompat.this.c;
            recyclerView.focusableViewAvailable(recyclerView);
        }
    }

    /* loaded from: classes.dex */
    public class c extends RecyclerView.l {
        private Drawable a;
        private int b;
        private boolean c = true;

        public c() {
        }

        private boolean i(View view, RecyclerView recyclerView) {
            RecyclerView.a0 childViewHolder = recyclerView.getChildViewHolder(view);
            boolean z = false;
            if (!(childViewHolder instanceof r26) || !((r26) childViewHolder).Q()) {
                return false;
            }
            boolean z2 = this.c;
            int indexOfChild = recyclerView.indexOfChild(view);
            if (indexOfChild < recyclerView.getChildCount() - 1) {
                RecyclerView.a0 childViewHolder2 = recyclerView.getChildViewHolder(recyclerView.getChildAt(indexOfChild + 1));
                if ((childViewHolder2 instanceof r26) && ((r26) childViewHolder2).P()) {
                    z = true;
                }
                return z;
            }
            return z2;
        }

        public void f(boolean z) {
            this.c = z;
        }

        public void g(Drawable drawable) {
            if (drawable != null) {
                this.b = drawable.getIntrinsicHeight();
            } else {
                this.b = 0;
            }
            this.a = drawable;
            PreferenceFragmentCompat.this.c.invalidateItemDecorations();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
            if (i(view, recyclerView)) {
                rect.bottom = this.b;
            }
        }

        public void h(int i) {
            this.b = i;
            PreferenceFragmentCompat.this.c.invalidateItemDecorations();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
            if (this.a == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (i(childAt, recyclerView)) {
                    int y = ((int) childAt.getY()) + childAt.getHeight();
                    this.a.setBounds(0, y, width, this.b + y);
                    this.a.draw(canvas);
                }
            }
        }
    }

    private void L2() {
        if (this.i.hasMessages(1)) {
            return;
        }
        this.i.obtainMessage(1).sendToTarget();
    }

    private void M2() {
        if (this.b != null) {
            return;
        }
        throw new RuntimeException("This should be called after super.onCreate.");
    }

    private void Q2() {
        PreferenceScreen E2 = E2();
        if (E2 != null) {
            E2.S();
        }
        K2();
    }

    public void A2(@XmlRes int i) {
        M2();
        P2(this.b.k(this.f, i, E2()));
    }

    public void B2() {
        PreferenceScreen E2 = E2();
        if (E2 != null) {
            D2().setAdapter(G2(E2));
            E2.M();
        }
        F2();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Fragment C2() {
        return null;
    }

    public final RecyclerView D2() {
        return this.c;
    }

    public PreferenceScreen E2() {
        return this.b.i();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void F2() {
    }

    public RecyclerView.Adapter G2(PreferenceScreen preferenceScreen) {
        return new androidx.preference.b(preferenceScreen);
    }

    public RecyclerView.LayoutManager H2() {
        return new LinearLayoutManager(getActivity());
    }

    public abstract void I2(Bundle bundle, String str);

    public RecyclerView J2(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        if (this.f.getPackageManager().hasSystemFeature("android.hardware.type.automotive") && (recyclerView = (RecyclerView) viewGroup.findViewById(R$id.recycler_view)) != null) {
            return recyclerView;
        }
        RecyclerView recyclerView2 = (RecyclerView) layoutInflater.inflate(R$layout.preference_recyclerview, viewGroup, false);
        recyclerView2.setLayoutManager(H2());
        recyclerView2.setAccessibilityDelegateCompat(new p26(recyclerView2));
        return recyclerView2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void K2() {
    }

    public void N2(Drawable drawable) {
        this.h.g(drawable);
    }

    @Override // androidx.preference.c.b
    public void O0(PreferenceScreen preferenceScreen) {
        C2();
        getActivity();
    }

    public void O2(int i) {
        this.h.h(i);
    }

    public void P2(PreferenceScreen preferenceScreen) {
        if (this.b.p(preferenceScreen) && preferenceScreen != null) {
            K2();
            this.d = true;
            if (this.e) {
                L2();
            }
        }
    }

    @Override // androidx.preference.c.a
    public void d2(Preference preference) {
        DialogFragment I2;
        C2();
        getActivity();
        if (getFragmentManager().findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG") != null) {
            return;
        }
        if (preference instanceof EditTextPreference) {
            I2 = EditTextPreferenceDialogFragmentCompat.I2(preference.p());
        } else if (preference instanceof ListPreference) {
            I2 = ListPreferenceDialogFragmentCompat.I2(preference.p());
        } else if (preference instanceof AbstractMultiSelectListPreference) {
            I2 = MultiSelectListPreferenceDialogFragmentCompat.I2(preference.p());
        } else {
            throw new IllegalArgumentException("Tried to display dialog for unknown preference type. Did you forget to override onDisplayPreferenceDialog()?");
        }
        I2.setTargetFragment(this, 0);
        I2.show(getFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        getActivity().getTheme().resolveAttribute(R$attr.preferenceTheme, typedValue, true);
        int i = typedValue.resourceId;
        if (i == 0) {
            i = R$style.PreferenceThemeOverlay;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getActivity(), i);
        this.f = contextThemeWrapper;
        androidx.preference.c cVar = new androidx.preference.c(contextThemeWrapper);
        this.b = cVar;
        cVar.n(this);
        if (getArguments() != null) {
            str = getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        } else {
            str = null;
        }
        I2(bundle, str);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TypedArray obtainStyledAttributes = this.f.obtainStyledAttributes(null, R$styleable.PreferenceFragmentCompat, R$attr.preferenceFragmentCompatStyle, 0);
        this.g = obtainStyledAttributes.getResourceId(R$styleable.PreferenceFragmentCompat_android_layout, this.g);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.PreferenceFragmentCompat_android_divider);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.PreferenceFragmentCompat_android_dividerHeight, -1);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.PreferenceFragmentCompat_allowDividerAfterLastItem, true);
        obtainStyledAttributes.recycle();
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(this.f);
        View inflate = cloneInContext.inflate(this.g, viewGroup, false);
        View findViewById = inflate.findViewById(16908351);
        if (findViewById instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById;
            RecyclerView J2 = J2(cloneInContext, viewGroup2, bundle);
            if (J2 != null) {
                this.c = J2;
                J2.addItemDecoration(this.h);
                N2(drawable);
                if (dimensionPixelSize != -1) {
                    O2(dimensionPixelSize);
                }
                this.h.f(z);
                if (this.c.getParent() == null) {
                    viewGroup2.addView(this.c);
                }
                this.i.post(this.j);
                return inflate;
            }
            throw new RuntimeException("Could not create RecyclerView");
        }
        throw new RuntimeException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.i.removeCallbacks(this.j);
        this.i.removeMessages(1);
        if (this.d) {
            Q2();
        }
        this.c = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen E2 = E2();
        if (E2 != null) {
            Bundle bundle2 = new Bundle();
            E2.k0(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.b.o(this);
        this.b.m(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.b.o(null);
        this.b.m(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        Bundle bundle2;
        PreferenceScreen E2;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (E2 = E2()) != null) {
            E2.j0(bundle2);
        }
        if (this.d) {
            B2();
            Runnable runnable = this.k;
            if (runnable != null) {
                runnable.run();
                this.k = null;
            }
        }
        this.e = true;
    }

    @Override // androidx.preference.c.InterfaceC0036c
    public boolean r2(Preference preference) {
        if (preference.m() != null) {
            C2();
            getActivity();
        }
        return false;
    }

    @Override // androidx.preference.DialogPreference.a
    public Preference t1(CharSequence charSequence) {
        androidx.preference.c cVar = this.b;
        if (cVar == null) {
            return null;
        }
        return cVar.a(charSequence);
    }
}
