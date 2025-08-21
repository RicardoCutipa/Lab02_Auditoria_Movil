package com.snaptube.premium.fragment.youtube;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import o.ax0;
import o.ee1;
import o.gu4;
import o.hm6;
import o.rd5;
import o.ri0;
import o.v7;
import o.vm8;
import o.wu4;
import o.x7;
/* loaded from: classes4.dex */
public class YtbRecommendsFragment extends BaseSnaptubeFragment implements hm6 {
    public ax0 Z;
    public boolean f0 = true;
    public com.snaptube.premium.youtube.comment.a v0;

    /* loaded from: classes4.dex */
    public class a implements rd5 {
        public a() {
        }

        @Override // o.rd5
        /* renamed from: a */
        public void onChanged(List list) {
            if (YtbRecommendsFragment.this.f0) {
                YtbRecommendsFragment ytbRecommendsFragment = YtbRecommendsFragment.this;
                ytbRecommendsFragment.U = ytbRecommendsFragment.v0.V();
                YtbRecommendsFragment ytbRecommendsFragment2 = YtbRecommendsFragment.this;
                ytbRecommendsFragment2.X3(list, !TextUtils.isEmpty(ytbRecommendsFragment2.U), true, 1);
                YtbRecommendsFragment.this.f0 = false;
            }
        }
    }

    private int x5(int i) {
        return vm8.a(i);
    }

    public void A5() {
        v7.k(o3(), AdsPos.NATIVE_YOUTUBE_DETAILS_BANNER.pos());
        s4(o3(), v7.a, 3);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.ytb_fragment_recycler;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        super.I2(view);
        com.snaptube.premium.youtube.comment.a aVar = (com.snaptube.premium.youtube.comment.a) new n(getActivity()).a(com.snaptube.premium.youtube.comment.a.class);
        this.v0 = aVar;
        aVar.e0(true);
        this.v0.C();
        this.v0.W().i(this, new a());
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        return super.S4(z, i);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        super.X3(list, z, z2, i);
        A5();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void c4(boolean z) {
        super.c4(z);
        D4();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RecyclerView w3 = w3();
        if (w3 == null) {
            return;
        }
        w3.scrollToPosition(0);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int s3() {
        return R.layout.video_detail_no_data_tips_view;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int u3() {
        return R.layout.no_network_tips_view;
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        return card.cardId.intValue();
    }

    public ax0 y5() {
        if (this.Z == null) {
            this.Z = new vm8(getContext(), this);
        }
        return this.Z;
    }

    @Override // o.hm6
    /* renamed from: z5 */
    public wu4 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        wu4 wu4Var;
        int x5 = x5(i);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(x5, viewGroup, false);
        ee1.f(inflate, x5);
        if (ri0.G(i)) {
            wu4Var = new x7(this, inflate, this);
        } else if (i == 1178) {
            wu4Var = new YouTubeVideoCardViewHolder(rxFragment, inflate, this);
        } else {
            wu4Var = null;
        }
        if (wu4Var != null) {
            wu4Var.s(i, inflate);
            return wu4Var;
        }
        return y5().W1(this, viewGroup, i, gu4Var);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
