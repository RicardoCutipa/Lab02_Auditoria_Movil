package com.dayuwuxian.clean.ui.detail;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.chad.library.adapter.base.entity.node.BaseNode;
import com.dayuwuxian.clean.CleanModule;
import com.dayuwuxian.clean.R$color;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$integer;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.adapter.CustomLinearLayoutManager;
import com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel;
import com.dayuwuxian.clean.guide.SettingsGuide;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.dayuwuxian.clean.ui.detail.ScanJunkFileFragment;
import com.dayuwuxian.clean.ui.widget.MultiplePermissionDialog;
import com.dayuwuxian.clean.ui.widget.StickyLayout;
import com.dayuwuxian.clean.util.AppUtil;
import com.dywx.design.R$attr;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.log.counter.EventCounterManager;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Timer;
import java.util.concurrent.TimeUnit;
import o.aq0;
import o.br3;
import o.ch6;
import o.co1;
import o.do7;
import o.f26;
import o.f90;
import o.ho5;
import o.ie7;
import o.io7;
import o.ir0;
import o.j55;
import o.jb1;
import o.jk1;
import o.jm2;
import o.l31;
import o.ms0;
import o.mt;
import o.no1;
import o.no5;
import o.oo1;
import o.or3;
import o.ou6;
import o.p91;
import o.pc4;
import o.q18;
import o.qr7;
import o.r92;
import o.rs;
import o.rs0;
import o.ry1;
import o.sd4;
import o.sp0;
import o.t27;
import o.u68;
import o.uf3;
import o.uo7;
import o.v08;
import o.vc5;
import o.vj1;
import o.vt6;
import o.vv7;
import o.w07;
import o.w3;
import o.wa7;
import o.wp0;
import o.ww3;
import o.x3;
import o.xh;
import o.xp0;
import o.yc4;
import o.ye5;
import o.yh;
import o.zw3;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.data.JunkInfo;
import snap.clean.boost.fast.security.master.work.AppCacheScanWorker;
import snap.clean.boost.fast.security.master.work.OverallScanWorker;
/* loaded from: classes2.dex */
public class ScanJunkFileFragment extends BaseCleanFragment implements ye5, View.OnClickListener {
    public BigDecimal A;
    public long A0;
    public BigDecimal B;
    public vt6.b B0;
    public TextView C;
    public vj1.b C0;
    public TextView D;
    public ViewGroup E;
    public long F;
    public int F0;
    public long G;
    public long H;
    public View H0;
    public long I;
    public AppBarLayout J0;
    public int K0;
    public co1 M;
    public CollapsingToolbarLayout M0;
    public co1 N;
    public Toolbar N0;
    public TextView O;
    public ViewStub O0;
    public TextView P;
    public ViewStub P0;
    public View Q;
    public ViewStub Q0;
    public LottieAnimationView R;
    public ViewStub R0;
    public LottieAnimationView S;
    public ImageView S0;
    public LottieAnimationView T;
    public TextView T0;
    public int U;
    public TextView U0;
    public CleanResultConnectViewModel V0;
    public float W;
    public rs0 W0;
    public float X;
    public AnimatorSet X0;
    public float Y;
    public ViewGroup Y0;
    public float Z;
    public MultiplePermissionDialog Z0;
    public Timer a1;
    public boolean b1;
    public qr7 c1;
    public boolean d1;
    public long e1;
    public ProgressBar f0;
    public co1 g1;
    public RecyclerView.i h1;
    public ObjectAnimator l1;
    public ValueAnimator m1;
    public StickyLayout n;
    public List n1;

    /* renamed from: o  reason: collision with root package name */
    public RecyclerView f97o;
    public j55 p;
    public LinearLayoutManager q;
    public Random q1;
    public TextView r;
    public BigDecimal r1;
    public TextView s;
    public ViewGroup t;
    public long t1;
    public ViewGroup u;
    public ValueAnimator u1;
    public TextView v;
    public ValueAnimator v0;
    public TextView w;
    public FrameLayout x;
    public Handler y;
    public boolean y0;
    public BigDecimal z;
    public ValueAnimator z0;
    public ww3 J = new ww3();
    public HashSet K = new HashSet();
    public boolean L = false;
    public int V = 25;
    public boolean w0 = false;
    public boolean x0 = false;
    public final BigDecimal D0 = new BigDecimal("10.00");
    public final BigDecimal E0 = new BigDecimal("0.00");
    public SharedPreferences G0 = GlobalConfig.getAppContext().getSharedPreferences("clean_content_sp", 0);
    public boolean I0 = false;
    public boolean L0 = false;
    public boolean f1 = false;
    public Map i1 = new mt();
    public Map j1 = new mt();
    public boolean k1 = false;
    public final or3 o1 = new t();
    public final oo1 p1 = new u();
    public Map s1 = new HashMap();

    /* loaded from: classes2.dex */
    public class a implements sd4 {
        public a() {
        }

        @Override // o.sd4
        /* renamed from: b */
        public void a(pc4 pc4Var) {
            ScanJunkFileFragment.this.S.setVisibility(4);
            ScanJunkFileFragment.this.S.setComposition(pc4Var);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements sd4 {
        public b() {
        }

        @Override // o.sd4
        /* renamed from: b */
        public void a(Throwable th) {
            ProductionEnv.logException("LottieException", th);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements sd4 {
        public c() {
        }

        @Override // o.sd4
        /* renamed from: b */
        public void a(pc4 pc4Var) {
            ScanJunkFileFragment.this.R.setVisibility(4);
            ScanJunkFileFragment.this.R.setComposition(pc4Var);
        }
    }

    /* loaded from: classes2.dex */
    public class d extends p91 {
        public d() {
        }

        @Override // o.p91
        public void b(float f) {
            if (ScanJunkFileFragment.this.I0 && ScanJunkFileFragment.this.isAdded()) {
                ScanJunkFileFragment.this.H0.setAlpha(1.0f - f);
            }
        }

        @Override // o.p91
        public void c(int i) {
            if (ScanJunkFileFragment.this.I0 && ScanJunkFileFragment.this.isAdded()) {
                ScanJunkFileFragment.this.K0 = i;
                if (i == p91.c.a()) {
                    ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
                    scanJunkFileFragment.d.setTitle(scanJunkFileFragment.getString(R$string.junk_info_found, AppUtil.m(scanJunkFileFragment.z)));
                    return;
                }
                ScanJunkFileFragment scanJunkFileFragment2 = ScanJunkFileFragment.this;
                scanJunkFileFragment2.d.setTitle(scanJunkFileFragment2.getString(R$string.clean_scan_junk_title));
                if (ScanJunkFileFragment.this.L0) {
                    if (no5.g()) {
                        ScanJunkFileFragment.this.o5();
                    } else {
                        ScanJunkFileFragment.this.M2("android.permission.MANAGE_EXTERNAL_STORAGE");
                    }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (valueAnimator.getAnimatedFraction() == 1.0f) {
                ScanJunkFileFragment.this.y0 = true;
            }
            if (!ScanJunkFileFragment.this.w0) {
                ScanJunkFileFragment.this.G6(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f extends wa7 {
        public f() {
        }

        @Override // o.wa7, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ScanJunkFileFragment.this.w0 = true;
        }

        @Override // o.wa7, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScanJunkFileFragment.this.w0 = false;
        }
    }

    /* loaded from: classes2.dex */
    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
            scanJunkFileFragment.M6(scanJunkFileFragment.r1);
        }
    }

    /* loaded from: classes2.dex */
    public class h extends wa7 {
        public h() {
        }

        @Override // o.wa7, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScanJunkFileFragment.this.w.setBackgroundResource(0);
            ScanJunkFileFragment.this.n5(true);
        }
    }

    /* loaded from: classes2.dex */
    public class i implements l31 {
        public final /* synthetic */ List a;

        public i(List list) {
            this.a = list;
        }

        @Override // o.l31
        /* renamed from: a */
        public void accept(Long l) {
            if (this.a.size() > 0) {
                ScanJunkFileFragment.this.E6((jm2) this.a.remove(0));
            }
            if (this.a.size() == 0) {
                ScanJunkFileFragment.this.p.D();
                ScanJunkFileFragment.this.P6();
                ScanJunkFileFragment.this.r5();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class j extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public j(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            int i;
            ScanJunkFileFragment.this.q3();
            ViewGroup viewGroup = ScanJunkFileFragment.this.u;
            int i2 = 8;
            if (this.a) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
            ViewGroup viewGroup2 = ScanJunkFileFragment.this.t;
            if (!this.a) {
                i2 = 0;
            }
            viewGroup2.setVisibility(i2);
            if (this.a) {
                ScanJunkFileFragment.this.S.setVisibility(0);
                ScanJunkFileFragment.this.S.x();
            } else {
                ScanJunkFileFragment.this.R.setVisibility(0);
                ScanJunkFileFragment.this.R.x();
            }
            ScanJunkFileFragment.this.u6(this.a);
        }
    }

    /* loaded from: classes2.dex */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScanJunkFileFragment.this.onBackPressed();
        }
    }

    /* loaded from: classes2.dex */
    public class l extends wa7 {
        public l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(boolean z) {
            if (!z) {
                ScanJunkFileFragment.this.t6();
                ScanJunkFileFragment.this.V0.g1();
            }
        }

        @Override // o.wa7, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!ScanJunkFileFragment.this.f1) {
                ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
                if (scanJunkFileFragment.t2(scanJunkFileFragment.W2())) {
                    ScanJunkFileFragment.this.r6();
                    return;
                }
            }
            EventCounterManager.a("clean_junk").b();
            ScanJunkFileFragment scanJunkFileFragment2 = ScanJunkFileFragment.this;
            scanJunkFileFragment2.j0(scanJunkFileFragment2.R2(), "clean", new sp0() { // from class: o.ws6
                @Override // o.sp0
                public final void a(boolean z) {
                    ScanJunkFileFragment.l.this.b(z);
                }
            });
        }
    }

    /* loaded from: classes2.dex */
    public class m implements vj1.b {
        public final /* synthetic */ List a;
        public final /* synthetic */ int b;
        public final /* synthetic */ BigDecimal c;
        public final /* synthetic */ int[] d;

        /* loaded from: classes2.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (ScanJunkFileFragment.this.getContext() == null) {
                    return;
                }
                float animatedFraction = valueAnimator.getAnimatedFraction();
                BigDecimal bigDecimal = m.this.c;
                BigDecimal subtract = bigDecimal.subtract(BigDecimal.valueOf(((float) bigDecimal.longValue()) * animatedFraction));
                ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
                if (subtract.compareTo(scanJunkFileFragment.D0) <= 0) {
                    subtract = ScanJunkFileFragment.this.E0;
                }
                scanJunkFileFragment.N6(subtract);
                if (ScanJunkFileFragment.this.f0 != null) {
                    ScanJunkFileFragment.this.f0.setProgress((int) (1000.0f * animatedFraction));
                }
                m mVar = m.this;
                if (mVar.d[0] < mVar.a.size()) {
                    m mVar2 = m.this;
                    ScanJunkFileFragment.this.D6(((uf3) mVar2.a.get(mVar2.d[0])).z());
                } else {
                    m.this.d[0] = 0;
                }
                m mVar3 = m.this;
                int[] iArr = mVar3.d;
                iArr[0] = iArr[0] + 1;
                AppBarLayout appBarLayout = ScanJunkFileFragment.this.J0;
                Context context = ScanJunkFileFragment.this.getContext();
                int i = R$color.end_top_scan_color;
                int color = ContextCompat.getColor(context, i);
                Context context2 = ScanJunkFileFragment.this.getContext();
                int i2 = R$color.clean_second_color;
                appBarLayout.setBackgroundColor(AppUtil.o(animatedFraction, color, ContextCompat.getColor(context2, i2)));
                ScanJunkFileFragment.this.b.setBackgroundColor(AppUtil.o(animatedFraction, ContextCompat.getColor(ScanJunkFileFragment.this.getContext(), i), ContextCompat.getColor(ScanJunkFileFragment.this.getContext(), i2)));
            }
        }

        public m(List list, int i, BigDecimal bigDecimal, int[] iArr) {
            this.a = list;
            this.b = i;
            this.c = bigDecimal;
            this.d = iArr;
        }

        @Override // o.vj1.b
        public void a(boolean z) {
            int i;
            vj1.h().n(true);
            ArrayList arrayList = new ArrayList(this.a.size());
            for (uf3 uf3Var : this.a) {
                if (!TextUtils.isEmpty(uf3Var.z())) {
                    arrayList.add(uf3Var.z());
                }
            }
            ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
            scanJunkFileFragment.a2(scanJunkFileFragment.n1);
            zw3.a.b(arrayList);
            ScanJunkFileFragment.this.M = vc5.o(0L, 500L, TimeUnit.MILLISECONDS).s(xh.c()).C(new f26() { // from class: o.xs6
                @Override // o.f26
                public final boolean test(Object obj) {
                    boolean h;
                    h = ScanJunkFileFragment.m.this.h((Long) obj);
                    return h;
                }
            }).y(new l31() { // from class: o.ys6
                @Override // o.l31
                public final void accept(Object obj) {
                    ScanJunkFileFragment.m.this.i((Long) obj);
                }
            }, new l31() { // from class: o.zs6
                @Override // o.l31
                public final void accept(Object obj) {
                    ScanJunkFileFragment.m.this.j((Throwable) obj);
                }
            }, new x3() { // from class: o.at6
                @Override // o.x3
                public final void run() {
                    ScanJunkFileFragment.m.this.k();
                }
            });
            int i2 = this.b;
            if (3 < i2) {
                i = 1500;
            } else {
                i = i2 * 500;
            }
            long j = i;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(j);
            ScanJunkFileFragment scanJunkFileFragment2 = ScanJunkFileFragment.this;
            scanJunkFileFragment2.A6(scanJunkFileFragment2.U, 0, j);
            duration.addUpdateListener(new a());
            duration.start();
            ScanJunkFileFragment.this.l6();
            ScanJunkFileFragment.this.k6();
        }

        @Override // o.vj1.b
        public void b(uf3 uf3Var, boolean z) {
            if (!z) {
                return;
            }
            if (uf3Var.a() != null) {
                ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
                scanJunkFileFragment.A = scanJunkFileFragment.A.add(uf3Var.a());
            }
            ScanJunkFileFragment.this.n1 = new LinkedList();
            ScanJunkFileFragment.this.n1.add(uf3Var.z());
            ScanJunkFileFragment scanJunkFileFragment2 = ScanJunkFileFragment.this;
            scanJunkFileFragment2.N6(scanJunkFileFragment2.z.subtract(ScanJunkFileFragment.this.A));
            ScanJunkFileFragment.this.D6(uf3Var.z());
        }

        @Override // o.vj1.b
        public void c() {
            ScanJunkFileFragment.this.H = SystemClock.elapsedRealtime();
            ScanJunkFileFragment.this.w.setText(R$string.clean_loading);
            ScanJunkFileFragment.this.w.setEnabled(false);
            ScanJunkFileFragment.this.f97o.setItemAnimator(new ch6());
            for (BaseNode baseNode : ScanJunkFileFragment.this.p.getData()) {
                if (baseNode instanceof w07) {
                    ((w07) baseNode).k(0);
                }
            }
            ScanJunkFileFragment.this.p.notifyDataSetChanged();
        }

        public final /* synthetic */ boolean h(Long l) {
            if (l.longValue() <= 2 && ScanJunkFileFragment.this.p.getData().size() > 0) {
                return true;
            }
            return false;
        }

        public final /* synthetic */ void i(Long l) {
            if (ScanJunkFileFragment.this.p.getData().size() > 0) {
                ScanJunkFileFragment.this.p.t();
            }
        }

        public final /* synthetic */ void j(Throwable th) {
            ScanJunkFileFragment.this.C6();
        }

        public final /* synthetic */ void k() {
            ScanJunkFileFragment.this.C6();
        }
    }

    /* loaded from: classes2.dex */
    public class n implements ValueAnimator.AnimatorUpdateListener {
        public n() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ScanJunkFileFragment.this.T.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* loaded from: classes2.dex */
    public class o implements DialogInterface.OnClickListener {
        public o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == -1) {
                dialogInterface.dismiss();
            } else if (i == -2) {
                if (vt6.r().w()) {
                    if (ScanJunkFileFragment.this.F != 0) {
                        ScanJunkFileFragment.this.m6("scan_finish_user_exit", SystemClock.elapsedRealtime() - ScanJunkFileFragment.this.F);
                    }
                    ScanJunkFileFragment.this.i6();
                    ScanJunkFileFragment.this.k5();
                }
                dialogInterface.dismiss();
                ScanJunkFileFragment.super.onBackPressed();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class p implements j55.b {
        public p() {
        }

        @Override // o.j55.b
        public void a(BaseViewHolder baseViewHolder, View view, BaseNode baseNode, int i) {
            int findParentNode;
            if (((w07) baseNode).e() && (findParentNode = ScanJunkFileFragment.this.p.findParentNode(baseNode)) >= 0) {
                ScanJunkFileFragment.this.p.collapse(findParentNode, false, true, null);
                BaseNode baseNode2 = ScanJunkFileFragment.this.p.getData().get(findParentNode);
                if (baseNode2 instanceof jm2) {
                    jm2 jm2Var = (jm2) baseNode2;
                    if (jm2Var.f()) {
                        jm2Var.h(false);
                        ScanJunkFileFragment.this.p.expand(findParentNode);
                    }
                }
            }
        }

        @Override // o.j55.b
        public void b(BaseViewHolder baseViewHolder, View view, BaseNode baseNode, int i, boolean z) {
            if (z) {
                ScanJunkFileFragment.this.f97o.scrollBy(0, jk1.b(ScanJunkFileFragment.this.getContext(), 60));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class q implements j55.a {
        public q() {
        }

        @Override // o.j55.a
        public void a(BaseNode baseNode) {
            boolean z;
            BigDecimal C = ScanJunkFileFragment.this.p.C();
            ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
            if (C != null && C.floatValue() > 0.0f) {
                z = true;
            } else {
                z = false;
            }
            scanJunkFileFragment.n5(z);
            ScanJunkFileFragment.this.M6(C);
        }
    }

    /* loaded from: classes2.dex */
    public class r implements Handler.Callback {
        public r() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (ScanJunkFileFragment.this.isAdded() && ScanJunkFileFragment.this.getContext() != null) {
                int i = message.arg1;
                if (i != 2 && i != 6) {
                    if (i == 1) {
                        ScanJunkFileFragment.this.G5((JunkInfo) message.obj);
                    } else if (i == 3) {
                        if (!ScanJunkFileFragment.this.Q5()) {
                            ScanJunkFileFragment.this.E6((jm2) message.obj);
                        }
                        CleanModule.SCAN_JUNK.saveLastBackgroundScanTime();
                        xp0.d0(Boolean.TRUE);
                    } else if (i == 4) {
                        ww3 ww3Var = new ww3();
                        for (JunkInfo junkInfo : (List) message.obj) {
                            ScanJunkFileFragment.this.I5(junkInfo, ww3Var);
                        }
                    } else if (i == 5) {
                        int i2 = message.what;
                        if (i2 == 1) {
                            ScanJunkFileFragment.this.Y = ((Float) message.obj).floatValue();
                        } else if (i2 == 2) {
                            ScanJunkFileFragment.this.W = ((Float) message.obj).floatValue();
                        } else if (i2 == 3) {
                            ScanJunkFileFragment.this.X = ((Float) message.obj).floatValue();
                        }
                        ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
                        scanJunkFileFragment.Z = ((scanJunkFileFragment.W + ScanJunkFileFragment.this.Y) + ScanJunkFileFragment.this.X) / 3.0f;
                        ScanJunkFileFragment.this.J6();
                    } else if (i == 7) {
                        ScanJunkFileFragment.this.I6((String) message.obj);
                    }
                } else {
                    ScanJunkFileFragment scanJunkFileFragment2 = ScanJunkFileFragment.this;
                    scanJunkFileFragment2.E5(scanJunkFileFragment2.J, false);
                    if (ScanJunkFileFragment.this.v0 == null || !ScanJunkFileFragment.this.v0.isRunning()) {
                        ScanJunkFileFragment.this.G6(1000);
                    } else {
                        ScanJunkFileFragment.this.v0.cancel();
                        ScanJunkFileFragment.this.t5();
                    }
                    if (message.arg1 == 2) {
                        RxBus.d().f(1151);
                    }
                    ScanJunkFileFragment.this.F6();
                }
            }
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class s implements vt6.b {

        /* loaded from: classes2.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ScanJunkFileFragment.this.B6(true);
                ScanJunkFileFragment.this.w.setText(ScanJunkFileFragment.this.B5());
                ScanJunkFileFragment.this.p.setList(ScanJunkFileFragment.this.z5());
            }
        }

        public s() {
        }

        @Override // o.vt6.b
        public void a() {
            ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
            scanJunkFileFragment.n6(scanJunkFileFragment.J, 2);
        }

        @Override // o.vt6.b
        public void b() {
            ScanJunkFileFragment.this.F = SystemClock.elapsedRealtime();
            FragmentActivity activity = ScanJunkFileFragment.this.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new a());
            }
        }

        @Override // o.vt6.b
        public void c() {
            ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
            scanJunkFileFragment.n6(scanJunkFileFragment.x5(GarbageType.TYPE_APK, scanJunkFileFragment.J.a()), 3);
            ScanJunkFileFragment scanJunkFileFragment2 = ScanJunkFileFragment.this;
            scanJunkFileFragment2.n6(scanJunkFileFragment2.x5(GarbageType.TYPE_AD, scanJunkFileFragment2.J.f()), 3);
            ScanJunkFileFragment scanJunkFileFragment3 = ScanJunkFileFragment.this;
            scanJunkFileFragment3.n6(scanJunkFileFragment3.x5(GarbageType.TYPE_TEMP, scanJunkFileFragment3.J.h()), 3);
            if (rs.d()) {
                ScanJunkFileFragment scanJunkFileFragment4 = ScanJunkFileFragment.this;
                scanJunkFileFragment4.n6(scanJunkFileFragment4.x5(GarbageType.TYPE_EMPTY_DIR, scanJunkFileFragment4.J.e()), 3);
                ScanJunkFileFragment scanJunkFileFragment5 = ScanJunkFileFragment.this;
                scanJunkFileFragment5.n6(scanJunkFileFragment5.x5(GarbageType.TYPE_THUMB, scanJunkFileFragment5.J.i()), 3);
                ScanJunkFileFragment scanJunkFileFragment6 = ScanJunkFileFragment.this;
                scanJunkFileFragment6.n6(scanJunkFileFragment6.x5(GarbageType.TYPE_TRASH, scanJunkFileFragment6.J.j()), 3);
                ScanJunkFileFragment scanJunkFileFragment7 = ScanJunkFileFragment.this;
                scanJunkFileFragment7.n6(scanJunkFileFragment7.x5(GarbageType.TYPE_COMPRESSED_FILE, scanJunkFileFragment7.J.d()), 3);
            }
            ScanJunkFileFragment.this.G0.edit().putBoolean("app_overall_scan_worker_if_", true).apply();
        }

        @Override // o.vt6.b
        public void d(JunkInfo junkInfo) {
            ScanJunkFileFragment.this.n6(junkInfo, 1);
            jb1.s(GlobalConfig.getAppContext()).A(junkInfo);
        }

        @Override // o.vt6.b
        public void e() {
            ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
            scanJunkFileFragment.n6(scanJunkFileFragment.x5(GarbageType.TYPE_APP_CACHE, scanJunkFileFragment.J.b()), 3);
            ScanJunkFileFragment scanJunkFileFragment2 = ScanJunkFileFragment.this;
            scanJunkFileFragment2.n6(scanJunkFileFragment2.x5(GarbageType.TYPE_APP_FILE, scanJunkFileFragment2.J.c()), 3);
            ScanJunkFileFragment.this.G0.edit().putBoolean("app_cache_scan_worker_if_succeed", true).apply();
        }

        @Override // o.vt6.b
        public void f(List list) {
        }

        @Override // o.vt6.b
        public void g() {
            ScanJunkFileFragment scanJunkFileFragment = ScanJunkFileFragment.this;
            scanJunkFileFragment.n6(scanJunkFileFragment.J, 6);
        }

        @Override // o.vt6.b
        public void h(JunkInfo junkInfo) {
            if (junkInfo.getJunkType() != GarbageType.TYPE_LARGE_FILE) {
                ScanJunkFileFragment.this.n6(junkInfo, 1);
            }
            jb1.s(GlobalConfig.getAppContext()).A(junkInfo);
        }

        @Override // o.vt6.b
        public void i(float f) {
            ScanJunkFileFragment.this.o6(3, f);
        }

        @Override // o.vt6.b
        public void j(float f) {
            ScanJunkFileFragment.this.o6(1, f);
        }
    }

    /* loaded from: classes2.dex */
    public class t implements or3 {
        public t() {
        }

        @Override // o.or3
        public boolean a(int i) {
            return ScanJunkFileFragment.this.p.G(i);
        }

        @Override // o.or3
        public void c() {
            ScanJunkFileFragment.this.n.invalidate();
        }

        @Override // o.or3
        public int d(int i) {
            return ScanJunkFileFragment.this.p.x(i);
        }

        @Override // o.or3
        public void e(RecyclerView.a0 a0Var, int i) {
            if (a0Var instanceof BaseViewHolder) {
                ScanJunkFileFragment.this.p.bindViewHolder((BaseViewHolder) a0Var, i);
            }
        }

        @Override // o.or3
        public RecyclerView.a0 f(ViewGroup viewGroup, int i) {
            RecyclerView.a0 createViewHolder = ScanJunkFileFragment.this.p.createViewHolder(viewGroup, i);
            createViewHolder.itemView.setBackgroundColor(ry1.b(createViewHolder.itemView.getContext(), R$attr.bgColor, com.snaptube.ui.library.R$color.bg));
            return createViewHolder;
        }

        @Override // o.or3
        public void g(RecyclerView.i iVar) {
            ScanJunkFileFragment.this.p.registerAdapterDataObserver(iVar);
        }

        @Override // o.or3
        public int getItemViewType(int i) {
            return ScanJunkFileFragment.this.p.getItemViewType(i);
        }

        @Override // o.or3
        public int h(int i) {
            return ScanJunkFileFragment.this.p.y(i);
        }
    }

    /* loaded from: classes2.dex */
    public class u implements oo1 {
        public u() {
        }

        @Override // o.oo1
        public boolean a(int i) {
            return ScanJunkFileFragment.this.p.G(i);
        }

        @Override // o.oo1
        public boolean b(int i) {
            return !ScanJunkFileFragment.this.p.G(i);
        }
    }

    /* loaded from: classes2.dex */
    public class v extends RecyclerView.i {
        public v() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void b(int i, int i2) {
            super.b(i, i2);
            if (ScanJunkFileFragment.this.b1) {
                ScanJunkFileFragment.this.p.L(null);
                ScanJunkFileFragment.this.b1 = false;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class w implements sd4 {
        public w() {
        }

        @Override // o.sd4
        /* renamed from: b */
        public void a(Throwable th) {
            ProductionEnv.logException("LottieException", th);
        }
    }

    private void N5() {
        this.c1 = RxBus.d().c(1181, 1182, 1143).x0(yh.c()).s0(new w3() { // from class: o.js6
            @Override // o.w3
            public final void call(Object obj) {
                ScanJunkFileFragment.this.W5((RxBus.d) obj);
            }
        }, new f90());
    }

    private void O5() {
        this.f97o.getRecycledViewPool().k(1, 2);
        this.f97o.getRecycledViewPool().k(2, 6);
        CustomLinearLayoutManager customLinearLayoutManager = new CustomLinearLayoutManager(getContext());
        this.q = customLinearLayoutManager;
        this.f97o.setLayoutManager(customLinearLayoutManager);
        this.f97o.setAdapter(this.p);
        this.f97o.setVerticalScrollBarEnabled(false);
        this.f97o.addItemDecoration(new no1(getContext(), this.p1));
        if (this.f97o.getItemAnimator() != null) {
            ((androidx.recyclerview.widget.s) this.f97o.getItemAnimator()).W(false);
        }
        this.n.m0(new uo7(this.n.getStickContainer(), this.o1, jk1.b(GlobalConfig.getAppContext(), 1)));
        j55 j55Var = this.p;
        v vVar = new v();
        this.h1 = vVar;
        j55Var.registerAdapterDataObserver(vVar);
    }

    public static /* synthetic */ int T5(JunkInfo junkInfo, JunkInfo junkInfo2) {
        boolean z;
        boolean z2 = false;
        if (junkInfo.getFilesCount() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (junkInfo2.getFilesCount() > 0) {
            z2 = true;
        }
        long lastModified = junkInfo.getLastModified();
        long lastModified2 = junkInfo2.getLastModified();
        int compare = Boolean.compare(z2, z);
        if (compare == 0) {
            return Long.compare(lastModified2, lastModified);
        }
        return compare;
    }

    public static /* synthetic */ int U5(JunkInfo junkInfo, JunkInfo junkInfo2) {
        if (junkInfo2.getJunkSize() > junkInfo.getJunkSize()) {
            return 1;
        }
        if (junkInfo2.getJunkSize() < junkInfo.getJunkSize()) {
            return -1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W5(RxBus.d dVar) {
        int i2 = dVar.a;
        if (i2 != 1143) {
            if (i2 != 1181) {
                if (i2 == 1182) {
                    s6();
                    return;
                }
                return;
            }
            v6(true);
        } else if (!this.L) {
            h6(true);
        }
    }

    public static /* synthetic */ void X5() {
        vt6.r().F(true);
    }

    private void f6() {
        MultiplePermissionDialog multiplePermissionDialog = this.Z0;
        if (multiplePermissionDialog != null) {
            multiplePermissionDialog.k0(false);
            this.Z0.dismiss();
        }
        i6();
        vj1.h().e();
        k5();
        b0(getContext(), "from_card_scan");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k5() {
        vt6.r().n();
        vt6.r().A();
    }

    private void l5() {
        Timer timer = this.a1;
        if (timer != null) {
            timer.cancel();
            this.a1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r6() {
    }

    private void s5() {
        BigDecimal bigDecimal;
        boolean z = true;
        if (!this.L && (bigDecimal = this.r1) != null && bigDecimal.compareTo(this.B) < 1) {
            xp0.Z();
            i6();
            k5();
            p5();
        }
        RxBus.d().f(1118);
        RxBus.d().f(1144);
        List l0 = AppUtil.l0(AppUtil.m(this.A));
        this.D.setText((CharSequence) l0.get(0));
        this.v.setText((CharSequence) l0.get(1));
        this.J0.setBackgroundColor(ContextCompat.getColor(this.b.getContext(), R$color.clean_second_color));
        if (this.A.compareTo(new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL)) <= 0) {
            z = false;
        }
        q6(z);
    }

    private void s6() {
        if (AppUtil.j()) {
            this.Z0 = ho5.e("scan_result", getContext(), new Runnable() { // from class: o.ns6
                @Override // java.lang.Runnable
                public final void run() {
                    ScanJunkFileFragment.this.Z5();
                }
            }, new Runnable() { // from class: o.os6
                @Override // java.lang.Runnable
                public final void run() {
                    ScanJunkFileFragment.this.a6();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t6() {
        br3.d(br3.b(), this);
        if (this.V0.x0()) {
            v6(false);
            this.V0.g1();
        }
    }

    private String y5() {
        if (getActivity() != null && getActivity().getIntent() != null) {
            return getActivity().getIntent().getStringExtra("clean_from");
        }
        return "";
    }

    private void y6() {
        co1 co1Var = this.M;
        if (co1Var != null && !co1Var.isDisposed()) {
            this.M.dispose();
        }
        this.M = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List z5() {
        ArrayList arrayList = new ArrayList();
        jm2 jm2Var = new jm2(GarbageType.TYPE_APP_CACHE, null, AppUtil.L(R$string.app_cache));
        jm2Var.i(0);
        arrayList.add(jm2Var);
        jm2 jm2Var2 = new jm2(GarbageType.TYPE_TRASH, null, AppUtil.L(R$string.trash));
        jm2Var2.i(0);
        arrayList.add(jm2Var2);
        jm2 jm2Var3 = new jm2(GarbageType.TYPE_THUMB, null, AppUtil.L(R$string.thumbnail));
        jm2Var3.i(0);
        arrayList.add(jm2Var3);
        jm2 jm2Var4 = new jm2(GarbageType.TYPE_AD, null, AppUtil.L(R$string.app_log_junk));
        jm2Var4.i(0);
        arrayList.add(jm2Var4);
        jm2 jm2Var5 = new jm2(GarbageType.TYPE_UNINSTALL, null, AppUtil.L(R$string.uninstall));
        jm2Var5.i(0);
        arrayList.add(jm2Var5);
        jm2 jm2Var6 = new jm2(GarbageType.TYPE_TEMP, null, AppUtil.L(R$string.temp_file_junk));
        jm2Var6.i(0);
        arrayList.add(jm2Var6);
        jm2 jm2Var7 = new jm2(GarbageType.TYPE_APK, null, AppUtil.L(R$string.apk_files));
        jm2Var7.i(0);
        arrayList.add(jm2Var7);
        if (GlobalConfig.getCleanAppCacheEnable() && !AppUtil.g0() && !AppUtil.i0()) {
            jm2 jm2Var8 = new jm2(GarbageType.TYPE_APP_FILE, null, AppUtil.L(R$string.scan_file_name));
            jm2Var7.i(0);
            arrayList.add(jm2Var8);
        }
        jm2 jm2Var9 = new jm2(GarbageType.TYPE_COMPRESSED_FILE, null, AppUtil.L(R$string.compressed_files));
        jm2Var9.i(0);
        arrayList.add(jm2Var9);
        jm2 jm2Var10 = new jm2(GarbageType.TYPE_EMPTY_DIR, null, AppUtil.L(R$string.empty_folder));
        jm2Var10.i(0);
        arrayList.add(jm2Var10);
        this.F0 = arrayList.size();
        this.V = 100 / arrayList.size();
        return arrayList;
    }

    public final String A5() {
        if (System.currentTimeMillis() - this.e1 < 100) {
            return "";
        }
        if (this.J != null) {
            if (this.q1 == null) {
                this.q1 = new Random();
            }
            if (this.J.b() != null && this.J.b().size() > 0) {
                int nextInt = this.q1.nextInt(this.J.b().size());
                if (((JunkInfo) this.J.b().get(nextInt)).getChildren() != null && ((JunkInfo) this.J.b().get(nextInt)).getChildren().size() > 0) {
                    return ((JunkInfo) this.J.b().get(nextInt)).getChildren().get(this.q1.nextInt(((JunkInfo) this.J.b().get(nextInt)).getChildren().size())).getPath();
                }
            }
            if (this.J.f() != null && this.J.f().size() > 0) {
                return ((JunkInfo) this.J.f().get(this.q1.nextInt(this.J.f().size()))).getPath();
            }
            if (this.J.h() != null && this.J.h().size() > 0) {
                return ((JunkInfo) this.J.h().get(this.q1.nextInt(this.J.h().size()))).getPath();
            }
            if (this.J.k() != null && this.J.k().size() > 0) {
                return ((JunkInfo) this.J.k().get(this.q1.nextInt(this.J.k().size()))).getPath();
            }
            if (this.J.a() != null && this.J.a().size() > 0) {
                return ((JunkInfo) this.J.a().get(this.q1.nextInt(this.J.a().size()))).getPath();
            }
            if (this.J.e() != null && this.J.e().size() > 0) {
                return ((JunkInfo) this.J.e().get(this.q1.nextInt(this.J.e().size()))).getPath();
            }
            if (this.J.d() != null && this.J.d().size() > 0) {
                return ((JunkInfo) this.J.d().get(this.q1.nextInt(this.J.d().size()))).getPath();
            }
            if (this.J.j() != null && this.J.j().size() > 0) {
                return ((JunkInfo) this.J.j().get(this.q1.nextInt(this.J.j().size()))).getPath();
            }
            if (this.J.i() != null && this.J.i().size() > 0) {
                return ((JunkInfo) this.J.i().get(this.q1.nextInt(this.J.i().size()))).getPath();
            }
            return "...";
        }
        return "...";
    }

    public final void A6(int i2, int i3, long j2) {
        ValueAnimator valueAnimator = this.u1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.u1.cancel();
        }
        this.U = i3;
        ValueAnimator duration = ValueAnimator.ofInt(i2, i3).setDuration(j2);
        this.u1 = duration;
        duration.setInterpolator(new AccelerateInterpolator());
        this.u1.addUpdateListener(new n());
        this.u1.start();
    }

    public final String B5() {
        return AppUtil.L(R$string.stop);
    }

    public final void B6(boolean z) {
        if (z) {
            this.w.setBackground(ContextCompat.getDrawable(GlobalConfig.getAppContext(), R$drawable.shape_scan_item_stop));
        } else if (this.w.getBackground() == null) {
        } else {
            ObjectAnimator objectAnimator = this.l1;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.Q, "scaleX", 0.0f, 1.0f).setDuration(400L);
            this.l1 = duration;
            duration.setStartDelay(500L);
            this.l1.addListener(new h());
            this.l1.start();
        }
    }

    public final Map C5() {
        for (jm2 jm2Var : this.p.v()) {
            if (jm2Var.b() != null) {
                BigDecimal c2 = jm2Var.c();
                u68 u68Var = new u68(jm2Var.getType());
                u68Var.b(c2.longValue(), jm2Var.b().size());
                this.j1.put(jm2Var.getType(), u68Var);
            }
        }
        return ms0.b(this.j1, t27.e.e()).g();
    }

    public final void C6() {
        if (this.p.getData().size() > 0) {
            for (BaseNode baseNode : this.p.getData()) {
                if (baseNode instanceof w07) {
                    ((w07) baseNode).k(1);
                }
            }
            this.y.post(new Runnable() { // from class: o.ks6
                @Override // java.lang.Runnable
                public final void run() {
                    ScanJunkFileFragment.this.d6();
                }
            });
        } else {
            s5();
        }
        vj1.h().n(false);
        y6();
    }

    public final void D5(List list, jm2 jm2Var) {
        if (jm2Var.getChildNode() != null && jm2Var.getChildNode().size() > 0) {
            list.add(jm2Var);
        }
    }

    public final void D6(String str) {
        if (System.currentTimeMillis() - this.e1 > 100) {
            this.r.setText(AppUtil.L(R$string.cleaning) + ": " + str);
            this.e1 = System.currentTimeMillis();
        }
    }

    public final void E5(ww3 ww3Var, boolean z) {
        if (z) {
            j55 j55Var = this.p;
            if (j55Var != null) {
                j55Var.Q(true);
            }
            ValueAnimator valueAnimator = this.m1;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                return;
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(0, 1000);
            this.m1 = ofInt;
            ofInt.setDuration(this.F0 * 250);
            this.m1.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.ts6
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    ScanJunkFileFragment.this.V5(valueAnimator2);
                }
            });
            this.m1.addListener(new g());
            ViewExtKt.f(this.m1, getViewLifecycleOwner());
        }
        H5(ww3Var);
    }

    public final int E6(jm2 jm2Var) {
        if (jm2Var.getChildNode() == null) {
            int z = this.p.z(jm2Var.getType());
            if (z > -1) {
                this.p.remove(z);
            }
            return z;
        }
        int indexOf = this.p.getData().indexOf(jm2Var);
        if (indexOf > -1) {
            this.p.getData().set(indexOf, jm2Var);
            this.p.notifyItemChanged(indexOf);
        }
        return indexOf;
    }

    public final String F5() {
        Map e2 = this.p.w().e();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : e2.entrySet()) {
            sb.append(entry.getKey());
            sb.append("#");
            sb.append(entry.getValue());
            sb.append("\n");
        }
        return sb.toString();
    }

    public final void F6() {
        CleanResultConnectViewModel cleanResultConnectViewModel = this.V0;
        if (cleanResultConnectViewModel != null) {
            cleanResultConnectViewModel.h1();
        }
    }

    public final void G5(JunkInfo junkInfo) {
        if (!Q5()) {
            H6(junkInfo);
            I6(junkInfo.getPath());
        }
    }

    public final void G6(int i2) {
        ProgressBar progressBar;
        if ((i2 != 1000 || this.z.compareTo(this.E0) > 0) && !this.x0 && (progressBar = this.f0) != null && this.b != null && i2 > progressBar.getProgress()) {
            this.f0.setProgress(i2);
            int o2 = AppUtil.o(Math.min(1.0f, i2 / 1000.0f), ContextCompat.getColor(this.f0.getContext(), R$color.start_top_scan_color), ContextCompat.getColor(this.f0.getContext(), R$color.end_top_scan_color));
            this.J0.setBackgroundColor(o2);
            this.b.setBackgroundColor(o2);
        }
    }

    public final void H5(ww3 ww3Var) {
        z6(ww3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.G = elapsedRealtime;
        long j2 = this.F;
        if (j2 != 0) {
            m6("scan_finish_normally", elapsedRealtime - j2);
        }
    }

    public final void H6(JunkInfo junkInfo) {
        if (!junkInfo.isChild()) {
            for (JunkInfo junkInfo2 : junkInfo.getChildren()) {
                if (this.K.add(junkInfo2)) {
                    O6(junkInfo2);
                }
            }
            I5(junkInfo, this.J);
        } else if (this.K.add(junkInfo)) {
            O6(junkInfo);
            I5(junkInfo, this.J);
        }
    }

    public final void I5(JunkInfo junkInfo, ww3 ww3Var) {
        if (junkInfo.getJunkType() == GarbageType.TYPE_APK) {
            ww3Var.a().add(junkInfo);
        } else if (junkInfo.getJunkType() == GarbageType.TYPE_AD) {
            ww3Var.f().add(junkInfo);
        } else if (junkInfo.getJunkType() == GarbageType.TYPE_APP_CACHE) {
            g6(junkInfo, ww3Var);
        } else if (junkInfo.getJunkType() == GarbageType.TYPE_TEMP) {
            ww3Var.h().add(junkInfo);
        } else if (junkInfo.getJunkType() == GarbageType.TYPE_APP_CACHE_IN_SYSTEM) {
            ww3Var.g().add(junkInfo);
        } else if (junkInfo.getJunkType() == GarbageType.TYPE_UNINSTALL) {
            ww3Var.k().add(junkInfo);
        } else if (junkInfo.getJunkType() == GarbageType.TYPE_APP_FILE) {
            ww3Var.c().add(junkInfo);
        } else if (junkInfo.getJunkType() == GarbageType.TYPE_COMPRESSED_FILE) {
            ww3Var.d().add(junkInfo);
        } else if (junkInfo.getJunkType() == GarbageType.TYPE_EMPTY_DIR) {
            ww3Var.e().add(junkInfo);
        } else if (junkInfo.getJunkType() == GarbageType.TYPE_TRASH) {
            ww3Var.j().add(junkInfo);
        } else if (junkInfo.getJunkType() == GarbageType.TYPE_THUMB) {
            ww3Var.i().add(junkInfo);
        } else {
            return;
        }
        L6(junkInfo);
    }

    public final void I6(String str) {
        if (System.currentTimeMillis() - this.e1 > 100 && !TextUtils.isEmpty(str)) {
            this.r.setText(AppUtil.L(R$string.scanning) + ": " + str);
            this.e1 = System.currentTimeMillis();
        }
    }

    public final void J5(List list, boolean z) {
        if (list == null || list.size() == 0) {
            K6();
            vt6.r().F(true);
        }
        if (list != null && list.size() > 0) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                G5((JunkInfo) it2.next());
            }
            if (!z && (vt6.r().w() || !vt6.r().t())) {
                K6();
                vt6.r().F(true);
                return;
            }
            E5(this.J, true);
        }
    }

    public final void J6() {
        if (this.y0) {
            G6((int) ((this.Z * 100.0f) + 900.0f));
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void K2(WindowInsetsCompat windowInsetsCompat) {
        int i2 = windowInsetsCompat.f(WindowInsetsCompat.Type.c()).d;
        int i3 = windowInsetsCompat.f(WindowInsetsCompat.Type.c()).b;
        View view = this.b;
        view.setPadding(view.getPaddingLeft(), i3, this.b.getPaddingRight(), i2);
    }

    public final String K5(Map map) {
        StringBuilder sb = new StringBuilder();
        int i2 = 1;
        for (Map.Entry entry : map.entrySet()) {
            sb.append("reverseInfo");
            sb.append(i2);
            sb.append(":");
            sb.append(entry.getKey());
            sb.append("#");
            sb.append(entry.getValue());
            sb.append("\n");
            i2++;
        }
        return sb.toString();
    }

    public final void K6() {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 555, 750, 900);
        this.v0 = ofInt;
        ofInt.setDuration(TimeUnit.SECONDS.toMillis(18L));
        this.v0.addUpdateListener(new e());
        this.v0.addListener(new f());
        this.v0.start();
    }

    public final Map L5() {
        Map f2 = this.p.A().f();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : f2.entrySet()) {
            hashMap.put((String) ir0.a.get(entry.getKey()), (String) entry.getValue());
        }
        return hashMap;
    }

    public final void L6(JunkInfo junkInfo) {
        GarbageType garbageType;
        if (junkInfo.getJunkType() != null) {
            garbageType = junkInfo.getJunkType();
        } else {
            garbageType = GarbageType.TYPE_UNKNOWN;
        }
        if (this.i1.get(junkInfo.getJunkType()) == null) {
            this.i1.put(junkInfo.getJunkType(), new u68(garbageType));
        }
        ((u68) this.i1.get(junkInfo.getJunkType())).c(junkInfo.getJunkSize());
    }

    public final void M5() {
        this.R = (LottieAnimationView) O2(R$id.iv_temp_image);
        this.S = (LottieAnimationView) O2(R$id.iv_temp);
        this.T = (LottieAnimationView) O2(R$id.lottie_scan_animation);
        yc4.j(this.E.getContext(), "animation_all_finish.lottie").d(new a()).c(new w());
        yc4.j(this.E.getContext(), "animation_clean_noting.lottie").d(new c()).c(new b());
        this.J0.b(new d());
    }

    public final void M6(BigDecimal bigDecimal) {
        this.r.setText(AppUtil.M(R$string.clean_junk_selected, AppUtil.m(bigDecimal)));
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void N2() {
        super.N2();
        A6(this.U, 100, 1150L);
    }

    public final void N6(BigDecimal bigDecimal) {
        List l0 = AppUtil.l0(AppUtil.m(bigDecimal));
        this.C.setText((CharSequence) l0.get(0));
        this.s.setText((CharSequence) l0.get(1));
    }

    public final void O6(JunkInfo junkInfo) {
        BigDecimal add = this.z.add(new BigDecimal(String.valueOf(junkInfo.getJunkSize())));
        this.z = add;
        N6(add);
    }

    public final void P5(ViewStub viewStub, ViewStub viewStub2, TextView textView) {
        textView.setVisibility(0);
        this.X0.playTogether(ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f));
    }

    public final void P6() {
        if (getActivity() == null) {
            return;
        }
        this.b1 = true;
        this.p.u();
        this.p.Q(false);
        B6(false);
        BigDecimal bigDecimal = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.r1 = bigDecimal;
        BigDecimal add = bigDecimal.add(this.p.C());
        this.r1 = add;
        M6(add);
        if (this.z.compareTo(new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL)) <= 0) {
            this.J0.setBackgroundColor(ContextCompat.getColor(this.b.getContext(), R$color.clean_second_color));
            q6(false);
            return;
        }
        this.I = SystemClock.elapsedRealtime();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public int Q2() {
        return R$layout.fragment_scan_junk_file;
    }

    public final boolean Q5() {
        if (!AppCacheScanWorker.Companion.c() && !OverallScanWorker.Companion.c()) {
            return false;
        }
        return true;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public AdsPos R2() {
        return AdsPos.CLEAN_INTERSTITIAL;
    }

    public final /* synthetic */ void R5() {
        jb1.s(getContext()).d();
    }

    public final /* synthetic */ void S5(ValueAnimator valueAnimator) {
        G6(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public String V2() {
        return "cleaner";
    }

    public final /* synthetic */ void V5(ValueAnimator valueAnimator) {
        I6(A5());
        N6(this.z.multiply(BigDecimal.valueOf(valueAnimator.getAnimatedFraction())));
        G6(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public PlayerGuideAdPos W2() {
        return PlayerGuideAdPos.CLEANER_GUIDE_UPGRADE_JUNK_FILES_INTERSTITIAL;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void Y2() {
        StickyLayout stickyLayout = (StickyLayout) O2(R$id.rcv_fragment_scan_junk_file_display);
        this.n = stickyLayout;
        this.f97o = stickyLayout.getRecyclerView();
        this.t = (ViewGroup) O2(R$id.rl_fragment_scan_junk_file_scan_end_container);
        this.u = (ViewGroup) O2(R$id.rl_fragment_scan_junk_file_clean_end_container);
        this.v = (TextView) O2(R$id.tv_fragment_scan_junk_file_clean_end_size);
        this.C = (TextView) O2(R$id.tv_fragment_scan_junk_file_format);
        this.w = (TextView) O2(R$id.btn_fragment_scan_junk_file_clean);
        this.x = (FrameLayout) O2(R$id.bottom_container);
        this.s = (TextView) O2(R$id.tv_fragment_scan_junk_file_progress);
        this.H0 = O2(R$id.head_info);
        this.J0 = (AppBarLayout) O2(R$id.appbar);
        this.M0 = (CollapsingToolbarLayout) O2(R$id.toolbar_layout);
        this.N0 = (Toolbar) O2(R$id.tb_header_result);
        this.r = (TextView) O2(R$id.tv_fragment_scan_junk_file_name);
        this.E = (ViewGroup) O2(R$id.ll_fragment_scan_junk_file_bottom_container);
        this.D = (TextView) O2(R$id.tv_fragment_scan_junk_file_clean_end_format);
        this.O = (TextView) O2(R$id.tv_fragment_scan_junk_temp_desc);
        this.P = (TextView) O2(R$id.tv_fragment_scan_junk_file_scan_temp);
        this.f0 = (ProgressBar) O2(R$id.pb_fragment_scan_junk_progress);
        this.Q = O2(R$id.view_fragment_scan_junk_file_bottom_view);
        this.S0 = (ImageView) O2(R$id.iv_clean_no_junk_end);
        this.T0 = (TextView) O2(R$id.tv_fragment_scan_junk_file_clean_finish);
        this.U0 = (TextView) O2(R$id.tv_fragment_scan_junk_file_scan_finish);
        int i2 = R$string.clean_scan_junk_title;
        ((TextView) O2(R$id.tv_view_scan_junk_file_result_desc)).setText(getString(i2).toLowerCase());
        this.T0.setOnClickListener(this);
        this.U0.setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.N0.setNavigationOnClickListener(new k());
        CustomLinearLayoutManager customLinearLayoutManager = new CustomLinearLayoutManager(getContext());
        this.q = customLinearLayoutManager;
        this.f97o.setLayoutManager(customLinearLayoutManager);
        this.O0 = (ViewStub) O2(R$id.stub_has_junk_cleaner_upgrade);
        this.Q0 = (ViewStub) O2(R$id.stub_has_junk_cleaner_list);
        this.R0 = (ViewStub) O2(R$id.stub_no_junk_cleaner_list);
        this.P0 = (ViewStub) O2(R$id.stub_no_junk_cleaner_upgrade);
        this.Y0 = (ViewGroup) O2(R$id.con_data_permission_container);
        O2(R$id.tv_permission_allow).setOnClickListener(this);
        this.V0 = new CleanResultConnectViewModel(this, PlayerGuideAdPos.ClEANER_UPGRADE_CLEAN_JUNK_RESULT);
        this.W0 = new rs0(getContext());
        this.p = new j55(new p());
        x6(false);
        p3(i2);
        O5();
        w6();
        this.z = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.A = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        xp0.b = false;
        this.p.P(new q());
        this.y = new Handler(new r());
        p3(i2);
        I6("...");
        vt6 r2 = vt6.r();
        s sVar = new s();
        this.B0 = sVar;
        r2.m(sVar);
        AppBarLayout appBarLayout = this.J0;
        Context context = this.b.getContext();
        int i3 = R$color.clean_accent_color;
        appBarLayout.setBackgroundColor(ContextCompat.getColor(context, i3));
        View view = this.b;
        view.setBackgroundColor(ContextCompat.getColor(view.getContext(), i3));
        do7.a(getActivity(), this.H0);
        M5();
        this.V0.C0(this, this.Q0, 2, (wp0) getActivity(), false);
        N5();
    }

    public final /* synthetic */ void Y5(boolean z, List list) {
        this.p.setList(z5());
        B6(true);
        this.w.setText(R$string.stop);
        if (z) {
            this.J = new ww3();
            J5(list, true);
        } else if (!vt6.r().w() && xp0.K()) {
            if (list != null) {
                list.clear();
            }
            K6();
            j55 j55Var = this.p;
            if (j55Var != null) {
                j55Var.Q(true);
            }
            this.y.post(new Runnable() { // from class: o.rs6
                @Override // java.lang.Runnable
                public final void run() {
                    ScanJunkFileFragment.X5();
                }
            });
        } else {
            J5(list, false);
        }
    }

    public final /* synthetic */ void Z5() {
        MultiplePermissionDialog multiplePermissionDialog = this.Z0;
        if (multiplePermissionDialog != null && TextUtils.equals(multiplePermissionDialog.V(), AppUtil.L(R$string.access_pupup_files))) {
            l5();
            this.a1 = ho5.d(this);
            return;
        }
        r92.g(this);
    }

    public final /* synthetic */ void a6() {
        this.V0.J0();
    }

    public final /* synthetic */ void b6(boolean z) {
        if (!z) {
            this.W0.f(this.R, this.S0, null, this.P, this.V0.p0(), GlobalConfig.getAppContext().getResources().getInteger(R$integer.cleaner_list_anim_enter_delay));
        } else {
            this.W0.c(this.R, this.S0, null, this.P, this.V0.p0(), GlobalConfig.getAppContext().getResources().getInteger(R$integer.cleaner_list_anim_enter_delay));
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean c3() {
        return !do7.c(getActivity());
    }

    public final /* synthetic */ void c6(View view) {
        s5();
    }

    public final /* synthetic */ void d6() {
        this.p.notifyDataSetChanged();
        ie7.h(this.f97o, this.q, false, 150L, 300L, 7, new ie7.b() { // from class: o.ls6
            @Override // o.ie7.b
            public final void a(View view) {
                ScanJunkFileFragment.this.c6(view);
            }
        });
    }

    public final void e6() {
        if (this.K0 == p91.c.a()) {
            this.L0 = true;
            this.J0.setExpanded(true);
            return;
        }
        o5();
    }

    public final void g6(JunkInfo junkInfo, ww3 ww3Var) {
        if (junkInfo != null && ww3Var != null && !TextUtils.isEmpty(junkInfo.getPackageName())) {
            JunkInfo junkInfo2 = (JunkInfo) this.s1.get(junkInfo.getPackageName());
            if (junkInfo2 != null) {
                for (JunkInfo junkInfo3 : junkInfo.getChildren()) {
                    if (!junkInfo2.getChildren().contains(junkInfo3)) {
                        junkInfo2.addChild(junkInfo3);
                        junkInfo2.setJunkSize(junkInfo2.getJunkSize() + junkInfo3.getJunkSize());
                    }
                }
                junkInfo = junkInfo2;
            } else {
                this.s1.put(junkInfo.getPackageName(), junkInfo);
            }
            int indexOf = ww3Var.b().indexOf(junkInfo);
            if (indexOf > -1) {
                ww3Var.b().set(indexOf, junkInfo);
            } else {
                ww3Var.b().add(junkInfo);
            }
        }
    }

    public final void h6(final boolean z) {
        this.w.setVisibility(0);
        this.g1 = jb1.s(GlobalConfig.getAppContext()).l().B(ou6.c()).s(xh.c()).w(new l31() { // from class: o.ps6
            @Override // o.l31
            public final void accept(Object obj) {
                ScanJunkFileFragment.this.Y5(z, (List) obj);
            }
        });
    }

    public final void i6() {
        if (this.B0 != null) {
            vt6.r().y(this.B0);
            this.B0 = null;
        }
        if (this.C0 != null) {
            vj1.h().m();
            this.C0 = null;
        }
    }

    public final void j5(Animator animator) {
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void j6() {
        t27 b2 = ms0.b(this.i1, t27.e.e());
        ir0.n(AppUtil.q(b2.i()), AppUtil.q(this.p.C().longValue()), b2.g(), C5(), K5(this.p.w().f()), K5(this.p.A().g()), F5(), L5(), SystemClock.elapsedRealtime() - this.I);
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean k3() {
        return true;
    }

    public final void k6() {
        for (Map.Entry entry : vj1.h().g().entrySet()) {
            ir0.x((String) entry.getKey(), Float.valueOf(AppUtil.q(((Long) entry.getValue()).longValue())));
        }
    }

    public final void l6() {
        long J0 = J0();
        t27 b2 = ms0.b(this.j1, t27.e.e());
        float elapsedRealtime = (float) (SystemClock.elapsedRealtime() - this.H);
        long longValue = this.p.C().divide(new BigDecimal((int) ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES), 2, 4).longValue();
        ir0.r(elapsedRealtime, longValue, this.t1 + "MB -> " + J0 + "MB", J0 - this.t1, y5(), b2.g(), b2.f());
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void m3() {
        if (no5.g()) {
            h6(false);
        } else {
            q6(false);
        }
    }

    public final void m5(boolean z, boolean z2) {
        int i2;
        if (getContext() == null) {
            return;
        }
        if (z2) {
            TextView textView = this.w;
            Context appContext = GlobalConfig.getAppContext();
            if (z) {
                i2 = com.snaptube.premium.base.ui.R$color.v5_main_2_color;
            } else {
                i2 = com.wandoujia.base.R$color.black;
            }
            textView.setTextColor(ContextCompat.getColor(appContext, i2));
        } else {
            this.w.setTextColor(ContextCompat.getColor(GlobalConfig.getAppContext(), com.snaptube.premium.base.ui.R$color.v5_main_2_color));
        }
        this.w.setTypeface(null, !z ? 1 : 0);
    }

    public final void m6(String str, long j2) {
        t27 b2 = ms0.b(this.i1, t27.e.e());
        ir0.L(str, j2, Float.valueOf(AppUtil.q(b2.i())), b2.h(), "junk_file", b2.g(), b2.f());
    }

    public final void n5(boolean z) {
        this.w.setText(u5());
        this.w.setEnabled(z);
        this.Q.setEnabled(z);
        m5(false, z);
        x6(true);
    }

    public final void n6(Object obj, int i2) {
        Message obtain = Message.obtain();
        obtain.obj = obj;
        obtain.arg1 = i2;
        this.y.sendMessage(obtain);
    }

    public final void o5() {
        this.k1 = true;
        this.Y0.setVisibility(8);
        j6();
        List<BaseNode> data = this.p.getData();
        HashSet hashSet = new HashSet();
        this.B = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        for (BaseNode baseNode : data) {
            if (baseNode instanceof jm2) {
                jm2 jm2Var = (jm2) baseNode;
                if (jm2Var.b() != null) {
                    for (BaseNode baseNode2 : jm2Var.b()) {
                        if (baseNode2.getChildNode() != null && baseNode2.getChildNode().size() > 0) {
                            Iterator<BaseNode> it2 = baseNode2.getChildNode().iterator();
                            while (it2.hasNext()) {
                                v08 v08Var = (v08) it2.next();
                                if (!TextUtils.isEmpty(v08Var.z()) && v08Var.isCheck() && !hashSet.contains(v08Var) && hashSet.add(v08Var)) {
                                    this.B = this.B.add(v08Var.a());
                                }
                            }
                        } else {
                            w07 w07Var = (w07) baseNode2;
                            if (!TextUtils.isEmpty(w07Var.z()) && w07Var.isCheck() && !hashSet.contains(w07Var) && hashSet.add(w07Var)) {
                                this.B = this.B.add(w07Var.a());
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(hashSet);
        BigDecimal C = this.p.C();
        this.p.K();
        int size = this.p.getData().size();
        N6(C);
        vj1 h2 = vj1.h();
        m mVar = new m(arrayList, size, C, new int[]{0});
        this.C0 = mVar;
        h2.o(mVar);
        this.t1 = J0();
        vj1.h().p(arrayList);
    }

    public final void o6(int i2, float f2) {
        if (System.currentTimeMillis() - this.A0 > 200) {
            Message obtain = Message.obtain();
            obtain.arg1 = 5;
            obtain.obj = Float.valueOf(f2);
            obtain.what = i2;
            this.y.sendMessage(obtain);
            this.A0 = System.currentTimeMillis();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        Uri data;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1001) {
            l5();
            SettingsGuide.a(this);
            if (!AppUtil.g0()) {
                ir0.J("all_files_auth_request_ok", "scan_result");
                if (AppUtil.i0()) {
                    ir0.J("all_data_auth_request_popup", "scan_result");
                    MultiplePermissionDialog multiplePermissionDialog = this.Z0;
                    if (multiplePermissionDialog != null) {
                        multiplePermissionDialog.m0(AppUtil.L(R$string.clean_access_data_title), AppUtil.L(R$string.clean_access_data_hint), R$drawable.ic_data_access, null);
                        return;
                    }
                    return;
                }
                f6();
            }
        } else if (i2 == 1002 && intent != null && (data = intent.getData()) != null && data.toString().contains("com.android.externalstorage.documents")) {
            GlobalConfig.getAppContext().getContentResolver().takePersistableUriPermission(intent.getData(), intent.getFlags() & 3);
            ir0.J("all_data_auth_request_ok", "scan_result");
            f6();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean onBackPressed() {
        if (this.E.getAlpha() == 1.0f && !vj1.h().j()) {
            p6();
            return true;
        }
        ir0.o((float) (SystemClock.elapsedRealtime() - this.H), this.p.C().divide(new BigDecimal((int) ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES), 2, 4).longValue());
        if (vt6.r().w()) {
            k5();
        }
        if (getActivity() != null) {
            String y5 = y5();
            if (!TextUtils.equals(y5, "clean_from_download") && !TextUtils.equals(y5, "clean_from_choose_format")) {
                if (TextUtils.equals(y5, "from_card_scan")) {
                    getActivity().setResult(-1);
                }
            } else {
                getActivity().finish();
                return true;
            }
        }
        return super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.btn_fragment_scan_junk_file_clean) {
            if (this.w.getText().toString().equals(B5())) {
                ValueAnimator valueAnimator = this.v0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.v0.cancel();
                }
                k5();
                if (this.F != 0) {
                    m6("scan_stop_by_user", SystemClock.elapsedRealtime() - this.F);
                }
                this.w.setEnabled(false);
                this.L = true;
                n6(this.J, 2);
            } else if (!this.w.getText().toString().equals(AppUtil.L(R$string.scan_pause))) {
                if (this.w.getText().toString().equals(AppUtil.L(R$string.clean_loading))) {
                    vj1.h().e();
                } else {
                    e6();
                }
            }
        } else if (view.getId() != R$id.tv_fragment_scan_junk_file_clean_finish && view.getId() != R$id.tv_fragment_scan_junk_file_scan_finish) {
            if (view.getId() == R$id.tv_permission_allow) {
                ir0.c("click_deep_clean_auth_popup_allow");
                s6();
            }
        } else {
            onBackPressed();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        i6();
        vj1.h().e();
        xp0.b = true;
        co1 co1Var = this.N;
        if (co1Var != null && !co1Var.isDisposed()) {
            this.N.dispose();
        }
        this.N = null;
        CleanResultConnectViewModel cleanResultConnectViewModel = this.V0;
        if (cleanResultConnectViewModel != null) {
            cleanResultConnectViewModel.R();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.y.removeCallbacksAndMessages(null);
        this.W0.a();
        qr7 qr7Var = this.c1;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.c1.unsubscribe();
        }
        RecyclerView.i iVar = this.h1;
        if (iVar != null) {
            this.p.unregisterAdapterDataObserver(iVar);
            this.h1 = null;
        }
        co1 co1Var = this.g1;
        if (co1Var != null && !co1Var.isDisposed()) {
            this.g1.dispose();
            this.g1 = null;
        }
        j5(this.X0);
        j5(this.z0);
        j5(this.l1);
        j5(this.m1);
        super.onDestroyView();
    }

    public final void p5() {
        q18.d.execute(new Runnable() { // from class: o.ms6
            @Override // java.lang.Runnable
            public final void run() {
                ScanJunkFileFragment.this.R5();
            }
        });
    }

    public final void p6() {
        if (!vv7.U(getActivity())) {
            return;
        }
        new aq0(getActivity()).e(R$string.scan_stop_desc).g(R$string.quit).i(R$string.keep_cleaning).h(new o()).show();
    }

    public final List q5(ww3 ww3Var) {
        ArrayList arrayList = new ArrayList();
        if (ww3Var != null) {
            D5(arrayList, x5(GarbageType.TYPE_APP_CACHE, ww3Var.b()));
            D5(arrayList, x5(GarbageType.TYPE_AD, ww3Var.f()));
            D5(arrayList, x5(GarbageType.TYPE_UNINSTALL, ww3Var.k()));
            D5(arrayList, x5(GarbageType.TYPE_TEMP, ww3Var.h()));
            D5(arrayList, x5(GarbageType.TYPE_APK, ww3Var.a()));
            D5(arrayList, x5(GarbageType.TYPE_APP_FILE, ww3Var.c()));
            if (rs.d()) {
                D5(arrayList, x5(GarbageType.TYPE_TRASH, ww3Var.j()));
                D5(arrayList, x5(GarbageType.TYPE_THUMB, ww3Var.i()));
                D5(arrayList, x5(GarbageType.TYPE_COMPRESSED_FILE, ww3Var.d()));
                D5(arrayList, x5(GarbageType.TYPE_EMPTY_DIR, ww3Var.e()));
            }
        }
        return arrayList;
    }

    public final void q6(boolean z) {
        View view = this.b;
        Context context = view.getContext();
        int i2 = R$color.clean_second_color;
        view.setBackgroundColor(ContextCompat.getColor(context, i2));
        if (getActivity() != null) {
            io7.q(getActivity().getWindow(), getResources().getColor(i2), getResources().getColor(i2), !d3(), !c3());
        }
        this.x0 = true;
        if (this.V0.y0()) {
            xp0.y0(false);
            u2(PlayerGuideAdPos.ClEANER_UPGRADE_CLEAN_JUNK_RESULT);
        }
        F6();
        ir0.q(z, this.V0.a0(), this.V0.c0(), y5());
        int i3 = R$string.clean_end_title;
        p3(i3);
        this.N0.setTitle(i3);
        this.N0.setVisibility(0);
        this.N0.setNavigationIcon(S2());
        ObjectAnimator.ofFloat(this.E, "alpha", 1.0f, 0.0f).setDuration(100L).start();
        ViewGroup viewGroup = this.E;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", 0.0f, viewGroup.getHeight());
        ofFloat.setDuration(300L);
        ofFloat.addListener(new j(z));
        ofFloat.start();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void r3(AdsPos adsPos) {
        if (this.k1 && adsPos == R2()) {
            t6();
            this.k1 = false;
        }
    }

    public final void r5() {
        co1 co1Var = this.N;
        if (co1Var != null) {
            if (!co1Var.isDisposed()) {
                this.N.dispose();
            }
            this.N = null;
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean s3() {
        return false;
    }

    public final void t5() {
        ValueAnimator valueAnimator = this.z0;
        if ((valueAnimator != null && valueAnimator.isRunning()) || this.z.compareTo(this.E0) <= 0) {
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(this.f0.getProgress(), 1000);
        this.z0 = ofInt;
        ofInt.setDuration(this.F0 * 250);
        this.z0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.ss6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ScanJunkFileFragment.this.S5(valueAnimator2);
            }
        });
        this.z0.start();
    }

    public final String u5() {
        return AppUtil.L(R$string.scan_finish) + " " + AppUtil.m(this.p.C());
    }

    public final void u6(boolean z) {
        AnimatorSet animatorSet = this.X0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.d1 = z;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.X0 = animatorSet2;
        animatorSet2.setDuration(500L);
        if (z) {
            this.X0.playTogether(ObjectAnimator.ofFloat(this.v, "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(this.v, "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(this.v, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(this.D, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(this.O, "alpha", 0.0f, 1.0f));
            P5(this.O0, this.Q0, this.T0);
        } else {
            this.X0.playTogether(ObjectAnimator.ofFloat(this.v, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(this.P, "alpha", 0.0f, 1.0f));
            P5(this.P0, this.R0, this.U0);
        }
        this.X0.addListener(new l());
        if (this.V0.x0()) {
            if (z) {
                this.T0.setVisibility(8);
            } else {
                this.U0.setVisibility(8);
            }
        }
        this.X0.start();
    }

    public final Comparator v5() {
        return new Comparator() { // from class: o.us6
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int T5;
                T5 = ScanJunkFileFragment.T5((JunkInfo) obj, (JunkInfo) obj2);
                return T5;
            }
        };
    }

    public final void v6(final boolean z) {
        if (this.d1) {
            this.V0.V0(this.v);
            this.V0.U0(this.D);
            this.V0.T0(this.A.longValue());
            this.T0.setVisibility(8);
            if (!z) {
                this.T0.setVisibility(8);
                this.W0.f(this.v, this.S0, this.D, this.O, this.V0.p0(), GlobalConfig.getAppContext().getResources().getInteger(R$integer.cleaner_list_anim_enter_delay));
                return;
            }
            this.W0.c(this.v, this.S0, this.D, this.O, this.V0.p0(), GlobalConfig.getAppContext().getResources().getInteger(R$integer.cleaner_list_anim_enter_delay));
            return;
        }
        this.V0.p0().setVisibility(8);
        this.V0.A0(this.R0);
        this.U0.setVisibility(8);
        this.V0.p0().post(new Runnable() { // from class: o.qs6
            @Override // java.lang.Runnable
            public final void run() {
                ScanJunkFileFragment.this.b6(z);
            }
        });
    }

    public final Comparator w5() {
        return new Comparator() { // from class: o.vs6
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int U5;
                U5 = ScanJunkFileFragment.U5((JunkInfo) obj, (JunkInfo) obj2);
                return U5;
            }
        };
    }

    public final void w6() {
        this.p.setList(z5());
        B6(true);
        this.w.setText(R$string.stop);
    }

    public final jm2 x5(GarbageType garbageType, List list) {
        String L;
        if (garbageType == GarbageType.TYPE_APP_CACHE) {
            L = AppUtil.L(R$string.app_cache);
        } else if (garbageType == GarbageType.TYPE_AD) {
            L = AppUtil.L(R$string.app_log_junk);
        } else if (garbageType == GarbageType.TYPE_APK) {
            L = AppUtil.L(R$string.apk_files);
        } else if (garbageType == GarbageType.TYPE_UNINSTALL) {
            L = AppUtil.L(R$string.uninstall);
        } else if (garbageType == GarbageType.TYPE_TEMP) {
            L = AppUtil.L(R$string.temp_file_junk);
        } else if (garbageType == GarbageType.TYPE_APP_FILE) {
            L = AppUtil.L(R$string.scan_file_name);
        } else if (garbageType == GarbageType.TYPE_COMPRESSED_FILE) {
            L = AppUtil.L(R$string.compressed_files);
        } else if (garbageType == GarbageType.TYPE_EMPTY_DIR) {
            L = AppUtil.L(R$string.empty_folder);
        } else if (garbageType == GarbageType.TYPE_TRASH) {
            L = AppUtil.L(R$string.trash);
        } else if (garbageType == GarbageType.TYPE_THUMB) {
            L = AppUtil.L(R$string.thumbnail);
        } else {
            L = AppUtil.L(R$string.unknown);
        }
        String str = L;
        if (list != null && list.size() > 0) {
            ArrayList<JunkInfo> arrayList = new ArrayList(list);
            ArrayList arrayList2 = new ArrayList();
            if (garbageType == GarbageType.TYPE_TRASH) {
                Collections.sort(arrayList, v5());
            } else {
                Collections.sort(arrayList, w5());
            }
            for (JunkInfo junkInfo : arrayList) {
                w07 w07Var = new w07(new ArrayList(), junkInfo.getJunkName());
                w07Var.setCheck(junkInfo.isCheck());
                w07Var.g(junkInfo.isCheck());
                w07Var.i(junkInfo.getPath());
                w07Var.h(junkInfo.getPackageName());
                if (junkInfo.getJunkSize() != 0) {
                    w07Var.j(new BigDecimal(junkInfo.getJunkSize()));
                }
                arrayList2.add(w07Var);
            }
            jm2 jm2Var = new jm2(garbageType, arrayList2, str, false, true);
            jm2Var.i(1);
            return jm2Var;
        }
        return new jm2(garbageType, null, str);
    }

    public final void x6(boolean z) {
        this.I0 = z;
        AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) this.M0.getLayoutParams();
        if (z) {
            layoutParams.d(7);
        } else {
            layoutParams.d(0);
        }
        this.M0.setLayoutParams(layoutParams);
    }

    public final void z6(ww3 ww3Var) {
        if (ww3Var != null) {
            List q5 = q5(ww3Var);
            co1 co1Var = this.N;
            if (co1Var != null) {
                if (!co1Var.isDisposed()) {
                    this.N.dispose();
                }
                this.N = null;
            }
            this.N = AppUtil.D(0L, 250L, TimeUnit.MILLISECONDS, new i(q5));
            return;
        }
        this.p.D();
        this.p.u();
        P6();
    }
}
