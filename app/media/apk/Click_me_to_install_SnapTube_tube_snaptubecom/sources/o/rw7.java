package o;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.snaptube.util.ProductionEnv;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class rw7 extends d1 {
    public static final String l = "rw7";
    public final Map h;
    public final boolean i;
    public SparseArray j;
    public FragmentTransaction k;

    public rw7(Context context, FragmentManager fragmentManager) {
        this(context, fragmentManager, false);
    }

    @Override // o.d1
    public Fragment d(int i) {
        return (Fragment) this.h.get(i(i));
    }

    @Override // o.d1, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        Fragment.SavedState savedState;
        Fragment fragment = (Fragment) obj;
        if (this.k == null) {
            this.k = this.b.beginTransaction();
        }
        SparseArray sparseArray = this.j;
        if (fragment.isAdded()) {
            savedState = this.b.saveFragmentInstanceState(fragment);
        } else {
            savedState = null;
        }
        sparseArray.put(i, savedState);
        this.h.remove(i(i));
        this.k.remove(fragment);
        super.destroyItem(viewGroup, i, obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.k;
        if (fragmentTransaction != null) {
            fragmentTransaction.commitAllowingStateLoss();
            this.k = null;
            this.b.executePendingTransactions();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        for (Map.Entry entry : this.h.entrySet()) {
            if (entry.getValue() == obj) {
                if (g((String) entry.getKey()).b() == ((Fragment) entry.getValue()).getClass()) {
                    return e((String) entry.getKey());
                }
                return -2;
            }
        }
        return super.getItemPosition(obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        if (((Fragment) obj).getView() == view) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: o */
    public Fragment instantiateItem(ViewGroup viewGroup, int i) {
        String i2 = i(i);
        Fragment fragment = (Fragment) this.h.get(i2);
        if (fragment != null) {
            return fragment;
        }
        if (this.k == null) {
            this.k = this.b.beginTransaction();
        }
        Fragment j = j(i);
        Fragment.SavedState savedState = (Fragment.SavedState) this.j.get(i);
        if (savedState != null) {
            j.setInitialSavedState(savedState);
        }
        j.setMenuVisibility(false);
        j.setUserVisibleHint(false);
        this.h.put(i2, j);
        this.k.add(viewGroup.getId(), j);
        if (this.i) {
            this.k.setMaxLifecycle(j, Lifecycle.State.STARTED);
        }
        return j;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        Fragment fragment;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("states");
            this.j.clear();
            this.h.clear();
            if (sparseParcelableArray != null) {
                this.j = sparseParcelableArray;
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith(com.snaptube.player_guide.f.c)) {
                    String substring = str.substring(1);
                    try {
                        fragment = this.b.getFragment(bundle, str);
                    } catch (Exception e) {
                        ProductionEnv.throwExceptForDebugging("UnExpectedException", e);
                        fragment = null;
                    }
                    if (fragment != null) {
                        fragment.setMenuVisibility(false);
                        this.h.put(substring, fragment);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Parcelable saveState() {
        Bundle bundle;
        if (this.j.size() > 0) {
            bundle = new Bundle();
            bundle.putSparseParcelableArray(RemoteConfigConstants$ResponseFieldKey.STATE, this.j);
        } else {
            bundle = null;
        }
        for (Map.Entry entry : this.h.entrySet()) {
            Fragment fragment = (Fragment) entry.getValue();
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.b.putFragment(bundle, com.snaptube.player_guide.f.c + ((String) entry.getKey()), fragment);
            }
        }
        return bundle;
    }

    @Override // o.d1, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        String str;
        if (!this.i) {
            super.setPrimaryItem(viewGroup, i, obj);
            return;
        }
        Fragment c = c();
        Fragment fragment = (Fragment) obj;
        if (fragment != c) {
            if (this.k == null) {
                this.k = this.b.beginTransaction();
            }
            if (c != null) {
                try {
                    this.k.setMaxLifecycle(c, Lifecycle.State.STARTED);
                } catch (Exception e) {
                    String name = fragment.getClass().getName();
                    if (c != null) {
                        str = c.getClass().getName();
                    } else {
                        str = null;
                    }
                    String str2 = l;
                    ProductionEnv.logException(str2, new IllegalStateException("curFragment = " + str + "<> newFragment = " + name, e));
                }
            }
            this.k.setMaxLifecycle(fragment, Lifecycle.State.RESUMED);
        }
        super.setPrimaryItem(viewGroup, i, obj);
    }

    public rw7(Context context, FragmentManager fragmentManager, boolean z) {
        super(context, fragmentManager);
        this.h = new HashMap();
        this.j = new SparseArray();
        this.k = null;
        this.i = z;
    }
}
