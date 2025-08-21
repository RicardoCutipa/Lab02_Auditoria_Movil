package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import o.fh7;
/* loaded from: classes4.dex */
public final class fh7 extends RecyclerView.Adapter {
    public final List a;
    public final vu2 b;

    /* loaded from: classes4.dex */
    public final class a extends RecyclerView.a0 {
        public final ks3 a;
        public final /* synthetic */ fh7 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(fh7 fh7Var, ks3 ks3Var) {
            super(ks3Var.b());
            cr3.f(ks3Var, "binding");
            this.b = fh7Var;
            this.a = ks3Var;
        }

        public static final void Q(fh7 fh7Var, gh7 gh7Var, View view) {
            cr3.f(fh7Var, "this$0");
            cr3.f(gh7Var, "$socialListItem");
            fh7Var.i().invoke(gh7Var);
        }

        public final void P(final gh7 gh7Var) {
            cr3.f(gh7Var, "socialListItem");
            RelativeLayout b = this.a.b();
            final fh7 fh7Var = this.b;
            b.setOnClickListener(new View.OnClickListener() { // from class: o.eh7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fh7.a.Q(fh7.this, gh7Var, view);
                }
            });
            this.a.b.setImageResource(gh7Var.a());
            this.a.d.setText(gh7Var.c());
        }
    }

    public fh7(List list, vu2 vu2Var) {
        cr3.f(list, "socialList");
        cr3.f(vu2Var, "itemClickBlock");
        this.a = list;
        this.b = vu2Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    public final vu2 i() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: j */
    public void onBindViewHolder(a aVar, int i) {
        cr3.f(aVar, "holder");
        aVar.P((gh7) this.a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: k */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        ks3 c = ks3.c(LayoutInflater.from(viewGroup.getContext()));
        cr3.e(c, "inflate(LayoutInflater.from(parent.context))");
        return new a(this, c);
    }
}
