package com.snaptube.mixed_list.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.snaptube.base.BaseFragment;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$layout;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.mixed_list.recyclerview.ExposureLinearLayoutManager;
import com.snaptube.premium.base.ui.R$color;
import com.snaptube.premium.base.ui.R$style;
import com.snaptube.premium.base.ui.StSwipeRefreshLayout;
import com.snaptube.premium.fragment.TabHostFragment;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.util.DeviceUtil;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewLifecycleGlide;
import com.wandoujia.base.R$dimen;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import o.ax0;
import o.bj2;
import o.d14;
import o.d93;
import o.e14;
import o.fb1;
import o.gq3;
import o.gu4;
import o.h61;
import o.he6;
import o.hm6;
import o.i93;
import o.iu4;
import o.jk1;
import o.mo1;
import o.ou4;
import o.q18;
import o.qr7;
import o.ru0;
import o.tb3;
import o.uj;
import o.ul3;
import o.vc3;
import o.ve7;
import o.vv7;
import o.w04;
import o.w3;
import o.w63;
import o.xe5;
import o.y41;
import o.yv6;
import o.z35;
import o.za3;
import o.zv0;
/* loaded from: classes3.dex */
public abstract class MixedListFragment extends BaseFragment implements TabHostFragment.c, vc3, yv6, za3, w04, SwipeRefreshLayout.j, xe5 {
    public static final String K = "MixedListFragment";
    public static final Card L = new Card.Builder().cardId(2).build();
    public static final Card M = new Card.Builder().cardId(1198).build();
    public AppBarLayout A;
    public boolean B;
    public View C;
    public List I;
    public View f;
    public View g;
    public View h;
    public RecyclerView i;
    public View j;
    public StSwipeRefreshLayout k;
    public RecyclerView.LayoutManager l;
    public boolean m;
    public boolean n;
    public boolean q;
    public boolean r;
    public boolean s;
    public qr7 t;
    public gq3 u;
    public vc3 v;
    public iu4 w;
    public he6 x;
    @Inject
    bj2 y;
    @Inject
    h61 z;

    /* renamed from: o  reason: collision with root package name */
    public boolean f378o = true;
    public int p = 0;
    public Boolean D = Boolean.TRUE;
    public final AppBarLayout.d E = new b();
    public final RecyclerView.q F = new e();
    public boolean G = false;
    public boolean H = false;
    public final Handler J = new a();

    /* loaded from: classes3.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (MixedListFragment.this.getLifecycle().b() != Lifecycle.State.DESTROYED && message.what == 1) {
                if (MixedListFragment.this.y4() && MixedListFragment.this.H && !MixedListFragment.this.N3()) {
                    MixedListFragment.this.q4(true);
                    MixedListFragment.this.i4(false);
                } else {
                    MixedListFragment.this.k3();
                }
                MixedListFragment.this.H = true;
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements AppBarLayout.d {
        public b() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.d, com.google.android.material.appbar.AppBarLayout.c
        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            int i2;
            Toolbar toolbar = (Toolbar) appBarLayout.findViewById(R$id.toolbar);
            if (toolbar != null && (toolbar.getLayoutParams() instanceof AppBarLayout.LayoutParams) && ((AppBarLayout.LayoutParams) toolbar.getLayoutParams()).a() != 0) {
                i2 = appBarLayout.getHeight();
            } else {
                i2 = 0;
            }
            if (MixedListFragment.this.j != null) {
                MixedListFragment.this.j.setTranslationY((-i) - i2);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public final /* synthetic */ boolean a;

        public c(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a && !MixedListFragment.this.K3()) {
                MixedListFragment.this.h3(false);
                return;
            }
            he6 he6Var = MixedListFragment.this.x;
            if (he6Var != null) {
                he6Var.q();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MixedListFragment.this.i != null) {
                MixedListFragment.this.i.scrollToPosition(0);
            }
            if (MixedListFragment.this.j != null) {
                MixedListFragment.this.j.setVisibility(4);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class e extends RecyclerView.q {
        public boolean a = false;

        public e() {
        }

        public final void a(int i) {
            if (i == 0 && this.a && MixedListFragment.this.B4()) {
                MixedListFragment.this.J4();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            String str = MixedListFragment.K;
            ProductionEnv.d(str, "onScrollStateChanged: " + i);
            a(i);
            MixedListFragment.this.w.j0(i);
            if (i == 0) {
                MixedListFragment.this.w.W();
                MixedListFragment.this.B3();
                if (d14.b(recyclerView.getLayoutManager()) == 0 && (MixedListFragment.this.getActivity() instanceof d93)) {
                    ((d93) MixedListFragment.this.getActivity()).f();
                }
            }
            if (!DeviceUtil.f()) {
                if (i == 0) {
                    ViewLifecycleGlide.b(MixedListFragment.this).C();
                } else {
                    ViewLifecycleGlide.b(MixedListFragment.this).B();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            boolean z;
            super.onScrolled(recyclerView, i, i2);
            String str = MixedListFragment.K;
            ProductionEnv.d(str, "onScrolled: " + i + "，" + i2);
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            this.a = z;
            if (i == 0 && i2 == 0) {
                MixedListFragment.this.d3();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class f implements w3 {
        public f() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            int i = dVar.a;
            if (i == 1009) {
                MixedListFragment.this.I4(dVar.b);
            } else if (i != 1045) {
                if (i == 1013) {
                    MixedListFragment.this.O4(false);
                } else if (i == 1014) {
                    MixedListFragment.this.O4(true);
                }
            } else if (MixedListFragment.this.K3()) {
                MixedListFragment.this.q4(true);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class g implements w3 {
        public g() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    /* loaded from: classes3.dex */
    public class h implements w3 {
        public final /* synthetic */ k a;
        public final /* synthetic */ gu4 b;

        public h(k kVar, gu4 gu4Var) {
            this.a = kVar;
            this.b = gu4Var;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            this.a.a(this.b, dVar);
        }
    }

    /* loaded from: classes3.dex */
    public class i implements w3 {
        public i() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    /* loaded from: classes3.dex */
    public interface j {
        void a(MixedListFragment mixedListFragment);
    }

    /* loaded from: classes3.dex */
    public interface k {
        void a(gu4 gu4Var, RxBus.d dVar);
    }

    public static boolean L3(Throwable th) {
        return w63.b(th);
    }

    public static boolean M3(Throwable th) {
        if (th instanceof SearchException) {
            if (((SearchException) th).getHttpErrorCode() != 429) {
                return false;
            }
            return true;
        } else if (w63.c(th) != 429) {
            return false;
        } else {
            return true;
        }
    }

    public static void M4(View view) {
        if (view == null) {
            return;
        }
        Activity i2 = vv7.i(view.getContext());
        if (i2 instanceof i93) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.bottomMargin = i2.getResources().getDimensionPixelOffset(R$dimen.back_to_top_margin_bottom) + ((i93) i2).q();
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static /* synthetic */ void P3(View view) {
    }

    private void t4() {
        RxBus.d().c(1013, 1014, 1009, 1045, 7, 6).g(RxBus.f).g(A2()).s0(new f(), new g());
    }

    public void A3(Throwable th) {
    }

    public boolean A4() {
        return true;
    }

    public void B3() {
    }

    public boolean B4() {
        return true;
    }

    public final boolean C3(Throwable th) {
        if ((M3(th) && z3()) || (L3(th) && y3())) {
            return true;
        }
        return false;
    }

    public boolean C4() {
        return this.s;
    }

    public void D3() {
        View view = this.C;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public void D4() {
        o4(true);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
    public void E0() {
        if (!isAdded()) {
            return;
        }
        iu4 iu4Var = this.w;
        if (iu4Var != null) {
            iu4Var.d0();
        }
        if (!z35.B(getContext())) {
            StSwipeRefreshLayout stSwipeRefreshLayout = this.k;
            if (stSwipeRefreshLayout != null) {
                if (stSwipeRefreshLayout.G()) {
                    ve7.c(getActivity(), getString(R$string.no_connection), -1).f();
                }
                this.k.setRefreshing(false);
                return;
            }
            return;
        }
        this.f378o = true;
        c4(false);
    }

    public final void E3(int i2) {
        View findViewById;
        View view = this.f;
        if (view != null && (findViewById = view.findViewById(i2)) != null) {
            findViewById.setVisibility(8);
        }
    }

    public void E4() {
        r4(true, R$id.list_no_network_tips_view);
    }

    @Override // com.snaptube.base.BaseFragment
    public int F2() {
        return R$layout.fragment_mixed_list;
    }

    public void F3() {
        View view = this.f;
        if (view != null) {
            this.j = view.findViewById(R$id.back_to_top_button);
        }
        View view2 = this.j;
        if (view2 == null) {
            return;
        }
        view2.setOnClickListener(new d());
        AppBarLayout appBarLayout = (AppBarLayout) getActivity().findViewById(R$id.app_bar_layout);
        this.A = appBarLayout;
        if (appBarLayout == null) {
            return;
        }
        appBarLayout.b(this.E);
    }

    public void F4() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            Handler handler = this.J;
            handler.handleMessage(handler.obtainMessage(1));
            return;
        }
        this.J.removeMessages(1);
        this.J.sendEmptyMessage(1);
    }

    public void G3() {
        this.i.setItemAnimator(r3());
        RecyclerView.LayoutManager a2 = new e14(this, U3(getActivity())).a();
        this.l = a2;
        this.i.setLayoutManager(a2);
        Z2();
        iu4 iu4Var = this.w;
        if (iu4Var == null) {
            iu4 V3 = V3();
            this.w = V3;
            V3.setHasStableIds(true);
            this.w.D(W3(getActivity()));
            this.w.r(true, this.i.isComputingLayout());
        } else {
            List t = iu4Var.t();
            if (t == null || t.isEmpty()) {
                this.w.J(null, true);
                this.f378o = true;
            }
        }
        this.i.setAdapter(this.w);
        this.x = new he6(this.i, this, this);
        this.i.addOnScrollListener(this.F);
        this.w.h0(this.x);
        int p3 = p3();
        if (p3 > 0) {
            this.i.setPadding(0, p3, 0, 0);
        }
    }

    public void G4(List list, boolean z) {
        this.w.J(list, z);
    }

    public final boolean H3() {
        Toolbar toolbar;
        if (getActivity() == null || (toolbar = (Toolbar) getActivity().findViewById(R$id.toolbar)) == null || !(toolbar.getLayoutParams() instanceof AppBarLayout.LayoutParams) || ((AppBarLayout.LayoutParams) toolbar.getLayoutParams()).a() == 0) {
            return false;
        }
        return true;
    }

    public final void H4() {
        this.w.F(false);
    }

    @Override // com.snaptube.base.BaseFragment
    public void I2(View view) {
        View view2 = this.f;
        if (view2 == null) {
            return;
        }
        this.g = view2.findViewById(R$id.content);
        StSwipeRefreshLayout stSwipeRefreshLayout = (StSwipeRefreshLayout) this.f.findViewById(R$id.swipe_refresh_layout);
        this.k = stSwipeRefreshLayout;
        stSwipeRefreshLayout.setOverScrollMode(2);
        this.k.setColorSchemeResources(R$color.background_accent_color);
        this.k.setOnRefreshListener(this);
        this.k.setProgressViewEndTarget(true, jk1.b(getActivity(), 80) + p3());
        this.h = this.f.findViewById(R$id.first_loading);
        this.i = (RecyclerView) this.f.findViewById(16908298);
        G3();
        View findViewById = this.f.findViewById(R$id.top_shadow);
        if (findViewById != null && A4()) {
            findViewById.setVisibility(0);
        }
        F3();
    }

    public boolean I3(boolean z, int i2, int i3) {
        return (z || i2 == 0 || i3 != 1) ? false : true;
    }

    public final void I4(int i2) {
        if (!v4()) {
            return;
        }
        this.y.c(Integer.toString(i2));
    }

    public boolean J3() {
        return true;
    }

    public boolean J4() {
        if (this.m) {
            return true;
        }
        if (h4() || !w4()) {
            return false;
        }
        if (this.w != null) {
            H4();
        }
        this.m = true;
        onLoadMore();
        return true;
    }

    public boolean K3() {
        if (isVisible() && getUserVisibleHint() && getLifecycle().b() == Lifecycle.State.RESUMED) {
            return true;
        }
        return false;
    }

    public void K4() {
        RecyclerView recyclerView = this.i;
        if (recyclerView != null) {
            recyclerView.removeOnScrollListener(this.F);
        }
    }

    @Override // com.snaptube.premium.fragment.TabHostFragment.c
    public void L1() {
        RecyclerView recyclerView = this.i;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    public void L4(View view) {
        M4(view);
    }

    @Override // o.xe5
    public void M(boolean z, Intent intent) {
        if (FragmentKt.d(this)) {
            ((j) fb1.a(requireContext())).a(this);
        }
    }

    public boolean N3() {
        iu4 iu4Var = this.w;
        if (iu4Var != null && iu4Var.getItemCount() > 0) {
            return false;
        }
        return true;
    }

    public final void N4(boolean z, boolean z2) {
        List t = this.w.t();
        if (t == null) {
            return;
        }
        boolean z3 = true;
        int size = t.size() - 1;
        z3 = (size < 0 || !((Card) t.get(size)).cardId.equals(L.cardId)) ? false : false;
        if (z && z4()) {
            if (!z3) {
                this.w.l(L);
            }
        } else if (z3) {
            this.w.y(size);
        }
    }

    public boolean O3() {
        StSwipeRefreshLayout stSwipeRefreshLayout = this.k;
        if (stSwipeRefreshLayout == null) {
            return false;
        }
        if (!stSwipeRefreshLayout.k() && !this.m) {
            return false;
        }
        return true;
    }

    public final void O4(boolean z) {
        List list;
        List t = this.w.t();
        if (!z && ru0.c(t)) {
            return;
        }
        if (z && this.I == null) {
            return;
        }
        if (z) {
            list = this.I;
        } else {
            list = t;
        }
        List m3 = m3(list);
        if (m3.size() == t.size()) {
            return;
        }
        this.I = t;
        this.w.J(m3, this.f378o);
    }

    public final void P4(int i2) {
        RecyclerView recyclerView = this.i;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator instanceof ou4) {
            ou4 ou4Var = (ou4) itemAnimator;
            boolean z = true;
            if (i2 != 1) {
                z = false;
            }
            ou4Var.h0(z);
        }
    }

    public final /* synthetic */ void Q3() {
        N4(true, this.f378o);
    }

    public final /* synthetic */ void R3(View view) {
        if (!z35.B(getContext())) {
            ve7.d(getContext(), R$string.no_connection, -1).f();
        } else {
            j4();
        }
    }

    public final /* synthetic */ void S3(View view) {
        f4();
        new ReportPropertyBuilder().setEventName("Click").setAction("click_401expired_page_sign_in").reportEvent();
    }

    @Override // o.yv6
    public void T0() {
        if (c3()) {
            h3(true);
        }
    }

    public gq3 T3(Context context) {
        return new zv0(context);
    }

    public RecyclerView.LayoutManager U3(Context context) {
        return new ExposureLinearLayoutManager(context);
    }

    public iu4 V3() {
        return new iu4(this);
    }

    public hm6 W3(Context context) {
        return new ax0(context, this);
    }

    public void X2(List list, boolean z) {
        this.w.p(list, z);
    }

    public void X3(List list, boolean z, boolean z2, int i2) {
        List list2;
        e4();
        P4(i2);
        int itemCount = this.w.getItemCount();
        List list3 = null;
        if (list != null) {
            List arrayList = new ArrayList(list);
            gq3 gq3Var = this.u;
            if (gq3Var != null) {
                arrayList = gq3Var.a(arrayList);
            }
            list2 = m3(arrayList);
            N4(false, z);
            if (z2) {
                G4(list2, z);
            } else if (i2 == 0) {
                Y2(list2, z);
            } else {
                X2(list2, z);
            }
            this.f378o = z;
            a3(z, itemCount, i2);
        } else {
            list2 = null;
        }
        e3(list2);
        this.n = false;
        o4(false);
        if (list2 != null) {
            list3 = Collections.unmodifiableList(list2);
        }
        g4(list3, i2);
        if (u4() && itemCount == 0 && this.w.getItemCount() > 0 && this.i != null) {
            if (J3()) {
                uj.b(this.i, f3(), g3());
            } else {
                this.i.setVisibility(0);
            }
        }
    }

    public void Y2(List list, boolean z) {
        this.w.o(0, list, z);
    }

    public void Y3(List list, boolean z, boolean z2, int i2, long j2) {
        X3(list, z, z2, i2);
    }

    public void Z2() {
        RecyclerView recyclerView;
        if (C4()) {
            RecyclerView.LayoutManager layoutManager = this.l;
            if ((layoutManager instanceof LinearLayoutManager) && !(layoutManager instanceof GridLayoutManager) && (recyclerView = this.i) != null) {
                recyclerView.addItemDecoration(new mo1(getContext()));
            }
        }
    }

    public void Z3(Throwable th) {
        RecyclerView recyclerView;
        ProductionEnv.printStacktrace(th);
        e4();
        this.n = true;
        o4(false);
        iu4 iu4Var = this.w;
        if (iu4Var != null && (recyclerView = this.i) != null) {
            iu4Var.r(false, recyclerView.isComputingLayout());
        }
        if (isAdded()) {
            if (N3()) {
                if (!C3(th)) {
                    r4(true, R$id.list_no_network_tips_view);
                    A3(th);
                    return;
                }
                return;
            }
            RecyclerView recyclerView2 = this.i;
            if (recyclerView2 != null && recyclerView2.isComputingLayout()) {
                q18.a.post(new Runnable() { // from class: o.ku4
                    @Override // java.lang.Runnable
                    public final void run() {
                        MixedListFragment.this.Q3();
                    }
                });
            } else {
                N4(true, this.f378o);
            }
        }
    }

    public final void a3(boolean z, int i2, int i3) {
        List t = this.w.t();
        if (t != null && !t.isEmpty() && I3(z, i2, i3)) {
            Card card = M;
            if (card.cardId.equals(((Card) t.get(t.size() - 1)).cardId)) {
                return;
            }
            t.add(t.size(), card);
            this.w.I(t);
        }
    }

    public void a4(View view, boolean z) {
        if (z && N3()) {
            m4(true);
            StSwipeRefreshLayout stSwipeRefreshLayout = this.k;
            if (stSwipeRefreshLayout != null) {
                stSwipeRefreshLayout.setEnabled(false);
            }
        } else {
            m4(false);
            StSwipeRefreshLayout stSwipeRefreshLayout2 = this.k;
            if (stSwipeRefreshLayout2 != null) {
                stSwipeRefreshLayout2.setEnabled(this.q);
            }
        }
        if (!z) {
            q4(false);
        }
    }

    public final void b3(boolean z, int i2) {
        AppBarLayout appBarLayout;
        int i3;
        if (H3() && z && i2 == R$id.list_no_network_tips_view && (appBarLayout = this.A) != null) {
            int[] iArr = new int[2];
            appBarLayout.getLocationInWindow(iArr);
            if (iArr[1] > 0) {
                i3 = this.A.getHeight();
            } else {
                i3 = 0;
            }
            k4(i3);
        }
    }

    public void b4() {
    }

    public boolean c3() {
        return true;
    }

    public void c4(boolean z) {
        this.n = false;
    }

    public void d3() {
        int[] findLastVisibleItemPositions;
        Card s;
        RecyclerView.LayoutManager layoutManager = this.i.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            Card s2 = this.w.s(((LinearLayoutManager) layoutManager).findLastVisibleItemPosition());
            if (s2 != null && s2.cardId.intValue() == 1) {
                J4();
            }
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            for (int i2 : ((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null)) {
                if (i2 != -1 && (s = this.w.s(i2)) != null && s.cardId.intValue() == 1) {
                    J4();
                }
            }
        }
    }

    public void d4() {
        o4(true);
        this.z.b();
    }

    public final void e3(List list) {
        boolean z;
        if (this.w.getItemCount() <= 0 && ru0.c(list) && !z35.B(GlobalConfig.getAppContext())) {
            E4();
            return;
        }
        if (this.w.getItemCount() <= 0) {
            z = true;
        } else {
            z = false;
        }
        r4(z, R$id.no_data_tips_view);
    }

    public void e4() {
        if (!this.z.c()) {
            this.z.a();
        }
    }

    public long f3() {
        return 300L;
    }

    public void f4() {
    }

    @Override // o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        if (TextUtils.equals(intent.getAction(), "phoenix.mixed_list.intent.action.RELOAD_LIST")) {
            c4(intent.getBooleanExtra("phoenix.mixed_list.intent.extra.USE_CACHE", false));
            return true;
        } else if (TextUtils.equals(intent.getAction(), "phoenix.mixed_list.intent.action.LOAD_MORE")) {
            H4();
            onLoadMore();
            return true;
        } else {
            vc3 vc3Var = this.v;
            if (vc3Var == null) {
                return false;
            }
            return vc3Var.g0(context, card, intent);
        }
    }

    public float g3() {
        return 15.0f;
    }

    public void g4(List list, int i2) {
    }

    public final void h3(boolean z) {
        new Handler().postDelayed(new c(z), 250L);
    }

    public boolean h4() {
        return !this.f378o;
    }

    public final void i3() {
        StSwipeRefreshLayout stSwipeRefreshLayout = this.k;
        if (stSwipeRefreshLayout != null) {
            stSwipeRefreshLayout.setOnRefreshListener(null);
            this.k = null;
        }
    }

    public void i4(boolean z) {
        this.r = z;
    }

    public void j3() {
        this.f = null;
    }

    public void j4() {
        r4(false, R$id.list_no_network_tips_view);
        m4(true);
        c4(false);
    }

    public void k3() {
        J4();
    }

    public final void k4(int i2) {
        View findViewById;
        View view = getView();
        if (view == null || (findViewById = view.findViewById(R$id.list_no_network_tips_view)) == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) findViewById.getLayoutParams();
        marginLayoutParams.bottomMargin = i2;
        findViewById.setLayoutParams(marginLayoutParams);
    }

    public View l3(int i2, int i3) {
        View view = getView();
        if (view == null) {
            return null;
        }
        View findViewById = view.findViewById(i2);
        if (!(findViewById instanceof ViewStub)) {
            return null;
        }
        ViewStub viewStub = (ViewStub) findViewById;
        viewStub.setLayoutResource(i3);
        View inflate = viewStub.inflate();
        if (i2 == R$id.no_data_tips_view) {
            inflate.setOnClickListener(new View.OnClickListener() { // from class: o.nu4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MixedListFragment.P3(view2);
                }
            });
            b4();
        }
        return inflate;
    }

    public void l4(boolean z) {
        this.D = Boolean.valueOf(z);
    }

    public final List m3(List list) {
        if (!v4()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Card b2 = this.y.b((Card) it2.next());
            if (b2 != null) {
                arrayList.add(b2);
            }
        }
        return arrayList;
    }

    public void m4(boolean z) {
        View view;
        int i2;
        if (this.D.booleanValue() && (view = this.h) != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    public final int n3() {
        List t = this.w.t();
        if (ru0.c(t)) {
            return 0;
        }
        for (int i2 = 0; i2 < t.size(); i2++) {
            if (!((Card) t.get(i2)).isFixed) {
                return i2;
            }
        }
        return t.size();
    }

    public void n4(Boolean bool) {
        this.f378o = bool.booleanValue();
    }

    public gu4 o3() {
        return this.w;
    }

    public void o4(boolean z) {
        this.m = z;
        if (isAdded()) {
            a4(this.g, this.m);
        }
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (x4()) {
            F4();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof vc3) {
            this.v = (vc3) context;
            this.u = T3(context);
            ((j) fb1.a(context)).a(this);
            t4();
            return;
        }
        throw new IllegalArgumentException(context.getClass().getSimpleName() + " should implement IMixedListActionListener");
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (E2()) {
            this.f = layoutInflater.cloneInContext(y41.a(requireContext(), R$style.DayNight)).inflate(F2(), viewGroup, false);
        } else {
            this.f = ul3.a(getContext(), F2(), viewGroup);
        }
        return this.f;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        this.J.removeCallbacksAndMessages(null);
        super.onDestroy();
        qr7 qr7Var = this.t;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.t = null;
        }
        RecyclerView.LayoutManager layoutManager = this.l;
        if (layoutManager instanceof tb3) {
            ((tb3) layoutManager).k(null);
        }
        iu4 iu4Var = this.w;
        if (iu4Var != null) {
            iu4Var.D(null);
            this.w = null;
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.G = false;
        if (this.i != null) {
            K4();
            this.i.animate().cancel();
            this.i.clearAnimation();
            this.i = null;
        }
        this.x = null;
        super.onDestroyView();
        AppBarLayout appBarLayout = this.A;
        if (appBarLayout != null) {
            appBarLayout.p(this.E);
        }
        i3();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.v = null;
    }

    public abstract void onLoadMore();

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        iu4 iu4Var = this.w;
        if (iu4Var != null) {
            iu4Var.Z();
        }
        he6 he6Var = this.x;
        if (he6Var != null) {
            he6Var.q();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.G && !N3()) {
            this.G = true;
        } else {
            F4();
        }
        L4(this.j);
    }

    public final int p3() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return 0;
        }
        return arguments.getInt("content_top_padding", 0);
    }

    public void p4(boolean z) {
        this.q = z;
        StSwipeRefreshLayout stSwipeRefreshLayout = this.k;
        if (stSwipeRefreshLayout != null) {
            stSwipeRefreshLayout.setEnabled(z);
        }
    }

    public bj2 q3() {
        return this.y;
    }

    public void q4(boolean z) {
        StSwipeRefreshLayout stSwipeRefreshLayout = this.k;
        if (stSwipeRefreshLayout == null) {
            return;
        }
        stSwipeRefreshLayout.setRefreshing(z);
    }

    public RecyclerView.ItemAnimator r3() {
        return new ou4();
    }

    public void r4(boolean z, int i2) {
        View l3;
        if (z) {
            int i3 = R$id.no_data_tips_view;
            if (i2 == i3) {
                l3(i3, s3());
            } else {
                int i4 = R$id.list_no_network_tips_view;
                if (i2 == i4) {
                    View l32 = l3(i4, u3());
                    if (l32 != null) {
                        l32.findViewById(i4).setOnClickListener(new View.OnClickListener() { // from class: o.lu4
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                MixedListFragment.this.R3(view);
                            }
                        });
                    }
                } else {
                    int i5 = R$id.list_login_expired_view;
                    if (i2 == i5 && (l3 = l3(i5, com.wandoujia.base.R$layout.layout_login_exipired)) != null) {
                        l3.findViewById(com.wandoujia.base.R$id.btn_login).setOnClickListener(new View.OnClickListener() { // from class: o.mu4
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                MixedListFragment.this.S3(view);
                            }
                        });
                    }
                }
            }
        }
        E3(R$id.list_no_network_tips_view);
        E3(R$id.no_data_tips_view);
        E3(R$id.list_login_expired_view);
        E3(R$id.extract_error_hint_sign_in);
        D3();
        View view = this.f;
        if (view != null) {
            if (z) {
                view.findViewById(R$id.content).setVisibility(8);
                View findViewById = this.f.findViewById(i2);
                if (findViewById instanceof ViewStub) {
                    if (((ViewStub) findViewById).getLayoutResource() != 0 && findViewById.getParent() != null) {
                        findViewById.setVisibility(0);
                    }
                } else {
                    this.f.findViewById(i2).setVisibility(0);
                }
                TextView textView = (TextView) this.f.findViewById(com.wandoujia.base.R$id.tips);
                String t3 = t3();
                if (textView != null && t3 != null) {
                    textView.setText(t3);
                }
            } else {
                view.findViewById(R$id.content).setVisibility(0);
            }
        }
        b3(z, i2);
    }

    public int s3() {
        return com.wandoujia.base.R$layout.no_data_tips_view;
    }

    public void s4(gu4 gu4Var, k kVar, int... iArr) {
        qr7 qr7Var = this.t;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        this.t = RxBus.d().c(iArr).g(RxBus.f).s0(new h(kVar, gu4Var), new i());
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        iu4 iu4Var = this.w;
        if (iu4Var != null) {
            iu4Var.a0(z);
        }
        this.B = true;
    }

    public String t3() {
        return null;
    }

    public int u3() {
        return com.wandoujia.base.R$layout.no_network_tips_view;
    }

    public boolean u4() {
        return true;
    }

    public int v3() {
        return 5;
    }

    public boolean v4() {
        return true;
    }

    public RecyclerView w3() {
        return this.i;
    }

    public boolean w4() {
        boolean z;
        boolean z2;
        boolean z3;
        RecyclerView.LayoutManager layoutManager = this.l;
        if (layoutManager == null) {
            return false;
        }
        int itemCount = layoutManager.getItemCount();
        if (itemCount <= 0) {
            return true;
        }
        RecyclerView.LayoutManager layoutManager2 = this.l;
        if ((layoutManager2 instanceof LinearLayoutManager) && !(layoutManager2 instanceof GridLayoutManager)) {
            int findFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = ((LinearLayoutManager) this.l).findLastVisibleItemPosition();
            String str = K;
            Locale locale = Locale.US;
            ProductionEnv.debugLog(str, String.format(locale, "LinearLayout: total=%s, firstVisible=%d, lastVisible=%d", Integer.valueOf(itemCount), Integer.valueOf(findFirstVisibleItemPosition), Integer.valueOf(findLastVisibleItemPosition)));
            if (findFirstVisibleItemPosition == -1 || findLastVisibleItemPosition == -1) {
                return true;
            }
            int triggerLoadMoreBeforeLastItemPos = GlobalConfig.getTriggerLoadMoreBeforeLastItemPos();
            ProductionEnv.debugLog(str, String.format(locale, "LinearLayout: preload=%d", Integer.valueOf(triggerLoadMoreBeforeLastItemPos)));
            if (triggerLoadMoreBeforeLastItemPos > 0 && itemCount > triggerLoadMoreBeforeLastItemPos) {
                if (findLastVisibleItemPosition >= itemCount - triggerLoadMoreBeforeLastItemPos) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ProductionEnv.debugLog(str, String.format(locale, "LinearLayout: itemTriggersLoading=%s", Boolean.valueOf(z3)));
                return z3;
            }
            int itemCount2 = o3().getItemCount() - 1;
            int bottom = this.l.findViewByPosition(findLastVisibleItemPosition).getBottom();
            int bottom2 = this.i.getBottom();
            int b2 = jk1.b(getContext(), 100);
            if (bottom <= bottom2 + b2) {
                z2 = true;
            } else {
                z2 = false;
            }
            ProductionEnv.debugLog(str, String.format(locale, "LinearLayout: total=%s, firstVisible=%d, lastVisible=%d, lastItem=%d, preloadOffset=%d, lastItemBottomShown=%s", Integer.valueOf(itemCount), Integer.valueOf(findFirstVisibleItemPosition), Integer.valueOf(findLastVisibleItemPosition), Integer.valueOf(itemCount2), Integer.valueOf(b2), Boolean.valueOf(z2)));
            if (findLastVisibleItemPosition == itemCount2 && z2) {
                return true;
            }
            return false;
        }
        int b3 = d14.b(layoutManager2);
        int childCount = this.l.getChildCount();
        if (itemCount <= b3 + childCount + this.p) {
            z = true;
        } else {
            z = false;
        }
        ProductionEnv.debugLog(K, String.format(Locale.US, "Non-LinearLayout: total=%d, firstCompletelyVisible=%d, visibleCount=%d, preloadCount=%d", Integer.valueOf(itemCount), Integer.valueOf(b3), Integer.valueOf(childCount), Integer.valueOf(this.p)));
        return z;
    }

    public StSwipeRefreshLayout x3() {
        return this.k;
    }

    public boolean x4() {
        if (getArguments() == null || getUserVisibleHint() || getArguments().getBoolean("auto_load_when_create", true)) {
            return true;
        }
        return false;
    }

    public boolean y3() {
        ProductionEnv.d(K, "catch 401 error");
        return false;
    }

    public boolean y4() {
        return this.r;
    }

    @Override // o.w04
    public void z(RecyclerView.x xVar) {
    }

    public boolean z3() {
        return false;
    }

    public boolean z4() {
        return true;
    }
}
