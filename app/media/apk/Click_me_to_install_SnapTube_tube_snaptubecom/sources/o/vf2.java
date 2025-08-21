package o;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes3.dex */
public abstract class vf2 extends RecyclerView.a0 {
    public final m8 a;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (vf2.this.a.b != null) {
                vf2.this.a.b.a(view, vf2.this.a, vf2.this.getAdapterPosition());
            }
        }
    }

    public vf2(View view, m8 m8Var) {
        super(view);
        this.a = m8Var;
    }

    public void P(View view) {
        if (view != null) {
            if (!view.isClickable()) {
                view.setClickable(true);
            }
            view.setOnClickListener(new a());
        }
    }
}
