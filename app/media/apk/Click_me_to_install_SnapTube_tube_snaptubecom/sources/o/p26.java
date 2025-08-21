package o;

import android.os.Bundle;
import android.view.View;
import androidx.preference.Preference;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes.dex */
public class p26 extends androidx.recyclerview.widget.q {
    public final RecyclerView f;
    public final androidx.core.view.a g;
    public final androidx.core.view.a h;

    /* loaded from: classes.dex */
    public class a extends androidx.core.view.a {
        public a() {
        }

        @Override // androidx.core.view.a
        public void g(View view, e3 e3Var) {
            Preference l;
            p26.this.g.g(view, e3Var);
            int childAdapterPosition = p26.this.f.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = p26.this.f.getAdapter();
            if (!(adapter instanceof androidx.preference.b) || (l = ((androidx.preference.b) adapter).l(childAdapterPosition)) == null) {
                return;
            }
            l.U(e3Var);
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i, Bundle bundle) {
            return p26.this.g.j(view, i, bundle);
        }
    }

    public p26(RecyclerView recyclerView) {
        super(recyclerView);
        this.g = super.n();
        this.h = new a();
        this.f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.q
    public androidx.core.view.a n() {
        return this.h;
    }
}
