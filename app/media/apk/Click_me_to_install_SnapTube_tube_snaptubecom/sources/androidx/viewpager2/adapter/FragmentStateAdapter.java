package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.snaptube.player_guide.f;
import o.e26;
import o.et2;
import o.gc4;
import o.j24;
import o.mn7;
import o.pt;
/* loaded from: classes.dex */
public abstract class FragmentStateAdapter extends RecyclerView.Adapter implements mn7 {
    public final Lifecycle a;
    public final FragmentManager b;
    public final gc4 c;
    public final gc4 d;
    public final gc4 e;
    public FragmentMaxLifecycleEnforcer f;
    public boolean g;
    public boolean h;

    /* loaded from: classes.dex */
    public class FragmentMaxLifecycleEnforcer {
        public ViewPager2.i a;
        public RecyclerView.i b;
        public g c;
        public ViewPager2 d;
        public long e = -1;

        /* loaded from: classes.dex */
        public class a extends ViewPager2.i {
            public a() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void a(int i) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void c(int i) {
                FragmentMaxLifecycleEnforcer.this.d(false);
            }
        }

        /* loaded from: classes.dex */
        public class b extends d {
            public b() {
                super(null);
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter.d, androidx.recyclerview.widget.RecyclerView.i
            public void a() {
                FragmentMaxLifecycleEnforcer.this.d(true);
            }
        }

        public FragmentMaxLifecycleEnforcer() {
        }

        public final ViewPager2 a(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        public void b(RecyclerView recyclerView) {
            this.d = a(recyclerView);
            a aVar = new a();
            this.a = aVar;
            this.d.j(aVar);
            b bVar = new b();
            this.b = bVar;
            FragmentStateAdapter.this.registerAdapterDataObserver(bVar);
            g gVar = new g() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
                @Override // androidx.lifecycle.g
                public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                    FragmentMaxLifecycleEnforcer.this.d(false);
                }
            };
            this.c = gVar;
            FragmentStateAdapter.this.a.a(gVar);
        }

        public void c(RecyclerView recyclerView) {
            a(recyclerView).q(this.a);
            FragmentStateAdapter.this.unregisterAdapterDataObserver(this.b);
            FragmentStateAdapter.this.a.d(this.c);
            this.d = null;
        }

        public void d(boolean z) {
            int currentItem;
            Fragment fragment;
            boolean z2;
            if (FragmentStateAdapter.this.B() || this.d.getScrollState() != 0 || FragmentStateAdapter.this.c.j() || FragmentStateAdapter.this.getItemCount() == 0 || (currentItem = this.d.getCurrentItem()) >= FragmentStateAdapter.this.getItemCount()) {
                return;
            }
            long itemId = FragmentStateAdapter.this.getItemId(currentItem);
            if ((itemId != this.e || z) && (fragment = (Fragment) FragmentStateAdapter.this.c.g(itemId)) != null && fragment.isAdded()) {
                this.e = itemId;
                FragmentTransaction beginTransaction = FragmentStateAdapter.this.b.beginTransaction();
                Fragment fragment2 = null;
                for (int i = 0; i < FragmentStateAdapter.this.c.o(); i++) {
                    long k = FragmentStateAdapter.this.c.k(i);
                    Fragment fragment3 = (Fragment) FragmentStateAdapter.this.c.p(i);
                    if (fragment3.isAdded()) {
                        if (k != this.e) {
                            beginTransaction.setMaxLifecycle(fragment3, Lifecycle.State.STARTED);
                        } else {
                            fragment2 = fragment3;
                        }
                        if (k == this.e) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fragment3.setMenuVisibility(z2);
                    }
                }
                if (fragment2 != null) {
                    beginTransaction.setMaxLifecycle(fragment2, Lifecycle.State.RESUMED);
                }
                if (!beginTransaction.isEmpty()) {
                    beginTransaction.commitNow();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class a implements View.OnLayoutChangeListener {
        public final /* synthetic */ FrameLayout a;
        public final /* synthetic */ et2 b;

        public a(FrameLayout frameLayout, et2 et2Var) {
            this.a = frameLayout;
            this.b = et2Var;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (this.a.getParent() != null) {
                this.a.removeOnLayoutChangeListener(this);
                FragmentStateAdapter.this.x(this.b);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends FragmentManager.FragmentLifecycleCallbacks {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ FrameLayout b;

        public b(Fragment fragment, FrameLayout frameLayout) {
            this.a = fragment;
            this.b = frameLayout;
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
            if (fragment == this.a) {
                fragmentManager.unregisterFragmentLifecycleCallbacks(this);
                FragmentStateAdapter.this.i(view, this.b);
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
            fragmentStateAdapter.g = false;
            fragmentStateAdapter.n();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class d extends RecyclerView.i {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void b(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void c(int i, int i2, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void d(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void e(int i, int i2, int i3) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void f(int i, int i2) {
            a();
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    public FragmentStateAdapter(FragmentActivity fragmentActivity) {
        this(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
    }

    public static String l(String str, long j) {
        return str + j;
    }

    public static boolean p(String str, String str2) {
        if (str.startsWith(str2) && str.length() > str2.length()) {
            return true;
        }
        return false;
    }

    public static long w(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    public final void A(Fragment fragment, FrameLayout frameLayout) {
        this.b.registerFragmentLifecycleCallbacks(new b(fragment, frameLayout), false);
    }

    public boolean B() {
        return this.b.isStateSaved();
    }

    @Override // o.mn7
    public final Parcelable a() {
        Bundle bundle = new Bundle(this.c.o() + this.d.o());
        for (int i = 0; i < this.c.o(); i++) {
            long k = this.c.k(i);
            Fragment fragment = (Fragment) this.c.g(k);
            if (fragment != null && fragment.isAdded()) {
                this.b.putFragment(bundle, l("f#", k), fragment);
            }
        }
        for (int i2 = 0; i2 < this.d.o(); i2++) {
            long k2 = this.d.k(i2);
            if (j(k2)) {
                bundle.putParcelable(l("s#", k2), (Parcelable) this.d.g(k2));
            }
        }
        return bundle;
    }

    @Override // o.mn7
    public final void g(Parcelable parcelable) {
        if (this.d.j() && this.c.j()) {
            Bundle bundle = (Bundle) parcelable;
            if (bundle.getClassLoader() == null) {
                bundle.setClassLoader(getClass().getClassLoader());
            }
            for (String str : bundle.keySet()) {
                if (p(str, "f#")) {
                    this.c.l(w(str, "f#"), this.b.getFragment(bundle, str));
                } else if (p(str, "s#")) {
                    long w = w(str, "s#");
                    Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                    if (j(w)) {
                        this.d.l(w, savedState);
                    }
                } else {
                    throw new IllegalArgumentException("Unexpected key in savedState: " + str);
                }
            }
            if (!this.c.j()) {
                this.h = true;
                this.g = true;
                n();
                z();
                return;
            }
            return;
        }
        throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    public void i(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() <= 1) {
            if (view.getParent() == frameLayout) {
                return;
            }
            if (frameLayout.getChildCount() > 0) {
                frameLayout.removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            frameLayout.addView(view);
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    public boolean j(long j) {
        if (j >= 0 && j < getItemCount()) {
            return true;
        }
        return false;
    }

    public abstract Fragment k(int i);

    public final void m(int i) {
        long itemId = getItemId(i);
        if (!this.c.e(itemId)) {
            Fragment k = k(i);
            k.setInitialSavedState((Fragment.SavedState) this.d.g(itemId));
            this.c.l(itemId, k);
        }
    }

    public void n() {
        if (this.h && !B()) {
            pt<Long> ptVar = new pt();
            for (int i = 0; i < this.c.o(); i++) {
                long k = this.c.k(i);
                if (!j(k)) {
                    ptVar.add(Long.valueOf(k));
                    this.e.m(k);
                }
            }
            if (!this.g) {
                this.h = false;
                for (int i2 = 0; i2 < this.c.o(); i2++) {
                    long k2 = this.c.k(i2);
                    if (!o(k2)) {
                        ptVar.add(Long.valueOf(k2));
                    }
                }
            }
            for (Long l : ptVar) {
                y(l.longValue());
            }
        }
    }

    public final boolean o(long j) {
        View view;
        if (this.e.e(j)) {
            return true;
        }
        Fragment fragment = (Fragment) this.c.g(j);
        if (fragment != null && (view = fragment.getView()) != null && view.getParent() != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        boolean z;
        if (this.f == null) {
            z = true;
        } else {
            z = false;
        }
        e26.a(z);
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.f = fragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.f.c(recyclerView);
        this.f = null;
    }

    public final Long q(int i) {
        Long l = null;
        for (int i2 = 0; i2 < this.e.o(); i2++) {
            if (((Integer) this.e.p(i2)).intValue() == i) {
                if (l == null) {
                    l = Long.valueOf(this.e.k(i2));
                } else {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
            }
        }
        return l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: r */
    public final void onBindViewHolder(et2 et2Var, int i) {
        long itemId = et2Var.getItemId();
        int id = et2Var.P().getId();
        Long q = q(id);
        if (q != null && q.longValue() != itemId) {
            y(q.longValue());
            this.e.m(q.longValue());
        }
        this.e.l(itemId, Integer.valueOf(id));
        m(i);
        FrameLayout P = et2Var.P();
        if (ViewCompat.isAttachedToWindow(P)) {
            if (P.getParent() == null) {
                P.addOnLayoutChangeListener(new a(P, et2Var));
            } else {
                throw new IllegalStateException("Design assumption violated.");
            }
        }
        n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s */
    public final et2 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return et2.O(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t */
    public final boolean onFailedToRecycleView(et2 et2Var) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u */
    public final void onViewAttachedToWindow(et2 et2Var) {
        x(et2Var);
        n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v */
    public final void onViewRecycled(et2 et2Var) {
        Long q = q(et2Var.P().getId());
        if (q != null) {
            y(q.longValue());
            this.e.m(q.longValue());
        }
    }

    public void x(final et2 et2Var) {
        Fragment fragment = (Fragment) this.c.g(et2Var.getItemId());
        if (fragment != null) {
            FrameLayout P = et2Var.P();
            View view = fragment.getView();
            if (!fragment.isAdded() && view != null) {
                throw new IllegalStateException("Design assumption violated.");
            }
            if (fragment.isAdded() && view == null) {
                A(fragment, P);
                return;
            } else if (fragment.isAdded() && view.getParent() != null) {
                if (view.getParent() != P) {
                    i(view, P);
                    return;
                }
                return;
            } else if (fragment.isAdded()) {
                i(view, P);
                return;
            } else if (!B()) {
                A(fragment, P);
                FragmentTransaction beginTransaction = this.b.beginTransaction();
                beginTransaction.add(fragment, f.c + et2Var.getItemId()).setMaxLifecycle(fragment, Lifecycle.State.STARTED).commitNow();
                this.f.d(false);
                return;
            } else if (this.b.isDestroyed()) {
                return;
            } else {
                this.a.a(new g() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
                    @Override // androidx.lifecycle.g
                    public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                        if (FragmentStateAdapter.this.B()) {
                            return;
                        }
                        j24Var.getLifecycle().d(this);
                        if (ViewCompat.isAttachedToWindow(et2Var.P())) {
                            FragmentStateAdapter.this.x(et2Var);
                        }
                    }
                });
                return;
            }
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    public final void y(long j) {
        ViewParent parent;
        Fragment fragment = (Fragment) this.c.g(j);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!j(j)) {
            this.d.m(j);
        }
        if (!fragment.isAdded()) {
            this.c.m(j);
        } else if (B()) {
            this.h = true;
        } else {
            if (fragment.isAdded() && j(j)) {
                this.d.l(j, this.b.saveFragmentInstanceState(fragment));
            }
            this.b.beginTransaction().remove(fragment).commitNow();
            this.c.m(j);
        }
    }

    public final void z() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final c cVar = new c();
        this.a.a(new g() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.5
            @Override // androidx.lifecycle.g
            public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    handler.removeCallbacks(cVar);
                    j24Var.getLifecycle().d(this);
                }
            }
        });
        handler.postDelayed(cVar, 10000L);
    }

    public FragmentStateAdapter(Fragment fragment) {
        this(fragment.getChildFragmentManager(), fragment.getLifecycle());
    }

    public FragmentStateAdapter(FragmentManager fragmentManager, Lifecycle lifecycle) {
        this.c = new gc4();
        this.d = new gc4();
        this.e = new gc4();
        this.g = false;
        this.h = false;
        this.b = fragmentManager;
        this.a = lifecycle;
        super.setHasStableIds(true);
    }
}
