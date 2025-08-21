package o;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import o.lz4;
/* loaded from: classes4.dex */
public final class lz4 extends androidx.recyclerview.widget.n {
    public vu2 c;

    /* loaded from: classes4.dex */
    public static final class a extends g.f {
        @Override // androidx.recyclerview.widget.g.f
        /* renamed from: a */
        public boolean areContentsTheSame(nz4 nz4Var, nz4 nz4Var2) {
            cr3.f(nz4Var, "oldItem");
            cr3.f(nz4Var2, "newItem");
            return TextUtils.equals(nz4Var.a(), nz4Var2.a());
        }

        @Override // androidx.recyclerview.widget.g.f
        /* renamed from: b */
        public boolean areItemsTheSame(nz4 nz4Var, nz4 nz4Var2) {
            cr3.f(nz4Var, "oldItem");
            cr3.f(nz4Var2, "newItem");
            return cr3.a(nz4Var.b().a, nz4Var2.b().a);
        }
    }

    /* loaded from: classes4.dex */
    public final class b extends RecyclerView.a0 {
        public final xr3 a;
        public nz4 b;
        public final /* synthetic */ lz4 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(final lz4 lz4Var, xr3 xr3Var) {
            super(xr3Var.b());
            cr3.f(xr3Var, "binding");
            this.c = lz4Var;
            this.a = xr3Var;
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: o.mz4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    lz4.b.P(lz4.this, this, view);
                }
            });
        }

        public static final void P(lz4 lz4Var, b bVar, View view) {
            cr3.f(lz4Var, "this$0");
            cr3.f(bVar, "this$1");
            vu2 m = lz4Var.m();
            if (m != null) {
                m.invoke(bVar.b);
            }
        }

        public final void Q(nz4 nz4Var) {
            boolean z;
            this.b = nz4Var;
            xr3 xr3Var = this.a;
            if (nz4Var != null) {
                xr3Var.e.setText(nz4Var.b().d);
                TextView textView = xr3Var.c;
                cr3.e(textView, "shareDescription");
                int i = 0;
                if (nz4Var.a().length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    i = 8;
                }
                textView.setVisibility(i);
                xr3Var.c.setText(nz4Var.a());
                xr3Var.b.setBackgroundColor(nz4Var.b().b);
                xr3Var.d.setImageResource(nz4Var.b().c);
            }
        }
    }

    public lz4() {
        super(new a());
    }

    public final vu2 m() {
        return this.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: n */
    public void onBindViewHolder(b bVar, int i) {
        cr3.f(bVar, "holder");
        bVar.Q((nz4) getItem(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: o */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        xr3 c = xr3.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        cr3.e(c, "inflate(LayoutInflater.f….context), parent, false)");
        return new b(this, c);
    }

    public final void p(vu2 vu2Var) {
        this.c = vu2Var;
    }
}
