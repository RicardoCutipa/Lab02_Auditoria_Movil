package com.snaptube.premium.fragment;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.phoenix.extensions.PagerSlidingTabStrip;
import com.snaptube.premium.fragment.TabHostFragment;
import java.util.List;
import o.d1;
import o.rw7;
/* loaded from: classes4.dex */
public abstract class a {
    public final Context a;
    public final FragmentManager b;
    public final PagerSlidingTabStrip c;
    public final ViewPager d;
    public final d1 e = f();
    public int f;
    public ViewPager.i g;

    /* renamed from: com.snaptube.premium.fragment.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0408a implements ViewPager.i {
        public C0408a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrollStateChanged(int i) {
            a.this.e.k(i);
            if (a.this.g != null) {
                a.this.g.onPageScrollStateChanged(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrolled(int i, float f, int i2) {
            if (a.this.g != null) {
                a.this.g.onPageScrolled(i, f, i2);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageSelected(int i) {
            if (a.this.f != i) {
                a.this.e.d(a.this.f);
                a.this.f = i;
            }
            if (a.this.g != null) {
                a.this.g.onPageSelected(i);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements PagerSlidingTabStrip.c {
        public b() {
        }

        @Override // com.phoenix.extensions.PagerSlidingTabStrip.c
        public boolean m2(int i) {
            if (a.this.d.getCurrentItem() == i) {
                Fragment c = a.this.e.c();
                if (c instanceof TabHostFragment.c) {
                    ((TabHostFragment.c) c).L1();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    public a(Context context, FragmentManager fragmentManager, PagerSlidingTabStrip pagerSlidingTabStrip, ViewPager viewPager) {
        this.a = context;
        this.b = fragmentManager;
        this.c = pagerSlidingTabStrip;
        this.d = viewPager;
        h();
    }

    public d1 f() {
        return new rw7(this.a, this.b);
    }

    public int g() {
        return 0;
    }

    public final void h() {
        this.c.c(new C0408a());
        this.c.setOnTabClickedListener(new b());
        this.e.n(i(), -1);
        this.d.setAdapter(this.e);
        int g = g();
        this.f = g;
        this.d.setCurrentItem(g);
        this.c.setViewPager(this.d);
    }

    public abstract List i();

    public void j(ViewPager.i iVar) {
        this.g = iVar;
    }
}
