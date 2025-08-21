package com.snaptube.premium.youtube;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.mixed_list.recyclerview.ExposureGridLayoutManager;
import com.snaptube.mixed_list.view.FABBatchDownload;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.batch_download.a;
import com.snaptube.premium.fragment.AutoPlayableListFragment;
import com.snaptube.premium.fragment.youtube.viewmodel.YtbPlaylistAnimViewHolder;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.user.viewmodel.YtbUserAccountViewModel;
import com.snaptube.premium.youtube.PlaylistVideoFragment;
import com.snaptube.premium.ytb_playlist.WatchHistoryAction;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.EventListPopupWindow;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import o.ax0;
import o.bo6;
import o.ee1;
import o.ei0;
import o.ew5;
import o.fb1;
import o.fr2;
import o.gu4;
import o.hm6;
import o.io7;
import o.iw5;
import o.k93;
import o.l89;
import o.rd5;
import o.ri0;
import o.ru0;
import o.vv7;
import o.w3;
import o.wc3;
import o.wu4;
import o.xe2;
import o.xq4;
import o.xz0;
import o.yv6;
import o.zf3;
/* loaded from: classes4.dex */
public class PlaylistVideoFragment extends AutoPlayableListFragment implements yv6, hm6, a.InterfaceC0403a, k93 {
    public String F0;
    public String G0;
    public xz0 H0;
    @Inject
    zf3 I0;
    @Inject
    wc3 J0;
    @Inject
    com.snaptube.premium.ads.a K0;
    public WatchHistoryAction L0;
    public ax0 M0;
    public String N0 = "";
    public YtbUserAccountViewModel O0;

    /* loaded from: classes4.dex */
    public class a extends GridLayoutManager.c {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int getSpanSize(int i) {
            int itemViewType = PlaylistVideoFragment.this.o3().getItemViewType(i);
            if (itemViewType == 1 || itemViewType == 2 || itemViewType == 1023 || itemViewType == 1062 || itemViewType == 1175 || itemViewType == 1198 || itemViewType == 1206 || itemViewType == 2013 || itemViewType == 10002 || itemViewType == 1185 || itemViewType == 1186 || itemViewType == 1203 || itemViewType == 1204) {
                return 2;
            }
            return 1;
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public final /* synthetic */ List a;

        public b(List list) {
            this.a = list;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaylistVideoFragment.this.u6(view, this.a);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements AdapterView.OnItemClickListener {
        public final /* synthetic */ EventListPopupWindow a;

        public c(EventListPopupWindow eventListPopupWindow) {
            this.a = eventListPopupWindow;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            this.a.dismiss();
            PlaylistVideoFragment.this.d6((int) j);
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public d() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            int i = dVar.a;
            if (i == 1054) {
                PlaylistVideoFragment.this.q6(dVar);
            } else if (i == 1055) {
                PlaylistVideoFragment.this.r6(dVar);
            } else if (i == 1059) {
                PlaylistVideoFragment.this.E0();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class e implements w3 {
        public e() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes4.dex */
    public interface f {
        void n(PlaylistVideoFragment playlistVideoFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d6(int i) {
        if (i == R.id.menu_delete_watch_history) {
            this.L0.f(i);
        } else if (i == R.id.menu_pause_watch_history) {
            this.L0.f(i);
        }
    }

    private int e6(int i) {
        if (ri0.G(i)) {
            return R.layout.card_ad_unit;
        }
        if (i != 1175) {
            if (i != 1204) {
                if (i != 10002) {
                    return ax0.a(i);
                }
                return R.layout.card_playlist_big_cover_video;
            }
            return R.layout.card_video_middle;
        }
        return R.layout.card_ytb_library_playlist_info;
    }

    private xz0 g6() {
        if (this.H0 == null) {
            this.H0 = new xz0();
        }
        return this.H0;
    }

    public static Bundle o6(Intent intent) {
        String dataString = intent.getDataString();
        String stringExtra = intent.getStringExtra("title");
        String stringExtra2 = intent.getStringExtra("snaptube.intent.action.DOWNLOAD_ALL");
        Bundle bundle = new Bundle();
        bundle.putString("url", dataString);
        bundle.putString("phoenix.intent.extra.TITLE", stringExtra);
        bundle.putString("snaptube.intent.action.DOWNLOAD_ALL", stringExtra2);
        return bundle;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void A3(Throwable th) {
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public int F2() {
        return R.layout.fragment_mixed_list_with_bar;
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.yv6
    public void T0() {
        if (!TextUtils.isEmpty(this.F0)) {
            bo6.K().h(Uri.parse(this.F0).getPath(), null);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public RecyclerView.LayoutManager U3(Context context) {
        ExposureGridLayoutManager exposureGridLayoutManager = new ExposureGridLayoutManager(context, 2);
        exposureGridLayoutManager.setSpanSizeLookup(new a());
        return exposureGridLayoutManager;
    }

    @Override // o.hm6
    public RecyclerView.a0 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        wu4 wu4Var;
        int e6 = e6(i);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(e6, viewGroup, false);
        ee1.f(inflate, e6);
        if (i == 1204) {
            wu4Var = new l89(this, inflate, this);
        } else if (i == 1175) {
            wu4Var = new ew5(this, inflate, this);
        } else if (i == 10002) {
            wu4Var = new iw5(this, inflate, this);
        } else if (i == 1203) {
            wu4Var = new YtbPlaylistAnimViewHolder(this, inflate, this);
        } else {
            wu4Var = null;
        }
        if (wu4Var != null) {
            wu4Var.s(i, inflate);
            return wu4Var;
        }
        return this.M0.W1(this, viewGroup, i, gu4Var);
    }

    @Override // com.snaptube.premium.fragment.youtube.AdCardInjectFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void X3(List list, boolean z, boolean z2, int i) {
        if (z2) {
            list = v6(list);
        }
        super.X3(list, z, z2, i);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z2() {
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void f4() {
        if (getContext() != null) {
            NavigationManager.l1(getContext(), "");
        }
    }

    public final String f6(Card card, Intent intent) {
        String str;
        Uri data = intent.getData();
        if (data != null) {
            str = data.getQueryParameter(IntentUtil.POS);
            String stringExtra = intent.getStringExtra(IntentUtil.POS);
            if (!TextUtils.isEmpty(stringExtra)) {
                str = stringExtra;
            }
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = ri0.u(card);
        }
        if (TextUtils.isEmpty(str)) {
            str = ri0.y(card);
        }
        if (TextUtils.isEmpty(str)) {
            str = Uri.parse(this.F0).getPath();
        }
        return com.snaptube.premium.share.c.m(com.snaptube.premium.share.c.f(str, "playlist_detail"));
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        if (intent == null) {
            ProductionEnv.throwExceptForDebugging("NullParamsException", new NullPointerException("intent should not be null"));
            return false;
        }
        String action = intent.getAction();
        if ("snaptube.intent.action.SHARE".equals(action) || "snaptube.intent.action.GET_SHARE_POS".equals(action)) {
            intent.putExtra(IntentUtil.POS, f6(card, intent));
        }
        return super.g0(context, card, intent);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void g4(List list, int i) {
        if (list != null && list.size() == 1) {
            String h = ri0.h((Card) list.get(0), 20036);
            this.N0 = h;
            r4(TextUtils.equals(h, MBridgeConstans.ENDCARD_URL_TYPE_PL), R.id.no_data_tips_view);
        }
    }

    public final void h6() {
        this.O0.T().i(getViewLifecycleOwner(), new rd5() { // from class: o.ow5
            @Override // o.rd5
            public final void onChanged(Object obj) {
                PlaylistVideoFragment.this.l6((Boolean) obj);
            }
        });
    }

    public boolean i6() {
        String str;
        if (!isAdded() || (str = this.F0) == null || !str.contains("/list/youtube/history")) {
            return false;
        }
        return true;
    }

    public boolean j6() {
        String str;
        if (!isAdded() || (str = this.F0) == null || !str.contains("/list/youtube/playlist")) {
            return false;
        }
        return true;
    }

    public boolean k6() {
        String str;
        if (!isAdded() || (str = this.F0) == null || !str.contains("/list/youtube/watchlater")) {
            return false;
        }
        return true;
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment
    public void l5(com.snaptube.premium.batch_download.a aVar) {
        this.W.y(getActivity(), aVar);
    }

    public final /* synthetic */ void l6(Boolean bool) {
        if (bool.booleanValue()) {
            j4();
        }
    }

    public final /* synthetic */ void m6(View view) {
        fr2.a(this).O();
    }

    public final void n6(Menu menu, MenuInflater menuInflater) {
        List d2;
        WatchHistoryAction watchHistoryAction = this.L0;
        if (watchHistoryAction == null) {
            d2 = null;
        } else {
            d2 = watchHistoryAction.d();
        }
        if (d2 != null && d2.size() > 0) {
            MenuItem add = menu.add(0, R.id.menu_more, 0, R.string.more);
            xq4.c(add, R.drawable.ic_more_vertical, R.color.content_main);
            View inflate = View.inflate(getContext(), R.layout.item_donwload_more_action, null);
            inflate.setOnClickListener(new b(d2));
            add.setActionView(inflate);
            add.setShowAsAction(2);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        ((f) fb1.a(context)).n(this);
        this.M0 = new ax0(context, this);
    }

    @Override // com.snaptube.premium.fragment.PlayableListFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.F0 = arguments.getString("url");
            this.G0 = arguments.getString(IntentUtil.POS);
        }
        if ((this.B && getUserVisibleHint()) || !this.B) {
            l5(this);
        }
        setHasOptionsMenu(true);
        p6();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        n6(menu, menuInflater);
    }

    @Override // com.snaptube.premium.fragment.AutoPlayableListFragment, com.snaptube.premium.fragment.PlayableListFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        w6();
    }

    @Override // com.snaptube.premium.fragment.PlayableListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        r4(TextUtils.equals(this.N0, MBridgeConstans.ENDCARD_URL_TYPE_PL), R.id.no_data_tips_view);
        T0();
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        s6();
        view.setBackgroundColor(getResources().getColor(R.color.transparent));
        xe2.e(this);
        t6(view);
        this.O0 = (YtbUserAccountViewModel) new n(requireActivity()).a(YtbUserAccountViewModel.class);
        h6();
    }

    public void p6() {
    }

    public final void q6(RxBus.d dVar) {
        int i;
        String str;
        gu4 o3 = o3();
        if (o3 == null) {
            return;
        }
        o3.y(dVar.b);
        List<Card> t = o3.t();
        if (t == null) {
            r4(true, R.id.no_data_tips_view);
            return;
        }
        Card card = null;
        Card card2 = null;
        for (Card card3 : t) {
            if (card == null && card3.cardId.intValue() == 1175) {
                card = card3;
            }
            if (card2 == null && (card3.cardId.intValue() == 1174 || card3.cardId.intValue() == 1204)) {
                card2 = card3;
            }
            if (card != null && card2 != null) {
                break;
            }
        }
        if (card2 == null) {
            t.clear();
            r4(true, R.id.no_data_tips_view);
        } else if (card != null) {
            String str2 = card2.action;
            Card.Builder newBuilder = card.newBuilder();
            newBuilder.annotation.remove(ri0.c(card, 30009));
            newBuilder.annotation.add(ei0.m(30009, str2));
            CardAnnotation c2 = ri0.c(card, 20047);
            CardAnnotation c3 = ri0.c(card, 20039);
            if (c2 != null) {
                i = c2.intValue.intValue();
            } else {
                i = 0;
            }
            if (c3 != null) {
                str = c3.stringValue;
            } else {
                str = "";
            }
            if (str != null && i > 0) {
                String valueOf = String.valueOf(i);
                int i2 = i - 1;
                String replace = str.replace(valueOf, String.valueOf(i2));
                newBuilder.annotation.remove(c2);
                newBuilder.annotation.remove(c3);
                newBuilder.annotation.add(ei0.o(20047, i2));
                newBuilder.annotation.add(ei0.s(20039, replace));
            }
            o3.L(0, newBuilder.build());
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void r4(boolean z, int i) {
        super.r4(z, i);
        if (z && i == R.id.no_data_tips_view) {
            TextView textView = (TextView) getView().findViewById(R.id.tips);
            ImageView imageView = (ImageView) getView().findViewById(R.id.iv_tips_img);
            if (j6()) {
                textView.setText(R.string.playlist_no_liked_video);
                imageView.setImageResource(R.drawable.ic_no_liked_video);
            } else if (k6()) {
                textView.setText(R.string.playlist_no_watch_later);
                imageView.setImageResource(R.drawable.ic_no_watch_later);
            }
        }
    }

    public final void r6(RxBus.d dVar) {
        List<Card> list;
        gu4 o3 = o3();
        if (o3 != null) {
            o3.y(dVar.b);
            list = o3.t();
        } else {
            list = null;
        }
        if (!ru0.c(list)) {
            for (Card card : list) {
                if (card != null && (card.cardId.intValue() == 1174 || card.cardId.intValue() == 1204)) {
                    return;
                }
            }
        }
        E0();
    }

    public final void s6() {
        g6().a(RxBus.d().c(1054, 1055, 1059).g(RxBus.f).s0(new d(), new e()));
    }

    public final void t6(View view) {
        Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        if (toolbar == null) {
            return;
        }
        io7.e(view, true, false, false);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.nw5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PlaylistVideoFragment.this.m6(view2);
            }
        });
        if (getArguments() != null) {
            toolbar.setTitle(getArguments().getString("phoenix.intent.extra.TITLE"));
        }
    }

    public final void u6(View view, List list) {
        if (list != null && !list.isEmpty()) {
            EventListPopupWindow a2 = com.snaptube.premium.views.a.a(getActivity(), list);
            a2.k0(view);
            a2.t0(new c(a2));
            a2.a();
        }
    }

    public final List v6(List list) {
        Card card;
        FragmentActivity activity = getActivity();
        if (!vv7.U(activity)) {
            return list;
        }
        if (list != null && !list.isEmpty()) {
            card = (Card) list.get(0);
        } else {
            card = null;
        }
        if (card != null && card.cardId.intValue() == 1185) {
            ArrayList arrayList = new ArrayList(list);
            this.L0 = new WatchHistoryAction(activity, card);
            arrayList.remove(card);
            activity.invalidateOptionsMenu();
            return arrayList;
        }
        return list;
    }

    public final void w6() {
        xz0 xz0Var = this.H0;
        if (xz0Var != null) {
            xz0Var.b();
            this.H0 = null;
        }
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        return card.cardId.intValue();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean y3() {
        if (YtbLoginStatusHelper.l()) {
            r4(true, R.id.list_login_expired_view);
            new ReportPropertyBuilder().setEventName("Exposure").setAction("ytb_401expired_page").reportEvent();
            return true;
        }
        return false;
    }

    @Override // com.snaptube.premium.batch_download.a.InterfaceC0403a
    public FABBatchDownload z1() {
        return (FABBatchDownload) D2(R.id.fab_batch_download);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
