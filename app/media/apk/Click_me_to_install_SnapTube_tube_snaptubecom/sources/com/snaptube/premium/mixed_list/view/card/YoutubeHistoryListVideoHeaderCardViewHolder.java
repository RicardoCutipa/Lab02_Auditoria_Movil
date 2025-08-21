package com.snaptube.premium.mixed_list.view.card;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.ConfirmDialog;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.c;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import o.bv8;
import o.d79;
import o.fb1;
import o.q18;
import o.q48;
import o.ri0;
import o.ru0;
import o.sc9;
import o.vc3;
import o.w3;
import o.wu4;
import o.yh;
/* loaded from: classes4.dex */
public class YoutubeHistoryListVideoHeaderCardViewHolder extends wu4 {
    public TextView m;
    public TextView n;

    /* renamed from: o  reason: collision with root package name */
    public com.wandoujia.base.view.c f447o;
    @Inject
    IYouTubeDataAdapter p;
    public View.OnClickListener q;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            int i2;
            if (view.getTag() instanceof Button) {
                Button button = (Button) view.getTag();
                Object tag = view.getTag(R.id.key_position);
                if (tag instanceof Integer) {
                    i = ((Integer) tag).intValue();
                } else {
                    i = 0;
                }
                Object tag2 = view.getTag(R.id.key_sum);
                if (tag2 instanceof Integer) {
                    i2 = ((Integer) tag2).intValue();
                } else {
                    i2 = 0;
                }
                ConfirmDialog confirmDialog = button.getConfirmDialog();
                if (confirmDialog == null) {
                    YoutubeHistoryListVideoHeaderCardViewHolder.this.m0(button, R.string.operation_success, R.string.toast_operation_failed, i, i2);
                } else {
                    YoutubeHistoryListVideoHeaderCardViewHolder.this.n0(view.getContext(), button, confirmDialog, i, i2);
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements DialogInterface.OnClickListener {
        public final /* synthetic */ Button a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public c(Button button, int i, int i2) {
            this.a = button;
            this.b = i;
            this.c = i2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            YoutubeHistoryListVideoHeaderCardViewHolder.this.m0(this.a, R.string.operation_success, R.string.toast_operation_failed, this.b, this.c);
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Button c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        public d(int i, int i2, Button button, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = button;
            this.d = i3;
            this.e = i4;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Boolean bool) {
            int i;
            boolean booleanValue = bool.booleanValue();
            if (booleanValue) {
                RxBus.d().i(new RxBus.d(1059));
            }
            if (booleanValue) {
                i = this.a;
            } else {
                i = this.b;
            }
            q48.l(YoutubeHistoryListVideoHeaderCardViewHolder.this.V(), i);
            YoutubeHistoryListVideoHeaderCardViewHolder.this.k0();
            RxBus.d().f(1015);
            sc9.h(this.c.getText(), this.d, this.e, true);
        }
    }

    /* loaded from: classes4.dex */
    public class e implements w3 {
        public final /* synthetic */ int a;
        public final /* synthetic */ Button b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        public e(int i, Button button, int i2, int i3) {
            this.a = i;
            this.b = button;
            this.c = i2;
            this.d = i3;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
            q48.l(YoutubeHistoryListVideoHeaderCardViewHolder.this.V(), this.a);
            YoutubeHistoryListVideoHeaderCardViewHolder.this.k0();
            sc9.h(this.b.getText(), this.c, this.d, false);
        }
    }

    /* loaded from: classes4.dex */
    public class f implements Callable {
        public final /* synthetic */ ServiceEndpoint a;

        public f(ServiceEndpoint serviceEndpoint) {
            this.a = serviceEndpoint;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            return Boolean.valueOf(YoutubeHistoryListVideoHeaderCardViewHolder.this.p.executeCommand(this.a));
        }
    }

    /* loaded from: classes4.dex */
    public interface g {
        void r(YoutubeHistoryListVideoHeaderCardViewHolder youtubeHistoryListVideoHeaderCardViewHolder);
    }

    public YoutubeHistoryListVideoHeaderCardViewHolder(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.q = new a();
        Context context = rxFragment.getContext();
        if (context != null) {
            ((g) fb1.a(context)).r(this);
        }
    }

    public final void k0() {
        com.wandoujia.base.view.c cVar = this.f447o;
        if (cVar != null && cVar.isShowing()) {
            this.f447o.dismiss();
            this.f447o = null;
        }
    }

    public final List l0(Card card) {
        CardAnnotation c2 = ri0.c(card, 20056);
        if (c2 != null) {
            try {
                return (List) d79.J0(c2.stringValue, new TypeToken<List<Button>>() { // from class: com.snaptube.premium.mixed_list.view.card.YoutubeHistoryListVideoHeaderCardViewHolder.7
                }.getType());
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging(new RuntimeException("Parse watch history error", e2));
            }
        }
        return null;
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        Button button;
        List l0 = l0(card);
        if (ru0.c(l0)) {
            this.itemView.setVisibility(8);
            return;
        }
        Button button2 = (Button) l0.get(0);
        if (l0.size() > 1) {
            button = (Button) l0.get(1);
        } else {
            button = null;
        }
        if (button2 != null) {
            this.m.setText(button2.getText());
            this.m.setTag(button2);
            this.m.setTag(R.id.key_position, 0);
            this.m.setTag(R.id.key_sum, Integer.valueOf(l0.size()));
            this.m.setVisibility(0);
            this.m.setOnClickListener(this.q);
        } else {
            this.m.setVisibility(8);
            this.m.setOnClickListener(null);
        }
        if (button != null) {
            this.n.setText(button.getText());
            this.n.setTag(button);
            this.n.setTag(R.id.key_position, 1);
            this.n.setTag(R.id.key_sum, Integer.valueOf(l0.size()));
            this.n.setVisibility(0);
            this.n.setOnClickListener(this.q);
        } else {
            this.n.setVisibility(8);
            this.n.setOnClickListener(null);
        }
        if (button2 == null && button == null) {
            this.itemView.setVisibility(8);
        } else {
            this.itemView.setVisibility(0);
        }
    }

    public final void m0(Button button, int i, int i2, int i3, int i4) {
        ServiceEndpoint defaultServiceEndpoint = button.getDefaultServiceEndpoint();
        if (this.p != null && defaultServiceEndpoint != null && o0()) {
            sc9.g(button.getText(), i3, i4);
            rx.c.K(new f(defaultServiceEndpoint)).g(W().B2(FragmentEvent.DESTROY)).x0(q18.c).W(yh.c()).s0(new d(i, i2, button, i3, i4), new e(i2, button, i3, i4));
        }
    }

    public final void n0(Context context, Button button, ConfirmDialog confirmDialog, int i, int i2) {
        new c.e(context).n(confirmDialog.getTitle()).g(confirmDialog.getMessage()).l(confirmDialog.getConfirmButtonText(), new c(button, i, i2)).i(confirmDialog.getCancelButtonText(), new b()).p();
    }

    public final boolean o0() {
        com.wandoujia.base.view.c cVar = this.f447o;
        if (cVar != null && cVar.isShowing()) {
            return false;
        }
        this.f447o = new c.e(V()).o(bv8.b(V(), R.layout.item_wait_loading)).c(false).p();
        return true;
    }

    @Override // o.xc3
    public void s(int i, View view) {
        this.m = (TextView) this.itemView.findViewById(R.id.action0_tv);
        this.n = (TextView) this.itemView.findViewById(R.id.action1_tv);
    }
}
