package com.snaptube.mixed_list.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.mixed_list.data.CacheControl;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.Collections;
import java.util.List;
import o.ax0;
import o.gu4;
import o.hf3;
import o.hm6;
import o.nr7;
import o.p34;
import o.pu2;
import o.q18;
import o.sx4;
import o.vc3;
import o.w3;
import o.yc3;
import o.yh;
import o.yv6;
import o.zx4;
import rx.c;
/* loaded from: classes3.dex */
public class MultiSelectFragment extends NetworkMixedListFragment implements hm6, yv6, yc3 {
    public zx4 W;
    public int X;
    public int Y;
    public hm6 Z;
    public String f0;
    public String v0;
    public String w0;

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(List list) {
            MultiSelectFragment multiSelectFragment = MultiSelectFragment.this;
            multiSelectFragment.X3(list, !TextUtils.isEmpty(multiSelectFragment.U), false, 1);
            MultiSelectFragment.this.W.g();
            MultiSelectFragment.this.W.W();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements pu2 {
        public b() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(Card card) {
            boolean z;
            if (card.action != null) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements pu2 {
        public c() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(ListPageResponse listPageResponse) {
            MultiSelectFragment.this.U = listPageResponse.nextOffset;
            List<Card> list = listPageResponse.card;
            if (list == null) {
                list = Collections.emptyList();
            }
            return rx.c.I(list);
        }
    }

    /* loaded from: classes3.dex */
    public class d implements c.a {
        public final /* synthetic */ p34 a;
        public final /* synthetic */ String b;
        public final /* synthetic */ int c;
        public final /* synthetic */ CacheControl d;

        /* loaded from: classes3.dex */
        public class a implements w3 {
            public final /* synthetic */ nr7 a;

            public a(nr7 nr7Var) {
                this.a = nr7Var;
            }

            @Override // o.w3
            /* renamed from: a */
            public void call(ListPageResponse listPageResponse) {
                if (this.a.isUnsubscribed()) {
                    return;
                }
                if (TextUtils.isEmpty(listPageResponse.nextOffset)) {
                    this.a.onCompleted();
                    return;
                }
                nr7 nr7Var = this.a;
                d dVar = d.this;
                nr7Var.onNext(dVar.a.d(dVar.b, listPageResponse.nextOffset, dVar.c, false, CacheControl.NORMAL).w(d.this.b(this.a)));
            }
        }

        public d(p34 p34Var, String str, int i, CacheControl cacheControl) {
            this.a = p34Var;
            this.b = str;
            this.c = i;
            this.d = cacheControl;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(nr7 nr7Var) {
            if (nr7Var.isUnsubscribed()) {
                return;
            }
            nr7Var.onNext(this.a.d(this.b, null, this.c, false, this.d).w(b(nr7Var)));
        }

        public w3 b(nr7 nr7Var) {
            return new a(nr7Var);
        }
    }

    @Override // o.yc3
    public boolean D0(Card card) {
        if (card != null && this.W.w(card.action)) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return this.W.s();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.yv6
    public void T0() {
        this.W.K();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        RecyclerView.LayoutManager U3 = super.U3(context);
        if (U3 instanceof hf3) {
            ((hf3) U3).f(true);
        }
        return U3;
    }

    @Override // o.hm6
    public RecyclerView.a0 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        return this.W.G(rxFragment, viewGroup, i, gu4Var);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void a4(View view, boolean z) {
        super.a4(view, z);
        this.W.J(view, z);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public void d5(boolean z, int i) {
        CacheControl cacheControl;
        if (this.W.x()) {
            super.d5(z, i);
            return;
        }
        d4();
        p34 p34Var = this.N;
        String str = this.S;
        int v3 = v3();
        if (z) {
            cacheControl = CacheControl.NORMAL;
        } else {
            cacheControl = CacheControl.NO_CACHE;
        }
        l5(p34Var, str, v3, cacheControl).C(new b()).A0(this.W.n() + v3()).W(yh.c()).O0().g(B2(FragmentEvent.DESTROY_VIEW)).s0(new a(), this.V);
    }

    public final rx.c l5(p34 p34Var, String str, int i, CacheControl cacheControl) {
        return rx.c.i(rx.c.m(new d(p34Var, str, i, cacheControl))).k(new c()).x0(q18.c);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.Z = new ax0(context, (vc3) context);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.X = arguments.getInt("batch_select_size");
            this.Y = arguments.getInt("list_size");
            this.v0 = arguments.getString(BaseYoutubeDataAdapter.YTB_PLAYLIST);
            this.f0 = arguments.getString(IntentUtil.POS);
            this.w0 = arguments.getString("action_type");
        }
        zx4 a2 = sx4.a(this.w0, this, this.S, this, this.Q, this.O, this.X, this.Y);
        this.W = a2;
        a2.Q(this.f0);
        this.W.P(this.v0);
        this.W.U(this.Z);
        this.W.E(bundle);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.W.N(o3());
        return this.W.F(onCreateView);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.W.I();
        super.onDestroyView();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int v3() {
        return 10;
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        return this.W.r(i, card);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
