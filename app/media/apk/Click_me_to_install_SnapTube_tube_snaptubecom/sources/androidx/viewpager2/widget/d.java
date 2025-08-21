package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;
import o.wi;
/* loaded from: classes.dex */
public final class d extends RecyclerView.q {
    public ViewPager2.i a;
    public final ViewPager2 b;
    public final RecyclerView c;
    public final LinearLayoutManager d;
    public int e;
    public int f;
    public a g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;

    /* loaded from: classes.dex */
    public static final class a {
        public int a;
        public float b;
        public int c;

        public void a() {
            this.a = -1;
            this.b = 0.0f;
            this.c = 0;
        }
    }

    public d(ViewPager2 viewPager2) {
        this.b = viewPager2;
        RecyclerView recyclerView = viewPager2.j;
        this.c = recyclerView;
        this.d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.g = new a();
        C();
    }

    private int e() {
        return this.d.findFirstVisibleItemPosition();
    }

    public final void C() {
        this.e = 0;
        this.f = 0;
        this.g.a();
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.m = false;
        this.l = false;
    }

    public void N(ViewPager2.i iVar) {
        this.a = iVar;
    }

    public final void S(boolean z) {
        int i;
        this.m = z;
        if (z) {
            i = 4;
        } else {
            i = 1;
        }
        this.e = i;
        int i2 = this.i;
        if (i2 != -1) {
            this.h = i2;
            this.i = -1;
        } else if (this.h == -1) {
            this.h = e();
        }
        d(1);
    }

    public final void T() {
        int top;
        float f;
        a aVar = this.g;
        int findFirstVisibleItemPosition = this.d.findFirstVisibleItemPosition();
        aVar.a = findFirstVisibleItemPosition;
        if (findFirstVisibleItemPosition == -1) {
            aVar.a();
            return;
        }
        View findViewByPosition = this.d.findViewByPosition(findFirstVisibleItemPosition);
        if (findViewByPosition == null) {
            aVar.a();
            return;
        }
        int leftDecorationWidth = this.d.getLeftDecorationWidth(findViewByPosition);
        int rightDecorationWidth = this.d.getRightDecorationWidth(findViewByPosition);
        int topDecorationHeight = this.d.getTopDecorationHeight(findViewByPosition);
        int bottomDecorationHeight = this.d.getBottomDecorationHeight(findViewByPosition);
        ViewGroup.LayoutParams layoutParams = findViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = findViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = findViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.d.getOrientation() == 0) {
            top = (findViewByPosition.getLeft() - leftDecorationWidth) - this.c.getPaddingLeft();
            if (this.b.g()) {
                top = -top;
            }
            height = width;
        } else {
            top = (findViewByPosition.getTop() - topDecorationHeight) - this.c.getPaddingTop();
        }
        int i = -top;
        aVar.c = i;
        if (i < 0) {
            if (new wi(this.d).d()) {
                throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
            }
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.c)));
        }
        if (height == 0) {
            f = 0.0f;
        } else {
            f = i / height;
        }
        aVar.b = f;
    }

    public final void a(int i, float f, int i2) {
        ViewPager2.i iVar = this.a;
        if (iVar != null) {
            iVar.b(i, f, i2);
        }
    }

    public final void c(int i) {
        ViewPager2.i iVar = this.a;
        if (iVar != null) {
            iVar.c(i);
        }
    }

    public final void d(int i) {
        if ((this.e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        ViewPager2.i iVar = this.a;
        if (iVar != null) {
            iVar.a(i);
        }
    }

    public double f() {
        T();
        a aVar = this.g;
        return aVar.a + aVar.b;
    }

    public int g() {
        return this.f;
    }

    public boolean h() {
        if (this.f == 1) {
            return true;
        }
        return false;
    }

    public boolean i() {
        return this.m;
    }

    public boolean n() {
        if (this.f == 0) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        int i = this.e;
        if (i == 1 || i == 4) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if ((this.e != 1 || this.f != 1) && i == 1) {
            S(false);
        } else if (o() && i == 2) {
            if (this.k) {
                d(2);
                this.j = true;
            }
        } else {
            if (o() && i == 0) {
                T();
                if (!this.k) {
                    int i2 = this.g.a;
                    if (i2 != -1) {
                        a(i2, 0.0f, 0);
                    }
                } else {
                    a aVar = this.g;
                    if (aVar.c == 0) {
                        int i3 = this.h;
                        int i4 = aVar.a;
                        if (i3 != i4) {
                            c(i4);
                        }
                    }
                }
                d(0);
                C();
            }
            if (this.e == 2 && i == 0 && this.l) {
                T();
                a aVar2 = this.g;
                if (aVar2.c == 0) {
                    int i5 = this.i;
                    int i6 = aVar2.a;
                    if (i5 != i6) {
                        if (i6 == -1) {
                            i6 = 0;
                        }
                        c(i6);
                    }
                    d(0);
                    C();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        if (r5 == r3.b.g()) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @Override // androidx.recyclerview.widget.RecyclerView.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onScrolled(androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.k = r4
            r3.T()
            boolean r0 = r3.j
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L37
            r3.j = r2
            if (r6 > 0) goto L1f
            if (r6 != 0) goto L29
            if (r5 >= 0) goto L16
            r5 = 1
            goto L17
        L16:
            r5 = 0
        L17:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.b
            boolean r6 = r6.g()
            if (r5 != r6) goto L29
        L1f:
            androidx.viewpager2.widget.d$a r5 = r3.g
            int r6 = r5.c
            if (r6 == 0) goto L29
            int r5 = r5.a
            int r5 = r5 + r4
            goto L2d
        L29:
            androidx.viewpager2.widget.d$a r5 = r3.g
            int r5 = r5.a
        L2d:
            r3.i = r5
            int r6 = r3.h
            if (r6 == r5) goto L45
            r3.c(r5)
            goto L45
        L37:
            int r5 = r3.e
            if (r5 != 0) goto L45
            androidx.viewpager2.widget.d$a r5 = r3.g
            int r5 = r5.a
            if (r5 != r1) goto L42
            r5 = 0
        L42:
            r3.c(r5)
        L45:
            androidx.viewpager2.widget.d$a r5 = r3.g
            int r6 = r5.a
            if (r6 != r1) goto L4c
            r6 = 0
        L4c:
            float r0 = r5.b
            int r5 = r5.c
            r3.a(r6, r0, r5)
            androidx.viewpager2.widget.d$a r5 = r3.g
            int r6 = r5.a
            int r0 = r3.i
            if (r6 == r0) goto L5d
            if (r0 != r1) goto L6b
        L5d:
            int r5 = r5.c
            if (r5 != 0) goto L6b
            int r5 = r3.f
            if (r5 == r4) goto L6b
            r3.d(r2)
            r3.C()
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.d.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    public void r() {
        this.e = 4;
        S(true);
    }

    public void s() {
        this.l = true;
    }

    public void t() {
        if (h() && !this.m) {
            return;
        }
        this.m = false;
        T();
        a aVar = this.g;
        if (aVar.c == 0) {
            int i = aVar.a;
            if (i != this.h) {
                c(i);
            }
            d(0);
            C();
            return;
        }
        d(2);
    }

    public void y(int i, boolean z) {
        int i2;
        if (z) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        this.e = i2;
        boolean z2 = false;
        this.m = false;
        if (this.i != i) {
            z2 = true;
        }
        this.i = i;
        d(2);
        if (z2) {
            c(i);
        }
    }
}
