package com.snaptube.premium.fragment.youtube;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.ads.b;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.GeneralNotificationPermissionDialog;
import com.snaptube.premium.youtube.comment.RecommendsRepository;
import com.snaptube.premium.youtube.comment.YouTubeCommentViewHolder;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import o.ax0;
import o.b89;
import o.bl1;
import o.d14;
import o.ee1;
import o.fb1;
import o.g93;
import o.gu4;
import o.hm6;
import o.ih3;
import o.kq4;
import o.p34;
import o.ph1;
import o.q18;
import o.qr7;
import o.rd5;
import o.ri0;
import o.ru0;
import o.tv0;
import o.uv0;
import o.v7;
import o.vc3;
import o.vm8;
import o.vv7;
import o.w3;
import o.wu4;
import o.x7;
import o.xe3;
import o.xv0;
import o.y69;
/* loaded from: classes4.dex */
public class YtbWaterFallCommentsFragment extends BaseSnaptubeFragment implements hm6, y69.d, xe3 {
    public qr7 A0;
    public int B0;
    public xe3 C0;
    @Inject
    ih3 D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public uv0 I0;
    public k J0;
    public com.snaptube.premium.youtube.comment.a Z;
    public RecommendsRepository f0;
    public ax0 v0;
    public String w0;
    public View y0;
    public com.snaptube.premium.fragment.youtube.a z0;
    public final List x0 = new ArrayList();
    public boolean H0 = false;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GeneralNotificationPermissionDialog.I2(R.string.notification_guide_detailview).G2(YtbWaterFallCommentsFragment.this.getFragmentManager());
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YtbWaterFallCommentsFragment.this.y0.performClick();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!ru0.c(YtbWaterFallCommentsFragment.this.x0)) {
                xv0.a();
                YtbWaterFallCommentsFragment.this.I0.y(new tv0((Card) YtbWaterFallCommentsFragment.this.x0.get(0), YtbWaterFallCommentsFragment.this.H5()));
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d implements RecommendsRepository.c {
        public d() {
        }

        @Override // com.snaptube.premium.youtube.comment.RecommendsRepository.c
        public void a() {
            YtbWaterFallCommentsFragment.this.d6();
        }

        @Override // com.snaptube.premium.youtube.comment.RecommendsRepository.c
        public void b() {
            YtbWaterFallCommentsFragment.this.d6();
        }

        @Override // com.snaptube.premium.youtube.comment.RecommendsRepository.c
        public void c() {
            YtbWaterFallCommentsFragment.this.d6();
        }
    }

    /* loaded from: classes4.dex */
    public class e implements rd5 {
        public e() {
        }

        @Override // o.rd5
        /* renamed from: a */
        public void onChanged(List list) {
            if (!ru0.c(list)) {
                YtbWaterFallCommentsFragment.this.b6(list);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class f implements w3 {
        public f() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            com.snaptube.premium.youtube.comment.a aVar;
            if (dVar != null) {
                Object obj = dVar.d;
                if ((obj instanceof Card) && dVar.b == 1 && dVar.a == 1074) {
                    Card card = (Card) obj;
                    if (YtbWaterFallCommentsFragment.this.B0 == 0) {
                        if (TextUtils.isEmpty(YtbWaterFallCommentsFragment.this.U) && YtbWaterFallCommentsFragment.this.o3().t() != null) {
                            YtbWaterFallCommentsFragment.this.o3().l(card);
                        }
                    } else if (!ru0.c(YtbWaterFallCommentsFragment.this.x0) && (aVar = YtbWaterFallCommentsFragment.this.Z) != null && aVar.W() != null) {
                        YtbWaterFallCommentsFragment.this.x0.add(1, card);
                        YtbWaterFallCommentsFragment ytbWaterFallCommentsFragment = YtbWaterFallCommentsFragment.this;
                        ytbWaterFallCommentsFragment.b6((List) ytbWaterFallCommentsFragment.Z.W().f());
                    }
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class g implements w3 {
        public g() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    /* loaded from: classes4.dex */
    public class h implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ Card b;
        public final /* synthetic */ Intent c;

        public h(Context context, Card card, Intent intent) {
            this.a = context;
            this.b = card;
            this.c = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            YtbWaterFallCommentsFragment.super.g0(this.a, this.b, this.c);
        }
    }

    /* loaded from: classes4.dex */
    public interface i {
        void J(YtbWaterFallCommentsFragment ytbWaterFallCommentsFragment);
    }

    /* loaded from: classes4.dex */
    public class j extends wu4 {

        /* loaded from: classes4.dex */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RecommendsRepository recommendsRepository = YtbWaterFallCommentsFragment.this.f0;
                if (recommendsRepository != null) {
                    recommendsRepository.o();
                }
            }
        }

        @Override // o.wu4, o.xc3
        public void m(Card card) {
        }

        @Override // o.xc3
        public void s(int i, View view) {
            view.setOnClickListener(new a());
        }

        public j(RxFragment rxFragment, View view, vc3 vc3Var) {
            super(rxFragment, view, vc3Var);
        }
    }

    /* loaded from: classes4.dex */
    public static class k extends RecyclerView.q {
        public WeakReference a;

        public k(YtbWaterFallCommentsFragment ytbWaterFallCommentsFragment) {
            this.a = new WeakReference(ytbWaterFallCommentsFragment);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            YtbWaterFallCommentsFragment ytbWaterFallCommentsFragment = (YtbWaterFallCommentsFragment) this.a.get();
            if (ytbWaterFallCommentsFragment != null && i == 0) {
                if (ytbWaterFallCommentsFragment.K5()) {
                    ytbWaterFallCommentsFragment.Y5();
                } else {
                    ytbWaterFallCommentsFragment.J5();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            YtbWaterFallCommentsFragment ytbWaterFallCommentsFragment = (YtbWaterFallCommentsFragment) this.a.get();
            if (ytbWaterFallCommentsFragment == null) {
                return;
            }
            if (!ytbWaterFallCommentsFragment.T5()) {
                ytbWaterFallCommentsFragment.H0 = false;
            }
            if (ytbWaterFallCommentsFragment.X5()) {
                xv0.h();
                ytbWaterFallCommentsFragment.H0 = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Intent H5() {
        Intent intent = new Intent("phoenix.intent.action.comment.show_input");
        intent.putExtra("intent_type", 1);
        intent.putExtra("intent_show_name", false);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J5() {
        com.snaptube.premium.fragment.youtube.a aVar = this.z0;
        if (aVar != null) {
            aVar.p();
        }
    }

    private int M5(int i2) {
        if (ri0.G(i2)) {
            return R.layout.card_ad_unit;
        }
        if (i2 != 1004) {
            if (i2 != 1023) {
                if (i2 != 1178) {
                    if (i2 != 1183) {
                        if (i2 != 1203 && i2 != 1206) {
                            if (i2 != 2015) {
                                if (i2 != 1193) {
                                    if (i2 != 1194) {
                                        return vm8.a(i2);
                                    }
                                    return R.layout.ytb_card_comment_item;
                                }
                                return R.layout.ytb_card_comment_header;
                            }
                            return R.layout.card_snaplist_horizontal_play;
                        }
                        return R.layout.watch_recommend_card_playlist_big;
                    }
                    return R.layout.card_watch_header_ytb;
                }
                return R.layout.youtube_watch_recommend_big_cover_video;
            }
            return R.layout.card_youtube_video_header_auto_play;
        }
        return R.layout.card_video_details;
    }

    private void a6() {
        qr7 qr7Var = this.A0;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.A0.unsubscribe();
        }
    }

    private void c6() {
        AdsPos adsPos = AdsPos.NATIVE_YOUTUBE_DETAILS_BANNER;
        b.d Z = PhoenixApplication.B().x().Z(adsPos.pos());
        if (this.Z != null) {
            int L5 = L5();
            if (L5 != -1) {
                v7.i(o3(), adsPos.pos(), Z, -1, false, 0, L5);
            } else {
                v7.h(o3(), adsPos.pos(), Z, -1, false);
            }
        }
        s4(o3(), v7.a, 3);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean C4() {
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.ytb_fragment_waterfull_comments;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void F4() {
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        super.I2(view);
        V5(32);
        R5(view);
        ((i) fb1.a(getActivity())).J(this);
        Z5();
        if (w3() != null) {
            w3().addOnScrollListener(O5());
        }
        W5();
        if (!TextUtils.isEmpty(this.w0)) {
            J4();
        }
        I5();
        p4(false);
    }

    public final void I5() {
        boolean z;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("phoenix.intent.extra.CHECK_PUSH_PERMISSION");
        } else {
            z = false;
        }
        if (!z) {
            return;
        }
        boolean X6 = Config.X6();
        long t0 = Config.t0();
        if (X6 && t0 + TimeUnit.DAYS.toMillis(14L) < System.currentTimeMillis()) {
            Config.K5(System.currentTimeMillis());
            q18.a.postDelayed(new a(), 1000L);
        }
    }

    public final boolean K5() {
        if (vv7.U(getActivity()) && !isDetached() && !isStateSaved() && this.D0.d() && this.x0.size() > 0 && T5() && !vm8.e(this.x0)) {
            return true;
        }
        return false;
    }

    public final int L5() {
        List t;
        gu4 o3 = o3();
        if (o3 != null && (t = o3.t()) != null && !t.isEmpty()) {
            for (int i2 = 0; i2 < t.size(); i2++) {
                Card card = (Card) t.get(i2);
                if (card != null && card.cardId.intValue() == 1) {
                    return i2;
                }
            }
            return -1;
        }
        return -1;
    }

    public final int N5() {
        return (o3().getItemCount() - this.x0.size()) - 1;
    }

    public final k O5() {
        if (this.J0 == null) {
            this.J0 = new k(this);
        }
        return this.J0;
    }

    public final int P5() {
        return Math.min(N5() + 2, o3().getItemCount() - 1);
    }

    public ax0 Q5() {
        if (this.v0 == null) {
            this.v0 = new vm8(getContext(), this);
        }
        return this.v0;
    }

    public final void R5(View view) {
        View findViewById = view.findViewById(R.id.layout_bottom_input);
        this.y0 = findViewById;
        findViewById.setBackgroundResource(R.color.background_block_normal_color);
        this.y0.findViewById(R.id.divider).setVisibility(0);
        EditText editText = (EditText) this.y0.findViewById(R.id.et_input_message);
        editText.setKeyListener(null);
        editText.setOnClickListener(new b());
        this.y0.setOnClickListener(new c());
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i2) {
        int v3;
        if (TextUtils.isEmpty(this.w0)) {
            return vm8.d();
        }
        boolean isEmpty = TextUtils.isEmpty(this.U);
        this.G0 = isEmpty;
        if (isEmpty) {
            this.U = this.w0;
        }
        p34 R4 = R4();
        String str = this.U;
        if (this.G0) {
            v3 = 0;
        } else {
            v3 = v3();
        }
        return R4.d("/youtube/comment", str, v3, true, CacheControl.NORMAL);
    }

    public final boolean S5(Context context, Card card, Intent intent) {
        String path;
        FragmentActivity activity = getActivity();
        if (intent != null && (activity instanceof g93)) {
            String action = intent.getAction();
            if (intent.getData() == null) {
                path = "";
            } else {
                path = intent.getData().getPath();
            }
            if ("android.intent.action.VIEW".equals(action) && "/watch".equals(path)) {
                return ((g93) activity).D(new h(context, card, intent));
            }
        }
        return false;
    }

    public final boolean T5() {
        if (w3() == null || w3().getLayoutManager() == null || N5() > d14.c(w3().getLayoutManager())) {
            return false;
        }
        return true;
    }

    public final void U5(String str) {
        this.U = null;
        this.w0 = str;
        this.E0 = true;
        this.G0 = true;
        this.x0.clear();
    }

    public final void V5(int i2) {
        if (getActivity() != null && getActivity().getWindow() != null) {
            getActivity().getWindow().setSoftInputMode(i2);
        }
    }

    @Override // o.hm6
    public RecyclerView.a0 W1(RxFragment rxFragment, ViewGroup viewGroup, int i2, gu4 gu4Var) {
        wu4 kq4Var;
        wu4 wu4Var;
        int M5 = M5(i2);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(M5, viewGroup, false);
        ee1.f(inflate, M5);
        if (ri0.G(i2)) {
            wu4Var = new x7(this, inflate, this);
        } else if (i2 == 1023) {
            wu4Var = new bl1(this, inflate, this);
        } else {
            if (i2 == 1178) {
                kq4Var = new b89(rxFragment, inflate, this);
            } else if (i2 == 1192) {
                kq4Var = new j(rxFragment, inflate, this);
            } else if (i2 == 1193) {
                kq4Var = new y69(rxFragment, inflate, this, this);
            } else if (i2 == 1194) {
                kq4Var = new YouTubeCommentViewHolder(rxFragment, inflate, this);
            } else if (i2 != 1203 && i2 != 1206) {
                wu4Var = null;
            } else {
                kq4Var = new kq4(rxFragment, inflate, this.v);
            }
            wu4Var = kq4Var;
        }
        if (wu4Var != null) {
            wu4Var.s(i2, inflate);
            return wu4Var;
        }
        return Q5().W1(this, viewGroup, i2, gu4Var);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public ListPageResponse W4(ListPageResponse listPageResponse) {
        if (listPageResponse != null) {
            this.w0 = listPageResponse.nextOffset;
        }
        return super.W4(listPageResponse);
    }

    public final void W5() {
        a6();
        this.A0 = RxBus.d().c(1074).g(RxBus.f).s0(new f(), new g());
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i2) {
        boolean z3;
        boolean z4 = true;
        if (!vm8.e(list) && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        super.X3(list, z, z3, i2);
        if (!ru0.c(list)) {
            if (this.G0 && !T5() && !vm8.e(list)) {
                RxBus.d().f(1076);
            }
            if (!vm8.e(list)) {
                this.G0 = false;
            } else {
                o3().r(false, (w3() == null || !w3().isComputingLayout()) ? false : false);
            }
            this.x0.addAll(list);
        }
        this.E0 = z;
        if (this.F0 && w3() != null) {
            w3().scrollToPosition(P5());
            this.F0 = false;
        }
    }

    public final boolean X5() {
        if (vv7.U(getActivity()) && !isDetached() && !isStateSaved() && this.x0.size() > 0 && T5() && !this.H0) {
            return true;
        }
        return false;
    }

    public final void Y5() {
        if (this.z0 == null) {
            com.snaptube.premium.fragment.youtube.a aVar = new com.snaptube.premium.fragment.youtube.a(getContext(), (Card) this.x0.get(0), null, 1, false);
            this.z0 = aVar;
            aVar.q(this.y0);
        }
        com.snaptube.premium.fragment.youtube.a aVar2 = this.z0;
        if (aVar2 != null) {
            aVar2.x();
        }
    }

    public final void Z5() {
        com.snaptube.premium.youtube.comment.a aVar = (com.snaptube.premium.youtube.comment.a) new n(getActivity()).a(com.snaptube.premium.youtube.comment.a.class);
        this.Z = aVar;
        this.f0 = aVar.X();
        this.Z.N(R4(), new d());
        this.Z.W().i(this, new e());
    }

    public final void b6(List list) {
        ArrayList arrayList;
        boolean z;
        if (list == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(list);
        }
        if (!ru0.c(this.x0)) {
            arrayList.addAll(this.x0);
        }
        o3().q(arrayList);
        if (!vm8.e(this.x0)) {
            o3().G();
        } else {
            gu4 o3 = o3();
            if (w3() != null && w3().isComputingLayout()) {
                z = true;
            } else {
                z = false;
            }
            o3.r(false, z);
        }
        c6();
        e6();
    }

    public final void d6() {
        Card T = this.Z.T();
        Card i0 = this.Z.i0();
        if (i0 == null) {
            o3().z(T);
        } else {
            o3().M(T, i0);
        }
    }

    public final void e6() {
        ArrayList arrayList = new ArrayList();
        AdsPos adsPos = AdsPos.NATIVE_YOUTUBE_DETAILS_TOP_BANNER;
        arrayList.add(v7.o(adsPos.pos(), adsPos.pos(), 34, -1));
        Y2(arrayList, false);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        int intValue;
        if (card != null && 2 == card.cardId.intValue()) {
            RecommendsRepository recommendsRepository = this.f0;
            if (recommendsRepository != null) {
                recommendsRepository.o();
            }
            return true;
        }
        if (card == null) {
            intValue = -1;
        } else {
            intValue = card.cardId.intValue();
        }
        if (intValue == 1178 || intValue == 1206) {
            intent.putExtra("phoenix.intent.extra.CHECK_PUSH_PERMISSION", true);
        }
        if (S5(context, card, intent)) {
            return true;
        }
        return super.g0(context, card, intent);
    }

    @Override // o.y69.d
    public void i0(String str) {
        if (this.w == null) {
            return;
        }
        xv0.g();
        this.w.A(this.x0);
        U5(str);
        this.F0 = true;
        J4();
    }

    @Override // o.y69.d
    public void i1(int i2) {
        this.B0 = i2;
    }

    @Override // o.xe3
    public rx.c j2(VideoDetailInfo videoDetailInfo) {
        return this.C0.j2(videoDetailInfo);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.C0 = ph1.a;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.w0 = arguments.getString("comment_next_offset");
        }
        l5(this);
        this.I0 = uv0.s(this);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        a6();
        RecommendsRepository recommendsRepository = this.f0;
        if (recommendsRepository != null) {
            recommendsRepository.q();
        }
        super.onDestroy();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        V5(48);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        J5();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (K5()) {
            Y5();
        }
    }

    @Override // o.xe3
    public void u0(VideoDetailInfo videoDetailInfo) {
        this.C0.u0(videoDetailInfo);
    }

    @Override // o.hm6
    public int x0(int i2, Card card) {
        return card.cardId.intValue();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
