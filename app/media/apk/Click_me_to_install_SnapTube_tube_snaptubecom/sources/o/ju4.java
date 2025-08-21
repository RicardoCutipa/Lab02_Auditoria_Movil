package o;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
/* loaded from: classes3.dex */
public final class ju4 {
    public t7 a;

    public final void a(RecyclerView recyclerView) {
        t7 t7Var = this.a;
        if (t7Var != null && recyclerView != null) {
            recyclerView.removeOnScrollListener(t7Var);
        }
    }

    public final void b(RecyclerView recyclerView, List list) {
        if (recyclerView != null && list != null) {
            t7 t7Var = new t7(list);
            this.a = t7Var;
            recyclerView.addOnScrollListener(t7Var);
        }
    }

    public final void c(RecyclerView recyclerView, gu4 gu4Var) {
        if (recyclerView != null && gu4Var != null) {
            t7 t7Var = new t7(gu4Var);
            this.a = t7Var;
            recyclerView.addOnScrollListener(t7Var);
        }
    }
}
