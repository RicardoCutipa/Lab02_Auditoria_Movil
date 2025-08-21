package o;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import com.phoenix.extensions.PagerSlidingTabStrip;
import com.snaptube.premium.fragment.AsyncLoadFragment;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class d1 extends PagerAdapter implements PagerSlidingTabStrip.g {
    public final Context a;
    public final FragmentManager b;
    public final List c = new ArrayList();
    public final SparseArray d = new SparseArray();
    public int e = -1;
    public boolean f = true;
    public Fragment g;

    public d1(Context context, FragmentManager fragmentManager) {
        this.a = context;
        this.b = fragmentManager;
    }

    @Override // com.phoenix.extensions.PagerSlidingTabStrip.g
    public PagerSlidingTabStrip.f a(int i) {
        if (this.c.isEmpty() || i < 0 || i >= this.c.size()) {
            return null;
        }
        return ((qw7) this.c.get(i)).c();
    }

    public void b(List list) {
        if (list != null) {
            int size = this.c.size();
            int size2 = list.size() + size;
            for (int i = size; i < size2; i++) {
                this.d.put(i, ((qw7) list.get(i - size)).a());
            }
            this.c.addAll(list);
            notifyDataSetChanged();
            return;
        }
        throw new RuntimeException("delegates should not be null for setFragments()");
    }

    public Fragment c() {
        return this.g;
    }

    public abstract Fragment d(int i);

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.g == obj) {
            this.g = null;
        }
    }

    public int e(String str) {
        for (int i = 0; i < this.c.size(); i++) {
            qw7 qw7Var = (qw7) this.c.get(i);
            if (qw7Var != null && qw7Var.d() != null && qw7Var.d().equals(str)) {
                return i;
            }
        }
        return -2;
    }

    public qw7 f(int i) {
        if (i >= 0 && i < this.c.size()) {
            return (qw7) this.c.get(i);
        }
        return null;
    }

    public qw7 g(String str) {
        for (qw7 qw7Var : this.c) {
            if (TextUtils.equals(str, qw7Var.d())) {
                return qw7Var;
            }
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.c.size();
    }

    public List h() {
        return new ArrayList(this.c);
    }

    public String i(int i) {
        qw7 f = f(i);
        if (f != null) {
            return f.d();
        }
        return null;
    }

    public Fragment j(int i) {
        Fragment instantiate = Fragment.instantiate(this.a, ((qw7) this.c.get(i)).b().getName(), (Bundle) this.d.get(i));
        if (instantiate instanceof AsyncLoadFragment) {
            ((AsyncLoadFragment) instantiate).T2(this.f);
        }
        return instantiate;
    }

    public void k(int i) {
        boolean z = true;
        if (i != 0 && (i == 1 || i == 2)) {
            z = false;
        }
        l(z);
    }

    public void l(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        for (int i = 0; i < getCount(); i++) {
            Fragment d = d(i);
            if (d != null && (d instanceof AsyncLoadFragment)) {
                ((AsyncLoadFragment) d).T2(z);
            }
        }
    }

    public void m(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Bundle bundle2 = (Bundle) this.d.get(i);
        if (bundle2 != null) {
            bundle2.putAll(bundle);
            bundle = bundle2;
        }
        this.d.put(i, bundle);
        Fragment d = d(i);
        if (d instanceof mr4) {
            ((mr4) d).Z1(bundle);
        }
    }

    public void n(List list, int i) {
        this.c.clear();
        this.e = i;
        b(list);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.g;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                this.g.setUserVisibleHint(false);
            }
            int i2 = this.e;
            if (i2 != -1) {
                if (i == i2) {
                    fragment.setMenuVisibility(true);
                    fragment.setUserVisibleHint(true);
                    this.e = -1;
                } else {
                    fragment.setMenuVisibility(false);
                    fragment.setUserVisibleHint(false);
                }
            } else {
                fragment.setMenuVisibility(true);
                fragment.setUserVisibleHint(true);
            }
            this.g = fragment;
        }
    }
}
