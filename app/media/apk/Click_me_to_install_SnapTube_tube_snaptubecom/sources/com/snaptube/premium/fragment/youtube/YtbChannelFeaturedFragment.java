package com.snaptube.premium.fragment.youtube;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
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
import o.kq4;
import o.l89;
import o.o79;
import o.ru0;
import o.uc9;
import o.vc3;
import o.wu4;
/* loaded from: classes4.dex */
public class YtbChannelFeaturedFragment extends YtbListExpandFragment {
    public GridLayoutManager.c v0;
    public uc9.b w0;

    /* loaded from: classes4.dex */
    public class a extends o79 {
        public a(Context context, int i, int i2, GridLayoutManager.c cVar) {
            super(context, i, i2, cVar);
        }

        @Override // o.o79
        public void i(List list) {
            list.remove((Object) 1178);
        }
    }

    /* loaded from: classes4.dex */
    public class b extends ax0 {
        public b(Context context, vc3 vc3Var) {
            super(context, vc3Var);
        }

        @Override // o.ax0
        public wu4 b(RxFragment rxFragment, int i, View view) {
            if (i == 1206) {
                return new kq4(rxFragment, view, this.a, false);
            }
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

    /* loaded from: classes4.dex */
    public class c extends GridLayoutManager.c {
        public c() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int getSpanSize(int i) {
            int itemViewType = YtbChannelFeaturedFragment.this.o3().getItemViewType(i);
            if (itemViewType != 1174 && itemViewType != 1176) {
                return 2;
            }
            return 1;
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.premium.fragment.TabHostFragment.c
    public void L1() {
        if (w3() != null && !w3().canScrollVertically(-1) && this.q) {
            q4(true);
            return;
        }
        super.L1();
        q4(true);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        ExposureGridLayoutManager exposureGridLayoutManager = new ExposureGridLayoutManager(context, 2);
        c cVar = new c();
        this.v0 = cVar;
        exposureGridLayoutManager.setSpanSizeLookup(cVar);
        return exposureGridLayoutManager;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return new b(context, this);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public ListPageResponse W4(ListPageResponse listPageResponse) {
        if (listPageResponse != null && !ru0.c(listPageResponse.card) && listPageResponse.card.size() > 0 && listPageResponse.card.get(0).cardId.intValue() == 1191) {
            ArrayList arrayList = new ArrayList(listPageResponse.card);
            y5(listPageResponse.card.get(0));
            arrayList.remove(0);
            listPageResponse = new ListPageResponse.Builder().card(arrayList).nextOffset(listPageResponse.nextOffset).clear(Boolean.FALSE).build();
        }
        return super.W4(listPageResponse);
    }

    @Override // com.snaptube.premium.fragment.youtube.YtbListExpandFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z2() {
        int b2 = jk1.b(getContext(), 4);
        boolean z = getContext().getResources().getBoolean(R.bool.is_right_to_left);
        a aVar = new a(getContext(), b2, 2, this.v0);
        aVar.k(z);
        aVar.j(false);
        w3().addItemDecoration(aVar);
    }

    @Override // com.snaptube.premium.fragment.youtube.YtbListExpandFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        String str;
        if (context != null && card != null && intent != null) {
            str = intent.getAction();
        } else {
            str = "";
        }
        if (!"phoenix.intent.action.playlist.list_expand".equals(str) && !"phoenix.intent.action.video.list_expand".equals(str) && !"phoenix.intent.action.channel.list_expand".equals(str)) {
            return super.g0(context, card, intent);
        }
        return u5(card);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.w0 = uc9.a(requireActivity());
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (w3() != null) {
            w3().setAdapter(null);
        }
        j3();
        super.onDestroyView();
    }

    public final int x5() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof YtbUserMultiTabFragment) {
            Fragment parentFragment2 = parentFragment.getParentFragment();
            if (parentFragment2 instanceof YtbUserFragment) {
                return parentFragment2.hashCode();
            }
            return 0;
        }
        return 0;
    }

    public final void y5(Card card) {
        this.w0.y(x5(), card);
    }
}
