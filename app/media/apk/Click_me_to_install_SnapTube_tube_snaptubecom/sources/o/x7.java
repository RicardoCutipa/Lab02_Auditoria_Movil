package o;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.snaptube.ads.AdFlavor;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.ads.view.AdPlayerContainer;
import com.snaptube.base.view.AdxBannerContainer;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.playback.detail.FeedVideoDetailPlaybackControllerImpl;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.lang.ref.WeakReference;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.sc;
/* loaded from: classes4.dex */
public class x7 extends sk3 {
    public final AdView.d A;
    public final AdView.c B;
    public AdPlayerContainer.g C;
    public AdView n;

    /* renamed from: o  reason: collision with root package name */
    public Card f676o;
    public boolean p;
    public View q;
    public TextView r;
    public sc s;
    public long t;
    public Handler u;
    public WeakReference v;
    public WeakReference w;
    public sa3 x;
    public Runnable y;
    public RecyclerView.q z;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (x7.this.itemView.getAlpha() > 0.5f) {
                x7.this.H0();
            } else {
                x7.this.I0();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends RecyclerView.q {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 0) {
                if (!x7.this.p) {
                    x7 x7Var = x7.this;
                    x7Var.u.postDelayed(x7Var.y, 50L);
                    return;
                }
                x7.this.I0();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements AdView.d {
        public c() {
        }

        @Override // com.snaptube.ads.nativead.AdView.d
        public void a() {
            x7.this.J0();
        }

        @Override // com.snaptube.ads.nativead.AdView.d
        public void onAdShow() {
            x7 x7Var = x7.this;
            x7Var.u.removeCallbacks(x7Var.y);
            x7 x7Var2 = x7.this;
            x7Var2.u.post(x7Var2.y);
        }
    }

    /* loaded from: classes4.dex */
    public class d implements AdView.c {
        public d() {
        }

        @Override // com.snaptube.ads.nativead.AdView.c
        public void a(PubnativeAdModel pubnativeAdModel) {
            w7.a.c((gu4) x7.this.w.get(), x7.this.getBindingAdapterPosition());
        }
    }

    /* loaded from: classes4.dex */
    public class e implements AdPlayerContainer.g {
        public e() {
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public /* synthetic */ void a() {
            cb.c(this);
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public /* synthetic */ void b() {
            cb.f(this);
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public /* synthetic */ void c() {
            cb.b(this);
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public /* synthetic */ void d(float f) {
            cb.e(this, f);
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public /* synthetic */ void e(ExoPlaybackException exoPlaybackException) {
            cb.d(this, exoPlaybackException);
        }

        @Override // com.snaptube.ads.view.AdPlayerContainer.g
        public void f() {
            if (x7.this.G0() && (x7.this.d.get() instanceof td3)) {
                ((td3) x7.this.d.get()).M1(x7.this.getAdapterPosition(), true);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class f implements View.OnAttachStateChangeListener {
        public f() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (x7.this.v.get() != null) {
                ((RecyclerView) x7.this.v.get()).addOnScrollListener(x7.this.z);
            }
            x7 x7Var = x7.this;
            AdView adView = x7Var.n;
            if (adView != null) {
                adView.setAdShowListener(x7Var.A);
                x7 x7Var2 = x7.this;
                x7Var2.n.setOnAdRemoveListener(x7Var2.B);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (x7.this.v.get() != null) {
                ((RecyclerView) x7.this.v.get()).removeOnScrollListener(x7.this.z);
            }
            AdView adView = x7.this.n;
            if (adView != null) {
                adView.setAdShowListener(null);
                x7.this.n.setOnAdRemoveListener(null);
            }
            x7.this.I0();
        }
    }

    /* loaded from: classes4.dex */
    public class g implements sc.b {
        public g() {
        }

        @Override // o.sc.b
        public void a(boolean z) {
            x7.this.p = false;
            x7.this.s = null;
            if (x7.this.q != null) {
                x7.this.q.setVisibility(8);
            }
            if (z && (x7.this.d.get() instanceof td3)) {
                ((td3) x7.this.d.get()).M1(x7.this.getAdapterPosition(), true);
            }
        }

        @Override // o.sc.b
        public void b(long j) {
            x7.this.y0();
            c(j);
        }

        @Override // o.sc.b
        public void c(long j) {
            x7.this.r.setText(x7.this.V().getString(R.string.ad_close, Long.valueOf(j / 1000)));
            x7.this.q.setVisibility(0);
        }
    }

    public x7(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.u = new Handler(Looper.getMainLooper());
        this.y = new a();
        this.z = new b();
        this.A = new c();
        this.B = new d();
        this.C = new e();
        this.x = qs5.d(rxFragment, false);
        if (rxFragment instanceof MixedListFragment) {
            MixedListFragment mixedListFragment = (MixedListFragment) rxFragment;
            this.v = new WeakReference(mixedListFragment.w3());
            this.w = new WeakReference(mixedListFragment.o3());
        }
        view.addOnAttachStateChangeListener(new f());
    }

    public static int[] C0(int i) {
        return null;
    }

    public static int z0(int i) {
        if (i != 6) {
            if (i != 12) {
                if (i != 24) {
                    if (i != 28) {
                        if (i != 9005) {
                            if (i != 30) {
                                if (i != 31) {
                                    if (i != 33) {
                                        if (i != 34) {
                                            return -1;
                                        }
                                        return R.layout.card_ad_unit_youtube_details_top_banner;
                                    }
                                    return R.layout.card_ad_unit_search_result_recommend_1;
                                }
                                return R.layout.card_ad_unit_empty_fullscreen;
                            }
                            return R.layout.card_empty;
                        }
                        return R.layout.card_ad_youtube_video_details_banner;
                    }
                    return R.layout.card_ad_unit;
                }
                return R.layout.card_ad_unit_for_discovery_3;
            }
            return R.layout.card_ad_search_video_result;
        }
        return R.layout.card_ad_unit_for_discovery_list_new;
    }

    public final long A0() {
        if (F0()) {
            return wd.e();
        }
        if (E0(this.f676o)) {
            return 0L;
        }
        return wd.f();
    }

    public final View B0() {
        if (this.q == null) {
            View inflate = LayoutInflater.from(V()).inflate(R.layout.ad_tag_close, (ViewGroup) this.itemView, false);
            this.q = inflate;
            this.r = (TextView) inflate.findViewById(R.id.ad_text_label);
        }
        return this.q;
    }

    public boolean D0(Card card) {
        if (this.v.get() != null && G0()) {
            return true;
        }
        return E0(card);
    }

    public final boolean E0(Card card) {
        if (this.f676o == card && this.n.b0()) {
            View findViewById = this.n.findViewById(R.id.nativeAdPlayerContainer);
            if (!(findViewById instanceof AdPlayerContainer)) {
                return false;
            }
            AdPlayerContainer adPlayerContainer = (AdPlayerContainer) findViewById;
            String videoUrl = adPlayerContainer.getVideoUrl();
            String adVastUrl = adPlayerContainer.getAdVastUrl();
            if (!TextUtils.isEmpty(videoUrl) || !TextUtils.isEmpty(adVastUrl)) {
                return true;
            }
        }
        return false;
    }

    public final boolean F0() {
        if (this.n != null) {
            for (int i = 0; i < this.n.getChildCount(); i++) {
                View childAt = this.n.getChildAt(i);
                if ((childAt instanceof AdxBannerContainer) && childAt.getVisibility() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean G0() {
        return false;
    }

    public void H0() {
        if (this.v.get() != null && this.s == null && G0() && this.n.getVisibility() == 0) {
            long A0 = A0();
            this.t = A0;
            if (A0 <= 0) {
                if (E0(this.f676o)) {
                    AdPlayerContainer adPlayerContainer = (AdPlayerContainer) this.n.findViewById(R.id.nativeAdPlayerContainer);
                    adPlayerContainer.b0(this.C);
                    adPlayerContainer.y0();
                    return;
                }
                return;
            }
            this.p = true;
            sc scVar = new sc(A0, -1000L, 0L, new g());
            this.s = scVar;
            scVar.h();
        }
    }

    public void I0() {
        View findViewById = this.n.findViewById(R.id.nativeAdPlayerContainer);
        if (findViewById instanceof AdPlayerContainer) {
            ((AdPlayerContainer) findViewById).w0(this.C);
        }
        if (this.v.get() != null && this.itemView.getAlpha() < 1.0f) {
            this.u.removeCallbacks(this.y);
            sc scVar = this.s;
            if (scVar != null) {
                scVar.i();
                this.s = null;
            }
        }
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        int z0;
        String placementAlias = this.n.getPlacementAlias();
        String g2 = v7.g(20016, card);
        if (!TextUtils.isEmpty(placementAlias) && !placementAlias.equals(g2)) {
            this.n.removeAllViews();
        }
        this.n.setParams(v7.f(card));
        this.n.setCtaViewIds(C0(card.cardId.intValue()));
        AdFlavor findByFlavor = AdFlavor.findByFlavor(ri0.f(card, 40002));
        if (findByFlavor != null) {
            z0 = findByFlavor.resId;
        } else {
            z0 = z0(card.cardId.intValue());
        }
        this.n.setLayoutId(z0);
        this.n.setPlacementAlias(g2);
        this.n.setAdMaxWidth(328);
        if (card.cardId.intValue() == 34) {
            this.n.setAdMargins(16, 8, 16, 4);
        } else if (card.cardId.intValue() == 12) {
            this.n.setAdMargins(16, 8, 16, 8);
        } else if (card.cardId.intValue() == 28) {
            this.n.setAdMargins(16, 8, 16, 16);
        } else {
            this.n.setAdMargins(16, 16, 16, 16);
        }
        this.n.setIndex(getBindingAdapterPosition());
        this.n.S = ((gu4) this.w.get()).t();
        this.n.o0();
        this.f676o = card;
    }

    @Override // o.xc3
    public void s(int i, View view) {
        if (view instanceof AdView) {
            this.n = (AdView) view;
        } else {
            this.n = (AdView) view.findViewById(R.id.adview);
        }
        this.n.setUseFeedPlayer(this.x instanceof FeedVideoDetailPlaybackControllerImpl);
        this.n.setAtFeedStream(true);
        this.n.setRxFragment(W());
    }

    public final void y0() {
        View B0 = B0();
        if (B0.getParent() != this.n) {
            if (B0.getParent() != null) {
                ((ViewGroup) B0.getParent()).removeView(B0);
            }
            this.n.addView(B0);
        }
        if (this.r.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.r.getLayoutParams();
            int b2 = jk1.b(V(), 12);
            if (F0()) {
                b2 = jk1.b(V(), 80);
            }
            layoutParams.rightMargin = b2;
            layoutParams.setMarginEnd(b2);
            this.r.setLayoutParams(layoutParams);
        }
        B0.setVisibility(0);
    }

    public void J0() {
    }
}
