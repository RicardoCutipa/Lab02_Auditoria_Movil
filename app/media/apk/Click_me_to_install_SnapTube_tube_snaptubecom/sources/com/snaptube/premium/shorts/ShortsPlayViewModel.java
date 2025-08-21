package com.snaptube.premium.shorts;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.model.ReelCommand;
import com.snaptube.dataadapter.model.ReelWatchEndpoint;
import com.snaptube.dataadapter.model.ReelWatchInfo;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.premium.app.d;
import com.snaptube.premium.shorts.ShortsPlayViewModel;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardData;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import com.wandoujia.em.common.protomodel.VideoCardData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import o.bi;
import o.cr3;
import o.ei0;
import o.fb1;
import o.gm8;
import o.hc7;
import o.it8;
import o.li0;
import o.mo2;
import o.nf1;
import o.nn1;
import o.pu2;
import o.q18;
import o.ri0;
import o.t34;
import o.uu0;
import o.vu0;
import o.vu2;
import o.zt7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.c;
/* loaded from: classes4.dex */
public final class ShortsPlayViewModel extends bi {
    public static final a j = new a(null);
    public static volatile String k;
    @Inject
    public IYouTubeDataAdapter b;
    public final hc7 c;
    public final LiveData d;
    public final hc7 e;
    public final LiveData f;
    public boolean g;
    public String h;
    public final HashSet i;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortsPlayViewModel(@NotNull Application application) {
        super(application);
        cr3.f(application, MimeTypes.BASE_TYPE_APPLICATION);
        ((d) fb1.c(application)).Z(this);
        hc7 hc7Var = new hc7();
        this.c = hc7Var;
        this.d = hc7Var;
        hc7 hc7Var2 = new hc7();
        this.e = hc7Var2;
        this.f = hc7Var2;
        this.g = true;
        this.i = new HashSet();
    }

    public static final PagedList j0(ShortsPlayViewModel shortsPlayViewModel, String str) {
        String str2;
        cr3.f(shortsPlayViewModel, "this$0");
        cr3.f(str, "$continuation");
        PagedList<ReelCommand> reelWatchList = shortsPlayViewModel.w0().reelWatchList(str);
        Continuation continuation = reelWatchList.getContinuation();
        if (continuation != null) {
            str2 = continuation.getToken();
        } else {
            str2 = null;
        }
        k = str2;
        return reelWatchList;
    }

    public static final c k0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final Boolean l0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final Card m0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Card) vu2Var.invoke(obj);
    }

    public static final ListPageResponse n0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (ListPageResponse) vu2Var.invoke(obj);
    }

    public static final ReelWatchInfo s0(ShortsPlayViewModel shortsPlayViewModel) {
        cr3.f(shortsPlayViewModel, "this$0");
        return shortsPlayViewModel.w0().reelItemWatchV2("", "", Boolean.TRUE).getData();
    }

    public static final c t0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public final Card f0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("id");
        String string2 = bundle.getString(IntentUtil.POS);
        if (string2 == null) {
            string2 = "";
        }
        int i = bundle.getInt("height");
        int i2 = bundle.getInt("width");
        if (string == null || string.length() == 0) {
            return null;
        }
        String string3 = bundle.getString(IntentUtil.COVER_URL);
        String string4 = bundle.getString(IntentUtil.VIDEO_TITLE);
        VideoDetailInfo videoDetailInfo = new VideoDetailInfo();
        videoDetailInfo.b = string;
        videoDetailInfo.n = gm8.c(string);
        videoDetailInfo.q = string3;
        videoDetailInfo.l = string4;
        videoDetailInfo.P = bundle.getString("query");
        videoDetailInfo.Q = bundle.getString("query_from");
        Thumbnail build = Thumbnail.builder().url(string3).width(i2).height(i).build();
        String str = videoDetailInfo.n;
        cr3.e(str, "videoDetailInfo.videoUrl");
        String str2 = videoDetailInfo.l;
        String str3 = videoDetailInfo.b;
        cr3.e(str3, "videoDetailInfo.videoId");
        return ei0.x().z(new VideoCardData(videoDetailInfo)).a(gm8.d(str, str2, build, str3, string2).toUri(1)).g(20002, string3).e(10006, i2).e(10007, i).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, string4).w(1503).k();
    }

    public final void g0(String str) {
        if (q0()) {
            return;
        }
        mo2.J(mo2.M(mo2.I(mo2.g(mo2.E(new ShortsPlayViewModel$fetchSeedRequest$1(this, str, null)), new ShortsPlayViewModel$fetchSeedRequest$2(null)), nn1.b()), new ShortsPlayViewModel$fetchSeedRequest$3(this, null)), it8.a(this));
    }

    public final void h0(String str) {
        cr3.f(str, "id");
        if (this.i.contains(str)) {
            ProductionEnv.d("ShortsPlayViewModel", "fetchVideoInfo intercept, pending request " + str);
            return;
        }
        ProductionEnv.d("ShortsPlayViewModel", "fetchVideoInfo start " + str);
        mo2.J(mo2.M(mo2.L(mo2.N(mo2.I(mo2.g(mo2.E(new ShortsPlayViewModel$fetchVideoInfo$1(this, str, null)), new ShortsPlayViewModel$fetchVideoInfo$2(null)), nn1.b()), new ShortsPlayViewModel$fetchVideoInfo$3(this, str, null)), new ShortsPlayViewModel$fetchVideoInfo$4(this, str, null)), new ShortsPlayViewModel$fetchVideoInfo$5(this, str, null)), it8.a(this));
        g0(str);
    }

    public final c i0(final String str, final String str2) {
        c K = c.K(new Callable() { // from class: o.p97
            @Override // java.util.concurrent.Callable
            public final Object call() {
                PagedList j0;
                j0 = ShortsPlayViewModel.j0(ShortsPlayViewModel.this, str);
                return j0;
            }
        });
        final ShortsPlayViewModel$fetchWatchList$2 shortsPlayViewModel$fetchWatchList$2 = new vu2() { // from class: com.snaptube.premium.shorts.ShortsPlayViewModel$fetchWatchList$2
            @Override // o.vu2
            public final c<? extends ReelCommand> invoke(PagedList<ReelCommand> pagedList) {
                return c.I(pagedList.getItems());
            }
        };
        c F = K.F(new pu2() { // from class: o.q97
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c k0;
                k0 = ShortsPlayViewModel.k0(vu2.this, obj);
                return k0;
            }
        });
        final ShortsPlayViewModel$fetchWatchList$3 shortsPlayViewModel$fetchWatchList$3 = new ShortsPlayViewModel$fetchWatchList$3(this);
        c C = F.C(new pu2() { // from class: o.r97
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean l0;
                l0 = ShortsPlayViewModel.l0(vu2.this, obj);
                return l0;
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.shorts.ShortsPlayViewModel$fetchWatchList$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            @Nullable
            public final Card invoke(ReelCommand reelCommand) {
                cr3.e(reelCommand, "it");
                return gm8.f(reelCommand, str2);
            }
        };
        c O0 = C.S(new pu2() { // from class: o.s97
            @Override // o.pu2
            public final Object call(Object obj) {
                Card m0;
                m0 = ShortsPlayViewModel.m0(vu2.this, obj);
                return m0;
            }
        }).O0();
        final ShortsPlayViewModel$fetchWatchList$5 shortsPlayViewModel$fetchWatchList$5 = new vu2() { // from class: com.snaptube.premium.shorts.ShortsPlayViewModel$fetchWatchList$5
            @Override // o.vu2
            public final ListPageResponse invoke(List<Card> list) {
                String str3;
                ListPageResponse.Builder card = new ListPageResponse.Builder().card(list);
                str3 = ShortsPlayViewModel.k;
                return card.nextOffset(str3).build();
            }
        };
        c S = O0.S(new pu2() { // from class: o.t97
            @Override // o.pu2
            public final Object call(Object obj) {
                ListPageResponse n0;
                n0 = ShortsPlayViewModel.n0(vu2.this, obj);
                return n0;
            }
        });
        cr3.e(S, "pos: String): Observable…         .build()\n      }");
        return S;
    }

    public final boolean o0(ReelCommand reelCommand) {
        String str;
        if (reelCommand != null) {
            ReelWatchEndpoint reelWatchEndpoint = reelCommand.getReelWatchEndpoint();
            if (reelWatchEndpoint != null) {
                str = reelWatchEndpoint.getVideoId();
            } else {
                str = null;
            }
            if (str != null && str.length() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // o.gt8
    public void onCleared() {
        super.onCleared();
        String str = this.h;
        if (str != null) {
            zt7.a.e(str);
        }
    }

    public final List p0(Bundle bundle) {
        String str;
        List<Card> a2;
        ArrayList arrayList = null;
        if (bundle != null) {
            str = bundle.getString("key.sync_list.shorts_play");
        } else {
            str = null;
        }
        this.h = str;
        if (str != null) {
            t34 b = zt7.a.b(str);
            if (b != null && (a2 = b.a()) != null) {
                arrayList = new ArrayList();
                for (Card card : a2) {
                    Card x0 = x0(card);
                    if (x0 != null) {
                        arrayList.add(x0);
                    }
                }
            }
            if (arrayList != null) {
                return arrayList;
            }
        }
        Card f0 = f0(bundle);
        if (f0 != null) {
            return uu0.d(f0);
        }
        return vu0.j();
    }

    public final boolean q0() {
        boolean z;
        String str = k;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final c r0(final String str) {
        cr3.f(str, IntentUtil.POS);
        if (q0()) {
            String str2 = k;
            cr3.c(str2);
            return i0(str2, str).x0(q18.c);
        }
        c K = c.K(new Callable() { // from class: o.u97
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ReelWatchInfo s0;
                s0 = ShortsPlayViewModel.s0(ShortsPlayViewModel.this);
                return s0;
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.shorts.ShortsPlayViewModel$getListObserver$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public final c<? extends ListPageResponse> invoke(ReelWatchInfo reelWatchInfo) {
                c<? extends ListPageResponse> i0;
                ShortsPlayViewModel shortsPlayViewModel = ShortsPlayViewModel.this;
                String sequenceContinuation = reelWatchInfo.getSequenceContinuation();
                cr3.e(sequenceContinuation, "it.sequenceContinuation");
                i0 = shortsPlayViewModel.i0(sequenceContinuation, str);
                return i0;
            }
        };
        return K.F(new pu2() { // from class: o.v97
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c t0;
                t0 = ShortsPlayViewModel.t0(vu2.this, obj);
                return t0;
            }
        }).x0(q18.c);
    }

    public final LiveData u0() {
        return this.f;
    }

    public final LiveData v0() {
        return this.d;
    }

    public final IYouTubeDataAdapter w0() {
        IYouTubeDataAdapter iYouTubeDataAdapter = this.b;
        if (iYouTubeDataAdapter != null) {
            return iYouTubeDataAdapter;
        }
        cr3.w("youtubeAdapter");
        return null;
    }

    public final Card x0(Card card) {
        ei0 w = li0.f(card).w(1503);
        CardData cardData = card.data;
        if (cardData == null || !(cardData instanceof VideoCardData)) {
            String C = ri0.C(card);
            if (C != null && C.length() != 0) {
                VideoDetailInfo videoDetailInfo = new VideoDetailInfo();
                videoDetailInfo.b = C;
                videoDetailInfo.n = gm8.c(C);
                videoDetailInfo.q = ri0.n(card);
                videoDetailInfo.l = ri0.B(card);
                w.z(new VideoCardData(videoDetailInfo));
            } else {
                return null;
            }
        }
        return w.k();
    }

    public final void y0() {
        if (q0() && this.g) {
            this.g = false;
            this.e.m(Boolean.TRUE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
        if (r3 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
        if (r6 == null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.wandoujia.em.common.protomodel.Card z0(android.os.Bundle r10, com.wandoujia.em.common.protomodel.Card r11, com.snaptube.dataadapter.model.ReelWatchInfo r12) {
        /*
            r9 = this;
            java.lang.String r0 = "card"
            o.cr3.f(r11, r0)
            java.lang.String r0 = "reelWatchInfo"
            o.cr3.f(r12, r0)
            o.ei0 r0 = o.li0.f(r11)
            if (r10 == 0) goto L18
            java.lang.String r1 = "pos"
            java.lang.String r10 = r10.getString(r1)
            if (r10 != 0) goto L1a
        L18:
            java.lang.String r10 = ""
        L1a:
            com.snaptube.exoplayer.impl.VideoDetailInfo r11 = o.li0.g(r11)
            if (r11 == 0) goto Lc8
            com.snaptube.dataadapter.model.NavigationEndpoint r1 = r12.getChannelNavigation()
            java.lang.String r2 = r12.getChannelTitle()
            android.content.Intent r1 = o.d79.a2(r1, r10, r2)
            r2 = 0
            if (r1 == 0) goto L34
            java.lang.String r1 = o.yp3.a(r1)
            goto L35
        L34:
            r1 = r2
        L35:
            java.lang.String r3 = r11.l
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L4f
            java.lang.String r6 = "title"
            o.cr3.e(r3, r6)
            int r6 = r3.length()
            if (r6 <= 0) goto L48
            r6 = 1
            goto L49
        L48:
            r6 = 0
        L49:
            if (r6 == 0) goto L4c
            goto L4d
        L4c:
            r3 = r2
        L4d:
            if (r3 != 0) goto L53
        L4f:
            java.lang.String r3 = r12.getTitle()
        L53:
            r11.l = r3
            com.snaptube.exoplayer.impl.VideoCreator r3 = new com.snaptube.exoplayer.impl.VideoCreator
            r3.<init>()
            java.lang.String r6 = r3.a()
            java.lang.String r7 = "channelThumbnail"
            if (r6 == 0) goto L74
            java.lang.String r8 = "avatar"
            o.cr3.e(r6, r8)
            int r8 = r6.length()
            if (r8 <= 0) goto L6e
            r4 = 1
        L6e:
            if (r4 == 0) goto L71
            goto L72
        L71:
            r6 = r2
        L72:
            if (r6 != 0) goto L83
        L74:
            java.util.List r4 = r12.getChannelThumbnail()
            if (r4 == 0) goto L82
            o.cr3.e(r4, r7)
            java.lang.String r6 = o.gm8.b(r4)
            goto L83
        L82:
            r6 = r2
        L83:
            r3.e(r6)
            r3.f(r1)
            r11.H = r3
            java.lang.String r3 = r11.n
            java.lang.String r4 = "videoUrl"
            o.cr3.e(r3, r4)
            java.lang.String r4 = r11.l
            java.util.List r12 = r12.getChannelThumbnail()
            if (r12 == 0) goto La1
            o.cr3.e(r12, r7)
            com.snaptube.dataadapter.model.Thumbnail r2 = o.gm8.a(r12)
        La1:
            java.lang.String r12 = r11.b
            java.lang.String r5 = "videoId"
            o.cr3.e(r12, r5)
            android.content.Intent r10 = o.gm8.d(r3, r4, r2, r12, r10)
            com.wandoujia.em.common.protomodel.VideoCardData r12 = new com.wandoujia.em.common.protomodel.VideoCardData
            r12.<init>(r11)
            o.ei0 r12 = r0.z(r12)
            java.lang.String r10 = o.d79.W0(r10)
            o.ei0 r10 = r12.a(r10)
            com.snaptube.exoplayer.impl.VideoCreator r11 = r11.H
            java.lang.String r11 = r11.a()
            r12 = 20023(0x4e37, float:2.8058E-41)
            r10.h(r12, r11, r1)
        Lc8:
            com.wandoujia.em.common.protomodel.Card r10 = r0.k()
            java.lang.String r11 = "cardBuilder.build()"
            o.cr3.e(r10, r11)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.shorts.ShortsPlayViewModel.z0(android.os.Bundle, com.wandoujia.em.common.protomodel.Card, com.snaptube.dataadapter.model.ReelWatchInfo):com.wandoujia.em.common.protomodel.Card");
    }
}
