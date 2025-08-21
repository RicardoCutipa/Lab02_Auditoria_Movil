package o;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.R;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class o79 extends RecyclerView.l {
    public static final int[] k = {1174, 1179, 1176, 2024, Sdk.SDKMetric.SDKMetricType.AD_WILL_CLOSE_VALUE, 28, 1204, 1203, 1207, 1178, 1206, 1205, 2025, 2044};
    public final int a;
    public boolean b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public Drawable g;
    public boolean h;
    public GridLayoutManager.c i;
    public List j;

    public o79(Context context, int i, boolean z, int i2, int i3, GridLayoutManager.c cVar) {
        this.d = i;
        this.c = i2;
        this.f = i2 * 2;
        this.e = i2 * 4;
        this.a = i3;
        this.i = cVar;
        this.h = z;
        this.g = ContextCompat.getDrawable(context, R.drawable.recycler_view_divider);
        this.j = new ArrayList();
        for (int i4 : k) {
            this.j.add(Integer.valueOf(i4));
        }
    }

    private int f(int i, int i2) {
        int i3 = -1;
        int i4 = 0;
        for (int i5 = 0; i5 <= i; i5++) {
            int spanSize = this.i.getSpanSize(i5);
            i4 += spanSize;
            if (i4 <= i2) {
                i3++;
            } else {
                i4 = spanSize;
                i3 = 0;
            }
        }
        return i3;
    }

    public final boolean g(RecyclerView.a0 a0Var) {
        return a0Var instanceof x7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        int i;
        super.getItemOffsets(rect, view, recyclerView, xVar);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int itemViewType = recyclerView.getChildViewHolder(view).getItemViewType();
        if (itemViewType != 1174 && itemViewType != 1176) {
            if (itemViewType != 1178) {
                if (itemViewType != 1179) {
                    return;
                }
            } else if (childAdapterPosition == 0) {
                rect.top = this.d * 4;
                return;
            } else {
                return;
            }
        }
        if (this.d != this.c && childAdapterPosition >= 0) {
            i = this.i.getSpanGroupIndex(childAdapterPosition, this.a);
        } else {
            i = 1;
        }
        if (i == 0) {
            rect.top = this.d;
        } else {
            rect.top = this.c;
        }
        rect.bottom = this.f;
        int f = f(childAdapterPosition, this.a);
        if (this.b) {
            int i2 = this.e;
            int i3 = this.a;
            rect.left = ((f + 1) * i2) / i3;
            rect.right = ((i3 - f) * i2) / i3;
            return;
        }
        int i4 = this.a;
        int i5 = this.e;
        rect.left = ((i4 - f) * i5) / i4;
        rect.right = ((f + 1) * i5) / i4;
    }

    public final boolean h(List list, int i) {
        if (list == null) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (((Integer) it2.next()).intValue() == i) {
                return true;
            }
        }
        return false;
    }

    public void j(boolean z) {
        this.h = z;
    }

    public void k(boolean z) {
        this.b = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        boolean z;
        if (!this.h) {
            return;
        }
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.a0 childViewHolder = recyclerView.getChildViewHolder(childAt);
            int itemViewType = childViewHolder.getItemViewType();
            i++;
            if (i < childCount) {
                View childAt2 = recyclerView.getChildAt(i);
                if (itemViewType == 2010 && recyclerView.getChildViewHolder(childAt2).getItemViewType() == 2011) {
                    z = true;
                    i(this.j);
                    if (!h(this.j, itemViewType) && !g(childViewHolder) && !z) {
                        int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) childAt.getLayoutParams())).bottomMargin;
                        this.g.setBounds(paddingLeft, bottom, width, this.g.getIntrinsicHeight() + bottom);
                        this.g.draw(canvas);
                    }
                }
            }
            z = false;
            i(this.j);
            if (!h(this.j, itemViewType)) {
                int bottom2 = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) childAt.getLayoutParams())).bottomMargin;
                this.g.setBounds(paddingLeft, bottom2, width, this.g.getIntrinsicHeight() + bottom2);
                this.g.draw(canvas);
            }
        }
    }

    public o79(Context context, int i, int i2, GridLayoutManager.c cVar) {
        this(context, i, true, i, i2, cVar);
    }

    public void i(List list) {
    }
}
