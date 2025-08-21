package com.snaptube.premium.fragment.youtube;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.recyclerview.ExposureGridLayoutManager;
import com.snaptube.premium.R;
import com.snaptube.premium.fragment.youtube.viewmodel.YtbPlaylistAnimViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.List;
import o.ax0;
import o.gu4;
import o.hm6;
import o.jk1;
import o.l89;
import o.o79;
import o.vc3;
import o.wu4;
/* loaded from: classes4.dex */
public class YtbChannelVideosFragment extends YtbListExpandFragment {
    public GridLayoutManager.c v0;

    /* loaded from: classes4.dex */
    public class a extends GridLayoutManager.c {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int getSpanSize(int i) {
            int itemViewType = YtbChannelVideosFragment.this.o3().getItemViewType(i);
            if (itemViewType != 1174 && itemViewType != 1176) {
                return 2;
            }
            return 1;
        }
    }

    /* loaded from: classes4.dex */
    public class b extends ax0 {
        public b(Context context, vc3 vc3Var) {
            super(context, vc3Var);
        }

        @Override // o.ax0
        public wu4 b(RxFragment rxFragment, int i, View view) {
            if (i == 1203) {
                return new YtbPlaylistAnimViewHolder(rxFragment, view, this.a);
            }
            return super.b(rxFragment, i, view);
        }

        @Override // o.ax0, o.hm6
        /* renamed from: c */
        public wu4 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
            wu4 W1 = super.W1(rxFragment, viewGroup, i, gu4Var);
            if (W1 instanceof l89) {
                ((l89) W1).b2(true);
            }
            return W1;
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        ExposureGridLayoutManager exposureGridLayoutManager = new ExposureGridLayoutManager(context, 2);
        a aVar = new a();
        this.v0 = aVar;
        exposureGridLayoutManager.setSpanSizeLookup(aVar);
        return exposureGridLayoutManager;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return new b(context, this);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public ListPageResponse W4(ListPageResponse listPageResponse) {
        List<Card> arrayList = new ArrayList<>(listPageResponse.card);
        int i = 0;
        Card card = null;
        for (Card card2 : arrayList) {
            if (card2.cardId.intValue() == 2025) {
                i++;
                card = card2;
                if (i > 1) {
                    break;
                }
            }
        }
        if (i == 1) {
            List<Card> list = card.subcard;
            arrayList.remove(card);
            arrayList.addAll(list);
            return listPageResponse.newBuilder().card(arrayList).build();
        }
        return listPageResponse;
    }

    @Override // com.snaptube.premium.fragment.youtube.YtbListExpandFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z2() {
        int b2 = jk1.b(getContext(), 4);
        boolean z = getContext().getResources().getBoolean(R.bool.is_right_to_left);
        o79 o79Var = new o79(getContext(), b2 * 4, false, b2, 2, this.v0);
        o79Var.k(z);
        w3().addItemDecoration(o79Var);
        w3().setPadding(0, jk1.b(getContext(), 10), 0, 0);
        w3().setClipToPadding(false);
    }

    @Override // com.snaptube.premium.fragment.youtube.YtbListExpandFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        String str;
        if (context != null && card != null && intent != null) {
            str = intent.getAction();
        } else {
            str = "";
        }
        if ("phoenix.intent.action.playlist.list_expand".equals(str)) {
            return u5(card);
        }
        return super.g0(context, card, intent);
    }
}
