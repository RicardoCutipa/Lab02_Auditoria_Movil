package com.snaptube.premium.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.mixed_list.recyclerview.ExposureStaggeredLayoutManager;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.base.ui.StSwipeRefreshLayout;
import com.snaptube.premium.configs.Config;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import o.ax0;
import o.dq3;
import o.ef5;
import o.el5;
import o.f36;
import o.gu4;
import o.hm6;
import o.jk1;
import o.n41;
import o.n56;
import o.p34;
import o.pu2;
import o.ql5;
import o.s00;
import o.tm1;
import o.u44;
import o.w3;
import o.xe3;
import o.yh;
@Deprecated
/* loaded from: classes4.dex */
public class StaggeredDiscoveryFragment extends BaseSnaptubeFragment implements hm6, ef5, xe3 {
    public tm1 Z;
    public s00 f0;
    public ax0 v0;
    public HashSet w0 = new HashSet();
    public final w3 x0 = new c();

    /* loaded from: classes4.dex */
    public class a implements StSwipeRefreshLayout.d {
        public final /* synthetic */ List a;
        public final /* synthetic */ int b;
        public final /* synthetic */ StSwipeRefreshLayout c;

        public a(List list, int i, StSwipeRefreshLayout stSwipeRefreshLayout) {
            this.a = list;
            this.b = i;
            this.c = stSwipeRefreshLayout;
        }

        @Override // com.snaptube.premium.base.ui.StSwipeRefreshLayout.d
        public void a(StSwipeRefreshLayout.RefreshState refreshState) {
            if (refreshState == StSwipeRefreshLayout.RefreshState.RefreshFinish) {
                n41.l(StaggeredDiscoveryFragment.this, this.a, this.b);
                this.c.setRefreshStateListener(null);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements pu2 {
        public final /* synthetic */ el5 a;
        public final /* synthetic */ int b;

        public b(el5 el5Var, int i) {
            this.a = el5Var;
            this.b = i;
        }

        @Override // o.pu2
        /* renamed from: a */
        public ql5 call(ListPageResponse listPageResponse) {
            el5 el5Var = this.a;
            el5Var.f = this.b;
            return new ql5(el5Var, listPageResponse);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(ql5 ql5Var) {
            boolean z;
            String str;
            List<Card> list;
            ListPageResponse listPageResponse = (ListPageResponse) ql5Var.b;
            el5 el5Var = (el5) ql5Var.a;
            if (listPageResponse.clear.booleanValue() && el5Var.f == 0) {
                z = true;
            } else {
                z = false;
            }
            ListPageResponse W4 = StaggeredDiscoveryFragment.this.W4(listPageResponse.newBuilder().clear(Boolean.valueOf(z)).build());
            if (W4 != null && (list = W4.card) != null) {
                el5Var.e = W4.nextOffset;
                StaggeredDiscoveryFragment staggeredDiscoveryFragment = StaggeredDiscoveryFragment.this;
                staggeredDiscoveryFragment.X3(list, staggeredDiscoveryFragment.V4(W4), W4.clear.booleanValue(), el5Var.f);
                StaggeredDiscoveryFragment.this.U = W4.nextOffset;
                if (W4.clear.booleanValue()) {
                    StaggeredDiscoveryFragment.this.Z.k(el5Var);
                    return;
                } else {
                    StaggeredDiscoveryFragment.this.Z.a(el5Var);
                    return;
                }
            }
            if (W4 == null) {
                str = "page=null";
            } else {
                str = "page.card=null";
            }
            throw new RuntimeException(str);
        }
    }

    /* loaded from: classes4.dex */
    public static class d extends RecyclerView.v {
        @Override // androidx.recyclerview.widget.RecyclerView.v, androidx.recyclerview.widget.RecyclerView.p
        public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            RecyclerView.a0 childViewHolder;
            if (motionEvent.getAction() != 0) {
                return super.c(recyclerView, motionEvent);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            for (int i = 0; i < layoutManager.getChildCount(); i++) {
                View childAt = layoutManager.getChildAt(i);
                if (childAt != null && (childViewHolder = recyclerView.getChildViewHolder(childAt)) != null && (childViewHolder instanceof com.snaptube.mixed_list.view.card.a)) {
                    com.snaptube.mixed_list.view.card.a aVar = (com.snaptube.mixed_list.view.card.a) childViewHolder;
                    Rect rect = new Rect();
                    aVar.itemView.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        aVar.x1();
                    }
                }
            }
            return super.c(recyclerView, motionEvent);
        }

        public d() {
        }
    }

    /* loaded from: classes4.dex */
    public static class e extends RecyclerView.l {
        public final int a;

        public e(int i) {
            this.a = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
            if (((StaggeredGridLayoutManager.c) view.getLayoutParams()).e() == 1) {
                int i = this.a;
                rect.left = i / 2;
                rect.right = i;
            } else {
                int i2 = this.a;
                rect.right = i2 / 2;
                rect.left = i2;
            }
            rect.bottom = this.a;
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.premium.fragment.TabHostFragment.c
    public void L1() {
        if (!ViewCompat.canScrollVertically(w3(), -1) && this.q) {
            q4(true);
            return;
        }
        super.L1();
        q4(true);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        return new ExposureStaggeredLayoutManager(2, 1);
    }

    @Override // o.hm6
    public RecyclerView.a0 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        if (i != 1) {
            if (i != 2) {
                return this.v0.W1(rxFragment, viewGroup, i, gu4Var);
            }
            View inflate = LayoutInflater.from(getContext()).inflate(R.layout.card_load_failed, viewGroup, false);
            ((StaggeredGridLayoutManager.c) inflate.getLayoutParams()).h(true);
            return new u44(rxFragment, inflate, T4());
        }
        View inflate2 = LayoutInflater.from(getContext()).inflate(R.layout.card_progress, viewGroup, false);
        ((StaggeredGridLayoutManager.c) inflate2.getLayoutParams()).h(true);
        return new n56(rxFragment, inflate2, T4());
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public ListPageResponse W4(ListPageResponse listPageResponse) {
        return w5(v5(listPageResponse));
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        super.X3(list, z, z2, i);
        this.f0.g(list, z, z2, i);
        if (i == 0) {
            w3().scrollToPosition(0);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public void d5(boolean z, int i) {
        super.d5(z, i);
        this.f0.h();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public void e5(boolean z, int i) {
        boolean z2;
        el5 f = this.Z.f(i);
        p34 R4 = R4();
        String str = f.a;
        String str2 = f.d;
        int v3 = v3();
        if (f.f == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        R4.d(str, str2, v3, z2, CacheControl.NORMAL).S(new b(f, i)).g(B2(FragmentEvent.DESTROY_VIEW)).W(yh.c()).s0(this.x0, this.V);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void g4(List list, int i) {
        super.g4(list, i);
        StSwipeRefreshLayout x3 = x3();
        if (x3 == null) {
            return;
        }
        x3.setRefreshStateListener(new a(list, i, x3));
    }

    @Override // o.xe3
    public rx.c j2(VideoDetailInfo videoDetailInfo) {
        if (videoDetailInfo == null || TextUtils.isEmpty(videoDetailInfo.n) || !f36.k() || !URLUtil.isNetworkUrl(videoDetailInfo.n)) {
            return null;
        }
        return com.snaptube.videoPlayer.preload.a.r().f(videoDetailInfo);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.v0 = new ax0(getContext(), T4());
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        if (ViewCompat.canScrollVertically(w3(), -1) && this.q && Config.Z4()) {
            super.L1();
            q4(true);
            return true;
        }
        return false;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.Z = new tm1(getContext(), this.S);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f0 = new s00.e().a(o3()).c(R4()).d(this.S).b(this);
        int b2 = jk1.b(getContext(), 8);
        RecyclerView w3 = w3();
        w3.setPadding(0, b2, 0, 0);
        w3.setClipToPadding(false);
        w3.setItemAnimator(null);
        w3.addItemDecoration(new e(b2));
        w3.addOnItemTouchListener(new d());
    }

    @Override // o.xe3
    public void u0(VideoDetailInfo videoDetailInfo) {
        if (videoDetailInfo == null) {
            return;
        }
        com.snaptube.videoPlayer.preload.a.r().e(videoDetailInfo);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int v3() {
        return 10;
    }

    public final ListPageResponse v5(ListPageResponse listPageResponse) {
        List<Card> list = listPageResponse.card;
        if (list != null && !list.isEmpty()) {
            if (listPageResponse.card.get(0).cardId.intValue() != 2011) {
                return listPageResponse;
            }
            ArrayList arrayList = new ArrayList(listPageResponse.card);
            arrayList.remove(0);
            return listPageResponse.newBuilder().card(arrayList).build();
        }
        return listPageResponse;
    }

    public final ListPageResponse w5(ListPageResponse listPageResponse) {
        Uri data;
        List<Card> list = listPageResponse.card;
        if (list != null && !list.isEmpty()) {
            if (listPageResponse.clear.booleanValue()) {
                this.w0.clear();
                return listPageResponse;
            }
            ArrayList arrayList = new ArrayList();
            for (Card card : listPageResponse.card) {
                Intent b2 = dq3.b(card.action);
                if (b2 != null && (data = b2.getData()) != null) {
                    String queryParameter = data.getQueryParameter("url");
                    if (!TextUtils.isEmpty(queryParameter) && this.w0.add(Integer.valueOf(queryParameter.hashCode()))) {
                        arrayList.add(card);
                    }
                }
            }
            if (listPageResponse.card.size() == arrayList.size()) {
                return listPageResponse;
            }
            return listPageResponse.newBuilder().card(arrayList).build();
        }
        return listPageResponse;
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        return card.cardId.intValue();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
