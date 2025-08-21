package com.snaptube.premium.movie.ui.base;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.base.ui.StSwipeRefreshLayout;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.movie.datasource.Status;
import com.snaptube.premium.movie.ui.base.BaseListFragment;
import com.trello.rxlifecycle.components.RxFragment;
import kotlin.Metadata;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.a50;
import o.cr3;
import o.cz4;
import o.d14;
import o.dd8;
import o.ee6;
import o.fb1;
import o.jk1;
import o.l24;
import o.m54;
import o.nf1;
import o.rd5;
import o.s35;
import o.tu2;
import o.vf3;
import o.xz0;
import o.yv6;
import o.zf3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000 ¦\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002§\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u0005J\u0019\u0010\u001d\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u00020\u001bH$¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010#\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020(H\u0004¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020(H\u0004¢\u0006\u0004\b,\u0010*J\u000f\u0010-\u001a\u00020\u0006H&¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010/\u001a\u00020.H\u0014¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H&¢\u0006\u0004\b2\u00103J\u001f\u00106\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u00105\u001a\u000204H&¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020(H\u0004¢\u0006\u0004\b8\u0010*J\u000f\u00109\u001a\u00020%H\u0007¢\u0006\u0004\b9\u0010'J\u0017\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:H\u0014¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010\u0005J\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0005J\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\u0005J\u000f\u0010D\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\u0005J\u000f\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\u0005J\u0015\u0010H\u001a\b\u0012\u0004\u0012\u00020G0FH\u0004¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\b\u0012\u0004\u0012\u00020G0FH\u0004¢\u0006\u0004\bJ\u0010IR$\u0010R\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010b\u001a\u00020[8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010j\u001a\u0004\u0018\u00010c8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010r\u001a\u00020k8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u00105\u001a\u0002048\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010~\u001a\u00020.8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u00100\"\u0004\b|\u0010}R'\u0010\u0084\u0001\u001a\u00020\b8\u0004@\u0004X\u0084.¢\u0006\u0016\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0005\b\u0083\u0001\u0010\u000bR(\u0010\u008a\u0001\u001a\u00020:8\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0005\b\u0089\u0001\u0010=R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u0092\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R(\u0010\u0098\u0001\u001a\u00020\u001b8\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u0010\u001e\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001a\u0010\u009c\u0001\u001a\u00030\u0099\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R \u0010¢\u0001\u001a\u00030\u009d\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001¨\u0006¨\u0001"}, d2 = {"Lcom/snaptube/premium/movie/ui/base/BaseListFragment;", "Lcom/trello/rxlifecycle/components/RxFragment;", "Lo/yv6;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "<init>", "()V", "Lo/dd8;", "f3", "Landroid/view/View;", "root", "c3", "(Landroid/view/View;)V", "h3", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "k3", "i3", "H2", "Landroid/view/LayoutInflater;", "inflater", "e3", "(Landroid/view/View;Landroid/view/LayoutInflater;)V", "Z2", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "m3", "Lo/a50;", "T", "K2", "()Lo/a50;", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "P2", "()I", "", "g3", "()Z", "w3", "v3", "onLoadMore", "Lcom/snaptube/premium/movie/ui/base/a;", "J2", "()Lcom/snaptube/premium/movie/ui/base/a;", "Lo/ee6;", "I2", "()Lo/ee6;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "d3", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;)V", "M2", "S2", "Landroidx/constraintlayout/widget/ConstraintLayout;", TtmlNode.TAG_LAYOUT, "L2", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "T0", "onStart", "onPause", "onStop", "onDestroy", "Lo/cz4;", "Lo/s35;", "U2", "()Lo/cz4;", "R2", "", c.a, "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "url", "Lo/zf3;", "d", "Lo/zf3;", "W2", "()Lo/zf3;", "s3", "(Lo/zf3;)V", "sensorsTracker", "Lo/vf3;", "e", "Lo/vf3;", "V2", "()Lo/vf3;", "r3", "(Lo/vf3;)V", "screenViewReportInterceptor", "Lo/l24;", f.c, "Lo/l24;", "getReportDelegate", "()Lo/l24;", "setReportDelegate", "(Lo/l24;)V", "reportDelegate", "Lcom/snaptube/premium/base/ui/StSwipeRefreshLayout;", "g", "Lcom/snaptube/premium/base/ui/StSwipeRefreshLayout;", "X2", "()Lcom/snaptube/premium/base/ui/StSwipeRefreshLayout;", "t3", "(Lcom/snaptube/premium/base/ui/StSwipeRefreshLayout;)V", "swipeRefreshLayout", h.a, "Landroidx/recyclerview/widget/RecyclerView;", "T2", "()Landroidx/recyclerview/widget/RecyclerView;", "q3", "(Landroidx/recyclerview/widget/RecyclerView;)V", "i", "Lcom/snaptube/premium/movie/ui/base/a;", "N2", "n3", "(Lcom/snaptube/premium/movie/ui/base/a;)V", PubnativeInsightCrashModel.ERROR_ADAPTER, "j", "Landroid/view/View;", "O2", "()Landroid/view/View;", "o3", "backToTopButton", CampaignEx.JSON_KEY_AD_K, "Landroidx/constraintlayout/widget/ConstraintLayout;", "Q2", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "p3", "leftBottomLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "l", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout$d;", "m", "Lcom/google/android/material/appbar/AppBarLayout$d;", "appBarLayoutOnOffsetChangedListener", "n", "Lo/a50;", "Y2", "u3", "(Lo/a50;)V", "viewModel", "Lo/m54;", o.a, "Lo/m54;", "loadingHelper", "Lo/xz0;", TtmlNode.TAG_P, "Lo/xz0;", "getSubscriptions", "()Lo/xz0;", "subscriptions", "q", "Lo/s35;", "previousLoadMoreState", CampaignEx.JSON_KEY_AD_R, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public abstract class BaseListFragment extends RxFragment implements yv6, SwipeRefreshLayout.j {
    public static final a r = new a(null);
    public String c;
    public zf3 d;
    public vf3 e;
    public l24 f;
    public StSwipeRefreshLayout g;
    public RecyclerView h;
    public com.snaptube.premium.movie.ui.base.a i;
    public View j;
    public ConstraintLayout k;
    public AppBarLayout l;
    public AppBarLayout.d m;
    public a50 n;

    /* renamed from: o  reason: collision with root package name */
    public m54 f448o;
    public final xz0 p = new xz0();
    public s35 q;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends RecyclerView.q {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            cr3.f(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i, i2);
            BaseListFragment.this.w3();
        }
    }

    public static final void a3(BaseListFragment baseListFragment, View view) {
        cr3.f(baseListFragment, "this$0");
        baseListFragment.T2().scrollToPosition(0);
        baseListFragment.O2().setVisibility(8);
    }

    public static final void b3(BaseListFragment baseListFragment, AppBarLayout appBarLayout, int i) {
        int i2;
        cr3.f(baseListFragment, "this$0");
        Toolbar toolbar = (Toolbar) appBarLayout.findViewById(R.id.toolbar);
        if (toolbar != null && (toolbar.getLayoutParams() instanceof AppBarLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
            cr3.d(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
            if (((AppBarLayout.LayoutParams) layoutParams).a() != 0) {
                i2 = appBarLayout.getHeight();
                baseListFragment.Q2().setTranslationY((-i) - i2);
            }
        }
        i2 = 0;
        baseListFragment.Q2().setTranslationY((-i) - i2);
    }

    private final void c3(View view) {
        View findViewById = view.findViewById(16908298);
        cr3.e(findViewById, "root.findViewById(android.R.id.list)");
        q3((RecyclerView) findViewById);
        n3(J2());
        Y2().y(N2());
        d3(view, T2());
        T2().setAdapter(N2());
        H2();
    }

    private final void f3() {
        u3(K2());
    }

    private final void h3() {
        String path;
        if (TextUtils.isEmpty(this.c)) {
            path = "invalid-url";
        } else {
            path = Uri.parse(this.c).getPath();
        }
        W2().h(path, new ReportPropertyBuilder().setProperty("full_url", this.c));
    }

    public static final void j3(BaseListFragment baseListFragment, s35 s35Var) {
        cr3.f(baseListFragment, "this$0");
        m54 m54Var = baseListFragment.f448o;
        if (m54Var == null) {
            cr3.w("loadingHelper");
            m54Var = null;
        }
        if (m54Var.c() && !cr3.a(baseListFragment.q, s35Var) && cr3.a(s35Var, s35.c.b())) {
            baseListFragment.onLoadMore();
        }
    }

    public static final void l3(BaseListFragment baseListFragment, s35 s35Var) {
        cr3.f(baseListFragment, "this$0");
        if (!cr3.a(s35Var, s35.c.b())) {
            baseListFragment.X2().setRefreshing(false);
        }
    }

    public final void H2() {
        T2().addOnScrollListener(new b());
    }

    public abstract ee6 I2();

    public com.snaptube.premium.movie.ui.base.a J2() {
        cz4 s = Y2().s();
        I2();
        return new com.snaptube.premium.movie.ui.base.a(this, s, null);
    }

    public abstract a50 K2();

    public void L2(ConstraintLayout constraintLayout) {
        cr3.f(constraintLayout, TtmlNode.TAG_LAYOUT);
    }

    public final boolean M2() {
        return true;
    }

    public final com.snaptube.premium.movie.ui.base.a N2() {
        com.snaptube.premium.movie.ui.base.a aVar = this.i;
        if (aVar != null) {
            return aVar;
        }
        cr3.w(PubnativeInsightCrashModel.ERROR_ADAPTER);
        return null;
    }

    public final View O2() {
        View view = this.j;
        if (view != null) {
            return view;
        }
        cr3.w("backToTopButton");
        return null;
    }

    public int P2() {
        return R.layout.fragment_base_list;
    }

    public final ConstraintLayout Q2() {
        ConstraintLayout constraintLayout = this.k;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        cr3.w("leftBottomLayout");
        return null;
    }

    public final cz4 R2() {
        return Y2().s();
    }

    public final int S2() {
        return R.layout.no_network_tips_view;
    }

    @Override // o.yv6
    public void T0() {
        if (V2().b()) {
            h3();
        }
    }

    public final RecyclerView T2() {
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            return recyclerView;
        }
        cr3.w("recyclerView");
        return null;
    }

    public final cz4 U2() {
        return Y2().t();
    }

    public final vf3 V2() {
        vf3 vf3Var = this.e;
        if (vf3Var != null) {
            return vf3Var;
        }
        cr3.w("screenViewReportInterceptor");
        return null;
    }

    public final zf3 W2() {
        zf3 zf3Var = this.d;
        if (zf3Var != null) {
            return zf3Var;
        }
        cr3.w("sensorsTracker");
        return null;
    }

    public final StSwipeRefreshLayout X2() {
        StSwipeRefreshLayout stSwipeRefreshLayout = this.g;
        if (stSwipeRefreshLayout != null) {
            return stSwipeRefreshLayout;
        }
        cr3.w("swipeRefreshLayout");
        return null;
    }

    public final a50 Y2() {
        a50 a50Var = this.n;
        if (a50Var != null) {
            return a50Var;
        }
        cr3.w("viewModel");
        return null;
    }

    public final void Z2(View view) {
        AppBarLayout appBarLayout;
        View findViewById = view.findViewById(R.id.layout_left_bottom);
        cr3.e(findViewById, "root.findViewById(R.id.layout_left_bottom)");
        p3((ConstraintLayout) findViewById);
        View findViewById2 = view.findViewById(R.id.back_to_top_button);
        cr3.e(findViewById2, "root.findViewById(R.id.back_to_top_button)");
        o3(findViewById2);
        if (Q2() != null && O2() != null) {
            O2().setOnClickListener(new View.OnClickListener() { // from class: o.w40
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseListFragment.a3(BaseListFragment.this, view2);
                }
            });
            FragmentActivity activity = getActivity();
            if (activity != null) {
                appBarLayout = (AppBarLayout) activity.findViewById(R.id.app_bar_layout);
            } else {
                appBarLayout = null;
            }
            this.l = appBarLayout;
            if (appBarLayout == null) {
                return;
            }
            AppBarLayout.d dVar = new AppBarLayout.d() { // from class: o.x40
                @Override // com.google.android.material.appbar.AppBarLayout.d, com.google.android.material.appbar.AppBarLayout.c
                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                    BaseListFragment.b3(BaseListFragment.this, appBarLayout2, i);
                }
            };
            this.m = dVar;
            AppBarLayout appBarLayout2 = this.l;
            if (appBarLayout2 != null) {
                appBarLayout2.b(dVar);
            }
            L2(Q2());
        }
    }

    public abstract void d3(View view, RecyclerView recyclerView);

    public final void e3(View view, LayoutInflater layoutInflater) {
        View findViewById = view.findViewById(R.id.swipe_refresh_layout);
        cr3.e(findViewById, "root.findViewById(R.id.swipe_refresh_layout)");
        t3((StSwipeRefreshLayout) findViewById);
        X2().setOverScrollMode(2);
        X2().setOnRefreshListener(this);
        X2().setEnabled(M2());
    }

    public boolean g3() {
        if (N2().getItemCount() <= 0) {
            return true;
        }
        return false;
    }

    public final void i3() {
        R2().i(this, new rd5() { // from class: o.y40
            @Override // o.rd5
            public final void onChanged(Object obj) {
                BaseListFragment.j3(BaseListFragment.this, (s35) obj);
            }
        });
    }

    public final void k3(View view) {
        m54 m54Var = new m54(U2(), this, view, new tu2() { // from class: com.snaptube.premium.movie.ui.base.BaseListFragment$observeRefreshState$1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m155invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m155invoke() {
                BaseListFragment.this.E0();
                BaseListFragment.this.U2().m(s35.c.b());
            }
        }, new tu2() { // from class: com.snaptube.premium.movie.ui.base.BaseListFragment$observeRefreshState$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(BaseListFragment.this.g3());
            }
        }, S2());
        this.f448o = m54Var;
        m54Var.k(new tu2() { // from class: com.snaptube.premium.movie.ui.base.BaseListFragment$observeRefreshState$3
            /* renamed from: invoke  reason: collision with other method in class */
            public final void m156invoke() {
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m156invoke();
                return dd8.a;
            }
        });
        U2().i(this, new rd5() { // from class: o.z40
            @Override // o.rd5
            public final void onChanged(Object obj) {
                BaseListFragment.l3(BaseListFragment.this, (s35) obj);
            }
        });
    }

    public void m3() {
    }

    public final void n3(com.snaptube.premium.movie.ui.base.a aVar) {
        cr3.f(aVar, "<set-?>");
        this.i = aVar;
    }

    public final void o3(View view) {
        cr3.f(view, "<set-?>");
        this.j = view;
    }

    @Override // com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        cr3.f(context, "context");
        super.onAttach(context);
        m3();
        zf3 K0 = ((com.snaptube.premium.app.a) fb1.b(context)).K0();
        cr3.e(K0, "getAppComponent<AppCompo…context).sensorsTracker()");
        s3(K0);
        vf3 S = ((com.snaptube.premium.app.a) fb1.b(context)).S();
        cr3.e(S, "getAppComponent<AppCompo…enViewReportInterceptor()");
        r3(S);
        this.f = new l24(getClass().getSimpleName());
        f3();
    }

    @Override // com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l24 l24Var = this.f;
        if (l24Var != null) {
            l24Var.s();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        l24 l24Var = this.f;
        if (l24Var != null) {
            l24Var.t();
        }
        View inflate = layoutInflater.inflate(P2(), viewGroup, false);
        cr3.e(inflate, "root");
        e3(inflate, layoutInflater);
        Z2(inflate);
        c3(inflate);
        k3(inflate);
        i3();
        U2().m(s35.c.b());
        E0();
        return inflate;
    }

    @Override // com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        l24 l24Var = this.f;
        if (l24Var != null) {
            l24Var.u();
        }
        this.p.b();
    }

    public abstract void onLoadMore();

    @Override // com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        l24 l24Var = this.f;
        if (l24Var != null) {
            l24Var.x();
        }
    }

    @Override // com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        l24 l24Var = this.f;
        if (l24Var != null) {
            l24Var.y();
        }
    }

    @Override // com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        l24 l24Var = this.f;
        if (l24Var != null) {
            l24Var.z();
        }
    }

    @Override // com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        l24 l24Var = this.f;
        if (l24Var != null) {
            l24Var.A();
        }
    }

    public final void p3(ConstraintLayout constraintLayout) {
        cr3.f(constraintLayout, "<set-?>");
        this.k = constraintLayout;
    }

    public final void q3(RecyclerView recyclerView) {
        cr3.f(recyclerView, "<set-?>");
        this.h = recyclerView;
    }

    public final void r3(vf3 vf3Var) {
        cr3.f(vf3Var, "<set-?>");
        this.e = vf3Var;
    }

    public final void s3(zf3 zf3Var) {
        cr3.f(zf3Var, "<set-?>");
        this.d = zf3Var;
    }

    public final void t3(StSwipeRefreshLayout stSwipeRefreshLayout) {
        cr3.f(stSwipeRefreshLayout, "<set-?>");
        this.g = stSwipeRefreshLayout;
    }

    public final void u3(a50 a50Var) {
        cr3.f(a50Var, "<set-?>");
        this.n = a50Var;
    }

    public final boolean v3() {
        RecyclerView.LayoutManager layoutManager = T2().getLayoutManager();
        if (layoutManager == null) {
            return false;
        }
        int itemCount = layoutManager.getItemCount();
        if (itemCount <= 0) {
            return true;
        }
        if ((layoutManager instanceof LinearLayoutManager) && !(layoutManager instanceof GridLayoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (findFirstVisibleItemPosition == -1 || findLastVisibleItemPosition == -1) {
                return true;
            }
            RecyclerView.Adapter adapter = T2().getAdapter();
            cr3.c(adapter);
            if (findLastVisibleItemPosition != adapter.getItemCount() - 1) {
                return false;
            }
            View findViewByPosition = layoutManager.findViewByPosition(findLastVisibleItemPosition);
            cr3.c(findViewByPosition);
            if (findViewByPosition.getBottom() > T2().getBottom() + jk1.a(requireContext(), 100.0f)) {
                return false;
            }
            return true;
        } else if (itemCount > d14.b(layoutManager) + layoutManager.getChildCount()) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean w3() {
        Status status;
        s35 s35Var = (s35) U2().f();
        Status status2 = null;
        if (s35Var != null) {
            status = s35Var.c();
        } else {
            status = null;
        }
        Status status3 = Status.SUCCESS;
        if (status == status3) {
            s35 s35Var2 = (s35) R2().f();
            if (s35Var2 != null) {
                status2 = s35Var2.c();
            }
            if (status2 != status3 || !v3()) {
                return false;
            }
            R2().m(s35.c.b());
            return true;
        }
        return false;
    }
}
