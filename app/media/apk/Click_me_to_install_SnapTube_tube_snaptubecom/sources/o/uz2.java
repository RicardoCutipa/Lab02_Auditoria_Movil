package o;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.entity.SectionEntity;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class uz2 extends RecyclerView.l {
    public float a;
    public float b;
    public float c;
    public float d;
    public int g;
    public int h;
    public int i;
    public BaseSectionQuickAdapter k;
    public int e = -1;
    public int f = -1;
    public List j = new ArrayList();
    public RecyclerView.i l = new a();

    /* loaded from: classes2.dex */
    public class a extends RecyclerView.i {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            uz2.this.i();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void b(int i, int i2) {
            uz2.this.i();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void c(int i, int i2, Object obj) {
            uz2.this.i();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i, int i2) {
            uz2.this.i();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i, int i2, int i3) {
            uz2.this.i();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i, int i2) {
            uz2.this.i();
        }
    }

    /* loaded from: classes2.dex */
    public class b {
        public int a;
        public int b;

        public boolean a(int i) {
            if (i >= this.a && i <= this.b) {
                return true;
            }
            return false;
        }

        public int b() {
            return (this.b - this.a) + 1;
        }

        public String toString() {
            return "Section{startPos=" + this.a + ", endPos=" + this.b + '}';
        }

        public b() {
            this.a = 0;
            this.b = 0;
        }
    }

    public uz2(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final b g(int i) {
        for (b bVar : this.j) {
            if (bVar.a(i)) {
                return bVar;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        if ((recyclerView.getLayoutManager() instanceof GridLayoutManager) && (recyclerView.getAdapter() instanceof BaseSectionQuickAdapter)) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            BaseSectionQuickAdapter baseSectionQuickAdapter = (BaseSectionQuickAdapter) recyclerView.getAdapter();
            if (this.k != baseSectionQuickAdapter) {
                j(baseSectionQuickAdapter);
            }
            int spanCount = gridLayoutManager.getSpanCount();
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view) - this.k.getHeaderLayoutCount();
            SectionEntity sectionEntity = (SectionEntity) baseSectionQuickAdapter.getItem(childAdapterPosition);
            if (sectionEntity != null && !sectionEntity.isHeader()) {
                b g = g(childAdapterPosition);
                if (this.e < 0 || this.f < 0) {
                    k(recyclerView, spanCount);
                }
                rect.top = this.f;
                rect.bottom = 0;
                int i = (childAdapterPosition + 1) - g.a;
                int i2 = i % spanCount;
                if (i2 == 1) {
                    int i3 = this.g;
                    rect.left = i3;
                    rect.right = this.h - i3;
                } else if (i2 == 0) {
                    int i4 = this.h;
                    int i5 = this.g;
                    rect.left = i4 - i5;
                    rect.right = i5;
                } else {
                    int i6 = this.e;
                    int i7 = this.h;
                    int i8 = i6 - (i7 - this.g);
                    rect.left = i8;
                    rect.right = i7 - i8;
                }
                if (i - spanCount <= 0) {
                    rect.top = this.i;
                }
                if (h(i, spanCount, g.b())) {
                    rect.bottom = this.i;
                    return;
                }
                return;
            }
            rect.set(0, 0, 0, 0);
            return;
        }
        super.getItemOffsets(rect, view, recyclerView, xVar);
    }

    public final boolean h(int i, int i2, int i3) {
        int i4 = i3 % i2;
        if (i4 != 0) {
            i2 = i4;
        }
        if (i > i3 - i2) {
            return true;
        }
        return false;
    }

    public final void i() {
        BaseSectionQuickAdapter baseSectionQuickAdapter = this.k;
        if (baseSectionQuickAdapter != null) {
            this.j.clear();
            b bVar = new b();
            int itemCount = baseSectionQuickAdapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                SectionEntity sectionEntity = (SectionEntity) baseSectionQuickAdapter.getItem(i);
                if (sectionEntity != null && sectionEntity.isHeader()) {
                    if (i != 0) {
                        bVar.b = i - 1;
                        this.j.add(bVar);
                    }
                    bVar = new b();
                    bVar.a = i + 1;
                } else {
                    bVar.b = i;
                }
            }
            if (!this.j.contains(bVar)) {
                this.j.add(bVar);
            }
        }
    }

    public final void j(BaseSectionQuickAdapter baseSectionQuickAdapter) {
        BaseSectionQuickAdapter baseSectionQuickAdapter2 = this.k;
        if (baseSectionQuickAdapter2 != null) {
            baseSectionQuickAdapter2.unregisterAdapterDataObserver(this.l);
        }
        this.k = baseSectionQuickAdapter;
        baseSectionQuickAdapter.registerAdapterDataObserver(this.l);
        i();
    }

    public final void k(RecyclerView recyclerView, int i) {
        DisplayMetrics displayMetrics = recyclerView.getContext().getResources().getDisplayMetrics();
        this.e = (int) TypedValue.applyDimension(1, this.a, displayMetrics);
        this.f = (int) TypedValue.applyDimension(1, this.b, displayMetrics);
        this.g = (int) TypedValue.applyDimension(1, this.c, displayMetrics);
        this.i = (int) TypedValue.applyDimension(1, this.d, displayMetrics);
        this.h = ((this.g * 2) + (this.e * (i - 1))) / i;
    }
}
