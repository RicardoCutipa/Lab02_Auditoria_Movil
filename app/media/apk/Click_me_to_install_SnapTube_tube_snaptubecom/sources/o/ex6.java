package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import java.util.List;
/* loaded from: classes4.dex */
public final class ex6 extends RecyclerView.Adapter {
    public final List a;
    public final View.OnClickListener b;
    public hj2 c;

    /* loaded from: classes4.dex */
    public static final class a extends RecyclerView.a0 {
        public View a;
        public TextView b;
        public ImageView c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            this.a = view;
            View findViewById = view.findViewById(R.id.tv_text);
            cr3.e(findViewById, "view.findViewById(R.id.tv_text)");
            this.b = (TextView) findViewById;
            View findViewById2 = this.a.findViewById(R.id.icon);
            cr3.e(findViewById2, "view.findViewById(R.id.icon)");
            this.c = (ImageView) findViewById2;
        }

        public final ImageView O() {
            return this.c;
        }

        public final TextView P() {
            return this.b;
        }

        public final View getView() {
            return this.a;
        }
    }

    public ex6(List list, View.OnClickListener onClickListener) {
        cr3.f(list, "filterInfos");
        this.a = list;
        this.b = onClickListener;
        this.c = (hj2) list.get(0);
    }

    public static final void k(ex6 ex6Var, hj2 hj2Var, View view) {
        cr3.f(ex6Var, "this$0");
        cr3.f(hj2Var, "$itemInfo");
        if (!cr3.a(ex6Var.c, hj2Var)) {
            ex6Var.c = hj2Var;
            View.OnClickListener onClickListener = ex6Var.b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            ex6Var.notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return ru0.b(this.a);
    }

    public final void j(a aVar, int i) {
        final hj2 hj2Var = (hj2) this.a.get(i);
        aVar.P().setText(hj2Var.b);
        Context context = aVar.P().getContext();
        if (cr3.a(hj2Var.b, this.c.b)) {
            aVar.O().setVisibility(0);
            aVar.P().setTextColor(ContextCompat.getColor(context, R.color.text_primary_color));
        } else {
            aVar.O().setVisibility(4);
            aVar.P().setTextColor(ContextCompat.getColor(context, R.color.text_secondary_color));
        }
        aVar.getView().setOnClickListener(new View.OnClickListener() { // from class: o.dx6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ex6.k(ex6.this, hj2Var, view);
            }
        });
    }

    public final hj2 l() {
        return this.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        cr3.f(a0Var, "holder");
        j((a) a0Var, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.search_filter_item, viewGroup, false);
        cr3.e(inflate, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        return new a(inflate);
    }
}
