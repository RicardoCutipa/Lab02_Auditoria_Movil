package com.snaptube.premium.views;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.YtbPlaylistFragment;
import com.snaptube.premium.views.PlayerListInfoViewHolder;
import com.trello.rxlifecycle.android.ViewHolderEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.cr3;
import o.dd8;
import o.dq3;
import o.ew5;
import o.gu4;
import o.hb9;
import o.hi6;
import o.ma9;
import o.nf1;
import o.ri0;
import o.vc3;
import o.vu2;
import o.xi6;
import o.yh;
import o.yw1;
import rx.c;
/* loaded from: classes4.dex */
public final class PlayerListInfoViewHolder extends ew5 {
    public static final a J = new a(null);
    public final vc3 A;
    public final gu4 B;
    public final ma9 C;
    public View D;
    public TextView E;
    public TextView F;
    public View G;
    public TextView H;
    public ImageView I;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerListInfoViewHolder(RxFragment rxFragment, View view, vc3 vc3Var, gu4 gu4Var, ma9 ma9Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        cr3.f(gu4Var, PubnativeInsightCrashModel.ERROR_ADAPTER);
        cr3.f(ma9Var, "youtubePlaylistFetcher");
        this.A = vc3Var;
        this.B = gu4Var;
        this.C = ma9Var;
    }

    public static final void l1(PlayerListInfoViewHolder playerListInfoViewHolder, View view) {
        cr3.f(playerListInfoViewHolder, "this$0");
        playerListInfoViewHolder.A.g0(playerListInfoViewHolder.V(), null, new Intent("action_click_more"));
    }

    public static final void m1(PlayerListInfoViewHolder playerListInfoViewHolder, View view) {
        cr3.f(playerListInfoViewHolder, "this$0");
        playerListInfoViewHolder.A.g0(playerListInfoViewHolder.V(), null, new Intent("action_click_more"));
    }

    public static final void n1(PlayerListInfoViewHolder playerListInfoViewHolder, View view) {
        cr3.f(playerListInfoViewHolder, "this$0");
        playerListInfoViewHolder.A.g0(playerListInfoViewHolder.V(), null, new Intent("action_click_listen_all"));
    }

    public static final void o1(PlayerListInfoViewHolder playerListInfoViewHolder, View view) {
        Card P5;
        cr3.f(playerListInfoViewHolder, "this$0");
        RxFragment rxFragment = (RxFragment) playerListInfoViewHolder.d.get();
        if (rxFragment != null) {
            if (!(rxFragment instanceof YtbPlaylistFragment)) {
                rxFragment = null;
            }
            YtbPlaylistFragment ytbPlaylistFragment = (YtbPlaylistFragment) rxFragment;
            if (ytbPlaylistFragment != null && (P5 = ytbPlaylistFragment.P5()) != null) {
                String h = ri0.h(P5, 20043);
                Intent b = dq3.b(h);
                if (b != null) {
                    b.putExtra(IntentUtil.POS, playerListInfoViewHolder.Y(P5));
                    h = b.toUri(1);
                }
                playerListInfoViewHolder.S(playerListInfoViewHolder.V(), playerListInfoViewHolder, P5, h);
            }
        }
    }

    @Override // o.bw0, o.wu4, o.ln6
    public void P() {
        super.P();
        c W = RxBus.d().c(1263).g(O(ViewHolderEvent.VIEW_DETACHED)).W(yh.c());
        cr3.e(W, "getInstance().filter(Eve…dSchedulers.mainThread())");
        ObservableKt.i(W, new vu2() { // from class: com.snaptube.premium.views.PlayerListInfoViewHolder$onViewAttachedToWindow$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                PlayerListInfoViewHolder.this.p1((Card) dVar.d);
            }
        });
    }

    @Override // o.ew5, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        int i = 0;
        super.m(card);
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(ri0.B(card));
        }
        String h = ri0.h(card, 20024);
        int f = ri0.f(card, 20047);
        if (f == 0 && this.B.t() != null) {
            f = this.B.t().size() - 1;
        }
        String quantityString = GlobalConfig.getAppContext().getResources().getQuantityString(R.plurals.playlist_videos, f, Integer.valueOf(f), h);
        cr3.e(quantityString, "getAppContext().resource…, count, count, subtitle)");
        TextView textView2 = this.E;
        if (textView2 != null) {
            textView2.setText(quantityString);
        }
        View view = this.G;
        if (view != null) {
            if (!hb9.p(V())) {
                i = 8;
            }
            view.setVisibility(i);
        }
        q1();
    }

    public final void p1(Card card) {
        ImageView imageView;
        String h = ri0.h(card, 20023);
        if (h != null && (imageView = this.I) != null) {
            ((hi6) com.bumptech.glide.a.v(V()).y(h).e0(R.drawable.svg_icon_default_avatar)).Y0(yw1.j()).a(xi6.x0()).H0(imageView);
        }
    }

    public final void q1() {
        TextView textView;
        Card P5;
        Card j = this.C.j();
        if (j != null) {
            ImageView imageView = this.I;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.svg_icon_default_avatar);
            }
            TextView textView2 = this.H;
            if (textView2 != null) {
                textView2.setText(ri0.B(j));
            }
            RxFragment rxFragment = (RxFragment) this.d.get();
            if (rxFragment != null) {
                if (!(rxFragment instanceof YtbPlaylistFragment)) {
                    rxFragment = null;
                }
                YtbPlaylistFragment ytbPlaylistFragment = (YtbPlaylistFragment) rxFragment;
                if (ytbPlaylistFragment != null && (P5 = ytbPlaylistFragment.P5()) != null) {
                    p1(P5);
                    return;
                }
                return;
            }
            return;
        }
        ImageView imageView2 = this.I;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.svg_icon_default_avatar);
        }
        List<Card> list = this.r.subcard;
        cr3.e(list, "card.subcard");
        Card card = (Card) CollectionsKt___CollectionsKt.b0(list, 0);
        if (card != null && (textView = this.H) != null) {
            textView.setText(ri0.B(card));
        }
    }

    @Override // o.ew5, o.bw0, o.xc3
    public void s(int i, View view) {
        View view2;
        TextView textView;
        TextView textView2;
        View view3;
        ImageView imageView;
        View findViewById;
        View findViewById2;
        super.s(i, view);
        TextView textView3 = null;
        if (view != null) {
            view2 = view.findViewById(R.id.download_all_button);
        } else {
            view2 = null;
        }
        this.D = view2;
        if (view != null) {
            textView = (TextView) view.findViewById(R.id.playlistCount);
        } else {
            textView = null;
        }
        this.E = textView;
        if (view != null) {
            textView2 = (TextView) view.findViewById(R.id.title);
        } else {
            textView2 = null;
        }
        this.F = textView2;
        if (view != null) {
            view3 = view.findViewById(R.id.playlist_bar);
        } else {
            view3 = null;
        }
        this.G = view3;
        if (view != null) {
            imageView = (ImageView) view.findViewById(R.id.iv_video_avatar);
        } else {
            imageView = null;
        }
        this.I = imageView;
        if (view != null) {
            textView3 = (TextView) view.findViewById(R.id.tv_video_title);
        }
        this.H = textView3;
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: o.iu5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    PlayerListInfoViewHolder.l1(PlayerListInfoViewHolder.this, view4);
                }
            });
        }
        if (view != null && (findViewById2 = view.findViewById(R.id.more_menu)) != null) {
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: o.ju5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    PlayerListInfoViewHolder.m1(PlayerListInfoViewHolder.this, view4);
                }
            });
        }
        if (view != null && (findViewById = view.findViewById(R.id.listen_all_button)) != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.ku5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    PlayerListInfoViewHolder.n1(PlayerListInfoViewHolder.this, view4);
                }
            });
        }
        ImageView imageView2 = this.I;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: o.lu5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    PlayerListInfoViewHolder.o1(PlayerListInfoViewHolder.this, view4);
                }
            });
        }
    }
}
