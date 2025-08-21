package o;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.R$drawable;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.List;
/* loaded from: classes3.dex */
public class sl8 extends dw6 {
    public TextView A;
    public ImageView B;
    public View C;
    public String D;
    public String E;
    public he6 F;
    public iw0 z;

    /* loaded from: classes3.dex */
    public class a extends LinearLayoutManager {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
            super.onLayoutChildren(sVar, xVar);
            sl8.this.Z0().z();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            sl8 sl8Var = sl8.this;
            Context context = view.getContext();
            sl8 sl8Var2 = sl8.this;
            sl8Var.S(context, sl8Var2, null, sl8Var2.E);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            sl8 sl8Var = sl8.this;
            Context context = view.getContext();
            sl8 sl8Var2 = sl8.this;
            sl8Var.S(context, sl8Var2, null, sl8Var2.D);
        }
    }

    /* loaded from: classes3.dex */
    public class d extends RecyclerView.q {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                sl8.this.F.q();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
        }
    }

    public sl8(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    private void f1(RecyclerView recyclerView) {
        recyclerView.addOnScrollListener(new d());
    }

    @Override // o.dw6
    public jf3 Z0() {
        return this.F;
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        int i;
        CardAnnotation c2;
        CardAnnotation c3;
        if (card == null) {
            return;
        }
        List<Card> list = card.subcard;
        if (list != null) {
            this.z.I(list);
        }
        if (this.A != null && (c3 = ri0.c(card, 20005)) != null) {
            this.A.setText(c3.stringValue);
        }
        if (this.B != null && (c2 = ri0.c(card, 20006)) != null) {
            this.f.d(W()).o(c2.stringValue).j(R$drawable.bg_layer).g(this.B);
        }
        CardAnnotation c4 = ri0.c(card, 30006);
        if (c4 != null) {
            this.E = c4.action;
        }
        View view = this.C;
        if (view != null) {
            if (TextUtils.isEmpty(this.E)) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
        CardAnnotation c5 = ri0.c(card, Sdk.SDKError.Reason.AD_INTERNAL_INTEGRATION_ERROR_VALUE);
        if (c5 != null) {
            this.D = c5.action;
        }
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.vertical_list_card);
        this.F = new he6(recyclerView, this, W());
        a aVar = new a(view.getContext());
        aVar.setOrientation(1);
        recyclerView.setLayoutManager(aVar);
        iw0 iw0Var = new iw0(W(), view.getContext(), U());
        this.z = iw0Var;
        recyclerView.setAdapter(iw0Var);
        f1(recyclerView);
        this.B = (ImageView) view.findViewById(R$id.icon);
        this.A = (TextView) view.findViewById(R$id.title);
        View findViewById = view.findViewById(R$id.download_all_button);
        this.C = findViewById;
        if (findViewById != null) {
            findViewById.setVisibility(0);
            this.C.setOnClickListener(new b());
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.layout_more);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new c());
        }
    }
}
