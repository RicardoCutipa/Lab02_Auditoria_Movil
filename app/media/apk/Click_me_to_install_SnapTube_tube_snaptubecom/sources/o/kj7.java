package o;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.view.LifecycleImageView;
import com.snaptube.mixed_list.view.LifecycleRecyclerView;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.sites.SpeeddialInfo;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.net.URISyntaxException;
import java.util.List;
import o.hj7;
/* loaded from: classes4.dex */
public class kj7 extends wu4 implements LifecycleImageView.a {
    public final hj7.a m;
    public LifecycleRecyclerView n;

    /* renamed from: o  reason: collision with root package name */
    public TextView f595o;
    public jj7 p;
    public Card q;

    /* loaded from: classes4.dex */
    public class a extends RecyclerView.i {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            int i;
            kj7.this.i0();
            TextView textView = kj7.this.f595o;
            if (kj7.this.p.getItemCount() == 0) {
                i = 8;
            } else {
                i = 0;
            }
            textView.setVisibility(i);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Context context = view.getContext();
                NavigationManager.q1(context, NavigationManager.m1(context, "intent://app/speeddial#Intent;scheme=app;package=_package.local;action=android.intent.action.VIEW;end;"));
            } catch (URISyntaxException e) {
                e.printStackTrace();
            }
        }
    }

    public kj7(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.m = hj7.e();
    }

    public final void i0() {
        List o2 = this.p.o();
        if (o2 != null && !o2.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int min = Math.min(o2.size(), this.m.h());
            for (int i = 0; i < min; i++) {
                sb.append("<");
                sb.append(((SpeeddialInfo) o2.get(i)).getTitle());
                sb.append(">");
            }
            new ReportPropertyBuilder().setEventName("Exposure").setAction("speeddial_exposure").setProperty("title", sb.toString()).setProperty("card_id", 3002).setProperty("position_source", ri0.h(this.q, 20103)).reportEvent();
        }
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        int i;
        this.q = card;
        this.p.t(ri0.h(card, 20103));
        int f = ri0.f(card, 20090);
        TextView textView = this.f595o;
        if (f == 1) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    @Override // o.xc3
    public void s(int i, View view) {
        this.n = (LifecycleRecyclerView) view.findViewById(R.id.website_grid);
        this.f595o = (TextView) view.findViewById(R.id.tv_title);
        this.n.setNestedScrollingEnabled(false);
        this.n.setLayoutManager(new GridLayoutManager(view.getContext(), this.m.h()));
        this.n.setObserver(this);
        jj7 jj7Var = new jj7(view.getContext(), this.m);
        this.p = jj7Var;
        jj7Var.registerAdapterDataObserver(new a());
        this.n.setAdapter(this.p);
        int b2 = jk1.b(view.getContext(), this.m.n());
        boolean z = view.getContext().getResources().getBoolean(R.bool.is_right_to_left);
        this.n.addItemDecoration(new gi7(this.m.h(), ((ib8.d(V()) - (this.m.h() * jk1.b(PhoenixApplication.y(), this.m.k()))) - (jk1.b(PhoenixApplication.y(), this.m.l()) * 2)) / (this.m.h() - 1), b2, false, true, z));
        View findViewById = view.findViewById(R.id.relative_layout);
        if (findViewById != null) {
            findViewById.setOnClickListener(new b());
        }
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onAttachedToWindow() {
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onDetachedFromWindow() {
    }
}
