package com.snaptube.mixed_list.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.mixed_list.recyclerview.ExposureGridLayoutManager;
import com.wandoujia.base.R$bool;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.List;
import o.bd8;
import o.jk1;
/* loaded from: classes3.dex */
public class ChannelsFragment extends NetworkMixedListFragment {
    public GridLayoutManager.c W;

    /* loaded from: classes3.dex */
    public class a extends GridLayoutManager.c {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int getSpanSize(int i) {
            int itemViewType = ChannelsFragment.this.o3().getItemViewType(i);
            if (itemViewType != 1 && itemViewType != 1023 && itemViewType != 1062 && itemViewType != 2013) {
                return 1;
            }
            return 2;
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        ExposureGridLayoutManager exposureGridLayoutManager = new ExposureGridLayoutManager(context, 2);
        a aVar = new a();
        this.W = aVar;
        exposureGridLayoutManager.setSpanSizeLookup(aVar);
        return exposureGridLayoutManager;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public ListPageResponse W4(ListPageResponse listPageResponse) {
        List<Card> list = listPageResponse.card;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (Card card : listPageResponse.card) {
                if (card.cardId.intValue() == 2003) {
                    arrayList.addAll(card.subcard);
                } else {
                    arrayList.add(card);
                }
            }
            return new ListPageResponse.Builder().card(arrayList).nextOffset(listPageResponse.nextOffset).build();
        }
        return listPageResponse;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        int b = jk1.b(view.getContext(), 10);
        boolean z = view.getContext().getResources().getBoolean(R$bool.is_right_to_left);
        bd8 bd8Var = new bd8(b, 2, this.W);
        bd8Var.h(z);
        w3().addItemDecoration(bd8Var);
    }
}
