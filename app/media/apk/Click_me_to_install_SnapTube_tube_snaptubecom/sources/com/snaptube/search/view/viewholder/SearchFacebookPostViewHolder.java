package com.snaptube.search.view.viewholder;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.views.recyclerview.CardLayoutManager;
import com.snaptube.premium.views.recyclerview.CardRecyclerView;
import com.snaptube.search.view.viewholder.SearchFacebookPostViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardData;
import java.util.ArrayList;
import java.util.List;
import o.b16;
import o.cr3;
import o.hi6;
import o.i14;
import o.n07;
import o.ni0;
import o.oi0;
import o.pn0;
import o.ri0;
import o.tu2;
import o.uu0;
import o.vc3;
import o.wu4;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public class SearchFacebookPostViewHolder extends n07 {
    public final ni0 E;
    public final i14 F;

    /* loaded from: classes4.dex */
    public static final class a extends RecyclerView.a0 {
        public final oi0 a;
        public ImageView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(oi0 oi0Var) {
            super(oi0Var.b());
            cr3.f(oi0Var, "binding");
            this.a = oi0Var;
            ImageView imageView = oi0Var.b;
            cr3.e(imageView, "binding.cover");
            this.b = imageView;
        }

        public final void O(String str) {
            ((hi6) ((hi6) com.bumptech.glide.a.v(this.b.getContext()).y(str).e0(R.drawable.shape_placeholder_default)).m(R.drawable.shape_placeholder_default)).H0(this.b);
        }

        public final ImageView P() {
            return this.b;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends CardRecyclerView.a {
        public List a;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List list = this.a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // com.snaptube.premium.views.recyclerview.CardRecyclerView.a, androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: i */
        public void onBindViewHolder(a aVar, int i) {
            String str;
            cr3.f(aVar, "holder");
            super.onBindViewHolder(aVar, i);
            List list = this.a;
            if (list != null) {
                str = (String) list.get(i);
            } else {
                str = null;
            }
            aVar.O(str);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: j */
        public a onCreateViewHolder(ViewGroup viewGroup, int i) {
            cr3.f(viewGroup, "parent");
            oi0 c = oi0.c(LayoutInflater.from(viewGroup.getContext()));
            cr3.e(c, "inflate(LayoutInflater.from(parent.context))");
            return new a(c);
        }

        public final void k(List list) {
            this.a = list;
            notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFacebookPostViewHolder(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "rxFragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ni0 a2 = ni0.a(view);
        cr3.e(a2, "bind(view)");
        this.E = a2;
        this.F = kotlin.b.b(new tu2() { // from class: com.snaptube.search.view.viewholder.SearchFacebookPostViewHolder$coverCardAdapter$2
            @Override // o.tu2
            @NotNull
            public final SearchFacebookPostViewHolder.b invoke() {
                return new SearchFacebookPostViewHolder.b();
            }
        });
    }

    @Override // o.bw0
    public void J0(int i) {
        new ReportPropertyBuilder().setEventName("Click").setAction("click_search_result").setProperty("content_type", "posts").setProperty("position_source", ri0.u(this.r)).reportEvent();
    }

    @Override // o.wu4
    public boolean R(Context context, wu4 wu4Var, Card card, Intent intent) {
        String str;
        Uri data;
        String queryParameter;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (cr3.a("snaptube.intent.action.DOWNLOAD", str) && (data = intent.getData()) != null && (queryParameter = data.getQueryParameter("url")) != null) {
            new pn0.a().b(new pn0.b().e(Z()).a()).c(new pn0.c().e(queryParameter).m(ri0.u(this.r))).f(uu0.d(queryParameter), true, W().getActivity());
            return false;
        }
        return super.R(context, wu4Var, card, intent);
    }

    @Override // o.n07
    public boolean f1() {
        return false;
    }

    public final b i1() {
        return (b) this.F.getValue();
    }

    public List l1(Card card) {
        List<String> a2;
        cr3.f(card, "card");
        ArrayList arrayList = new ArrayList();
        CardData cardData = card.data;
        if (cardData != null) {
            if (!(cardData instanceof b16)) {
                cardData = null;
            }
            b16 b16Var = (b16) cardData;
            if (b16Var != null && (a2 = b16Var.a()) != null) {
                for (String str : a2) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(ri0.n(card));
            return arrayList;
        } else if (arrayList.size() > 2) {
            return arrayList.subList(0, 2);
        } else {
            return arrayList;
        }
    }

    @Override // o.n07, o.qz6, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        cr3.f(card, "card");
        super.m(card);
        List l1 = l1(card);
        this.E.d.setAdapter(i1());
        CardRecyclerView cardRecyclerView = this.E.d;
        cr3.e(cardRecyclerView, "binding.coverRecyclerView");
        cardRecyclerView.setLayoutManager(new CardLayoutManager(cardRecyclerView, 20));
        this.E.d.setReverseOrder(false);
        this.E.d.suppressLayout(true);
        i1().k(l1);
    }

    @Override // o.n07, o.ca3
    public ImageView v() {
        RecyclerView.a0 findViewHolderForAdapterPosition = this.E.d.findViewHolderForAdapterPosition(0);
        if (findViewHolderForAdapterPosition == null) {
            return null;
        }
        if (!(findViewHolderForAdapterPosition instanceof a)) {
            findViewHolderForAdapterPosition = null;
        }
        a aVar = (a) findViewHolderForAdapterPosition;
        if (aVar == null) {
            return null;
        }
        return aVar.P();
    }
}
