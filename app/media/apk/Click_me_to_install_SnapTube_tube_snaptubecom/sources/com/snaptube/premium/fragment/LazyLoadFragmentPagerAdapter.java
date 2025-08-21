package com.snaptube.premium.fragment;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.fragment.LazyLoadFragmentPagerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o.av0;
import o.cr3;
import o.d1;
import o.qw7;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class LazyLoadFragmentPagerAdapter extends d1 {
    public final boolean h;
    public final boolean i;
    public final List j;
    public FragmentTransaction k;

    /* loaded from: classes4.dex */
    public static final class a {
        public final qw7 a;
        public final Fragment b;

        public a(qw7 qw7Var, Fragment fragment) {
            cr3.f(qw7Var, "delegate");
            cr3.f(fragment, "fragment");
            this.a = qw7Var;
            this.b = fragment;
        }

        public final qw7 a() {
            return this.a;
        }

        public final Fragment b() {
            return this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLoadFragmentPagerAdapter(Context context, FragmentManager fragmentManager, boolean z, boolean z2) {
        super(context, fragmentManager);
        cr3.f(context, "context");
        cr3.f(fragmentManager, "fm");
        this.h = z;
        this.i = z2;
        this.j = new ArrayList();
    }

    @Override // o.d1
    public Fragment d(int i) {
        Object obj;
        if (i < 0 || i >= this.c.size()) {
            return null;
        }
        qw7 qw7Var = (qw7) this.c.get(i);
        Iterator it2 = this.j.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                qw7 a2 = ((a) obj).a();
                cr3.e(qw7Var, "delegate");
                if (p(a2, qw7Var)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        a aVar = (a) obj;
        if (aVar == null) {
            return null;
        }
        return aVar.b();
    }

    @Override // o.d1, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        cr3.f(viewGroup, "container");
        cr3.f(obj, "object");
        final Fragment fragment = (Fragment) obj;
        if (!fragment.isAdded()) {
            return;
        }
        av0.E(this.j, new vu2() { // from class: com.snaptube.premium.fragment.LazyLoadFragmentPagerAdapter$destroyItem$1
            {
                super(1);
            }

            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull LazyLoadFragmentPagerAdapter.a aVar) {
                cr3.f(aVar, "it");
                return Boolean.valueOf(cr3.a(aVar.b(), Fragment.this));
            }
        });
        o().remove(fragment);
        super.destroyItem(viewGroup, i, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(ViewGroup viewGroup) {
        cr3.f(viewGroup, "container");
        FragmentTransaction fragmentTransaction = this.k;
        if (fragmentTransaction != null) {
            fragmentTransaction.commitNowAllowingStateLoss();
            this.k = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        Object obj2;
        cr3.f(obj, "obj");
        Iterator it2 = this.j.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj2 = it2.next();
                if (cr3.a(((a) obj2).b(), obj)) {
                    break;
                }
            } else {
                obj2 = null;
                break;
            }
        }
        a aVar = (a) obj2;
        if (aVar == null) {
            return -2;
        }
        int i = 0;
        for (qw7 qw7Var : this.c) {
            int i2 = i + 1;
            cr3.e(qw7Var, "delegate");
            if (p(qw7Var, aVar.a())) {
                return i;
            }
            i = i2;
        }
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Object obj;
        cr3.f(viewGroup, "container");
        qw7 qw7Var = (qw7) this.c.get(i);
        Iterator it2 = this.j.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                qw7 a2 = ((a) obj).a();
                cr3.e(qw7Var, "delegate");
                if (p(a2, qw7Var)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        a aVar = (a) obj;
        if (aVar != null) {
            return aVar.b();
        }
        Fragment findFragmentByTag = this.b.findFragmentByTag(q(viewGroup, i));
        if (findFragmentByTag == null) {
            findFragmentByTag = j(i);
        }
        cr3.e(findFragmentByTag, "fragmentManager.findFrag…on)) ?: newItem(position)");
        findFragmentByTag.setMenuVisibility(false);
        findFragmentByTag.setUserVisibleHint(false);
        List list = this.j;
        cr3.e(qw7Var, "delegate");
        list.add(new a(qw7Var, findFragmentByTag));
        return findFragmentByTag;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(obj, "obj");
        return cr3.a(((Fragment) obj).getView(), view);
    }

    public final FragmentTransaction o() {
        FragmentTransaction fragmentTransaction = this.k;
        if (fragmentTransaction == null) {
            fragmentTransaction = this.b.beginTransaction();
            cr3.e(fragmentTransaction, "fragmentManager.beginTransaction()");
        }
        this.k = fragmentTransaction;
        return fragmentTransaction;
    }

    public final boolean p(qw7 qw7Var, qw7 qw7Var2) {
        if (cr3.a(qw7Var.d(), qw7Var2.d()) && cr3.a(qw7Var.b(), qw7Var2.b())) {
            return true;
        }
        return false;
    }

    public final String q(ViewGroup viewGroup, int i) {
        qw7 qw7Var = (qw7) this.c.get(i);
        int id = viewGroup.getId();
        String d = qw7Var.d();
        String simpleName = qw7Var.b().getSimpleName();
        return "android:fn:" + id + "_" + d + "_" + simpleName + "_" + i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Parcelable saveState() {
        return null;
    }

    @Override // o.d1, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        cr3.f(viewGroup, "container");
        cr3.f(obj, "object");
        Fragment c = c();
        Fragment fragment = (Fragment) obj;
        if (cr3.a(c, fragment)) {
            return;
        }
        super.setPrimaryItem(viewGroup, i, obj);
        FragmentTransaction o2 = o();
        if (this.i && c != null) {
            o2.hide(c);
        }
        if (fragment.isAdded()) {
            o2.show(fragment);
        } else {
            o2.add(viewGroup.getId(), fragment, q(viewGroup, i));
        }
        if (this.h && c != null) {
            o2.setMaxLifecycle(c, Lifecycle.State.STARTED);
        }
        o2.setMaxLifecycle(fragment, Lifecycle.State.RESUMED);
    }
}
