package com.snaptube.premium.playback;

import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.premium.playback.PlaylistViewModel;
import com.snaptube.premium.youtube.b;
import com.snaptube.premium.youtube.comment.a;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o.cr3;
import o.cz4;
import o.dd8;
import o.dl1;
import o.gt8;
import o.lh3;
import o.qr7;
import o.ri0;
import o.vu2;
import o.w3;
import o.zr7;
import rx.c;
/* loaded from: classes4.dex */
public final class PlaylistViewModel extends gt8 {
    public String a;
    public qr7 b;
    public final cz4 c;
    public final cz4 d;

    public PlaylistViewModel() {
        cz4 cz4Var = new cz4();
        this.c = cz4Var;
        this.d = cz4Var;
    }

    public static final void V(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void W(PlaylistViewModel playlistViewModel, Throwable th) {
        cr3.f(playlistViewModel, "this$0");
        playlistViewModel.c.m(Boolean.FALSE);
        String message = th.getMessage();
        ProductionEnv.d("YtbPlaylistFragment", "loadRecommendVideos failed:" + message);
    }

    public final cz4 N() {
        return this.d;
    }

    public final void S(Card card, WeakReference weakReference, b.C0449b c0449b) {
        lh3 lh3Var;
        RxBus.d().i(new RxBus.d(1263, card));
        if (weakReference != null && (lh3Var = (lh3) weakReference.get()) != null) {
            VideoDetailInfo videoDetailInfo = new VideoDetailInfo();
            videoDetailInfo.l = ri0.B(card);
            lh3Var.N(videoDetailInfo);
            if (c0449b != null) {
                c0449b.y(lh3Var.l0(), card);
            }
        }
        this.a = ri0.h(card, 20061);
    }

    public final void T(final dl1 dl1Var, final WeakReference weakReference, final b.C0449b c0449b, final a aVar) {
        cr3.f(dl1Var, "detailDataProvider");
        cr3.f(aVar, "recommendCardsViewModel");
        zr7.a(this.b);
        c c = dl1Var.c(false);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.playback.PlaylistViewModel$loadRecommendVideos$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ListPageResponse) obj);
                return dd8.a;
            }

            public final void invoke(ListPageResponse listPageResponse) {
                Object obj;
                cz4 cz4Var;
                List<Card> list = listPageResponse.card;
                List arrayList = new ArrayList();
                cr3.e(list, "cards");
                arrayList.addAll(list);
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    Integer num = ((Card) obj).cardId;
                    if (num != null && 1183 == num.intValue()) {
                        break;
                    }
                }
                Card card = (Card) obj;
                if (card != null) {
                    this.S(card, weakReference, c0449b);
                    arrayList.remove(card);
                }
                a.this.b0(dl1Var.l(), arrayList, listPageResponse.nextOffset);
                cz4Var = this.c;
                cz4Var.m(Boolean.TRUE);
                ProductionEnv.d("YtbPlaylistFragment", "loadRecommendVideos success");
            }
        };
        this.b = c.s0(new w3() { // from class: o.pw5
            @Override // o.w3
            public final void call(Object obj) {
                PlaylistViewModel.V(vu2.this, obj);
            }
        }, new w3() { // from class: o.qw5
            @Override // o.w3
            public final void call(Object obj) {
                PlaylistViewModel.W(PlaylistViewModel.this, (Throwable) obj);
            }
        });
    }
}
