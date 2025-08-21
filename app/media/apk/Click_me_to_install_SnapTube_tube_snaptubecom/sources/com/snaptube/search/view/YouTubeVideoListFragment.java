package com.snaptube.search.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.AutoPlayableListFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.search.SearchConst$YoutubeContentType;
import com.snaptube.premium.search.model.PlaylistInfo;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.SearchResult;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import o.ah5;
import o.ax0;
import o.bo6;
import o.bw2;
import o.ee1;
import o.ew5;
import o.fb1;
import o.gu4;
import o.hm6;
import o.iw5;
import o.jk1;
import o.k07;
import o.k49;
import o.n07;
import o.q18;
import o.qr7;
import o.ri0;
import o.sq8;
import o.th3;
import o.w3;
import o.wc3;
import o.wu4;
import o.yh;
import o.yv6;
import o.zf3;
/* loaded from: classes4.dex */
public class YouTubeVideoListFragment extends AutoPlayableListFragment implements yv6, com.snaptube.premium.batch_download.a, hm6 {
    public String F0;
    public String G0;
    public String H0;
    public String I0;
    public List J0;
    public String K0;
    public String L0;
    public String M0;
    public String N0;
    public qr7 O0;
    public sq8 P0;
    public MenuItem Q0;
    @Inject
    th3 S0;
    @Inject
    zf3 T0;
    @Inject
    wc3 U0;
    public PopupWindow V0;
    public ax0 W0;
    public BatchVideoSelectManager R0 = new BatchVideoSelectManager();
    public boolean X0 = true;
    public final w3 Y0 = new d();

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(SearchResult searchResult) {
            boolean isEmpty = TextUtils.isEmpty(YouTubeVideoListFragment.this.G0);
            YouTubeVideoListFragment.this.i6(searchResult);
            YouTubeVideoListFragment youTubeVideoListFragment = YouTubeVideoListFragment.this;
            youTubeVideoListFragment.X3(youTubeVideoListFragment.J0, !TextUtils.isEmpty(youTubeVideoListFragment.G0), isEmpty, 1);
            if (YouTubeVideoListFragment.this.w.getItemCount() > 0) {
                YouTubeVideoListFragment.this.p6(true);
            }
            YouTubeVideoListFragment.this.r6();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            YouTubeVideoListFragment.this.q6();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements View.OnClickListener {
        public final /* synthetic */ View a;

        public c(View view) {
            this.a = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YouTubeVideoListFragment.this.V0.dismiss();
            this.a.performClick();
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public d() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            SearchError searchError;
            String str;
            YouTubeVideoListFragment.this.Z3(th);
            SearchError searchError2 = SearchError.UNKNOWN_ERROR;
            if (th instanceof SearchException) {
                SearchException searchException = (SearchException) th;
                SearchError error = searchException.getError();
                str = searchException.getErrorJson();
                searchError = error;
            } else {
                searchError = searchError2;
                str = null;
            }
            sq8 sq8Var = YouTubeVideoListFragment.this.P0;
            String str2 = YouTubeVideoListFragment.this.K0;
            YouTubeVideoListFragment youTubeVideoListFragment = YouTubeVideoListFragment.this;
            sq8Var.d(str2, youTubeVideoListFragment.F0, youTubeVideoListFragment.L0, YouTubeVideoListFragment.this.H0, searchError, th.getMessage(), Log.getStackTraceString(th), YouTubeVideoListFragment.this.S0.getName(), str, null);
        }
    }

    /* loaded from: classes4.dex */
    public interface e {
        void A(YouTubeVideoListFragment youTubeVideoListFragment);
    }

    private int j6(int i) {
        if (ri0.G(i)) {
            return R.layout.card_ad_unit;
        }
        if (i != 9) {
            if (i != 1175) {
                if (i != 10002) {
                    return ax0.a(i);
                }
                return R.layout.card_playlist_big_cover_video;
            }
            return R.layout.card_playlist_info;
        }
        return R.layout.card_search_video;
    }

    public static boolean l6(String str) {
        return SearchConst$YoutubeContentType.CHANNEL.getTypeName().equals(str);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void A3(Throwable th) {
    }

    @Override // com.snaptube.premium.fragment.AutoPlayableListFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        super.I2(view);
        p4(false);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, o.yv6
    public void T0() {
        String str;
        if (l6(this.F0)) {
            str = "/list/youtube/channel";
        } else {
            str = "/list/youtube/playlist";
        }
        bw2.l(str);
        bo6.K().h(str, null);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.premium.batch_download.a
    public BatchVideoSelectManager V1() {
        return this.R0;
    }

    public RecyclerView.a0 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        wu4 wu4Var;
        int j6 = j6(i);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(j6, viewGroup, false);
        ee1.f(inflate, j6);
        if (i == 9) {
            wu4Var = new n07(this, inflate, this);
        } else if (i == 1175) {
            wu4Var = new ew5(this, inflate, this);
        } else if (i == 10002) {
            wu4Var = new iw5(this, inflate, this);
        } else {
            wu4Var = null;
        }
        if (wu4Var != null) {
            wu4Var.s(i, inflate);
            return wu4Var;
        }
        return this.W0.W1(this, viewGroup, i, gu4Var);
    }

    @Override // com.snaptube.premium.fragment.youtube.AdCardInjectFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void c4(boolean z) {
        super.c4(z);
        this.G0 = null;
        onLoadMore();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        return this.U0.g0(context, card, intent);
    }

    public void i6(SearchResult searchResult) {
        String title;
        if (searchResult != null) {
            this.G0 = searchResult.getNextOffset();
            if (searchResult.getEntities() == null) {
                this.J0 = new ArrayList();
                return;
            }
            this.J0 = new ArrayList(searchResult.getEntities().size());
            PlaylistInfo playlistInfo = null;
            for (SearchResult.Entity entity : searchResult.getEntities()) {
                try {
                    if (entity.isVideo()) {
                        List list = this.J0;
                        k07.a aVar = k07.e;
                        String str = this.K0;
                        String k6 = k6();
                        String str2 = this.H0;
                        if (playlistInfo == null) {
                            title = "";
                        } else {
                            title = playlistInfo.getTitle();
                        }
                        list.add(aVar.c(entity, str, "search_playlists", k6, str2, title));
                    } else if (entity.isPlaylistInfo() && n6()) {
                        playlistInfo = entity.getPlaylistInfo();
                        this.J0.add(k07.e.b(entity, this.M0, this.H0, this.N0, k6()));
                    }
                } catch (Throwable th) {
                    ProductionEnv.throwExceptForDebugging(th);
                }
            }
            return;
        }
        throw new IllegalArgumentException("searchResult is null");
    }

    public final String k6() {
        String str = this.I0;
        if (TextUtils.isEmpty(str)) {
            try {
                str = Intent.parseUri(this.M0, 1).getStringExtra(IntentUtil.POS);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return com.snaptube.premium.share.c.m(com.snaptube.premium.share.c.f(str, "playlist_detail"));
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment
    public void l5(com.snaptube.premium.batch_download.a aVar) {
        this.R0.y(getActivity(), aVar);
    }

    public boolean n6() {
        return true;
    }

    public final void o6() {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Exposure").setProperty("action", "playlist_batch_download_guide").setProperty("card_id", 3002);
        reportPropertyBuilder.reportEvent();
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        ((e) fb1.a(context)).A(this);
        this.P0 = new sq8(context);
        this.W0 = new ax0(context, this);
    }

    @Override // com.snaptube.premium.fragment.PlayableListFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.K0 = arguments.getString("phoenix.intent.extra.SEARCH_QUERY");
            this.L0 = arguments.getString("phoenix.intent.extra.TITLE");
            this.F0 = arguments.getString("phoenix.intent.extra.CONTENT_TYPE");
            this.H0 = arguments.getString("url");
            this.I0 = arguments.getString(IntentUtil.POS);
            this.M0 = arguments.getString("snaptube.intent.action.DOWNLOAD_ALL");
            this.N0 = arguments.getString("phoenix.intent.extra.COVER");
        }
        setHasOptionsMenu(!TextUtils.isEmpty(this.M0));
        if ((this.B && getUserVisibleHint()) || !this.B) {
            l5(this);
        }
        this.R0.A0(this.L0, this.H0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.menu_download_all, menu);
        this.Q0 = menu.findItem(R.id.download_all_button);
        p6(false);
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        qr7 qr7Var = this.O0;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.O0 = null;
        }
    }

    @Override // com.snaptube.mixed_list.fragment.NetworkMixedListFragment, com.snaptube.mixed_list.fragment.MixedListFragment
    public void onLoadMore() {
        rx.c b2;
        d4();
        qr7 qr7Var = this.O0;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        if (l6(this.F0)) {
            b2 = th3.a.a(this.S0, this.H0, this.G0);
        } else {
            b2 = th3.a.b(this.S0, this.H0, this.G0);
        }
        this.O0 = b2.x0(q18.c).W(yh.c()).s0(new a(), this.Y0);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.download_all_button) {
            if (TextUtils.isEmpty(this.M0)) {
                return false;
            }
            try {
                this.U0.g0(getContext(), null, Intent.parseUri(this.M0, 1));
            } catch (URISyntaxException e2) {
                e2.printStackTrace();
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        PopupWindow popupWindow = this.V0;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.V0.dismiss();
        }
    }

    public final void p6(boolean z) {
        int i;
        MenuItem menuItem = this.Q0;
        if (menuItem != null) {
            menuItem.setEnabled(z);
            if (z) {
                i = R.drawable.ic_nav_download;
            } else {
                i = R.drawable.ic_nav_download_disable;
            }
            this.Q0.setIcon(i);
            this.Q0.setVisible(l6(this.F0));
        }
    }

    public final void q6() {
        int i;
        if (w3() != null && getContext() != null && ah5.b()) {
            RecyclerView.a0 findViewHolderForAdapterPosition = w3().findViewHolderForAdapterPosition(0);
            if (findViewHolderForAdapterPosition instanceof ew5) {
                View b1 = ((ew5) findViewHolderForAdapterPosition).b1();
                this.V0 = new PopupWindow();
                View inflate = LayoutInflater.from(getContext()).inflate(R.layout.item_download_all_popup, (ViewGroup) null);
                inflate.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.bg_popup_download_guide));
                inflate.setOnClickListener(new c(b1));
                this.V0.setContentView(inflate);
                this.V0.setWidth(-2);
                this.V0.setHeight(-2);
                this.V0.setOutsideTouchable(true);
                this.V0.setBackgroundDrawable(new ColorDrawable(0));
                this.V0.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: o.m89
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        Config.x6(true);
                    }
                });
                int[] iArr = new int[2];
                b1.getLocationInWindow(iArr);
                if (k49.a(getContext(), b1)) {
                    if (getContext().getResources().getBoolean(R.bool.is_right_to_left)) {
                        i = 8388659;
                    } else {
                        i = 8388661;
                    }
                    this.V0.showAtLocation(getView(), i, jk1.b(getContext(), 8), iArr[1] + b1.getHeight() + jk1.b(getContext(), 4));
                }
                o6();
            }
        }
    }

    public final void r6() {
        if (!Config.K2()) {
            new Handler().postDelayed(new b(), 500L);
        }
    }

    @Override // com.snaptube.premium.fragment.AutoPlayableListFragment, com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        com.snaptube.premium.batch_download.a aVar;
        super.setUserVisibleHint(z);
        if (z) {
            aVar = this;
        } else {
            aVar = null;
        }
        l5(aVar);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public int v3() {
        return 10;
    }

    public int x0(int i, Card card) {
        return card.cardId.intValue();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public hm6 W3(Context context) {
        return this;
    }
}
