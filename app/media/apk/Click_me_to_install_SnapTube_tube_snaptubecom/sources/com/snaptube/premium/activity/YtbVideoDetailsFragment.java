package com.snaptube.premium.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.reflect.TypeToken;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.dataadapter.model.CaptionTrack;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.player_guide.view.BaseSnaptubeFragment;
import com.snaptube.premium.Caption;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.YtbVideoDetailsFragment;
import com.snaptube.premium.ads.b;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.comment.CommentDealController;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.youtube.b;
import com.snaptube.premium.youtube.comment.RecommendsRepository;
import com.snaptube.premium.youtube.comment.YouTubeCommentViewHolder;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import o.a83;
import o.aa;
import o.ax0;
import o.b89;
import o.bl1;
import o.bo6;
import o.c10;
import o.d03;
import o.dl1;
import o.ee1;
import o.ei0;
import o.f90;
import o.fb1;
import o.gu4;
import o.hd9;
import o.he3;
import o.hm6;
import o.ih3;
import o.lh3;
import o.nf3;
import o.nh3;
import o.p34;
import o.qx8;
import o.rd5;
import o.ri0;
import o.ru0;
import o.rz3;
import o.v7;
import o.vc3;
import o.vm8;
import o.vv7;
import o.w3;
import o.wu4;
import o.wv0;
import o.x7;
import o.xd7;
import o.xv0;
import o.y69;
import o.yd7;
import o.zc3;
import o.zd3;
/* loaded from: classes3.dex */
public class YtbVideoDetailsFragment extends BaseSnaptubeFragment implements hm6, a83, y69.d {
    public ax0 A0;
    public nh3 B0;
    public com.snaptube.premium.youtube.comment.a C0;
    public lh3 D0;
    public Fragment E0;
    public Handler F0;
    public b.C0449b H0;
    public xd7 I0;
    public String J0;
    public String K0;
    public com.snaptube.premium.youtube.comment.a L0;
    public RecommendsRepository M0;
    public CommentDealController N0;
    public boolean Q0;
    public List f0;
    public List v0;
    public String w0;
    @Inject
    zc3 x0;
    @Inject
    dl1 y0;
    @Inject
    ih3 z0;
    public qx8 Z = null;
    public boolean G0 = true;
    public boolean O0 = false;
    public boolean P0 = true;
    public aa R0 = new c();

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            int i = dVar.a;
            if (i == 1013 || i == 1014) {
                YtbVideoDetailsFragment.this.y0.u();
                if (YtbVideoDetailsFragment.this.B0 != null) {
                    YtbVideoDetailsFragment.this.B0.X();
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements RecommendsRepository.c {
        public b() {
        }

        @Override // com.snaptube.premium.youtube.comment.RecommendsRepository.c
        public void a() {
            YtbVideoDetailsFragment.this.R5();
        }

        @Override // com.snaptube.premium.youtube.comment.RecommendsRepository.c
        public void b() {
            YtbVideoDetailsFragment.this.R5();
        }

        @Override // com.snaptube.premium.youtube.comment.RecommendsRepository.c
        public void c() {
            YtbVideoDetailsFragment.this.R5();
        }
    }

    /* loaded from: classes3.dex */
    public class c extends c10 {
        public c() {
        }

        @Override // o.c10, o.aa
        public void onAdError(String str, Throwable th) {
        }
    }

    /* loaded from: classes3.dex */
    public class d extends wu4 {
        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g0(View view) {
            RecommendsRepository recommendsRepository = YtbVideoDetailsFragment.this.M0;
            if (recommendsRepository != null) {
                recommendsRepository.o();
            }
        }

        @Override // o.wu4, o.xc3
        public void m(Card card) {
        }

        @Override // o.xc3
        public void s(int i, View view) {
            view.setOnClickListener(new View.OnClickListener() { // from class: o.fd9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    YtbVideoDetailsFragment.d.this.g0(view2);
                }
            });
        }

        public d(RxFragment rxFragment, View view, vc3 vc3Var) {
            super(rxFragment, view, vc3Var);
        }
    }

    private void H5(String str) {
        this.U = null;
        this.w0 = str;
        this.Q0 = true;
        this.N0.d.clear();
    }

    private void I5(List list, boolean z, boolean z2, int i) {
        boolean z3;
        boolean z4 = true;
        if (!vm8.e(list) && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        super.X3(list, z, z3, 1);
        if (!ru0.c(list)) {
            if (!vm8.e(list)) {
                this.Q0 = false;
            } else {
                o3().r(false, (w3() == null || !w3().isComputingLayout()) ? false : false);
            }
            this.N0.d.addAll(list);
        }
    }

    private void M5() {
        xd7 xd7Var = this.I0;
        if (xd7Var == null) {
            this.I0 = yd7.b(D2(R.id.skeleton_view_place_holder), R.layout.layout_skeleton_video_details);
        } else {
            xd7Var.a();
        }
    }

    private void N5() {
        com.snaptube.premium.youtube.comment.a aVar = (com.snaptube.premium.youtube.comment.a) new n(getActivity()).a(com.snaptube.premium.youtube.comment.a.class);
        this.L0 = aVar;
        this.M0 = aVar.X();
        this.L0.N(R4(), new b());
        this.L0.W().i(getViewLifecycleOwner(), new rd5() { // from class: o.dd9
            @Override // o.rd5
            public final void onChanged(Object obj) {
                YtbVideoDetailsFragment.this.G5((List) obj);
            }
        });
    }

    private void O5() {
    }

    private void Q5() {
        AdsPos adsPos = AdsPos.NATIVE_YOUTUBE_DETAILS_BANNER;
        b.d Z = PhoenixApplication.B().x().Z(adsPos.pos());
        if (this.L0 != null) {
            int x5 = x5();
            if (x5 != -1) {
                v7.i(o3(), adsPos.pos(), Z, -1, false, 0, x5);
            } else {
                v7.h(o3(), adsPos.pos(), Z, -1, false);
            }
        }
        s4(o3(), v7.a, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R5() {
        Card T = this.L0.T();
        Card i0 = this.L0.i0();
        if (i0 == null) {
            o3().z(T);
        } else {
            o3().M(T, i0);
        }
    }

    private void S5() {
        ArrayList arrayList = new ArrayList();
        AdsPos adsPos = AdsPos.NATIVE_YOUTUBE_DETAILS_TOP_BANNER;
        arrayList.add(v7.o(adsPos.pos(), adsPos.pos(), 34, -1));
        this.w.o(1, arrayList, false);
    }

    private void t4() {
        RxBus.d().c(1013, 1014, 1076, 1111).g(A2()).g(RxBus.f).s0(new a(), new f90());
    }

    private int x5() {
        List t;
        gu4 o3 = o3();
        if (o3 != null && (t = o3.t()) != null && !t.isEmpty()) {
            for (int i = 0; i < t.size(); i++) {
                Card card = (Card) t.get(i);
                if (card != null && card.cardId.intValue() == 1) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    private int y5(int i) {
        if (ri0.G(i)) {
            return R.layout.card_ad_unit;
        }
        if (i != 1004) {
            if (i != 1023) {
                if (i != 1178) {
                    if (i != 1183) {
                        if (i != 1203 && i != 1206) {
                            if (i != 2015) {
                                if (i != 1193) {
                                    if (i != 1194) {
                                        return vm8.a(i);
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

    public Fragment A5() {
        return this.E0;
    }

    public final void B5() {
        this.F0.post(new Runnable() { // from class: o.cd9
            @Override // java.lang.Runnable
            public final void run() {
                YtbVideoDetailsFragment.this.F5();
            }
        });
    }

    public qx8 C5() {
        return this.Z;
    }

    public final void D5(Card card) {
        RxBus.d().i(new RxBus.d(1263, card));
        if (this.D0 != null) {
            VideoDetailInfo videoDetailInfo = new VideoDetailInfo();
            videoDetailInfo.l = ri0.B(card);
            this.D0.N(videoDetailInfo);
            this.H0.y(this.D0.l0(), card);
        }
    }

    public final void E5(List list) {
        if (ru0.c(list)) {
            return;
        }
        int size = list.size();
        this.v0 = new ArrayList();
        this.f0 = new ArrayList(size);
        int i = -1;
        while (size > 0 && i < 0) {
            Card card = (Card) list.get(0);
            if (1183 == card.cardId.intValue()) {
                D5(card);
                this.w0 = ri0.h(card, 20061);
                this.f0.add(card);
                K5(card);
                i = 1;
            }
        }
        if (i < size) {
            this.v0 = list.subList(i, size);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.ytb_fragment_video_detail;
    }

    public final /* synthetic */ void F5() {
        this.G0 = false;
        Card k = ei0.x().w(1183).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, this.J0).k();
        ArrayList arrayList = new ArrayList();
        arrayList.add(k);
        lh3 lh3Var = this.D0;
        if (lh3Var != null) {
            this.H0.y(lh3Var.l0(), k);
        }
        super.X3(arrayList, true, true, 0);
        c4(true);
    }

    public final /* synthetic */ void G5(List list) {
        if (ru0.c(list)) {
            return;
        }
        this.v0 = list;
        if (w3() == null) {
            return;
        }
        if (w3().isComputingLayout()) {
            w3().post(new Runnable() { // from class: o.ed9
                @Override // java.lang.Runnable
                public final void run() {
                    YtbVideoDetailsFragment.this.P5();
                }
            });
        } else {
            P5();
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        super.I2(view);
        if (w3() != null) {
            boolean isComputingLayout = w3().isComputingLayout();
            try {
                o3().r(false, isComputingLayout);
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging("RecycleViewIllegalStateException", new IllegalStateException("recyclerview:" + w3() + ", computingLayout:" + isComputingLayout, e));
            }
        }
        this.x0.i(this.R0);
        this.N0.N(view);
    }

    @Override // o.hm6
    /* renamed from: J5 */
    public wu4 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        wu4 hd9Var;
        int y5 = y5(i);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(y5, viewGroup, false);
        ee1.f(inflate, y5);
        if (i == 1183) {
            qx8 qx8Var = new qx8(this, inflate, this);
            this.Z = qx8Var;
            qx8Var.s(i, inflate);
            return this.Z;
        }
        if (i == 1178) {
            hd9Var = new b89(rxFragment, inflate, this);
        } else if (i == 1193) {
            hd9Var = new y69(rxFragment, inflate, this, this);
        } else if (i == 1194) {
            hd9Var = new YouTubeCommentViewHolder(rxFragment, inflate, this);
        } else if (i == 1192) {
            hd9Var = new d(rxFragment, inflate, this);
        } else if (i == 1198) {
            hd9Var = new wv0(rxFragment, inflate, this.v);
        } else if (ri0.G(i)) {
            hd9Var = new x7(this, inflate, this);
        } else if (i == 1023) {
            hd9Var = new bl1(this, inflate, this);
        } else if (i != 1203 && i != 1206) {
            hd9Var = null;
        } else {
            hd9Var = new hd9(rxFragment, inflate, this.v);
        }
        if (hd9Var != null) {
            hd9Var.s(i, inflate);
            return hd9Var;
        }
        return this.A0.W1(this, viewGroup, i, gu4Var);
    }

    public final void K5(Card card) {
        if (card == null) {
            return;
        }
        try {
            String h = ri0.h(card, 20073);
            if (TextUtils.isEmpty(h)) {
                return;
            }
            List w5 = w5((List) d03.c(h, new TypeToken<List<CaptionTrack>>() { // from class: com.snaptube.premium.activity.YtbVideoDetailsFragment.2
            }.getType()));
            if (!ru0.c(w5)) {
                String a2 = rz3.a();
                if (!TextUtils.isEmpty(a2) && a2.contains("-")) {
                    a2 = a2.split("-")[0].trim();
                }
                RxBus.d().i(new RxBus.d(1079, w5, a2));
                return;
            }
            RxBus.d().i(new RxBus.d(1079, (Object) null, ""));
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    public void L5(String str, String str2) {
        Bundle arguments;
        if (getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = getArguments();
        }
        arguments.putString(IntentUtil.VIDEO_TITLE, str);
        arguments.putString(IntentUtil.POS, str2);
        setArguments(arguments);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.xe5
    public void M(boolean z, Intent intent) {
        super.M(z, intent);
        this.y0.t(R4());
        r4(false, R.id.extract_error_hint_sign_in);
        m4(true);
        c4(false);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean N3() {
        List t;
        if (o3() == null) {
            t = null;
        } else {
            t = o3().t();
        }
        if (t == null || t.size() <= 1) {
            return true;
        }
        return false;
    }

    public void P5() {
        boolean z;
        boolean z2 = false;
        try {
            ArrayList arrayList = new ArrayList();
            if (!ru0.c(this.f0)) {
                arrayList.addAll(this.f0);
            }
            if (!ru0.c(this.v0)) {
                arrayList.addAll(this.v0);
            }
            CommentDealController commentDealController = this.N0;
            if (commentDealController != null && !ru0.c(commentDealController.d)) {
                arrayList.addAll(this.N0.d);
            }
            o3().q(arrayList);
            CommentDealController commentDealController2 = this.N0;
            if (commentDealController2 != null && !vm8.e(commentDealController2.d)) {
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
            Q5();
            S5();
        } catch (Exception e) {
            if (w3() != null) {
                z2 = w3().isComputingLayout();
            }
            ProductionEnv.throwExceptForDebugging("RecycleViewIllegalStateException", new IllegalStateException("recyclerview:" + w3() + ", computingLayout:" + z2, e));
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public rx.c S4(boolean z, int i) {
        int v3;
        if (this.O0) {
            if (TextUtils.isEmpty(this.w0)) {
                return vm8.d();
            }
            boolean isEmpty = TextUtils.isEmpty(this.U);
            this.Q0 = isEmpty;
            if (isEmpty) {
                this.U = this.w0;
            }
            p34 R4 = R4();
            String str = this.U;
            if (this.Q0) {
                v3 = 0;
            } else {
                v3 = v3();
            }
            return R4.d("/youtube/comment", str, v3, true, CacheControl.NORMAL);
        }
        return this.y0.c(false);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.yv6
    public void T0() {
        bo6.K().h("/youtube_details", new ReportPropertyBuilder().setProperty("from", this.K0));
        super.T0();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public ListPageResponse W4(ListPageResponse listPageResponse) {
        if (this.O0) {
            this.w0 = listPageResponse.nextOffset;
            return listPageResponse;
        }
        if (listPageResponse != null) {
            E5(listPageResponse.card);
            this.U = listPageResponse.nextOffset;
        }
        return listPageResponse;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        List t;
        boolean z3;
        if (this.O0) {
            I5(list, z, z2, i);
            return;
        }
        if (o3() == null) {
            t = null;
        } else {
            t = o3().t();
        }
        List list2 = this.f0;
        if (t != null && t.size() > 1) {
            z3 = false;
        } else {
            z3 = true;
        }
        super.X3(list2, true, z3, i);
        O5();
        nh3 nh3Var = this.B0;
        if (nh3Var != null) {
            nh3Var.X();
        }
        if (vv7.U(getActivity())) {
            this.O0 = true;
            this.C0.b0(this.S, this.v0, this.U);
            N5();
            e5(true, 1);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public void X4(nf3 nf3Var) {
        super.X4(nf3Var);
        nf3Var.setProperty("from", this.K0);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z2() {
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z3(Throwable th) {
        boolean z;
        try {
            super.Z3(th);
        } catch (Exception unused) {
            if (w3() != null) {
                z = w3().isComputingLayout();
            } else {
                z = false;
            }
            ProductionEnv.throwExceptForDebugging("RecycleViewIllegalStateException", new IllegalStateException("recyclerview:" + w3() + ", computingLayout:" + z, th));
        }
        this.y0.q();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void c4(boolean z) {
        D4();
        super.c4(z);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment
    public void e5(boolean z, int i) {
        if (this.G0) {
            B5();
            return;
        }
        if (this.O0 && this.P0) {
            this.P0 = false;
            this.U = null;
        }
        super.e5(z, i);
    }

    public dl1 f0() {
        return this.y0;
    }

    @Override // o.y69.d
    public void i0(String str) {
        if (this.w == null) {
            return;
        }
        xv0.g();
        this.w.A(this.N0.d);
        H5(str);
        J4();
    }

    @Override // o.y69.d
    public void i1(int i) {
        this.N0.h = i;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void m4(boolean z) {
        if (!z) {
            yd7.a(this.I0);
        } else {
            M5();
        }
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment
    public View n5() {
        View n5 = super.n5();
        if (n5 == null) {
            return null;
        }
        ((ViewGroup.MarginLayoutParams) n5.getLayoutParams()).topMargin = w3().getBottom();
        return n5;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.D0 = z5();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        ((com.snaptube.premium.activity.a) fb1.a(context)).b(this);
        this.y0.p(q3());
        this.A0 = new vm8(context, this);
        if (getParentFragment() instanceof zd3) {
            this.B0 = ((zd3) getParentFragment()).k();
        }
        t4();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Intent intent;
        super.onCreate(bundle);
        this.F0 = new Handler();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.J0 = arguments.getString(IntentUtil.VIDEO_TITLE);
            this.K0 = arguments.getString(IntentUtil.POS);
        }
        this.C0 = (com.snaptube.premium.youtube.comment.a) new n(requireActivity()).a(com.snaptube.premium.youtube.comment.a.class);
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof YtbPlaylistFragment) {
            parentFragment = parentFragment.getParentFragment();
        }
        if (parentFragment instanceof he3) {
            intent = ((he3) parentFragment).getIntent();
        } else {
            intent = null;
        }
        if (intent != null) {
            this.y0.f(intent);
        }
        this.y0.clear();
        nh3 nh3Var = this.B0;
        if (nh3Var != null) {
            nh3Var.X();
        }
        this.H0 = com.snaptube.premium.youtube.b.a(requireActivity());
        this.N0 = new CommentDealController(this, this.z0, this.L0);
        getLifecycle().a(this.N0);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        lh3 lh3Var = this.D0;
        if (lh3Var != null) {
            this.H0.s(lh3Var.l0());
        }
        Handler handler = this.F0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        RecommendsRepository recommendsRepository = this.M0;
        if (recommendsRepository != null) {
            recommendsRepository.q();
        }
        super.onDestroy();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        yd7.a(this.I0);
        this.I0 = null;
        this.Z = null;
        super.onDestroyView();
        this.x0.d(this.R0);
        this.N0.W();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.ItemAnimator r3() {
        return null;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void r4(boolean z, int i) {
        super.r4(z, i);
        if (getView() == null) {
            return;
        }
        getView().findViewById(R.id.content).setVisibility(0);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int s3() {
        return R.layout.video_detail_no_data_tips_view;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int u3() {
        return R.layout.no_network_tips_view;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean u4() {
        return false;
    }

    public final List w5(List list) {
        if (ru0.c(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CaptionTrack captionTrack = (CaptionTrack) it2.next();
            if (captionTrack != null) {
                arrayList.add(new Caption.b().j(captionTrack.getBaseUrl()).h(captionTrack.getLanguageCode()).i(captionTrack.getName()).f());
            }
        }
        return arrayList;
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        return card.cardId.intValue();
    }

    public final lh3 z5() {
        for (Fragment parentFragment = getParentFragment(); parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof lh3) {
                return (lh3) parentFragment;
            }
        }
        return null;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
