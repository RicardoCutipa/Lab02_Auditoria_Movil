package com.dayuwuxian.clean.cleanconnect;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.adapter.CustomLinearLayoutManager;
import com.dayuwuxian.clean.bean.AppInfo;
import com.dayuwuxian.clean.bean.PhotoSizeInfo;
import com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel;
import com.dayuwuxian.clean.ui.large.LargeFiles;
import com.dayuwuxian.clean.util.AppUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.jvm.internal.Ref$LongRef;
import o.ac5;
import o.as7;
import o.ca8;
import o.ch6;
import o.cj7;
import o.co1;
import o.cq5;
import o.cr3;
import o.d61;
import o.dd8;
import o.di2;
import o.e08;
import o.f46;
import o.fi7;
import o.i24;
import o.i58;
import o.ir0;
import o.j24;
import o.j50;
import o.jb1;
import o.k24;
import o.kv2;
import o.l31;
import o.nd5;
import o.nf1;
import o.nn1;
import o.o58;
import o.ou6;
import o.q18;
import o.qr7;
import o.qs0;
import o.rz0;
import o.ss0;
import o.tp0;
import o.vc5;
import o.vu0;
import o.vu2;
import o.w3;
import o.wp0;
import o.xh;
import o.xp0;
import o.zd0;
import o.zi7;
import o.zp0;
import org.jetbrains.annotations.NotNull;
import rx.c;
import snap.clean.boost.fast.security.master.data.JunkInfo;
/* loaded from: classes2.dex */
public final class CleanResultConnectViewModel {
    public static final a s = new a(null);
    public final tp0 a;
    public final PlayerGuideAdPos b;
    public long c;
    public TextView d;
    public TextView e;
    public boolean f;
    public rz0 g;
    public ViewGroup h;
    public qr7 i;
    public wp0 j;
    public qs0 k;
    public int l;
    public final Map m;
    public String n;

    /* renamed from: o */
    public Fragment f89o;
    public RecyclerView p;
    public co1 q;
    public Pair r;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public CleanResultConnectViewModel(tp0 tp0Var, PlayerGuideAdPos playerGuideAdPos) {
        cr3.f(tp0Var, "playerGuideAdPosCallBack");
        cr3.f(playerGuideAdPos, "playerGuideAdPos");
        this.a = tp0Var;
        this.b = playerGuideAdPos;
        this.c = -1L;
        this.m = new HashMap();
        this.r = ca8.a(0, 0L);
    }

    public static /* synthetic */ void D0(CleanResultConnectViewModel cleanResultConnectViewModel, Fragment fragment, ViewStub viewStub, int i, wp0 wp0Var, boolean z, int i2, Object obj) {
        boolean z2;
        if ((i2 & 16) != 0) {
            z2 = true;
        } else {
            z2 = z;
        }
        cleanResultConnectViewModel.C0(fragment, viewStub, i, wp0Var, z2);
    }

    public static final void G0(wp0 wp0Var, CleanResultConnectViewModel cleanResultConnectViewModel, View view) {
        cr3.f(cleanResultConnectViewModel, "this$0");
        if (wp0Var instanceof Activity) {
            Activity activity = (Activity) wp0Var;
            if (TextUtils.equals(activity.getIntent().getStringExtra("clean_from"), "from_card_scan")) {
                activity.setResult(-1);
            }
            int i = cleanResultConnectViewModel.l;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ir0.c("click_battery_saver_result_finish");
                    }
                } else {
                    ir0.c("click_clean_finish_page_finish");
                }
            } else {
                ir0.c("click_clean_phone_boost_result_finish");
            }
            activity.onBackPressed();
        }
    }

    public static final void H0(CleanResultConnectViewModel cleanResultConnectViewModel, wp0 wp0Var, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ss0 ss0Var;
        int i2;
        cr3.f(cleanResultConnectViewModel, "this$0");
        cr3.f(baseQuickAdapter, "<anonymous parameter 0>");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        qs0 qs0Var = cleanResultConnectViewModel.k;
        if (qs0Var != null) {
            ss0Var = (ss0) qs0Var.getItem(i);
        } else {
            ss0Var = null;
        }
        if (ss0Var != null) {
            i2 = ss0Var.f();
        } else {
            i2 = 0;
        }
        switch (i2) {
            case 2:
                cleanResultConnectViewModel.m.put("boost", Boolean.TRUE);
                if (wp0Var != null) {
                    wp0Var.r1(view.getContext(), "battery_saver_result_page");
                }
                cleanResultConnectViewModel.R0("phone_boost");
                return;
            case 3:
                cleanResultConnectViewModel.m.put("file", Boolean.TRUE);
                if (wp0Var != null) {
                    wp0Var.E(view.getContext(), "clean_finish_page");
                }
                cleanResultConnectViewModel.R0("files_manager");
                return;
            case 4:
                cleanResultConnectViewModel.m.put("battery", Boolean.TRUE);
                if (wp0Var != null) {
                    wp0Var.c0(view.getContext(), "clean_phone_boost_result_page");
                }
                cleanResultConnectViewModel.R0("phone_saver");
                return;
            case 5:
                cleanResultConnectViewModel.m.put("app_manager", Boolean.TRUE);
                if (wp0Var != null) {
                    wp0Var.I0(view.getContext(), "clean_finish_page");
                }
                cleanResultConnectViewModel.R0("app_manager");
                return;
            case 6:
                cleanResultConnectViewModel.m.put("photo", Boolean.TRUE);
                if (wp0Var != null) {
                    wp0Var.Y(view.getContext(), "clean_finish_page");
                }
                cq5.d("click_photos_clean_card", cleanResultConnectViewModel.r);
                cleanResultConnectViewModel.R0("photo_clean");
                return;
            case 7:
                cleanResultConnectViewModel.m.put("whats_app", Boolean.TRUE);
                if (wp0Var != null) {
                    wp0Var.l2(view.getContext(), "clean_finish_page");
                }
                cleanResultConnectViewModel.R0("whatsapp_cleaner");
                return;
            case 8:
                cleanResultConnectViewModel.m.put("large_file", Boolean.TRUE);
                if (wp0Var != null) {
                    wp0Var.m0(view.getContext(), "clean_finish_page");
                }
                cleanResultConnectViewModel.R0("large_files_clean");
                ir0.F("clean_finish_page");
                return;
            case 9:
                cleanResultConnectViewModel.m.put("toolbar", Boolean.TRUE);
                cleanResultConnectViewModel.R0("toolsbar");
                RecyclerView recyclerView = cleanResultConnectViewModel.p;
                if (recyclerView != null) {
                    cleanResultConnectViewModel.Q(view, i, recyclerView);
                    return;
                }
                return;
            case 10:
                cleanResultConnectViewModel.Y0();
                cleanResultConnectViewModel.R0("deep_clean");
                RxBus.d().f(1182);
                return;
            default:
                return;
        }
    }

    public static final void L0(CleanResultConnectViewModel cleanResultConnectViewModel, ss0 ss0Var, wp0 wp0Var) {
        cr3.f(cleanResultConnectViewModel, "this$0");
        cr3.f(ss0Var, "$cleanerConnectBean");
        qs0 qs0Var = cleanResultConnectViewModel.k;
        if (qs0Var != null) {
            qs0Var.remove((qs0) ss0Var);
        }
        if (wp0Var != null && cleanResultConnectViewModel.c0() == 0) {
            q18.a.postDelayed(new Runnable() { // from class: o.vr0
                @Override // java.lang.Runnable
                public final void run() {
                    CleanResultConnectViewModel.M0(CleanResultConnectViewModel.this);
                }
            }, 400L);
        }
    }

    public static final void M0(CleanResultConnectViewModel cleanResultConnectViewModel) {
        View view;
        cr3.f(cleanResultConnectViewModel, "this$0");
        RxBus.d().f(1181);
        ViewGroup viewGroup = cleanResultConnectViewModel.h;
        View view2 = null;
        if (viewGroup != null) {
            view = viewGroup.findViewById(R$id.view_scan_connect_divider);
        } else {
            view = null;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        ViewGroup viewGroup2 = cleanResultConnectViewModel.h;
        if (viewGroup2 != null) {
            view2 = viewGroup2.findViewById(R$id.ll_view_scan_junk_tips);
        }
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void O0(CleanResultConnectViewModel cleanResultConnectViewModel) {
        Collection data;
        cr3.f(cleanResultConnectViewModel, "this$0");
        qs0 qs0Var = cleanResultConnectViewModel.k;
        ss0 ss0Var = null;
        if (qs0Var != null && (data = qs0Var.getData()) != null) {
            Iterator it2 = data.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (((ss0) next).f() == 8) {
                    ss0Var = next;
                    break;
                }
            }
            ss0Var = ss0Var;
        }
        if (ss0Var != null) {
            cleanResultConnectViewModel.K0(ss0Var, cleanResultConnectViewModel.j);
        }
    }

    public static final Object U(CleanResultConnectViewModel cleanResultConnectViewModel) {
        cr3.f(cleanResultConnectViewModel, "this$0");
        if (AppUtil.R()) {
            AppUtil.r(AppUtil.B(GlobalConfig.getAppContext(), false), new AppUtil.a() { // from class: o.xr0
                @Override // com.dayuwuxian.clean.util.AppUtil.a
                public final void a(List list) {
                    CleanResultConnectViewModel.V(CleanResultConnectViewModel.this, list);
                }
            });
            return dd8.a;
        }
        return Boolean.valueOf(q18.a.post(new Runnable() { // from class: o.yr0
            @Override // java.lang.Runnable
            public final void run() {
                CleanResultConnectViewModel.X(CleanResultConnectViewModel.this);
            }
        }));
    }

    public static final void V(CleanResultConnectViewModel cleanResultConnectViewModel, List list) {
        cr3.f(cleanResultConnectViewModel, "this$0");
        if (list != null && !list.isEmpty()) {
            int unUsedTotalAppSizeLimitedForScan = GlobalConfig.getUnUsedTotalAppSizeLimitedForScan();
            int dayForAppSortListForScan = GlobalConfig.getDayForAppSortListForScan();
            final Ref$LongRef ref$LongRef = new Ref$LongRef();
            final Ref$LongRef ref$LongRef2 = new Ref$LongRef();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AppInfo appInfo = (AppInfo) it2.next();
                if (AppUtil.W(dayForAppSortListForScan, appInfo)) {
                    ref$LongRef.element += appInfo.getSize();
                    ref$LongRef2.element++;
                }
            }
            if (ref$LongRef.element / AppUtil.c.longValueExact() > unUsedTotalAppSizeLimitedForScan) {
                xp0.Y(ref$LongRef2.element, ref$LongRef.element);
                q18.a.post(new Runnable() { // from class: o.zr0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CleanResultConnectViewModel.W(CleanResultConnectViewModel.this, ref$LongRef2, ref$LongRef);
                    }
                });
            }
        }
    }

    public static final void W(CleanResultConnectViewModel cleanResultConnectViewModel, Ref$LongRef ref$LongRef, Ref$LongRef ref$LongRef2) {
        cr3.f(cleanResultConnectViewModel, "this$0");
        cr3.f(ref$LongRef, "$appCount");
        cr3.f(ref$LongRef2, "$size");
        cleanResultConnectViewModel.a1(ref$LongRef.element, ref$LongRef2.element);
    }

    public static final void X(CleanResultConnectViewModel cleanResultConnectViewModel) {
        cr3.f(cleanResultConnectViewModel, "this$0");
        cleanResultConnectViewModel.a1(0L, 0L);
    }

    public static final void Y(Object obj) {
    }

    public static final void Z(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void e1(CleanResultConnectViewModel cleanResultConnectViewModel, ValueAnimator valueAnimator) {
        cr3.f(cleanResultConnectViewModel, "this$0");
        cr3.f(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        List l0 = AppUtil.l0(AppUtil.m(new BigDecimal(((Float) animatedValue).floatValue())));
        TextView textView = cleanResultConnectViewModel.d;
        if (textView != null) {
            textView.setText((CharSequence) l0.get(0));
        }
        TextView textView2 = cleanResultConnectViewModel.e;
        if (textView2 != null) {
            textView2.setText((CharSequence) l0.get(1));
        }
    }

    public static final void f0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void g0(Throwable th) {
        ProductionEnv.printStacktrace(th);
    }

    public static final nd5 i0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (nd5) vu2Var.invoke(obj);
    }

    public static final nd5 j0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (nd5) vu2Var.invoke(obj);
    }

    public static final void j1(CleanResultConnectViewModel cleanResultConnectViewModel, ss0 ss0Var) {
        int i;
        List<T> data;
        cr3.f(cleanResultConnectViewModel, "this$0");
        cr3.f(ss0Var, "$fileBean");
        qs0 qs0Var = cleanResultConnectViewModel.k;
        if (qs0Var != null && (data = qs0Var.getData()) != 0) {
            i = data.indexOf(ss0Var);
        } else {
            i = -1;
        }
        if (i > -1) {
            qs0 qs0Var2 = cleanResultConnectViewModel.k;
            if (qs0Var2 != null) {
                qs0Var2.setData(i, ss0Var);
                return;
            }
            return;
        }
        qs0 qs0Var3 = cleanResultConnectViewModel.k;
        if (qs0Var3 != null) {
            qs0Var3.addData(cleanResultConnectViewModel.S(ss0Var), (int) ss0Var);
        }
    }

    public static final void k0(Object obj) {
    }

    public static final void l0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final Long r0() {
        return Long.valueOf(cj7.a.g());
    }

    public static final void s0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void t0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final Long u0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Long) vu2Var.invoke(obj);
    }

    public static final void v0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void w0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final void A0(ViewStub viewStub) {
        cr3.f(viewStub, "stub");
        if (viewStub.getParent() == null) {
            return;
        }
        viewStub.setLayoutResource(R$layout.view_scan_junk_connect);
        this.h = (ViewGroup) viewStub.inflate();
        F0(this.j, true);
    }

    public final void B0(Fragment fragment, ViewStub viewStub, int i, wp0 wp0Var) {
        cr3.f(fragment, "fragment");
        D0(this, fragment, viewStub, i, wp0Var, false, 16, null);
    }

    public final void C0(Fragment fragment, ViewStub viewStub, int i, wp0 wp0Var, boolean z) {
        cr3.f(fragment, "fragment");
        this.l = i;
        this.f89o = fragment;
        z0(viewStub, wp0Var, z);
    }

    public final void E0(final wp0 wp0Var) {
        if (wp0Var instanceof AppCompatActivity) {
            ((AppCompatActivity) wp0Var).getLifecycle().a(new i24() { // from class: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$initLife$1
                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    Map map;
                    qs0 b0;
                    int i;
                    String o0;
                    Collection data;
                    map = CleanResultConnectViewModel.this.m;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (((Boolean) entry.getValue()).booleanValue()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Set<String> keySet = linkedHashMap.keySet();
                    CleanResultConnectViewModel cleanResultConnectViewModel = CleanResultConnectViewModel.this;
                    wp0 wp0Var2 = wp0Var;
                    for (String str : keySet) {
                        int i2 = 0;
                        switch (str.hashCode()) {
                            case -1140094085:
                                if (str.equals("toolbar") && ((b0 = cleanResultConnectViewModel.b0()) == null || !b0.u())) {
                                    if (!ac5.m()) {
                                        cleanResultConnectViewModel.Q0();
                                        break;
                                    } else {
                                        qs0 b02 = cleanResultConnectViewModel.b0();
                                        if (b02 != null && (data = b02.getData()) != null) {
                                            i = -1;
                                            for (Object obj : data) {
                                                int i3 = i2 + 1;
                                                if (i2 < 0) {
                                                    vu0.s();
                                                }
                                                if (((ss0) obj).f() == 9) {
                                                    i = i2;
                                                }
                                                i2 = i3;
                                            }
                                        } else {
                                            i = -1;
                                        }
                                        if (i > -1 && cleanResultConnectViewModel.d0() != null) {
                                            RecyclerView d0 = cleanResultConnectViewModel.d0();
                                            cr3.c(d0);
                                            RecyclerView d02 = cleanResultConnectViewModel.d0();
                                            cr3.c(d02);
                                            cleanResultConnectViewModel.Q(d0, i, d02);
                                        }
                                        o0 = cleanResultConnectViewModel.o0();
                                        if (o0 != null) {
                                            ir0.d("system_notification_auth_ok", o0);
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                break;
                            case -418218097:
                                if (str.equals("app_manager")) {
                                    if (zp0.a() > 0) {
                                        cleanResultConnectViewModel.K0(new ss0(5), wp0Var2);
                                    }
                                    cleanResultConnectViewModel.d1(zp0.a());
                                    zp0.f(0L);
                                    break;
                                } else {
                                    break;
                                }
                            case -331239923:
                                if (str.equals("battery")) {
                                    cleanResultConnectViewModel.K0(new ss0(4), wp0Var2);
                                    break;
                                } else {
                                    break;
                                }
                            case -151410671:
                                if (str.equals("whats_app")) {
                                    if (zp0.e() > 0) {
                                        cleanResultConnectViewModel.K0(new ss0(7), wp0Var2);
                                    }
                                    cleanResultConnectViewModel.d1(zp0.e());
                                    zp0.j(0L);
                                    break;
                                } else {
                                    break;
                                }
                            case 3143036:
                                if (str.equals("file")) {
                                    if (zp0.b() > 0) {
                                        cleanResultConnectViewModel.K0(new ss0(3), wp0Var2);
                                    }
                                    cleanResultConnectViewModel.d1(zp0.b());
                                    zp0.g(0L);
                                    break;
                                } else {
                                    break;
                                }
                            case 93922211:
                                if (str.equals("boost")) {
                                    cleanResultConnectViewModel.K0(new ss0(2), wp0Var2);
                                    break;
                                } else {
                                    break;
                                }
                            case 106642994:
                                if (str.equals("photo")) {
                                    if (zp0.d()) {
                                        cleanResultConnectViewModel.K0(new ss0(6), wp0Var2);
                                    }
                                    zp0.i(false);
                                    break;
                                } else {
                                    break;
                                }
                            case 1131700866:
                                if (str.equals("android_R") && !AppUtil.j()) {
                                    cleanResultConnectViewModel.K0(new ss0(10), wp0Var2);
                                    break;
                                }
                                break;
                            case 2039857152:
                                if (str.equals("large_file")) {
                                    if (zp0.c() > 0) {
                                        cleanResultConnectViewModel.K0(new ss0(8), wp0Var2);
                                    }
                                    cleanResultConnectViewModel.d1(zp0.c());
                                    zp0.h(0L);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
            });
        }
    }

    public final void F0(final wp0 wp0Var, boolean z) {
        View view;
        RecyclerView recyclerView;
        int i;
        View findViewById;
        ViewGroup viewGroup = this.h;
        if (viewGroup != null && (findViewById = viewGroup.findViewById(R$id.tv_scan_junk_connect_finish)) != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.jr0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CleanResultConnectViewModel.G0(wp0.this, this, view2);
                }
            });
        }
        ViewGroup viewGroup2 = this.h;
        RecyclerView recyclerView2 = null;
        if (viewGroup2 != null) {
            view = viewGroup2.findViewById(R$id.ll_view_scan_junk_tips);
        } else {
            view = null;
        }
        if (view != null) {
            if (this.l == 2) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        qs0 qs0Var = this.k;
        if (qs0Var == null) {
            this.k = new qs0(this, z);
        } else if (qs0Var != null) {
            qs0Var.v(z);
        }
        ViewGroup viewGroup3 = this.h;
        if (viewGroup3 != null && (recyclerView = (RecyclerView) viewGroup3.findViewById(R$id.rcv_view_scan_junk_connect_display)) != null) {
            Context context = recyclerView.getContext();
            cr3.e(context, "context");
            recyclerView.setLayoutManager(new CustomLinearLayoutManager(context, null, 0, 0, 14, null));
            recyclerView.addItemDecoration(new fi7(12, true, 0, 4, null));
            recyclerView.setItemAnimator(new ch6());
            recyclerView.setAdapter(this.k);
            recyclerView2 = recyclerView;
        }
        this.p = recyclerView2;
        qs0 qs0Var2 = this.k;
        if (qs0Var2 != null) {
            qs0Var2.setOnItemChildClickListener(new OnItemChildClickListener() { // from class: o.ur0
                @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                    CleanResultConnectViewModel.H0(CleanResultConnectViewModel.this, wp0Var, baseQuickAdapter, view2, i2);
                }
            });
        }
    }

    public final void I0(wp0 wp0Var) {
        this.j = wp0Var;
        P();
        W0();
        X0();
        int i = this.l;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && xp0.P()) {
                    c1();
                    return;
                }
                return;
            }
            if (AppUtil.j()) {
                Z0();
            }
            if (xp0.W()) {
                N(q0(!xp0.M("whats_app")));
            }
            if (xp0.N()) {
                if (xp0.M("app_manager")) {
                    N(T());
                } else {
                    long[] c = xp0.c();
                    if (c != null && c.length > 1) {
                        a1(c[0], c[1]);
                    } else if (Build.VERSION.SDK_INT >= 22 && !AppUtil.R()) {
                        a1(0L, 0L);
                    }
                }
            }
            if (xp0.Q()) {
                if (xp0.M("file")) {
                    e0();
                } else {
                    long[] h = xp0.h();
                    if (h != null && h.length > 1) {
                        f1(h[0], h[1]);
                    }
                }
            }
            h1();
            if (xp0.b.d()) {
                l1();
            }
        } else if (xp0.O()) {
            b1();
        }
    }

    public final void J0() {
        K0(new ss0(10), this.j);
    }

    public final void K0(final ss0 ss0Var, final wp0 wp0Var) {
        q18.a.postDelayed(new Runnable() { // from class: o.hs0
            @Override // java.lang.Runnable
            public final void run() {
                CleanResultConnectViewModel.L0(CleanResultConnectViewModel.this, ss0Var, wp0Var);
            }
        }, 200L);
    }

    public final void N(co1 co1Var) {
        if (co1Var == null) {
            return;
        }
        if (this.g == null) {
            this.g = new rz0();
        }
        rz0 rz0Var = this.g;
        if (rz0Var != null) {
            rz0Var.c(co1Var);
        }
    }

    public final void N0() {
        q18.a.post(new Runnable() { // from class: o.tr0
            @Override // java.lang.Runnable
            public final void run() {
                CleanResultConnectViewModel.O0(CleanResultConnectViewModel.this);
            }
        });
    }

    public final long O(List list) {
        Iterator it2 = list.iterator();
        long j = 0;
        while (it2.hasNext()) {
            j = LargeFiles.m.c((JunkInfo) it2.next());
            if (j > 0) {
                break;
            }
        }
        return j;
    }

    public final void P() {
        rz0 rz0Var;
        rz0 rz0Var2 = this.g;
        if (rz0Var2 != null) {
            if (rz0Var2 != null && !rz0Var2.isDisposed() && (rz0Var = this.g) != null) {
                rz0Var.dispose();
            }
            rz0 rz0Var3 = this.g;
            if (rz0Var3 != null) {
                rz0Var3.d();
            }
            this.g = null;
        }
        qr7 qr7Var = this.i;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        this.i = null;
        co1 co1Var = this.q;
        if (co1Var != null) {
            as7.a(co1Var);
        }
        this.q = null;
    }

    public final void P0() {
        K0(new ss0(12), this.j);
    }

    public final void Q(View view, int i, RecyclerView recyclerView) {
        S0();
        qs0 qs0Var = this.k;
        if (qs0Var != null) {
            Context context = view.getContext();
            cr3.e(context, "view.context");
            qs0Var.w(context, i, recyclerView);
        }
    }

    public final void Q0() {
        K0(new ss0(9), this.j);
    }

    public final void R() {
        P();
        this.j = null;
    }

    public final void R0(String str) {
        String str2;
        if (this.n == null) {
            this.n = a0();
        }
        int i = this.l;
        if (i != 1) {
            if (i != 2) {
                str2 = "click_battery_saver_result_page_function_card";
            } else {
                str2 = "click_clean_finish_page_function_card";
            }
        } else {
            str2 = "click_clean_phone_boost_result_page_function_card";
        }
        ir0.m(str2, str, this.n);
    }

    public final int S(ss0 ss0Var) {
        Collection collection;
        qs0 qs0Var = this.k;
        if (qs0Var != null) {
            collection = qs0Var.getData();
        } else {
            collection = null;
        }
        int i = 0;
        if (collection == null || collection.isEmpty()) {
            return 0;
        }
        int i2 = 0;
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                vu0.s();
            }
            if (ss0Var.f() > ((ss0) obj).f()) {
                return i2;
            }
            i = i2;
            i2 = i3;
        }
        return i + 1;
    }

    public final void S0() {
        String o0 = o0();
        if (o0 != null) {
            o58.d("setting_toolsbar_on", o0);
            xp0.K0(o0);
        }
    }

    public final co1 T() {
        vc5 s2 = vc5.l(new Callable() { // from class: o.as0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object U;
                U = CleanResultConnectViewModel.U(CleanResultConnectViewModel.this);
                return U;
            }
        }).B(ou6.c()).s(xh.c());
        l31 l31Var = new l31() { // from class: o.bs0
            @Override // o.l31
            public final void accept(Object obj) {
                CleanResultConnectViewModel.Y(obj);
            }
        };
        final CleanResultConnectViewModel$getAppManagerData$3 cleanResultConnectViewModel$getAppManagerData$3 = new vu2() { // from class: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$getAppManagerData$3
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                ProductionEnv.printStacktrace(th);
            }
        };
        return s2.x(l31Var, new l31() { // from class: o.cs0
            @Override // o.l31
            public final void accept(Object obj) {
                CleanResultConnectViewModel.Z(vu2.this, obj);
            }
        });
    }

    public final void T0(long j) {
        this.c = j;
    }

    public final void U0(TextView textView) {
        this.d = textView;
    }

    public final void V0(TextView textView) {
        this.e = textView;
    }

    public final void W0() {
        if (this.a.t2(this.b)) {
            ss0 ss0Var = new ss0(12);
            qs0 qs0Var = this.k;
            if (qs0Var != null) {
                qs0Var.addData(S(ss0Var), (int) ss0Var);
            }
        }
    }

    public final void X0() {
        if (i58.p()) {
            m1();
        }
    }

    public final void Y0() {
        this.m.put("android_R", Boolean.TRUE);
    }

    public final void Z0() {
        ss0 ss0Var = new ss0(AppUtil.L(R$string.clean_usage_access_allow), R$drawable.ic_battery_saver, AppUtil.L(R$string.clean_deep_title), AppUtil.L(R$string.clean_deep_hint2), 10);
        qs0 qs0Var = this.k;
        if (qs0Var != null) {
            qs0Var.addData(S(ss0Var), (int) ss0Var);
        }
    }

    public final String a0() {
        qs0 qs0Var;
        Collection<ss0> data;
        StringBuilder sb = new StringBuilder();
        if (this.k != null && c0() > 0 && (qs0Var = this.k) != null && (data = qs0Var.getData()) != null) {
            for (ss0 ss0Var : data) {
                sb.append("<");
                switch (ss0Var.f()) {
                    case 2:
                        sb.append("phone_boost");
                        break;
                    case 3:
                        sb.append("files_manager");
                        break;
                    case 4:
                        sb.append("phone_saver");
                        break;
                    case 5:
                        sb.append("app_manager");
                        break;
                    case 6:
                        sb.append("photo_clean");
                        break;
                    case 7:
                        sb.append("whatsapp_cleaner");
                        break;
                    case 8:
                        sb.append("large_files_clean");
                        break;
                    case 9:
                        sb.append("toolsbar");
                        break;
                    case 10:
                        sb.append("deep_clean");
                        break;
                    case 12:
                        sb.append(this.b.getName());
                        break;
                }
                sb.append(">");
            }
        }
        String sb2 = sb.toString();
        cr3.e(sb2, "result.toString()");
        return sb2;
    }

    public final void a1(long j, long j2) {
        CharSequence L;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 || j2 == 0) {
            if (!xp0.T()) {
                return;
            }
            this.f = true;
            xp0.D0("app_manager", System.currentTimeMillis());
        }
        if (i != 0 && j2 != 0) {
            String m = AppUtil.m(new BigDecimal(j2));
            L = e08.v(AppUtil.M(R$string.app_manager_delete_hint, Long.valueOf(j), m), m, "#FF4949", 0);
            cr3.e(L, "{\n      val size = AppUt…HIGHLIGHT_COLOR, 0)\n    }");
        } else {
            L = AppUtil.L(R$string.app_manager_delete_hint3);
            cr3.e(L, "{\n      AppUtil.getStrin…nager_delete_hint3)\n    }");
        }
        ss0 ss0Var = new ss0(AppUtil.L(R$string.view), R$drawable.ic_me_app_manager, L, AppUtil.L(R$string.app_manager_delete_hint2), 5);
        qs0 qs0Var = this.k;
        if (qs0Var != null) {
            qs0Var.addData(S(ss0Var), (int) ss0Var);
        }
    }

    public final qs0 b0() {
        return this.k;
    }

    public final void b1() {
        zd0.d(d61.a(nn1.c()), null, null, new CleanResultConnectViewModel$updateBatteryData$1(this, null), 3, null);
    }

    public final int c0() {
        List<T> data;
        qs0 qs0Var = this.k;
        if (qs0Var != null && (data = qs0Var.getData()) != 0) {
            return data.size();
        }
        return 0;
    }

    public final void c1() {
        float c = f46.b().c() * 100;
        long k = xp0.k();
        long a2 = f46.b().a();
        long j = a2 - k;
        if (c > xp0.s()) {
            if (k == 0 || (((float) j) * 100.0f) / ((float) k) > 1.0f) {
                xp0.g0(a2);
                int i = R$string.memory_boost_hint1;
                int i2 = (int) c;
                String M = AppUtil.M(i, i2 + "%");
                String L = AppUtil.L(R$string.clean_home_ram_boost);
                int i3 = R$drawable.ic_me_boost;
                ss0 ss0Var = new ss0(L, i3, e08.v(M, i2 + "%", "#FF4949", 0), AppUtil.L(R$string.memory_boost_hint2), 2);
                qs0 qs0Var = this.k;
                if (qs0Var != null) {
                    qs0Var.addData(S(ss0Var), (int) ss0Var);
                }
            }
        }
    }

    public final RecyclerView d0() {
        return this.p;
    }

    public final void d1(long j) {
        if (j != 0) {
            long j2 = this.c;
            if (j2 != -1) {
                long j3 = j + j2;
                ValueAnimator duration = ValueAnimator.ofFloat((float) j2, (float) j3).setDuration(1500L);
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.kr0
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        CleanResultConnectViewModel.e1(CleanResultConnectViewModel.this, valueAnimator);
                    }
                });
                this.c = j3;
                duration.start();
            }
        }
    }

    public final void e0() {
        qr7 qr7Var;
        c V;
        wp0 wp0Var = this.j;
        if (wp0Var != null && (V = wp0Var.V(3, 1)) != null) {
            final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$getFileData$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((List) obj);
                    return dd8.a;
                }

                public final void invoke(List<j50> list) {
                    if (list == null) {
                        return;
                    }
                    int unUsedTotalFileSizeLimitedForScan = GlobalConfig.getUnUsedTotalFileSizeLimitedForScan();
                    ArrayList arrayList = new ArrayList();
                    long j = 0;
                    long j2 = 0;
                    for (j50 j50Var : list) {
                        j += j50Var.c;
                        cr3.e(j50Var, "item");
                        arrayList.add(j50Var);
                        j2++;
                    }
                    if (j / AppUtil.c.longValueExact() > unUsedTotalFileSizeLimitedForScan) {
                        xp0.D0("file", System.currentTimeMillis());
                        xp0.b0(j2, j);
                        CleanResultConnectViewModel.this.f1(j2, j);
                    }
                }
            };
            qr7Var = V.s0(new w3() { // from class: o.rr0
                @Override // o.w3
                public final void call(Object obj) {
                    CleanResultConnectViewModel.f0(vu2.this, obj);
                }
            }, new w3() { // from class: o.sr0
                @Override // o.w3
                public final void call(Object obj) {
                    CleanResultConnectViewModel.g0((Throwable) obj);
                }
            });
        } else {
            qr7Var = null;
        }
        this.i = qr7Var;
    }

    public final void f1(long j, long j2) {
        String m = AppUtil.m(new BigDecimal(j2));
        ss0 ss0Var = new ss0(AppUtil.L(R$string.view), R$drawable.ic_me_file_manager, e08.v(AppUtil.M(R$string.files_manager_delete_hint, String.valueOf(j), m), m, "#FF4949", 0), AppUtil.L(R$string.files_manager_delete_hint2), 3);
        qs0 qs0Var = this.k;
        if (qs0Var != null) {
            qs0Var.addData(S(ss0Var), (int) ss0Var);
        }
    }

    public final void g1() {
        if (this.f) {
            this.f = false;
            xp0.G0(System.currentTimeMillis());
        }
    }

    public final void h0() {
        as7.a(this.q);
        vc5 n = jb1.s(GlobalConfig.getAppContext()).n();
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$getLargeFileData$1
            {
                super(1);
            }

            @Override // o.vu2
            public final nd5 invoke(@NotNull Long l) {
                long i1;
                cr3.f(l, "largeFileTotalSize");
                if (l.longValue() >= di2.k(GlobalConfig.getLargeFileCardSizeLimit())) {
                    i1 = CleanResultConnectViewModel.this.i1(l.longValue());
                    return vc5.q(Long.valueOf(i1));
                }
                return vc5.q(l);
            }
        };
        vc5 h = n.h(new kv2() { // from class: o.ds0
            @Override // o.kv2
            public final Object apply(Object obj) {
                nd5 i0;
                i0 = CleanResultConnectViewModel.i0(vu2.this, obj);
                return i0;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$getLargeFileData$2
            {
                super(1);
            }

            @Override // o.vu2
            public final nd5 invoke(@NotNull Long l) {
                long O;
                Object obj;
                long i1;
                cr3.f(l, "it");
                if (l.longValue() <= 0) {
                    CleanResultConnectViewModel.this.N0();
                    return vc5.q(l);
                }
                CleanResultConnectViewModel cleanResultConnectViewModel = CleanResultConnectViewModel.this;
                List q = jb1.s(GlobalConfig.getAppContext()).q();
                cr3.e(q, "getsInstance(GlobalConfi…xt()).largeJunkResultSync");
                O = cleanResultConnectViewModel.O(q);
                if (O > 0) {
                    i1 = CleanResultConnectViewModel.this.i1(l.longValue());
                    obj = Long.valueOf(i1);
                } else {
                    CleanResultConnectViewModel.this.N0();
                    obj = dd8.a;
                }
                return vc5.q(obj);
            }
        };
        vc5 B = h.h(new kv2() { // from class: o.es0
            @Override // o.kv2
            public final Object apply(Object obj) {
                nd5 j0;
                j0 = CleanResultConnectViewModel.j0(vu2.this, obj);
                return j0;
            }
        }).B(ou6.c());
        l31 l31Var = new l31() { // from class: o.fs0
            @Override // o.l31
            public final void accept(Object obj) {
                CleanResultConnectViewModel.k0(obj);
            }
        };
        final CleanResultConnectViewModel$getLargeFileData$4 cleanResultConnectViewModel$getLargeFileData$4 = new vu2() { // from class: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$getLargeFileData$4
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                ProductionEnv.printStacktrace(th);
            }
        };
        this.q = B.x(l31Var, new l31() { // from class: o.gs0
            @Override // o.l31
            public final void accept(Object obj) {
                CleanResultConnectViewModel.l0(vu2.this, obj);
            }
        });
    }

    public final void h1() {
        if (xp0.S()) {
            h0();
        }
    }

    public final long i1(long j) {
        if (j <= 0) {
            return 0L;
        }
        xp0.e0(j);
        String m = AppUtil.m(new BigDecimal(j));
        final ss0 ss0Var = new ss0(AppUtil.L(R$string.view), R$drawable.ic_large_files_card, e08.v(AppUtil.M(R$string.large_files_occupy, m), m, "#FF4949", 0), AppUtil.L(R$string.large_files_freeup), 8);
        q18.a.post(new Runnable() { // from class: o.wr0
            @Override // java.lang.Runnable
            public final void run() {
                CleanResultConnectViewModel.j1(CleanResultConnectViewModel.this, ss0Var);
            }
        });
        xp0.D0("large_file", System.currentTimeMillis());
        return j;
    }

    public final void k1(List list) {
        if (list.size() <= xp0.b.b()) {
            return;
        }
        Iterator it2 = list.iterator();
        long j = 0;
        while (it2.hasNext()) {
            j += ((PhotoSizeInfo) it2.next()).getPhotoSize();
        }
        Pair a2 = ca8.a(Integer.valueOf(list.size()), Long.valueOf(j));
        this.r = a2;
        cq5.d("photos_clean_card_exposure", a2);
        String m = AppUtil.m(new BigDecimal(j));
        ss0 ss0Var = new ss0(AppUtil.L(R$string.view), com.snaptube.ui.library.R$drawable.ic_image_filled, e08.v(AppUtil.M(R$string.photo_occupy, Integer.valueOf(list.size()), m), m, "#FF4949", 0), AppUtil.L(R$string.photo_clean_unneeded), 6);
        qs0 qs0Var = this.k;
        if (qs0Var != null) {
            qs0Var.addData(S(ss0Var), (int) ss0Var);
        }
    }

    public final void l1() {
        j24 viewLifecycleOwner;
        LifecycleCoroutineScope a2;
        Fragment fragment = this.f89o;
        if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null && (a2 = k24.a(viewLifecycleOwner)) != null) {
            a2.d(new CleanResultConnectViewModel$updatePhotoCleanerCard$1(this, null));
        }
    }

    public final PlayerGuideAdPos m0() {
        return this.b;
    }

    public final void m1() {
        ss0 ss0Var = new ss0(AppUtil.L(R$string.activate), R$drawable.ic_clean_tools_bar, AppUtil.L(R$string.tools_bar_tittle), AppUtil.L(R$string.clean_usage_access_toolbar_hint), 9);
        qs0 qs0Var = this.k;
        if (qs0Var != null) {
            qs0Var.addData(S(ss0Var), (int) ss0Var);
        }
    }

    public final tp0 n0() {
        return this.a;
    }

    public final void n1(long j) {
        if (j / AppUtil.c.longValueExact() > GlobalConfig.getWhatsAppTotalSize()) {
            String m = AppUtil.m(new BigDecimal(j));
            ss0 ss0Var = new ss0(AppUtil.L(R$string.clean_setting_clean), com.snaptube.ui.library.R$drawable.ic_wacleaner_whitefill, e08.v(AppUtil.M(R$string.waclean_clean_hint, m), m, "#FF4949", 0), AppUtil.L(R$string.waclean_clean_hint2), 7);
            qs0 qs0Var = this.k;
            if (qs0Var != null) {
                qs0Var.addData(S(ss0Var), (int) ss0Var);
            }
        }
        xp0.D0("whats_app", System.currentTimeMillis());
    }

    public final String o0() {
        int i = this.l;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return "battery_saver_result_page";
            }
            return "clean_finish_page";
        }
        return "clean_phone_boost_result_page";
    }

    public final ViewGroup p0() {
        return this.h;
    }

    public final co1 q0(boolean z) {
        if (z) {
            vc5 s2 = vc5.l(new Callable() { // from class: o.lr0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Long r0;
                    r0 = CleanResultConnectViewModel.r0();
                    return r0;
                }
            }).B(ou6.c()).s(xh.c());
            final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$getWhatsAppData$2
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Long) obj);
                    return dd8.a;
                }

                public final void invoke(Long l) {
                    CleanResultConnectViewModel cleanResultConnectViewModel = CleanResultConnectViewModel.this;
                    cr3.e(l, "it");
                    cleanResultConnectViewModel.n1(l.longValue());
                }
            };
            l31 l31Var = new l31() { // from class: o.mr0
                @Override // o.l31
                public final void accept(Object obj) {
                    CleanResultConnectViewModel.s0(vu2.this, obj);
                }
            };
            final CleanResultConnectViewModel$getWhatsAppData$3 cleanResultConnectViewModel$getWhatsAppData$3 = new vu2() { // from class: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$getWhatsAppData$3
                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return dd8.a;
                }

                public final void invoke(Throwable th) {
                    ProductionEnv.printStacktrace(th);
                }
            };
            return s2.x(l31Var, new l31() { // from class: o.nr0
                @Override // o.l31
                public final void accept(Object obj) {
                    CleanResultConnectViewModel.t0(vu2.this, obj);
                }
            });
        }
        vc5 B = zi7.a.f().B(ou6.c());
        final CleanResultConnectViewModel$getWhatsAppData$4 cleanResultConnectViewModel$getWhatsAppData$4 = new vu2() { // from class: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$getWhatsAppData$4
            @Override // o.vu2
            public final Long invoke(@NotNull Boolean bool) {
                cr3.f(bool, "it");
                return Long.valueOf(cj7.a.g());
            }
        };
        vc5 s3 = B.r(new kv2() { // from class: o.or0
            @Override // o.kv2
            public final Object apply(Object obj) {
                Long u0;
                u0 = CleanResultConnectViewModel.u0(vu2.this, obj);
                return u0;
            }
        }).s(xh.c());
        final vu2 vu2Var2 = new vu2() { // from class: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$getWhatsAppData$5
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Long) obj);
                return dd8.a;
            }

            public final void invoke(Long l) {
                CleanResultConnectViewModel cleanResultConnectViewModel = CleanResultConnectViewModel.this;
                cr3.e(l, "it");
                cleanResultConnectViewModel.n1(l.longValue());
            }
        };
        l31 l31Var2 = new l31() { // from class: o.pr0
            @Override // o.l31
            public final void accept(Object obj) {
                CleanResultConnectViewModel.v0(vu2.this, obj);
            }
        };
        final CleanResultConnectViewModel$getWhatsAppData$6 cleanResultConnectViewModel$getWhatsAppData$6 = new vu2() { // from class: com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel$getWhatsAppData$6
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                ProductionEnv.printStacktrace(th);
            }
        };
        return s3.x(l31Var2, new l31() { // from class: o.qr0
            @Override // o.l31
            public final void accept(Object obj) {
                CleanResultConnectViewModel.w0(vu2.this, obj);
            }
        });
    }

    public final boolean x0() {
        Collection data;
        qs0 qs0Var = this.k;
        if (qs0Var != null && (data = qs0Var.getData()) != null) {
            return !data.isEmpty();
        }
        return false;
    }

    public final boolean y0() {
        Collection<ss0> data;
        qs0 qs0Var = this.k;
        if (qs0Var != null && (data = qs0Var.getData()) != null) {
            for (ss0 ss0Var : data) {
                if (12 == ss0Var.f()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void z0(ViewStub viewStub, wp0 wp0Var, boolean z) {
        ViewParent viewParent;
        if (viewStub != null) {
            viewParent = viewStub.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent == null) {
            return;
        }
        viewStub.setLayoutResource(R$layout.view_scan_junk_connect);
        this.h = (ViewGroup) viewStub.inflate();
        E0(wp0Var);
        F0(wp0Var, z);
        I0(wp0Var);
    }
}
