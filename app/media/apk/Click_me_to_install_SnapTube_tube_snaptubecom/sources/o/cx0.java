package o;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;
/* loaded from: classes2.dex */
public class cx0 extends FragmentPagerAdapter {
    public List a;
    public List b;

    public cx0(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    public void b(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return (Fragment) this.b.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        List list = this.a;
        if (list != null) {
            return (CharSequence) list.get(i);
        }
        return null;
    }
}
