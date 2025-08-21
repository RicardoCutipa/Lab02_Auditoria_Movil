package o;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.ui.PreviewItemFragment;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes5.dex */
public class l36 extends FragmentPagerAdapter {
    public ArrayList a;

    /* loaded from: classes5.dex */
    public interface a {
    }

    public l36(FragmentManager fragmentManager, a aVar) {
        super(fragmentManager);
        this.a = new ArrayList();
    }

    public void b(List list) {
        this.a.addAll(list);
    }

    public Item c(int i) {
        return (Item) this.a.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.a.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return PreviewItemFragment.B2((Item) this.a.get(i));
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
    }
}
