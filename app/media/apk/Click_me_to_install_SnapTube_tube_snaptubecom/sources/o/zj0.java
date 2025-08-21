package o;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$layout;
import com.snaptube.mixed_list.data.youtube.PrimaryLinksWrapper;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
/* loaded from: classes3.dex */
public class zj0 extends bw0 {
    public RecyclerView y;
    public View z;

    /* loaded from: classes3.dex */
    public static class a extends RecyclerView.a0 {
        public TextView a;

        public a(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R$id.tv_link);
        }
    }

    /* loaded from: classes3.dex */
    public class b extends RecyclerView.Adapter {
        public List a;

        /* loaded from: classes3.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ NavigationEndpoint a;

            public a(NavigationEndpoint navigationEndpoint) {
                this.a = navigationEndpoint;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(this.a.getUrl()));
                zj0.this.R(view.getContext(), zj0.this, null, intent);
            }
        }

        public b(List list) {
            this.a = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List list = this.a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: i */
        public void onBindViewHolder(a aVar, int i) {
            NavigationEndpoint navigationEndpoint = (NavigationEndpoint) this.a.get(i);
            aVar.a.setText(navigationEndpoint.getTitle());
            aVar.itemView.setOnClickListener(new a(navigationEndpoint));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: j */
        public a onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.item_links, viewGroup, false));
        }
    }

    public zj0(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    public final boolean a1(PrimaryLinksWrapper primaryLinksWrapper) {
        if (primaryLinksWrapper == null) {
            return false;
        }
        return !ru0.c(primaryLinksWrapper.getPrimaryLinks());
    }

    public final void b1(int i) {
        this.y.setVisibility(i);
        this.z.setVisibility(i);
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        this.r = card;
        PrimaryLinksWrapper primaryLinksWrapper = (PrimaryLinksWrapper) ri0.t(card, 20089, PrimaryLinksWrapper.class);
        if (a1(primaryLinksWrapper)) {
            b1(0);
            this.y.setAdapter(new b(primaryLinksWrapper.getPrimaryLinks()));
            this.y.setLayoutManager(new LinearLayoutManager(V()));
            return;
        }
        b1(8);
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.y = (RecyclerView) view.findViewById(R$id.list_links);
        this.z = view.findViewById(R$id.line2);
    }
}
