package com.snaptube.premium.fragment.youtube;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.List;
import o.ax0;
import o.ed;
import o.ee1;
import o.ei0;
import o.gu4;
import o.hm6;
import o.p34;
import o.qr7;
import o.ru0;
import o.vm8;
import o.w3;
import o.wu4;
import o.xv0;
import o.y69;
/* loaded from: classes4.dex */
public class YtbCommentsFragment extends BaseSnaptubeFragment implements hm6, y69.d {
    public int Z;
    public ax0 f0;
    public qr7 v0;
    public boolean w0 = true;
    public boolean x0 = false;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            if (dVar != null) {
                Object obj = dVar.d;
                if ((obj instanceof Card) && dVar.b == 1 && dVar.a == 1074) {
                    Card card = (Card) obj;
                    if (YtbCommentsFragment.this.Z == 0) {
                        if (TextUtils.isEmpty(YtbCommentsFragment.this.U) && YtbCommentsFragment.this.o3().t() != null) {
                            YtbCommentsFragment.this.o3().l(card);
                            return;
                        }
                        return;
                    }
                    YtbCommentsFragment.this.o3().k(2, card);
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    private int u5(int i) {
        if (i != 1193) {
            if (i != 1197) {
                return vm8.a(i);
            }
            return R.layout.dialog_ytb_replies_input;
        }
        return R.layout.ytb_card_comment_header;
    }

    private void y5() {
        z5();
        this.v0 = RxBus.d().c(1074).g(RxBus.f).s0(new a(), new b());
    }

    private void z5() {
        qr7 qr7Var = this.v0;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.v0.unsubscribe();
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.ytb_fragment_recycler;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        super.I2(view);
        y5();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        int v3;
        if (TextUtils.isEmpty(this.U)) {
            return vm8.d();
        }
        p34 R4 = R4();
        String m = m();
        String str = this.U;
        if (this.w0) {
            v3 = 0;
        } else {
            v3 = v3();
        }
        return R4.d(m, str, v3, true, CacheControl.NORMAL);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        if (this.w0 && !vm8.e(list)) {
            ArrayList arrayList = new ArrayList(list);
            arrayList.add(1, ei0.x().w(1197).k());
            super.X3(arrayList, z, z2, i);
        } else {
            super.X3(list, z, z2, i);
        }
        this.w0 = false;
        if (this.x0) {
            w3().scrollToPosition(0);
            this.x0 = false;
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void c4(boolean z) {
        super.c4(z);
        D4();
    }

    @Override // o.y69.d
    public void i0(String str) {
        xv0.g();
        this.U = str;
        o3().q(new ArrayList());
        this.w0 = true;
        this.x0 = true;
        J4();
    }

    @Override // o.y69.d
    public void i1(int i) {
        this.Z = i;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.U = getArguments().getString("next_offset");
        }
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        w3().setVerticalScrollBarEnabled(false);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int s3() {
        return R.layout.video_detail_no_data_tips_view;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int u3() {
        return R.layout.no_network_tips_view;
    }

    public final Card v5() {
        if (ru0.c(o3().t())) {
            return null;
        }
        return (Card) o3().t().get(0);
    }

    public ax0 w5() {
        if (this.f0 == null) {
            this.f0 = new vm8(getContext(), this);
        }
        return this.f0;
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        return card.cardId.intValue();
    }

    @Override // o.hm6
    /* renamed from: x5 */
    public wu4 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        wu4 wu4Var;
        int u5 = u5(i);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(u5, viewGroup, false);
        ee1.f(inflate, u5);
        if (i == 1197) {
            wu4Var = new ed(this, inflate, this, v5());
        } else if (i == 1193) {
            wu4Var = new y69(rxFragment, inflate, this, this);
        } else {
            wu4Var = null;
        }
        if (wu4Var != null) {
            wu4Var.s(i, inflate);
            return wu4Var;
        }
        return w5().W1(this, viewGroup, i, gu4Var);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
