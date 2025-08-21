package com.snaptube.premium.mixed_list.view.card;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import com.google.gson.reflect.TypeToken;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.CommandType;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.d;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
import com.snaptube.premium.fragment.HomePageFragment;
import com.snaptube.premium.fragment.discoveryyoutube.BottomTabConfig;
import com.snaptube.premium.minibar.MiniBarReportUtilsKt;
import com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.snaptube.premium.youtube.PlaylistVideoFragment;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import o.ca3;
import o.dd8;
import o.ev8;
import o.f70;
import o.fb1;
import o.g03;
import o.hb9;
import o.ih3;
import o.j24;
import o.km8;
import o.q18;
import o.q48;
import o.qt4;
import o.ri0;
import o.s90;
import o.sc9;
import o.sh5;
import o.t34;
import o.tu2;
import o.vc3;
import o.w3;
import o.x17;
import o.yh;
import o.zt7;
/* loaded from: classes4.dex */
public class YouTubeVideoCardViewHolder extends km8 implements ca3 {
    public boolean H;
    public boolean I;
    public String J;
    public x17 K;
    public View L;
    public View M;
    public ImageView N;
    public ImageView O;
    @Inject
    ih3 P;
    public IYouTubeDataAdapter Q;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ CommandType d;

        public a(int i, int i2, int i3, CommandType commandType) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = commandType;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Boolean bool) {
            int i;
            boolean booleanValue = bool.booleanValue();
            if (booleanValue && this.a > 0) {
                RxBus.d().i(new RxBus.d(this.a, YouTubeVideoCardViewHolder.this.getAdapterPosition()));
            }
            if (booleanValue) {
                i = this.b;
            } else {
                i = this.c;
            }
            q48.l(YouTubeVideoCardViewHolder.this.V(), i);
            YouTubeVideoCardViewHolder youTubeVideoCardViewHolder = YouTubeVideoCardViewHolder.this;
            youTubeVideoCardViewHolder.U1(this.d, youTubeVideoCardViewHolder.r, booleanValue);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public final /* synthetic */ int a;
        public final /* synthetic */ CommandType b;

        public b(int i, CommandType commandType) {
            this.a = i;
            this.b = commandType;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
            q48.l(YouTubeVideoCardViewHolder.this.V(), this.a);
            YouTubeVideoCardViewHolder youTubeVideoCardViewHolder = YouTubeVideoCardViewHolder.this;
            youTubeVideoCardViewHolder.U1(this.b, youTubeVideoCardViewHolder.r, false);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Callable {
        public final /* synthetic */ ServiceEndpoint a;

        public c(ServiceEndpoint serviceEndpoint) {
            this.a = serviceEndpoint;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            return Boolean.valueOf(YouTubeVideoCardViewHolder.this.Q.executeCommand(this.a));
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void h(YouTubeVideoCardViewHolder youTubeVideoCardViewHolder);
    }

    public YouTubeVideoCardViewHolder(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        BatchVideoSelectManager batchVideoSelectManager;
        ((d) fb1.a(rxFragment.getContext())).h(this);
        this.Q = ((d.b) V().getApplicationContext()).b().s();
        if (rxFragment instanceof com.snaptube.premium.batch_download.a) {
            batchVideoSelectManager = ((com.snaptube.premium.batch_download.a) rxFragment).V1();
        } else {
            batchVideoSelectManager = null;
        }
        this.K = J1(batchVideoSelectManager);
    }

    public final void B1() {
        final View f = com.snaptube.premium.minibar.c.a.f(((RxFragment) this.d.get()).getActivity());
        if (f == null) {
            return;
        }
        f.post(new Runnable() { // from class: o.h89
            @Override // java.lang.Runnable
            public final void run() {
                YouTubeVideoCardViewHolder.this.O1(f);
            }
        });
    }

    public int C1() {
        return R.menu.menu_youtube_watch_history_list_video;
    }

    public int D1() {
        return R.menu.more_share_menu;
    }

    public int E1() {
        return R.menu.menu_youtube_watch_later_list_video;
    }

    public final ServiceEndpoint F1(CommandType commandType) {
        List<ServiceEndpoint> list;
        if (TextUtils.isEmpty(this.J)) {
            return null;
        }
        try {
            list = (List) g03.b(this.J, new TypeToken<List<ServiceEndpoint>>() { // from class: com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder.1
            }.getType());
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Parse watch later string error", e));
            list = null;
        }
        if (list != null) {
            for (ServiceEndpoint serviceEndpoint : list) {
                if (serviceEndpoint.getType() == commandType) {
                    return serviceEndpoint;
                }
            }
        }
        return null;
    }

    public int G1() {
        return R.menu.menu_youtube_video;
    }

    public int H1() {
        return R.menu.menu_youtube_video_share_and_remove_history;
    }

    @Override // o.bw0, o.uh3
    public void I() {
        super.I();
    }

    public void I1(View view) {
        if (view != null && !hb9.p(PhoenixApplication.y())) {
            view.setVisibility(8);
        }
    }

    public x17 J1(BatchVideoSelectManager batchVideoSelectManager) {
        return new s90(batchVideoSelectManager, this);
    }

    @Override // o.bw0, o.uh3
    public void K() {
        super.K();
    }

    public final boolean L1(Intent intent) {
        Uri data = intent.getData();
        String stringExtra = intent.getStringExtra(IntentUtil.POS);
        if (data != null && data.toString().contains("/shorts") && stringExtra != null && stringExtra.contains("channel_videos")) {
            return true;
        }
        return false;
    }

    public boolean M1() {
        RxFragment W = W();
        if (W instanceof PlaylistVideoFragment) {
            return ((PlaylistVideoFragment) W).i6();
        }
        return false;
    }

    public boolean N1() {
        RxFragment W = W();
        if (W instanceof PlaylistVideoFragment) {
            return ((PlaylistVideoFragment) W).k6();
        }
        return false;
    }

    public final /* synthetic */ void O1(View view) {
        String n = ri0.n(this.r);
        if (this.O != null && n != null) {
            ViewAnimatorHelper.G(((RxFragment) this.d.get()).getActivity(), this.O, view, n);
        }
    }

    public final /* synthetic */ dd8 P1(f70 f70Var) {
        f70Var.c((j24) this.d.get());
        return null;
    }

    public final /* synthetic */ void Q1(Card card, String str, View view) {
        S(V(), this, card, str);
    }

    public void R1() {
        float f;
        if (this.d.get() != null && ((RxFragment) this.d.get()).getActivity() != null) {
            if (((RxFragment) this.d.get()).getActivity() instanceof ExploreActivity) {
                f = qt4.d(((RxFragment) this.d.get()).getActivity());
            } else {
                f = 0.0f;
            }
            com.snaptube.premium.minibar.c.a.y(((RxFragment) this.d.get()).getActivity(), f);
        }
        B1();
        S1();
        T1();
    }

    public final void S1() {
        String queryParameter = Uri.parse(this.r.action).getQueryParameter("url");
        String B = ri0.B(this.r);
        String n = ri0.n(this.r);
        String o2 = ri0.o(this.r);
        long q = ri0.q(this.r);
        if (queryParameter != null && n != null && B != null) {
            OnlineMediaQueueManager.a.l(new sh5(queryParameter, B, n, o2, q));
        }
    }

    public final void T1() {
        MiniBarReportUtilsKt.r(ri0.B(this.r), ri0.C(this.r), Y(this.r), ri0.E(this.r), 0.0f);
    }

    public final void U1(CommandType commandType, Card card, boolean z) {
        String B = ri0.B(card);
        String C = ri0.C(card);
        if (commandType == CommandType.ADD_TO_WATCH_LATER) {
            sc9.b(B, C, z);
        } else if (commandType == CommandType.REMOVE_FROM_WATCH_LATER) {
            sc9.n(B, C, z);
        } else if (commandType == CommandType.FEEDBACK) {
            sc9.l(B, C, z);
        }
    }

    public final void V1(CommandType commandType, int i, int i2, int i3, String str) {
        Intent intent;
        if (!this.P.d()) {
            String u = ri0.u(this.r);
            if ("youtube_trending".equals(u)) {
                intent = new Intent();
                intent.putExtra("phoenix.intent.extra.EXTRA_SELECT_DEFAULT_TAB", "https://snaptubeapp.com/list/youtube/feed/trending");
                intent.putExtra("phoenix.intent.extra.EXTRA_SELECT_HOME_TAB", HomePageFragment.z3(BottomTabConfig.BOTTOM_TAB_TYPE_DOWNLOAD).getTitle());
            } else {
                intent = null;
            }
            NavigationManager.f1(V(), intent, str, u);
            return;
        }
        ServiceEndpoint F1 = F1(commandType);
        if (F1 == null) {
            return;
        }
        rx.c.K(new c(F1)).g(W().B2(FragmentEvent.DESTROY)).x0(q18.c).W(yh.c()).s0(new a(i, i2, i3, commandType), new b(i3, commandType));
    }

    @Override // o.km8, o.kq4
    public int b1() {
        if (this.H) {
            if (N1()) {
                if (F1(CommandType.REMOVE_FROM_WATCH_LATER) == null) {
                    return D1();
                }
                return E1();
            } else if (M1()) {
                ServiceEndpoint F1 = F1(CommandType.FEEDBACK);
                ServiceEndpoint F12 = F1(CommandType.ADD_TO_WATCH_LATER);
                if (F1 == null && F12 == null) {
                    return D1();
                }
                if (F1 == null) {
                    if (this.I) {
                        return D1();
                    }
                    return G1();
                } else if (F12 != null && !this.I) {
                    return C1();
                } else {
                    return H1();
                }
            } else if (!this.I && F1(CommandType.ADD_TO_WATCH_LATER) != null) {
                return G1();
            } else {
                return D1();
            }
        }
        return super.b1();
    }

    @Override // o.kq4
    public boolean e1() {
        return N1();
    }

    @Override // o.km8, o.kq4
    public boolean h1(View view, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.action_watch_later) {
            V1(CommandType.ADD_TO_WATCH_LATER, -1, R.string.add_to_watch_later_success, R.string.add_to_watch_later_failed, "popup_add_watch_later");
            sc9.a(ri0.B(this.r), ri0.C(this.r));
            return true;
        } else if (itemId == R.id.action_remove_watch_later) {
            V1(CommandType.REMOVE_FROM_WATCH_LATER, 1054, R.string.remove_from_watch_later_success, R.string.remove_from_watch_later_failed, "popup_remove_watch_later");
            sc9.m(ri0.B(this.r), ri0.C(this.r));
            return true;
        } else if (itemId == R.id.action_remove_watch_history) {
            V1(CommandType.FEEDBACK, 1055, R.string.remove_from_watch_history_success, R.string.remove_from_watch_history_failed, "popup_remove_history");
            sc9.k(ri0.B(this.r), ri0.C(this.r));
            return true;
        } else {
            return super.h1(view, menuItem);
        }
    }

    @Override // o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    public void m(final Card card) {
        boolean z;
        String str;
        super.m(card);
        x17 x17Var = this.K;
        if (x17Var != null) {
            x17Var.c(card);
        }
        CardAnnotation c2 = ri0.c(card, 20044);
        boolean z2 = false;
        if (c2 != null && c2.intValue.intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        if (z) {
            CardAnnotation c3 = ri0.c(card, 20045);
            if (c3 != null && c3.intValue.intValue() != 0) {
                z2 = true;
            }
            this.I = z2;
            if (this.J == null) {
                CardAnnotation c4 = ri0.c(card, 20046);
                if (c4 != null) {
                    str = c4.stringValue;
                } else {
                    str = null;
                }
                this.J = str;
            }
        }
        final String d2 = ri0.d(card, 20023);
        if (this.L != null && !TextUtils.isEmpty(d2)) {
            this.L.setOnClickListener(new View.OnClickListener() { // from class: o.g89
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    YouTubeVideoCardViewHolder.this.Q1(card, d2, view);
                }
            });
        }
        I1(this.N);
    }

    @Override // o.ca3
    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, final f70 f70Var) {
        ViewAnimatorHelper.s(activity, imageView, view, str, ev8.c(this.O), new tu2() { // from class: o.i89
            @Override // o.tu2
            public final Object invoke() {
                dd8 P1;
                P1 = YouTubeVideoCardViewHolder.this.P1(f70Var);
                return P1;
            }
        });
    }

    @Override // o.kq4, o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        x17 x17Var = this.K;
        if (x17Var != null) {
            x17Var.h(view);
        }
        this.L = view.findViewById(R.id.source_icon);
        this.M = view.findViewById(R.id.action_btn);
    }

    @Override // o.ca3
    public ImageView v() {
        return this.O;
    }

    @Override // o.km8, o.bw0
    public Intent y0(Intent intent) {
        if (L1(intent)) {
            String Z = Z();
            List t = ((MixedListFragment) this.d.get()).o3().t();
            ArrayList arrayList = new ArrayList();
            if (t != null) {
                for (int i = 0; i < t.size(); i++) {
                    if (i >= getAbsoluteAdapterPosition()) {
                        arrayList.add((Card) t.get(i));
                    }
                }
            }
            zt7.a.d(Z, new t34(Z, "", arrayList, getAbsoluteAdapterPosition(), ""));
            intent.putExtra("key.sync_list.shorts_play", Z);
            return intent;
        }
        return super.y0(intent);
    }

    @Override // o.bw0
    public boolean z0() {
        String str;
        VideoDetailInfo videoDetailInfo = this.C;
        if (videoDetailInfo == null || (str = videoDetailInfo.n) == null) {
            return true;
        }
        return !str.contains("/shorts");
    }
}
