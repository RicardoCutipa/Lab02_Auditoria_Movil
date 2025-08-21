package o;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes4.dex */
public abstract class fy4 {
    public static final void a(RecyclerView recyclerView, boolean z) {
        ey4 ey4Var;
        cr3.f(recyclerView, "<this>");
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            cr3.e(childAt, "getChildAt(index)");
            RecyclerView.a0 childViewHolder = recyclerView.getChildViewHolder(childAt);
            if (childViewHolder instanceof ey4) {
                ey4Var = (ey4) childViewHolder;
            } else {
                ey4Var = null;
            }
            if (ey4Var != null) {
                ey4Var.A(z);
            }
        }
    }
}
