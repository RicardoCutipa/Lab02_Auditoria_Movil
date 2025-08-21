package o;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.ads.AdFlavor;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.base.view.AdxBannerContainer;
import com.snaptube.mixed_list.carouselview.ViewPagerBanner;
import com.snaptube.premium.R;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
/* loaded from: classes4.dex */
public class y7 extends aj0 {
    @Inject
    zc3 q;
    public Card r;
    public View s;
    public List t;
    public List u;
    public aa v;
    public ViewGroup.OnHierarchyChangeListener w;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RxBus.d().i(new RxBus.d(1052, v7.e(y7.this.r), (Object) null));
        }
    }

    /* loaded from: classes4.dex */
    public class b extends c10 {
        public b() {
        }

        @Override // o.c10, o.aa
        public void onAdFill(String str, String str2, String str3) {
            boolean z = false;
            for (AdView adView : y7.this.t) {
                if (TextUtils.equals(str, adView.getPlacementAlias()) && y7.this.u != null && !y7.this.u.contains(adView)) {
                    y7.this.u.add(adView);
                    z = true;
                }
            }
            if (z) {
                y7.this.x0();
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void e(y7 y7Var);
    }

    public y7(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.v = new b();
        this.w = new c();
        ((d) fb1.a(view.getContext())).e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0() {
        int i = 0;
        s0(h0(false, null, null));
        ViewGroup.LayoutParams layoutParams = this.s.getLayoutParams();
        List list = this.u;
        if (list != null && list.size() > 0) {
            i = -2;
        }
        layoutParams.height = i;
        this.s.setLayoutParams(layoutParams);
    }

    @Override // o.aj0
    public List h0(boolean z, List list, View view) {
        if (this.u == null) {
            return Collections.emptyList();
        }
        return new ArrayList(this.u);
    }

    @Override // o.aj0
    public ql5 i0(boolean z) {
        return new ql5(1200, 627);
    }

    @Override // o.aj0
    public ViewPagerBanner j0(View view) {
        ViewPagerBanner j0 = super.j0(view);
        j0.setShouldHandleClick(false);
        return j0;
    }

    @Override // o.aj0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        List<Card> list = card.subcard;
        if (list != null && list.size() > 0) {
            if (card == this.r) {
                return;
            }
            this.r = card;
            this.t = new ArrayList();
            this.u = new ArrayList();
            ArrayList<Card> arrayList = new ArrayList();
            arrayList.addAll(list);
            for (Card card2 : arrayList) {
                String e = v7.e(card2);
                AdView adView = new AdView(V());
                adView.setOnHierarchyChangeListener(this.w);
                adView.setPlacementAlias(e);
                adView.setLayoutId(AdFlavor.BIG_ONLY_COVER_OLD.resId);
                adView.setAdListener(this.v);
                adView.o0();
                this.t.add(adView);
                if (this.q.a(e)) {
                    this.u.add(adView);
                }
            }
            x0();
            return;
        }
        this.t = null;
    }

    @Override // o.aj0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.s = view;
        view.findViewById(R.id.btn_remove_ad).setOnClickListener(new a());
    }

    @Override // o.aj0
    public void n0(int i) {
    }

    /* loaded from: classes4.dex */
    public class c implements ViewGroup.OnHierarchyChangeListener {
        public c() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == null) {
                return;
            }
            if (view2 instanceof AdxBannerContainer) {
                ((AdxBannerContainer) view2).setOnHierarchyChangeListener(this);
            }
            View findViewById = view.findViewById(R.id.ad_label_and_remove);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
        }
    }

    @Override // o.aj0
    public void l0(View view, int i) {
    }
}
