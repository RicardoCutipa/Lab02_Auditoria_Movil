package com.dayuwuxian.clean.ui.large;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.airbnb.lottie.LottieAnimationView;
import com.chad.library.adapter.base.entity.node.BaseNode;
import com.dayuwuxian.clean.CleanModule;
import com.dayuwuxian.clean.R$color;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.adapter.CustomLinearLayoutManager;
import com.dayuwuxian.clean.guide.SettingsGuide;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.dayuwuxian.clean.ui.large.ScanLargeFileFragment;
import com.dayuwuxian.clean.ui.widget.MultiplePermissionDialog;
import com.dayuwuxian.clean.util.AppUtil;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.material.snackbar.Snackbar;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$plurals;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.EventSimpleMaterialDesignDialog;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.TimeUnit;
import o.aq0;
import o.co1;
import o.do7;
import o.f90;
import o.gj1;
import o.ho5;
import o.ir0;
import o.j55;
import o.jb1;
import o.jk1;
import o.jm2;
import o.l31;
import o.nf3;
import o.no5;
import o.ou6;
import o.pc4;
import o.q18;
import o.qr7;
import o.r92;
import o.rs0;
import o.sd4;
import o.ts0;
import o.uf3;
import o.v08;
import o.ve7;
import o.vj1;
import o.vt6;
import o.vv7;
import o.w07;
import o.w3;
import o.wa7;
import o.xh;
import o.xp0;
import o.yc4;
import o.ye5;
import o.yh;
import o.zp0;
import o.zw3;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.data.JunkInfo;
/* loaded from: classes2.dex */
public class ScanLargeFileFragment extends BaseCleanFragment implements ye5, View.OnClickListener {
    public long A;
    public long B;
    public qr7 B0;
    public long C;
    public long D;
    public List E0;
    public co1 F0;
    public Random G0;
    public co1 H;
    public BigDecimal H0;
    public co1 I;
    public View J;
    public LottieAnimationView K;
    public LottieAnimationView L;
    public LottieAnimationView M;
    public float N;
    public ProgressBar O;
    public ValueAnimator P;
    public boolean Q;
    public ValueAnimator R;
    public long S;
    public vt6.b T;
    public vj1.b U;
    public boolean W;
    public long X;
    public TextView Z;
    public ts0 f0;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public RecyclerView f99o;
    public j55 p;
    public LinearLayoutManager q;
    public ConstraintLayout r;
    public TextView s;
    public TextView t;
    public TextView u;
    public Handler v;
    public rs0 v0;
    public BigDecimal w;
    public ViewGroup w0;
    public BigDecimal x;
    public MultiplePermissionDialog x0;
    public TextView y;
    public Timer y0;
    public LinearLayout z;
    public final LargeFiles E = new LargeFiles();
    public HashSet F = new HashSet();
    public boolean G = false;
    public final BigDecimal V = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
    public SharedPreferences Y = GlobalConfig.getAppContext().getSharedPreferences("clean_content_sp", 0);
    public Set z0 = new HashSet();
    public List A0 = new LinkedList();
    public List C0 = new ArrayList();
    public boolean D0 = false;

    /* loaded from: classes2.dex */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == -1) {
                dialogInterface.dismiss();
            } else if (i == -2) {
                if (vt6.r().w()) {
                    ScanLargeFileFragment.this.K5();
                    ScanLargeFileFragment.this.K4();
                }
                dialogInterface.dismiss();
                ScanLargeFileFragment.super.onBackPressed();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends Snackbar.b {
        public b() {
        }

        @Override // com.google.android.material.snackbar.Snackbar.b, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        /* renamed from: c */
        public void a(Snackbar snackbar, int i) {
            if (!ScanLargeFileFragment.this.D0) {
                ScanLargeFileFragment.this.N4();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScanLargeFileFragment.this.h6();
            ScanLargeFileFragment.this.D0 = true;
        }
    }

    /* loaded from: classes2.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (ScanLargeFileFragment.this.getContext() == null) {
                return;
            }
            float animatedFraction = valueAnimator.getAnimatedFraction();
            ScanLargeFileFragment.this.v6(ScanLargeFileFragment.this.w.subtract(BigDecimal.valueOf(((float) ScanLargeFileFragment.this.x.longValue()) * animatedFraction)));
            if (ScanLargeFileFragment.this.O != null) {
                ScanLargeFileFragment.this.O.setProgress((int) (1000.0f * animatedFraction));
            }
            ScanLargeFileFragment.this.t.setTextColor(AppUtil.o(animatedFraction, ContextCompat.getColor(ScanLargeFileFragment.this.getContext(), R$color.end_top_scan_color), ContextCompat.getColor(ScanLargeFileFragment.this.getContext(), R$color.start_top_scan_color)));
        }
    }

    /* loaded from: classes2.dex */
    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ScanLargeFileFragment.this.S5();
        }
    }

    /* loaded from: classes2.dex */
    public class f implements ValueAnimator.AnimatorUpdateListener {
        public f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (ScanLargeFileFragment.this.getContext() == null) {
                return;
            }
            float animatedFraction = valueAnimator.getAnimatedFraction();
            ScanLargeFileFragment.this.v6(ScanLargeFileFragment.this.w.add(BigDecimal.valueOf(((float) ScanLargeFileFragment.this.x.longValue()) * animatedFraction)));
            if (ScanLargeFileFragment.this.O != null) {
                ScanLargeFileFragment.this.O.setProgress((int) (1000.0f * animatedFraction));
            }
            ScanLargeFileFragment.this.t.setTextColor(AppUtil.o(animatedFraction, ContextCompat.getColor(ScanLargeFileFragment.this.getContext(), R$color.start_top_scan_color), ContextCompat.getColor(ScanLargeFileFragment.this.getContext(), R$color.end_top_scan_color)));
        }
    }

    /* loaded from: classes2.dex */
    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ScanLargeFileFragment.this.T5();
        }
    }

    /* loaded from: classes2.dex */
    public class h extends g.f {
        public h() {
        }

        @Override // androidx.recyclerview.widget.g.f
        /* renamed from: a */
        public boolean areContentsTheSame(BaseNode baseNode, BaseNode baseNode2) {
            return baseNode == baseNode2;
        }

        @Override // androidx.recyclerview.widget.g.f
        /* renamed from: b */
        public boolean areItemsTheSame(BaseNode baseNode, BaseNode baseNode2) {
            if ((baseNode instanceof jm2) && (baseNode2 instanceof jm2)) {
                return ((jm2) baseNode).getType().equals(((jm2) baseNode2).getType());
            }
            if ((baseNode instanceof w07) && (baseNode2 instanceof w07)) {
                return ((w07) baseNode).z().equals(((w07) baseNode2).z());
            }
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public class i implements j55.a {
        public i() {
        }

        @Override // o.j55.a
        public void a(BaseNode baseNode) {
            ScanLargeFileFragment.this.M4(false);
            TextView textView = ScanLargeFileFragment.this.s;
            ScanLargeFileFragment scanLargeFileFragment = ScanLargeFileFragment.this;
            textView.setText(scanLargeFileFragment.getString(R$string.clean_junk_selected, AppUtil.m(scanLargeFileFragment.p.C())));
        }
    }

    /* loaded from: classes2.dex */
    public class j implements j55.b {
        public j() {
        }

        @Override // o.j55.b
        public void a(BaseViewHolder baseViewHolder, View view, BaseNode baseNode, int i) {
        }

        @Override // o.j55.b
        public void b(BaseViewHolder baseViewHolder, View view, BaseNode baseNode, int i, boolean z) {
            if (z) {
                ScanLargeFileFragment.this.f99o.scrollBy(0, jk1.b(ScanLargeFileFragment.this.getContext(), 60));
            }
            if (baseNode instanceof jm2) {
                int indexOf = ScanLargeFileFragment.this.A0.indexOf(baseNode);
                if (indexOf > -1) {
                    ScanLargeFileFragment.this.A0.remove(indexOf);
                } else {
                    ScanLargeFileFragment.this.A0.add((jm2) baseNode);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class k implements Handler.Callback {
        public k() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (ScanLargeFileFragment.this.isAdded() && ScanLargeFileFragment.this.getContext() != null) {
                int i = message.arg1;
                if (i != 2 && i != 6) {
                    if (i == 1) {
                        ScanLargeFileFragment.this.f5((JunkInfo) message.obj);
                    } else if (i == 3) {
                        ScanLargeFileFragment.this.o6((jm2) message.obj);
                        CleanModule.SCAN_JUNK.saveLastBackgroundScanTime();
                        xp0.d0(Boolean.TRUE);
                    } else if (i == 4) {
                        for (JunkInfo junkInfo : (List) message.obj) {
                            ScanLargeFileFragment scanLargeFileFragment = ScanLargeFileFragment.this;
                            scanLargeFileFragment.h5(junkInfo, scanLargeFileFragment.E);
                        }
                    } else if (i == 5) {
                        if (message.what == 3) {
                            ScanLargeFileFragment.this.N = ((Float) message.obj).floatValue();
                        }
                        ScanLargeFileFragment.this.s6();
                    } else if (i == 7) {
                        ScanLargeFileFragment.this.r6((String) message.obj);
                    }
                } else {
                    ScanLargeFileFragment scanLargeFileFragment2 = ScanLargeFileFragment.this;
                    scanLargeFileFragment2.e5(scanLargeFileFragment2.E, false);
                    if (ScanLargeFileFragment.this.P == null || !ScanLargeFileFragment.this.P.isRunning()) {
                        ScanLargeFileFragment.this.p6(1000);
                    } else {
                        ScanLargeFileFragment.this.P.cancel();
                        ScanLargeFileFragment.this.T4();
                    }
                    if (message.arg1 == 2) {
                        RxBus.d().f(1151);
                    }
                }
            }
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class l implements vt6.b {

        /* loaded from: classes2.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ScanLargeFileFragment.this.k6(true);
                ScanLargeFileFragment.this.u.setText(ScanLargeFileFragment.this.c5());
                ScanLargeFileFragment.this.p.setList(ScanLargeFileFragment.this.a5());
            }
        }

        public l() {
        }

        @Override // o.vt6.b
        public void a() {
            ScanLargeFileFragment scanLargeFileFragment = ScanLargeFileFragment.this;
            scanLargeFileFragment.V5(scanLargeFileFragment.E, 2);
        }

        @Override // o.vt6.b
        public void b() {
            ScanLargeFileFragment.this.A = SystemClock.elapsedRealtime();
            FragmentActivity activity = ScanLargeFileFragment.this.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new a());
            }
        }

        @Override // o.vt6.b
        public void c() {
            ScanLargeFileFragment scanLargeFileFragment = ScanLargeFileFragment.this;
            scanLargeFileFragment.V5(scanLargeFileFragment.W4(GarbageType.TYPE_LARGE_FILE_APK, scanLargeFileFragment.E.d()), 3);
            ScanLargeFileFragment scanLargeFileFragment2 = ScanLargeFileFragment.this;
            scanLargeFileFragment2.V5(scanLargeFileFragment2.W4(GarbageType.TYPE_LARGE_FILE_AUDIO, scanLargeFileFragment2.E.e()), 3);
            ScanLargeFileFragment scanLargeFileFragment3 = ScanLargeFileFragment.this;
            scanLargeFileFragment3.V5(scanLargeFileFragment3.W4(GarbageType.TYPE_LARGE_FILE_IMAGE, scanLargeFileFragment3.E.g()), 3);
            ScanLargeFileFragment scanLargeFileFragment4 = ScanLargeFileFragment.this;
            scanLargeFileFragment4.V5(scanLargeFileFragment4.W4(GarbageType.TYPE_LARGE_FILE_VIDEO, scanLargeFileFragment4.E.i()), 3);
            ScanLargeFileFragment scanLargeFileFragment5 = ScanLargeFileFragment.this;
            scanLargeFileFragment5.V5(scanLargeFileFragment5.W4(GarbageType.TYPE_LARGE_FILE_DOCUMENT, scanLargeFileFragment5.E.f()), 3);
            ScanLargeFileFragment scanLargeFileFragment6 = ScanLargeFileFragment.this;
            scanLargeFileFragment6.V5(scanLargeFileFragment6.W4(GarbageType.TYPE_LARGE_FILE_UNKNOWN, scanLargeFileFragment6.E.h()), 3);
            ScanLargeFileFragment.this.Y.edit().putBoolean("app_overall_scan_worker_if_", true).apply();
        }

        @Override // o.vt6.b
        public void d(JunkInfo junkInfo) {
            jb1.s(GlobalConfig.getAppContext()).A(junkInfo);
        }

        @Override // o.vt6.b
        public void e() {
            ScanLargeFileFragment.this.Y.edit().putBoolean("app_cache_scan_worker_if_succeed", true).apply();
        }

        @Override // o.vt6.b
        public void f(List list) {
        }

        @Override // o.vt6.b
        public void g() {
            ScanLargeFileFragment scanLargeFileFragment = ScanLargeFileFragment.this;
            scanLargeFileFragment.V5(scanLargeFileFragment.E, 6);
        }

        @Override // o.vt6.b
        public void h(JunkInfo junkInfo) {
            if (GarbageType.TYPE_LARGE_FILE.equals(junkInfo.getJunkType())) {
                ScanLargeFileFragment.this.V5(junkInfo, 1);
            }
            jb1.s(GlobalConfig.getAppContext()).A(junkInfo);
        }

        @Override // o.vt6.b
        public void i(float f) {
            ScanLargeFileFragment.this.W5(3, f);
        }

        @Override // o.vt6.b
        public void j(float f) {
        }
    }

    /* loaded from: classes2.dex */
    public class m implements sd4 {
        public m() {
        }

        @Override // o.sd4
        /* renamed from: b */
        public void a(Throwable th) {
            ProductionEnv.logException("LottieException", th);
        }
    }

    /* loaded from: classes2.dex */
    public class n implements ValueAnimator.AnimatorUpdateListener {
        public n() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (valueAnimator.getAnimatedFraction() == 1.0f) {
                ScanLargeFileFragment.this.Q = true;
            }
            ScanLargeFileFragment.this.p6(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* loaded from: classes2.dex */
    public class o extends AnimatorListenerAdapter {
        public o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ScanLargeFileFragment scanLargeFileFragment = ScanLargeFileFragment.this;
            scanLargeFileFragment.u6(scanLargeFileFragment.H0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScanLargeFileFragment.this.M.setVisibility(0);
            ScanLargeFileFragment.this.M.x();
        }
    }

    /* loaded from: classes2.dex */
    public class p extends wa7 {
        public p() {
        }

        @Override // o.wa7, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScanLargeFileFragment.this.u.setBackgroundResource(0);
            ScanLargeFileFragment.this.M4(false);
        }
    }

    /* loaded from: classes2.dex */
    public class q implements l31 {
        public final /* synthetic */ List a;

        public q(List list) {
            this.a = list;
        }

        @Override // o.l31
        /* renamed from: b */
        public void accept(Long l) {
            if (this.a.size() > 0) {
                ScanLargeFileFragment.this.o6((jm2) this.a.remove(0));
            }
            if (this.a.size() == 0) {
                ScanLargeFileFragment.this.p.D();
                ScanLargeFileFragment.this.p.L(new Runnable() { // from class: o.ut6
                    @Override // java.lang.Runnable
                    public final void run() {
                        ScanLargeFileFragment.q.this.c();
                    }
                });
                ScanLargeFileFragment.this.R4();
            }
        }

        public final /* synthetic */ void c() {
            ScanLargeFileFragment.this.x6(true);
        }
    }

    /* loaded from: classes2.dex */
    public class r implements vj1.b {
        public r() {
        }

        @Override // o.vj1.b
        public void a(boolean z) {
            vj1.h().n(true);
            ScanLargeFileFragment.this.l6();
            ScanLargeFileFragment.this.N5();
            ArrayList arrayList = new ArrayList(ScanLargeFileFragment.this.z0.size());
            for (uf3 uf3Var : ScanLargeFileFragment.this.z0) {
                if (!TextUtils.isEmpty(uf3Var.z())) {
                    arrayList.add(uf3Var.z());
                }
            }
            ScanLargeFileFragment scanLargeFileFragment = ScanLargeFileFragment.this;
            scanLargeFileFragment.a2(scanLargeFileFragment.E0);
            zw3.a.b(arrayList);
            RxBus.d().f(1144);
        }

        @Override // o.vj1.b
        public void b(uf3 uf3Var, boolean z) {
            if (!z) {
                return;
            }
            ScanLargeFileFragment.this.E0 = new LinkedList();
            ScanLargeFileFragment.this.E0.add(uf3Var.z());
            ScanLargeFileFragment.this.E.k(uf3Var.getType(), uf3Var.z());
            ScanLargeFileFragment.this.m6(uf3Var.z());
        }

        @Override // o.vj1.b
        public void c() {
            ScanLargeFileFragment.this.C = SystemClock.elapsedRealtime();
            ScanLargeFileFragment.this.n6(0);
            ir0.G("large_files_clean_process_page_exposure", ScanLargeFileFragment.this.X4());
        }
    }

    public static /* synthetic */ void A5(DialogInterface dialogInterface, int i2) {
    }

    public static /* synthetic */ void C5() {
    }

    public static ScanLargeFileFragment F5(List list, String str) {
        ScanLargeFileFragment scanLargeFileFragment = new ScanLargeFileFragment();
        scanLargeFileFragment.C0 = new ArrayList(list);
        scanLargeFileFragment.n = str;
        return scanLargeFileFragment;
    }

    private void G5() {
        MultiplePermissionDialog multiplePermissionDialog = this.x0;
        if (multiplePermissionDialog != null) {
            multiplePermissionDialog.k0(false);
            this.x0.dismiss();
        }
        K5();
        J5();
        vj1.h().e();
        K4();
        b0(getContext(), "from_card_scan");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K4() {
        q18.d.execute(new Runnable() { // from class: o.gt6
            @Override // java.lang.Runnable
            public final void run() {
                ScanLargeFileFragment.this.n5();
            }
        });
    }

    private void L4() {
        Timer timer = this.y0;
        if (timer != null) {
            timer.cancel();
            this.y0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M4(boolean z) {
        boolean z2;
        this.u.setText(U4());
        BigDecimal C = this.p.C();
        if (C != null && C.floatValue() > 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.u.setEnabled(z2);
        this.J.setEnabled(z2);
        this.u.setTypeface(null, !z ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N4() {
        Y5();
        this.w0.setVisibility(8);
        vj1.h().p(new ArrayList(this.z0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N5() {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        BigDecimal bigDecimal = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        for (Map.Entry entry : vj1.h().g().entrySet()) {
            bigDecimal = bigDecimal.add(BigDecimal.valueOf(((Long) entry.getValue()).longValue()));
            a6(hashMap, (String) entry.getKey(), ((Long) entry.getValue()).longValue());
        }
        int i2 = 0;
        for (Map.Entry entry2 : vj1.h().f().entrySet()) {
            i2 += ((Integer) entry2.getValue()).intValue();
            Z5(hashMap2, (String) entry2.getKey(), ((Integer) entry2.getValue()).intValue());
        }
        GarbageType garbageType = GarbageType.TYPE_LARGE_FILE;
        a6(hashMap, garbageType.getStringValue(), bigDecimal.longValue());
        Z5(hashMap2, garbageType.getStringValue(), i2);
        M5(SystemClock.elapsedRealtime() - this.C, hashMap, hashMap2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R4() {
        co1 co1Var = this.I;
        if (co1Var != null) {
            if (!co1Var.isDisposed()) {
                this.I.dispose();
            }
            this.I = null;
        }
    }

    private void S4() {
        if (!this.G && this.w.compareTo(this.V) <= 0) {
            K4();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T4() {
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(this.O.getProgress(), 1000);
        this.R = ofInt;
        ofInt.setDuration(300L);
        this.R.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.jt6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ScanLargeFileFragment.this.o5(valueAnimator2);
            }
        });
        this.R.start();
    }

    private String U4() {
        return AppUtil.L(R$string.scan_finish) + " " + AppUtil.m(this.p.C());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V5(Object obj, int i2) {
        Message obtain = Message.obtain();
        obtain.obj = obj;
        obtain.arg1 = i2;
        this.v.sendMessage(obtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public jm2 W4(GarbageType garbageType, List list) {
        String L;
        if (garbageType == GarbageType.TYPE_LARGE_FILE_UNKNOWN) {
            L = AppUtil.L(R$string.setting_category_others);
        } else if (garbageType == GarbageType.TYPE_LARGE_FILE_VIDEO) {
            L = AppUtil.L(R$string.search_video);
        } else if (garbageType == GarbageType.TYPE_LARGE_FILE_APK) {
            L = AppUtil.L(R$string.apk_files);
        } else if (garbageType == GarbageType.TYPE_LARGE_FILE_AUDIO) {
            L = AppUtil.L(R$string.wacleaner_audio_title);
        } else if (garbageType == GarbageType.TYPE_LARGE_FILE_IMAGE) {
            L = AppUtil.L(R$string.wacleaner_images_title);
        } else if (garbageType == GarbageType.TYPE_LARGE_FILE_DOCUMENT) {
            L = AppUtil.L(R$string.wacleaner_documents_title);
        } else {
            L = AppUtil.L(R$string.setting_category_others);
        }
        String str = L;
        if (list != null && list.size() > 0) {
            ArrayList<JunkInfo> arrayList = new ArrayList(list);
            ArrayList arrayList2 = new ArrayList();
            Collections.sort(arrayList);
            Collections.reverse(arrayList);
            for (JunkInfo junkInfo : arrayList) {
                ArrayList arrayList3 = new ArrayList();
                if (junkInfo.getChildren() != null && junkInfo.getChildren().size() > 0) {
                    for (JunkInfo junkInfo2 : junkInfo.getChildren()) {
                        v08 v08Var = new v08(junkInfo2.getJunkName());
                        v08Var.d(new BigDecimal(String.valueOf(junkInfo2.getJunkSize())));
                        v08Var.c(junkInfo2.getPath());
                        arrayList3.add(v08Var);
                    }
                }
                w07 w07Var = new w07(arrayList3, junkInfo.getJunkName());
                w07Var.setCheck(false);
                w07Var.g(junkInfo.isCheck());
                w07Var.i(junkInfo.getPath());
                w07Var.h(junkInfo.getPackageName());
                if (junkInfo.getJunkSize() != 0) {
                    w07Var.j(new BigDecimal(junkInfo.getJunkSize()));
                }
                arrayList2.add(w07Var);
            }
            jm2 jm2Var = new jm2(garbageType, arrayList2, str, false, false);
            jm2Var.i(1);
            return jm2Var;
        }
        return new jm2(garbageType, null, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W5(int i2, float f2) {
        if (System.currentTimeMillis() - this.S > 200) {
            Message obtain = Message.obtain();
            obtain.arg1 = 5;
            obtain.obj = Float.valueOf(f2);
            obtain.what = i2;
            this.v.sendMessage(obtain);
            this.S = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String X4() {
        if (!TextUtils.isEmpty(this.n)) {
            return this.n;
        }
        if (getActivity() != null && getActivity().getIntent() != null) {
            String stringExtra = getActivity().getIntent().getStringExtra("clean_from");
            this.n = stringExtra;
            return stringExtra;
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List a5() {
        ArrayList arrayList = new ArrayList();
        jm2 jm2Var = new jm2(GarbageType.TYPE_LARGE_FILE_IMAGE, null, AppUtil.L(R$string.wacleaner_images_title));
        jm2Var.i(0);
        arrayList.add(jm2Var);
        jm2 jm2Var2 = new jm2(GarbageType.TYPE_LARGE_FILE_AUDIO, null, AppUtil.L(R$string.wacleaner_audio_title));
        jm2Var2.i(0);
        arrayList.add(jm2Var2);
        jm2 jm2Var3 = new jm2(GarbageType.TYPE_LARGE_FILE_VIDEO, null, AppUtil.L(R$string.search_video));
        jm2Var3.i(0);
        arrayList.add(jm2Var3);
        jm2 jm2Var4 = new jm2(GarbageType.TYPE_LARGE_FILE_APK, null, AppUtil.L(R$string.apk_files));
        jm2Var4.i(0);
        arrayList.add(jm2Var4);
        jm2 jm2Var5 = new jm2(GarbageType.TYPE_LARGE_FILE_DOCUMENT, null, AppUtil.L(R$string.wacleaner_documents_title));
        jm2Var5.i(0);
        arrayList.add(jm2Var5);
        jm2 jm2Var6 = new jm2(GarbageType.TYPE_LARGE_FILE_UNKNOWN, null, AppUtil.L(R$string.setting_category_others));
        jm2Var6.i(0);
        arrayList.add(jm2Var6);
        return arrayList;
    }

    private String b5() {
        if (this.G0 == null) {
            this.G0 = new Random();
        }
        if (this.E.i().size() > 0) {
            return ((JunkInfo) this.E.i().get(this.G0.nextInt(this.E.i().size()))).getPath();
        }
        if (this.E.h().size() > 0) {
            return ((JunkInfo) this.E.h().get(this.G0.nextInt(this.E.h().size()))).getPath();
        }
        if (this.E.d().size() > 0) {
            return ((JunkInfo) this.E.d().get(this.G0.nextInt(this.E.d().size()))).getPath();
        }
        if (this.E.e().size() > 0) {
            return ((JunkInfo) this.E.e().get(this.G0.nextInt(this.E.e().size()))).getPath();
        }
        if (this.E.g().size() > 0) {
            return ((JunkInfo) this.E.g().get(this.G0.nextInt(this.E.g().size()))).getPath();
        }
        if (this.E.f().size() > 0) {
            return ((JunkInfo) this.E.f().get(this.G0.nextInt(this.E.f().size()))).getPath();
        }
        return "...";
    }

    private void b6() {
        if (!vv7.U(getActivity())) {
            return;
        }
        new aq0(getActivity()).e(R$string.scan_stop_desc).g(R$string.quit).i(R$string.keep_cleaning).h(new a()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c5() {
        return AppUtil.L(R$string.stop);
    }

    private void d5(List list, jm2 jm2Var) {
        if (jm2Var.getChildNode() != null && jm2Var.getChildNode().size() > 0) {
            list.add(jm2Var);
        }
    }

    private void e6() {
        if (AppUtil.j()) {
            this.x0 = ho5.e("scan_result", getContext(), new Runnable() { // from class: o.st6
                @Override // java.lang.Runnable
                public final void run() {
                    ScanLargeFileFragment.this.B5();
                }
            }, new Runnable() { // from class: o.tt6
                @Override // java.lang.Runnable
                public final void run() {
                    ScanLargeFileFragment.C5();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f5(JunkInfo junkInfo) {
        q6(junkInfo);
        r6(junkInfo.getPath());
    }

    private void i6() {
        co1 co1Var = this.H;
        if (co1Var != null && !co1Var.isDisposed()) {
            this.H.dispose();
        }
        this.H = null;
    }

    private void k5() {
        this.K = (LottieAnimationView) O2(R$id.iv_temp_image);
        this.L = (LottieAnimationView) O2(R$id.iv_temp);
        this.M = (LottieAnimationView) O2(R$id.lottie_scan_animation);
        yc4.j(this.z.getContext(), "animation_all_finish.lottie").d(new sd4() { // from class: o.nt6
            @Override // o.sd4
            public final void a(Object obj) {
                ScanLargeFileFragment.this.q5((pc4) obj);
            }
        }).c(new m());
        yc4.j(this.z.getContext(), "animation_clean_noting.lottie").d(new sd4() { // from class: o.ot6
            @Override // o.sd4
            public final void a(Object obj) {
                ScanLargeFileFragment.this.r5((pc4) obj);
            }
        }).c(new sd4() { // from class: o.pt6
            @Override // o.sd4
            public final void a(Object obj) {
                ProductionEnv.logException("LottieException", (Throwable) obj);
            }
        });
        yc4.j(this.r.getContext(), "animation_large_file_scan.lottie").d(new sd4() { // from class: o.qt6
            @Override // o.sd4
            public final void a(Object obj) {
                ScanLargeFileFragment.this.t5((pc4) obj);
            }
        }).c(new sd4() { // from class: o.rt6
            @Override // o.sd4
            public final void a(Object obj) {
                ProductionEnv.logException("LottieException", (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k6(boolean z) {
        if (z) {
            this.u.setBackground(ContextCompat.getDrawable(GlobalConfig.getAppContext(), R$drawable.shape_scan_item_stop));
        } else if (this.u.getBackground() == null) {
        } else {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.J, "scaleX", 0.0f, 1.0f).setDuration(400L);
            duration.setStartDelay(500L);
            duration.addListener(new p());
            duration.start();
        }
    }

    private void l5() {
        this.B0 = RxBus.d().c(1182).x0(yh.c()).s0(new w3() { // from class: o.ft6
            @Override // o.w3
            public final void call(Object obj) {
                ScanLargeFileFragment.this.v5((RxBus.d) obj);
            }
        }, new f90());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l6() {
        u6(new BigDecimal(0L));
        n6(1);
        S4();
        J5();
        vj1.h().n(false);
        vj1.h().e();
        i6();
    }

    private void m5() {
        this.z0 = new HashSet();
        this.w0.setVisibility(8);
        List<BaseNode> data = this.p.getData();
        this.x = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        for (BaseNode baseNode : data) {
            if ((baseNode instanceof jm2) && baseNode.getChildNode() != null) {
                for (BaseNode baseNode2 : baseNode.getChildNode()) {
                    if (baseNode2.getChildNode() != null && baseNode2.getChildNode().size() > 0) {
                        Iterator<BaseNode> it2 = baseNode2.getChildNode().iterator();
                        while (it2.hasNext()) {
                            v08 v08Var = (v08) it2.next();
                            if (!TextUtils.isEmpty(v08Var.z()) && v08Var.isCheck() && this.z0.add(v08Var)) {
                                this.x = this.x.add(v08Var.a());
                            }
                        }
                    } else {
                        w07 w07Var = (w07) baseNode2;
                        if (!TextUtils.isEmpty(w07Var.z()) && w07Var.isCheck() && this.z0.add(w07Var)) {
                            this.x = this.x.add(w07Var.a());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m6(String str) {
        if (System.currentTimeMillis() - this.X > 100) {
            this.s.setText(AppUtil.L(R$string.cleaning) + ": " + str);
            this.X = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int o6(jm2 jm2Var) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void p6(int i2) {
        LottieAnimationView lottieAnimationView;
        ProgressBar progressBar = this.O;
        if (progressBar != null && this.b != null && i2 > progressBar.getProgress()) {
            this.O.setProgress(i2);
            this.t.setTextColor(AppUtil.o(i2 / 1000.0f, ContextCompat.getColor(this.O.getContext(), R$color.start_top_scan_color), ContextCompat.getColor(this.O.getContext(), R$color.end_top_scan_color)));
        }
        if (i2 >= 990 && (lottieAnimationView = this.M) != null) {
            lottieAnimationView.setVisibility(4);
            this.M.l();
        }
    }

    private void q6(JunkInfo junkInfo) {
        if (!junkInfo.isChild()) {
            for (JunkInfo junkInfo2 : junkInfo.getChildren()) {
                if (this.F.add(junkInfo2)) {
                    w6(junkInfo2);
                }
            }
            h5(junkInfo, this.E);
        } else if (this.F.add(junkInfo)) {
            w6(junkInfo);
            h5(junkInfo, this.E);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r6(String str) {
        if (System.currentTimeMillis() - this.X > 100) {
            this.s.setText(AppUtil.L(R$string.scanning) + ": " + str);
            this.X = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s6() {
        if (this.Q) {
            p6((int) ((this.N * 100.0f) + 900.0f));
        }
    }

    private void t6() {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 555, 750, 900);
        this.P = ofInt;
        ofInt.setDuration(TimeUnit.SECONDS.toMillis(18L));
        this.P.addUpdateListener(new n());
        this.P.start();
        this.M.setVisibility(0);
        this.M.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v5(RxBus.d dVar) {
        if (dVar.a == 1182) {
            e6();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v6(BigDecimal bigDecimal) {
        List l0 = AppUtil.l0(AppUtil.m(bigDecimal));
        this.y.setText((CharSequence) l0.get(0));
        this.t.setText((CharSequence) l0.get(1));
    }

    public static /* synthetic */ void w5() {
        jb1.s(GlobalConfig.getAppContext()).e();
    }

    private void w6(JunkInfo junkInfo) {
        BigDecimal add = this.w.add(new BigDecimal(String.valueOf(junkInfo.getJunkSize())));
        this.w = add;
        v6(add);
    }

    public static /* synthetic */ void x5() {
        vt6.r().F(true);
        q18.d.execute(new Runnable() { // from class: o.kt6
            @Override // java.lang.Runnable
            public final void run() {
                ScanLargeFileFragment.w5();
            }
        });
    }

    public final /* synthetic */ void B5() {
        MultiplePermissionDialog multiplePermissionDialog = this.x0;
        if (multiplePermissionDialog != null && TextUtils.equals(multiplePermissionDialog.V(), AppUtil.L(R$string.access_pupup_files))) {
            L4();
            this.y0 = ho5.d(this);
            return;
        }
        r92.g(this);
    }

    public final void D5(Map map, nf3 nf3Var, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            if (map.containsValue(str)) {
                nf3Var.setProperty(str, entry.getValue());
            }
        }
    }

    public final boolean E5(Activity activity) {
        if (activity.getIntent() != null && TextUtils.equals("clean_finish_page", activity.getIntent().getStringExtra("clean_from"))) {
            return true;
        }
        return false;
    }

    public final void H5() {
        this.u.setVisibility(0);
        if (!this.C0.isEmpty()) {
            this.p.setList(a5());
            k6(true);
            this.u.setText(R$string.stop);
            i5(this.C0);
            return;
        }
        this.F0 = jb1.s(GlobalConfig.getAppContext()).p().B(ou6.c()).s(xh.c()).w(new l31() { // from class: o.et6
            @Override // o.l31
            public final void accept(Object obj) {
                ScanLargeFileFragment.this.y5((List) obj);
            }
        });
    }

    public final void I5(Map map, Map map2) {
        long longValue;
        HashMap hashMap = new HashMap();
        for (uf3 uf3Var : this.z0) {
            String stringValue = uf3Var.getType().getStringValue();
            Z5(map2, stringValue, V4(map2, stringValue).intValue() + 1);
            String stringValue2 = uf3Var.getType().getStringValue();
            if (hashMap.get(stringValue) == null) {
                longValue = uf3Var.a().longValue();
            } else {
                longValue = ((Long) hashMap.get(stringValue)).longValue() + uf3Var.a().longValue();
            }
            hashMap.put(stringValue2, Long.valueOf(longValue));
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            a6(map, (String) entry.getKey(), ((Long) entry.getValue()).longValue());
        }
        GarbageType garbageType = GarbageType.TYPE_LARGE_FILE;
        a6(map, garbageType.getStringValue(), this.x.longValue());
        Z5(map2, garbageType.getStringValue(), this.z0.size());
    }

    public final void J5() {
        if (this.U != null) {
            vj1.h().m();
            this.U = null;
        }
    }

    public final void K5() {
        if (this.T != null) {
            vt6.r().y(this.T);
            this.T = null;
        }
    }

    public final void L5() {
        ReportPropertyBuilder.e().setEventName("Clean").setAction("click_clean_btn").setProperty(IntentUtil.DURATION, Long.valueOf(SystemClock.elapsedRealtime() - this.D)).setProperty("from", X4()).reportEvent();
    }

    public final void M5(long j2, Map map, Map map2) {
        boolean z;
        nf3 property = ReportPropertyBuilder.e().setEventName("Clean").setAction("large_files_clean_result_page_exposure").setProperty("scan_time", Long.valueOf(j2));
        if (this.w.compareTo(this.V) <= 0) {
            z = true;
        } else {
            z = false;
        }
        nf3 property2 = property.setProperty("is_result_empty", Boolean.valueOf(z)).setProperty("from", X4());
        D5(ir0.b, property2, map);
        D5(ir0.c, property2, map2);
        property2.reportEvent();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void N2() {
        super.N2();
        xp0.I0();
        ir0.G("large_files_clean_scan_page_exposure", X4());
    }

    public final List O4(LargeFiles largeFiles) {
        ArrayList arrayList = new ArrayList();
        if (largeFiles != null) {
            d5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_APK, largeFiles.d()));
            d5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_AUDIO, largeFiles.e()));
            d5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_IMAGE, largeFiles.g()));
            d5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_VIDEO, largeFiles.i()));
            d5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_DOCUMENT, largeFiles.f()));
            d5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_UNKNOWN, largeFiles.h()));
        }
        return arrayList;
    }

    public final void O5(long j2, boolean z, Map map, Map map2) {
        nf3 property = ReportPropertyBuilder.e().setEventName("Clean").setAction("large_files_clean_scan_finish").setProperty("is_result_empty", Boolean.valueOf(z)).setProperty("scan_time", Long.valueOf(j2)).setProperty("from", X4());
        D5(ir0.b, property, map);
        D5(ir0.c, property, map2);
        property.reportEvent();
    }

    public final List P4(LargeFiles largeFiles) {
        ArrayList arrayList = new ArrayList();
        if (largeFiles != null) {
            j5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_IMAGE, largeFiles.g()));
            j5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_AUDIO, largeFiles.e()));
            j5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_VIDEO, largeFiles.i()));
            j5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_APK, largeFiles.d()));
            j5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_DOCUMENT, largeFiles.f()));
            j5(arrayList, W4(GarbageType.TYPE_LARGE_FILE_UNKNOWN, largeFiles.h()));
        }
        return arrayList;
    }

    public final void P5(Map map, Map map2) {
        nf3 property = ReportPropertyBuilder.e().setEventName("Clean").setAction("large_files_restore").setProperty("from", X4());
        D5(ir0.b, property, map);
        D5(ir0.c, property, map2);
        property.reportEvent();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public int Q2() {
        return R$layout.fragment_scan_large_file;
    }

    public final void Q4() {
        this.f99o.setItemAnimator(new gj1());
        this.u.setText(R$string.clean_loading);
        this.u.setEnabled(false);
        for (uf3 uf3Var : this.z0) {
            w07 w07Var = new w07((List) null, uf3Var.z());
            w07Var.i(uf3Var.z());
            w07Var.l(uf3Var.getType());
            this.p.N(w07Var);
        }
        if (this.w.subtract(this.x).compareTo(this.V) <= 0) {
            d6();
        } else {
            g6();
        }
        if (getActivity() != null && E5(getActivity())) {
            zp0.h(this.x.longValue());
        }
    }

    public final void Q5() {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        I5(hashMap, hashMap2);
        P5(hashMap, hashMap2);
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public AdsPos R2() {
        return AdsPos.CLEAN_INTERSTITIAL;
    }

    public final void R5() {
        this.p.O();
        this.p.D();
        this.s.setText(getString(R$string.clean_junk_selected, AppUtil.m(this.p.C())));
        M4(false);
    }

    public final void S5() {
        if (getContext() == null) {
            return;
        }
        R5();
        this.w = this.w.subtract(this.x);
        this.f99o.setItemAnimator(new androidx.recyclerview.widget.f());
    }

    public final void T5() {
        if (getContext() == null) {
            return;
        }
        R5();
        this.w = this.w.add(this.x);
        this.f99o.setItemAnimator(new androidx.recyclerview.widget.f());
    }

    public final void U5() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000);
        duration.addUpdateListener(new f());
        duration.addListener(new g());
        duration.start();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public String V2() {
        return "large_files_cleaner";
    }

    public final Integer V4(Map map, String str) {
        Integer num = (Integer) map.get(ir0.c.get(str));
        if (num == null) {
            return 0;
        }
        return num;
    }

    public final void X5() {
        this.p.setDiffCallback(new h());
        this.p.P(new i());
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void Y2() {
        this.f99o = (RecyclerView) O2(R$id.rcv_fragment_scan_junk_file_display);
        this.y = (TextView) O2(R$id.tv_fragment_scan_junk_file_format);
        this.u = (TextView) O2(R$id.btn_fragment_scan_junk_file_clean);
        this.r = (ConstraintLayout) O2(R$id.view_fragment_scan_junk_file_loading);
        this.t = (TextView) O2(R$id.tv_fragment_scan_junk_file_progress);
        this.s = (TextView) O2(R$id.tv_fragment_scan_junk_file_name);
        this.z = (LinearLayout) O2(R$id.ll_fragment_scan_junk_file_bottom_container);
        this.O = (ProgressBar) O2(R$id.pb_fragment_scan_junk_progress);
        this.J = O2(R$id.view_fragment_scan_junk_file_bottom_view);
        this.Z = (TextView) O2(R$id.tv_fragment_scan_junk_file_scan_finish);
        int i2 = R$string.large_files;
        ((TextView) O2(R$id.tv_view_scan_junk_file_result_desc)).setText(getString(i2).toLowerCase());
        this.Z.setOnClickListener(this);
        this.u.setOnClickListener(this);
        CustomLinearLayoutManager customLinearLayoutManager = new CustomLinearLayoutManager(getContext());
        this.q = customLinearLayoutManager;
        this.f99o.setLayoutManager(customLinearLayoutManager);
        this.w0 = (ViewGroup) O2(R$id.con_data_permission_container);
        O2(R$id.tv_permission_allow).setOnClickListener(this);
        this.f0 = new ts0(getContext());
        this.v0 = new rs0(getContext());
        j55 j55Var = new j55(new j());
        this.p = j55Var;
        this.f99o.setAdapter(j55Var);
        X5();
        this.w = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        xp0.b = false;
        this.v = new Handler(Looper.getMainLooper(), new k());
        p3(i2);
        r6("...");
        this.A = SystemClock.elapsedRealtime();
        vt6 r2 = vt6.r();
        l lVar = new l();
        this.T = lVar;
        r2.m(lVar);
        View view = this.b;
        view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R$color.clean_home_background));
        k5();
        l5();
    }

    public final Map Y4() {
        HashMap hashMap = new HashMap();
        int i2 = 0;
        for (jm2 jm2Var : this.p.v()) {
            if (jm2Var.getChildNode() != null) {
                i2 += jm2Var.getChildNode().size();
                Z5(hashMap, jm2Var.getType().getStringValue(), jm2Var.getChildNode().size());
            } else {
                Z5(hashMap, jm2Var.getType().getStringValue(), 0);
            }
        }
        Z5(hashMap, GarbageType.TYPE_LARGE_FILE.getStringValue(), i2);
        return hashMap;
    }

    public final void Y5() {
        if (this.U != null) {
            vj1.h().m();
            this.U = null;
        }
        vj1 h2 = vj1.h();
        r rVar = new r();
        this.U = rVar;
        h2.o(rVar);
    }

    public final Map Z4() {
        HashMap hashMap = new HashMap();
        for (jm2 jm2Var : this.p.v()) {
            a6(hashMap, jm2Var.getType().getStringValue(), jm2Var.a().longValue());
        }
        a6(hashMap, GarbageType.TYPE_LARGE_FILE.getStringValue(), this.p.B().longValue());
        return hashMap;
    }

    public final void Z5(Map map, String str, int i2) {
        map.put((String) ir0.c.get(str), Integer.valueOf(i2));
    }

    public final void a6(Map map, String str, long j2) {
        map.put((String) ir0.b.get(str), Float.valueOf(AppUtil.q(j2)));
    }

    public final void c6(int i2) {
        if (getContext() != null && vv7.U(getContext()) && i2 > 0) {
            new EventSimpleMaterialDesignDialog.a(getContext()).n(getContext().getResources().getQuantityString(R$plurals.delete_item, i2, Integer.valueOf(i2))).g(getContext().getResources().getQuantityString(R$plurals.delete_file_plurals, i2, Integer.valueOf(i2))).k(R$string.delete, new DialogInterface.OnClickListener() { // from class: o.lt6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    ScanLargeFileFragment.this.z5(dialogInterface, i3);
                }
            }).h(R$string.cancel, new DialogInterface.OnClickListener() { // from class: o.mt6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    ScanLargeFileFragment.A5(dialogInterface, i3);
                }
            }).p();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean d3() {
        return !do7.c(getActivity());
    }

    public final void d6() {
        J2(ScanLargeFileEndFragment.q.a(X4(), new ArrayList(this.F)), false, true);
    }

    public final void e5(LargeFiles largeFiles, boolean z) {
        if (z) {
            this.W = true;
            j55 j55Var = this.p;
            if (j55Var != null) {
                j55Var.Q(true);
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(0, 1000);
            ofInt.setDuration(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.ht6
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ScanLargeFileFragment.this.p5(valueAnimator);
                }
            });
            ofInt.addListener(new o());
            ofInt.start();
        }
        g5(largeFiles);
    }

    public final void f6() {
        if (getContext() == null) {
            return;
        }
        this.D0 = false;
        ve7.e(getContext(), getContext().getString(R$string.delete_item_success), AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS).c(R$string.undo, new c()).a(new b()).f();
    }

    public final void g5(LargeFiles largeFiles) {
        j6(largeFiles);
        this.B = SystemClock.elapsedRealtime();
    }

    public final void g6() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000);
        duration.addUpdateListener(new d());
        duration.addListener(new e());
        duration.start();
    }

    public final void h5(JunkInfo junkInfo, LargeFiles largeFiles) {
        largeFiles.c(junkInfo);
    }

    public final void h6() {
        RxBus.d().i(new RxBus.d(1219));
        Q5();
        this.p.setDiffNewData(P4(this.E), (Runnable) null);
        U5();
    }

    public final void i5(List list) {
        if (list == null || list.size() == 0) {
            t6();
            vt6.r().F(true);
        }
        if (list != null && list.size() > 0) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                f5((JunkInfo) it2.next());
            }
            if (!vt6.r().w() && vt6.r().t()) {
                e5(this.E, true);
                return;
            }
            t6();
            vt6.r().F(true);
        }
    }

    public final void j5(List list, jm2 jm2Var) {
        if (jm2Var.getChildNode() != null && jm2Var.getChildNode().size() > 0) {
            jm2Var.setExpanded(true);
            Iterator it2 = this.A0.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                jm2 jm2Var2 = (jm2) it2.next();
                if (jm2Var.equals(jm2Var2)) {
                    jm2Var.setExpanded(jm2Var2.isExpanded());
                    break;
                }
            }
            list.add(jm2Var);
        }
    }

    public final void j6(LargeFiles largeFiles) {
        if (largeFiles != null) {
            List O4 = O4(largeFiles);
            co1 co1Var = this.I;
            if (co1Var != null) {
                if (!co1Var.isDisposed()) {
                    this.I.dispose();
                }
                this.I = null;
            }
            this.I = AppUtil.D(0L, 400L, TimeUnit.MILLISECONDS, new q(O4));
            return;
        }
        this.p.D();
        x6(false);
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean k3() {
        return true;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void m3() {
        if (no5.g()) {
            H5();
        } else {
            d6();
        }
    }

    public final /* synthetic */ void n5() {
        jb1.s(getContext()).e();
        vt6.r().n();
        vt6.r().A();
    }

    public final void n6(int i2) {
    }

    public final /* synthetic */ void o5(ValueAnimator valueAnimator) {
        p6(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        Uri data;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1001) {
            L4();
            SettingsGuide.a(this);
            if (!AppUtil.g0()) {
                ir0.J("all_files_auth_request_ok", "scan_result");
                if (AppUtil.i0()) {
                    ir0.J("all_data_auth_request_popup", "scan_result");
                    this.x0.m0(AppUtil.L(R$string.clean_access_data_title), AppUtil.L(R$string.clean_access_data_hint), R$drawable.ic_data_access, null);
                    return;
                }
                G5();
            }
        } else if (i2 == 1002 && intent != null && (data = intent.getData()) != null && data.toString().contains("com.android.externalstorage.documents")) {
            GlobalConfig.getAppContext().getContentResolver().takePersistableUriPermission(intent.getData(), intent.getFlags() & 3);
            ir0.J("all_data_auth_request_ok", "scan_result");
            G5();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean onBackPressed() {
        if (!vj1.h().k()) {
            b6();
            return true;
        }
        ir0.o((float) (SystemClock.elapsedRealtime() - this.C), this.p.C().divide(new BigDecimal((int) ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES), 2, 4).longValue());
        if (vt6.r().w()) {
            K4();
        }
        if (getActivity() != null) {
            String stringExtra = getActivity().getIntent().getStringExtra("clean_from");
            if (!TextUtils.equals(stringExtra, "clean_from_download") && !TextUtils.equals(stringExtra, "clean_from_choose_format")) {
                if (TextUtils.equals(stringExtra, "from_card_scan")) {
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
            if (this.u.getText().toString().equals(c5())) {
                if (this.W) {
                    return;
                }
                ValueAnimator valueAnimator = this.P;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.P.cancel();
                }
                K4();
                this.u.setEnabled(false);
                this.G = true;
            } else if (!this.u.getText().toString().equals(AppUtil.L(R$string.scan_pause))) {
                if (this.u.getText().toString().equals(AppUtil.L(R$string.clean_loading))) {
                    vj1.h().e();
                    return;
                }
                L5();
                m5();
                c6(this.z0.size());
            }
        } else if (view.getId() != R$id.tv_fragment_scan_junk_file_clean_finish && view.getId() != R$id.tv_fragment_scan_junk_file_scan_finish) {
            if (view.getId() == R$id.tv_permission_allow) {
                ir0.c("click_deep_clean_auth_popup_allow");
                e6();
            }
        } else {
            onBackPressed();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        xp0.b = true;
        co1 co1Var = this.I;
        if (co1Var != null && !co1Var.isDisposed()) {
            this.I.dispose();
        }
        this.I = null;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.v.removeCallbacksAndMessages(null);
        this.f0.a();
        this.v0.a();
        this.M.l();
        co1 co1Var = this.H;
        if (co1Var != null && !co1Var.isDisposed()) {
            this.H.dispose();
        }
        qr7 qr7Var = this.B0;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.B0.unsubscribe();
            this.B0 = null;
        }
        co1 co1Var2 = this.F0;
        if (co1Var2 != null && !co1Var2.isDisposed()) {
            this.F0.dispose();
            this.F0 = null;
        }
        K5();
        super.onDestroyView();
    }

    public final /* synthetic */ void p5(ValueAnimator valueAnimator) {
        r6(b5());
        v6(this.w.multiply(BigDecimal.valueOf(valueAnimator.getAnimatedFraction())));
        p6(((Integer) valueAnimator.getAnimatedValue()).intValue());
        if (valueAnimator.getAnimatedFraction() == 1.0f) {
            j55 j55Var = this.p;
            if (j55Var != null) {
                j55Var.Q(false);
            }
            LottieAnimationView lottieAnimationView = this.M;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(4);
                this.M.l();
            }
        }
    }

    public final /* synthetic */ void q5(pc4 pc4Var) {
        this.L.setVisibility(4);
        this.L.setComposition(pc4Var);
    }

    public final /* synthetic */ void r5(pc4 pc4Var) {
        this.K.setVisibility(4);
        this.K.setComposition(pc4Var);
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean s3() {
        return false;
    }

    public final /* synthetic */ void t5(pc4 pc4Var) {
        this.M.setVisibility(4);
        this.M.setComposition(pc4Var);
        this.M.setRepeatMode(1);
        this.M.setRepeatCount(-1);
    }

    public final void u6(BigDecimal bigDecimal) {
        this.s.setText(AppUtil.M(R$string.clean_junk_selected, AppUtil.m(bigDecimal)));
    }

    public final void x6(boolean z) {
        boolean z2;
        if (getActivity() == null) {
            return;
        }
        if (z) {
            this.p.u();
        } else {
            this.p.s();
        }
        this.p.Q(false);
        k6(false);
        BigDecimal bigDecimal = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        this.H0 = bigDecimal;
        BigDecimal add = bigDecimal.add(this.p.C());
        this.H0 = add;
        u6(add);
        if (this.w.compareTo(this.V) <= 0) {
            d6();
        } else {
            this.D = SystemClock.elapsedRealtime();
        }
        long j2 = this.A;
        if (j2 != 0) {
            long j3 = this.B - j2;
            if (this.w.compareTo(this.V) <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            O5(j3, z2, Z4(), Y4());
        }
    }

    public final /* synthetic */ void y5(List list) {
        this.p.setList(a5());
        k6(true);
        this.u.setText(R$string.stop);
        if (!vt6.r().w() && xp0.K()) {
            if (list != null) {
                list.clear();
            }
            j55 j55Var = this.p;
            if (j55Var != null) {
                j55Var.Q(true);
            }
            t6();
            this.v.post(new Runnable() { // from class: o.it6
                @Override // java.lang.Runnable
                public final void run() {
                    ScanLargeFileFragment.x5();
                }
            });
            return;
        }
        i5(list);
    }

    public final /* synthetic */ void z5(DialogInterface dialogInterface, int i2) {
        Q4();
        f6();
    }
}
