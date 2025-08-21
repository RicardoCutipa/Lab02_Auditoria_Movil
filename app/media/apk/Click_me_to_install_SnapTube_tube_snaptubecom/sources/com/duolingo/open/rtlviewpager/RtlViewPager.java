package com.duolingo.open.rtlviewpager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.wandoujia.base.R$bool;
import java.util.HashMap;
import o.fj1;
/* loaded from: classes2.dex */
public class RtlViewPager extends ViewPager {
    public int a;
    public HashMap b;

    /* loaded from: classes2.dex */
    public class b implements ViewPager.i {
        public final ViewPager.i a;

        public b(ViewPager.i iVar) {
            this.a = iVar;
        }

        public final int a(int i) {
            PagerAdapter adapter = RtlViewPager.this.getAdapter();
            if (adapter != null) {
                return (adapter.getCount() - i) - 1;
            }
            return i;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrollStateChanged(int i) {
            this.a.onPageScrollStateChanged(i);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageScrolled(int i, float f, int i2) {
            PagerAdapter adapter = RtlViewPager.super.getAdapter();
            if (RtlViewPager.this.c() && adapter != null && adapter.getCount() > 0) {
                int i3 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i3 == 0 && i2 == 0) {
                    i = a(i);
                } else {
                    i = a(i + 1);
                }
                if (i3 > 0) {
                    f = 1.0f - f;
                }
                if (i2 > 0) {
                    i2 = RtlViewPager.this.getWidth() - i2;
                }
                if (i < 0) {
                    i = 0;
                }
            }
            this.a.onPageScrolled(i, f, i2);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onPageSelected(int i) {
            this.a.onPageSelected(RtlViewPager.this.b(i));
        }
    }

    public RtlViewPager(Context context) {
        super(context);
        this.a = -1;
        this.b = new HashMap();
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void addOnPageChangeListener(ViewPager.i iVar) {
        b bVar = new b(iVar);
        this.b.put(iVar, bVar);
        super.addOnPageChangeListener(bVar);
    }

    public int b(int i) {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && c() && adapter.getCount() > 0) {
            return (adapter.getCount() - i) - 1;
        }
        return i;
    }

    public boolean c() {
        if (this.a == -1) {
            if (getResources().getBoolean(R$bool.is_right_to_left)) {
                this.a = 1;
            } else {
                this.a = 0;
            }
        }
        if (this.a != 1) {
            return false;
        }
        return true;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public PagerAdapter getAdapter() {
        a aVar = (a) super.getAdapter();
        if (aVar == null) {
            return null;
        }
        return aVar.b();
    }

    @Override // androidx.viewpager.widget.ViewPager
    public int getCurrentItem() {
        return b(super.getCurrentItem());
    }

    public int getOriginCurrentItem() {
        return super.getCurrentItem();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        int i2 = 0;
        int i3 = 1;
        if (i != 1) {
            i3 = 0;
        }
        if (i3 != this.a) {
            PagerAdapter adapter = super.getAdapter();
            if (adapter != null) {
                i2 = getCurrentItem();
            }
            this.a = i3;
            if (adapter != null) {
                adapter.notifyDataSetChanged();
                setCurrentItem(i2);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void removeOnPageChangeListener(ViewPager.i iVar) {
        super.removeOnPageChangeListener((ViewPager.i) this.b.get(iVar));
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(PagerAdapter pagerAdapter) {
        if (pagerAdapter != null) {
            pagerAdapter = new a(pagerAdapter);
        }
        super.setAdapter(pagerAdapter);
        setCurrentItem(0);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i, boolean z) {
        super.setCurrentItem(b(i), z);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setOnPageChangeListener(ViewPager.i iVar) {
        super.setOnPageChangeListener(new b(iVar));
    }

    /* loaded from: classes2.dex */
    public class a extends fj1 {
        public a(PagerAdapter pagerAdapter) {
            super(pagerAdapter);
        }

        public int d(int i) {
            if (RtlViewPager.this.c() && getCount() > 0) {
                return (getCount() - i) - 1;
            }
            return i;
        }

        @Override // o.fj1, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            super.destroyItem(viewGroup, d(i), obj);
        }

        @Override // o.fj1, androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            int itemPosition = super.getItemPosition(obj);
            if (RtlViewPager.this.c() && getCount() > 0) {
                if (itemPosition != -1 && itemPosition != -2) {
                    return (getCount() - itemPosition) - 1;
                }
                return -2;
            }
            return itemPosition;
        }

        @Override // o.fj1, androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return super.getPageTitle(d(i));
        }

        @Override // o.fj1, androidx.viewpager.widget.PagerAdapter
        public float getPageWidth(int i) {
            return super.getPageWidth(d(i));
        }

        @Override // o.fj1, androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            return super.instantiateItem(viewGroup, d(i));
        }

        @Override // o.fj1, androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(View view, int i, Object obj) {
            super.setPrimaryItem(view, d(i), obj);
        }

        @Override // o.fj1, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(View view, int i, Object obj) {
            super.destroyItem(view, d(i), obj);
        }

        @Override // o.fj1, androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(View view, int i) {
            return super.instantiateItem(view, d(i));
        }

        @Override // o.fj1, androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
            super.setPrimaryItem(viewGroup, d(i), obj);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) {
        super.setCurrentItem(b(i));
    }

    public RtlViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
        this.b = new HashMap();
    }
}
