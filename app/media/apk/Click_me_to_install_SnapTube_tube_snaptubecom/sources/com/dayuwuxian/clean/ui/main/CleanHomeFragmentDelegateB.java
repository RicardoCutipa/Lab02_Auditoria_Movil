package com.dayuwuxian.clean.ui.main;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.dayuwuxian.clean.R$color;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.dayuwuxian.clean.ui.main.CleanHomeFragmentDelegateB;
import com.dayuwuxian.clean.util.AppUtil;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.premium.base.OutlineProviderReceiver;
import com.wandoujia.base.R$string;
import java.math.BigDecimal;
import kotlin.Pair;
import o.cr3;
import o.dd8;
import o.lc5;
import o.mv2;
import o.nf1;
import o.qj;
import o.rd5;
import o.uv2;
import o.vu2;
/* loaded from: classes2.dex */
public final class CleanHomeFragmentDelegateB extends BaseCleanHomeFragmentDelegate {
    public TextView A;
    public TextView B;
    public TextView C;
    public TextView D;
    public View E;
    public View F;
    public View G;
    public View H;
    public View I;
    public View J;
    public View K;
    public View L;
    public TextView M;
    public Animator N;
    public Animator O;
    public Animator P;
    public ObjectAnimator Q;
    public CircularProgressIndicator t;
    public ImageView u;
    public TextView v;
    public TextView w;
    public TextView x;
    public TextView y;
    public TextView z;

    /* loaded from: classes2.dex */
    public static abstract class a {

        /* renamed from: com.dayuwuxian.clean.ui.main.CleanHomeFragmentDelegateB$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0199a extends a {
            public static final C0199a a = new C0199a();

            public C0199a() {
                super(null);
            }
        }

        /* loaded from: classes2.dex */
        public static final class b extends a {
            public static final b a = new b();

            public b() {
                super(null);
            }
        }

        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public b(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanHomeFragmentDelegateB(BaseCleanFragment baseCleanFragment) {
        super(baseCleanFragment);
        cr3.f(baseCleanFragment, "fragment");
    }

    public static final void H0(CleanHomeFragmentDelegateB cleanHomeFragmentDelegateB, View view) {
        cr3.f(cleanHomeFragmentDelegateB, "this$0");
        cleanHomeFragmentDelegateB.R();
    }

    public static final void I0(CleanHomeFragmentDelegateB cleanHomeFragmentDelegateB, View view) {
        cr3.f(cleanHomeFragmentDelegateB, "this$0");
        cleanHomeFragmentDelegateB.Q();
    }

    public static final void J0(CleanHomeFragmentDelegateB cleanHomeFragmentDelegateB, View view) {
        cr3.f(cleanHomeFragmentDelegateB, "this$0");
        cleanHomeFragmentDelegateB.V();
    }

    public static final void K0(CleanHomeFragmentDelegateB cleanHomeFragmentDelegateB, View view) {
        cr3.f(cleanHomeFragmentDelegateB, "this$0");
        cleanHomeFragmentDelegateB.P();
    }

    public static final void L0(CleanHomeFragmentDelegateB cleanHomeFragmentDelegateB, View view) {
        cr3.f(cleanHomeFragmentDelegateB, "this$0");
        cleanHomeFragmentDelegateB.S();
    }

    public static final void M0(CleanHomeFragmentDelegateB cleanHomeFragmentDelegateB, View view) {
        cr3.f(cleanHomeFragmentDelegateB, "this$0");
        cleanHomeFragmentDelegateB.S();
    }

    public static final void N0(CleanHomeFragmentDelegateB cleanHomeFragmentDelegateB, View view) {
        cr3.f(cleanHomeFragmentDelegateB, "this$0");
        cleanHomeFragmentDelegateB.U();
    }

    public static final void O0(CleanHomeFragmentDelegateB cleanHomeFragmentDelegateB, View view) {
        cr3.f(cleanHomeFragmentDelegateB, "this$0");
        cleanHomeFragmentDelegateB.T();
    }

    private final void T0() {
        View view = this.K;
        if (view == null) {
            cr3.w("cleanContainer");
            view = null;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationY", -8.0f, 8.0f, -8.0f);
        this.Q = ofFloat;
        if (ofFloat != null) {
            ofFloat.setDuration(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        }
        ObjectAnimator objectAnimator = this.Q;
        if (objectAnimator != null) {
            objectAnimator.setRepeatMode(1);
        }
        ObjectAnimator objectAnimator2 = this.Q;
        if (objectAnimator2 != null) {
            objectAnimator2.setRepeatCount(-1);
        }
        ObjectAnimator objectAnimator3 = this.Q;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
    }

    public final void G0() {
        qj.a(this.N);
        qj.a(this.O);
        qj.a(this.P);
    }

    @Override // com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate
    public void L() {
        E().i(A(), new b(new vu2() { // from class: com.dayuwuxian.clean.ui.main.CleanHomeFragmentDelegateB$initEvent$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Pair) obj);
                return dd8.a;
            }

            public final void invoke(Pair<Long, Long> pair) {
                CircularProgressIndicator circularProgressIndicator;
                TextView textView;
                CircularProgressIndicator circularProgressIndicator2;
                TextView textView2;
                long longValue = pair.getFirst().longValue();
                long longValue2 = pair.getSecond().longValue();
                long j = longValue2 - longValue;
                float f = (((float) j) * 1.0f) / ((float) longValue2);
                circularProgressIndicator = CleanHomeFragmentDelegateB.this.t;
                if (circularProgressIndicator == null) {
                    cr3.w("pbStorageSpace");
                    circularProgressIndicator = null;
                }
                circularProgressIndicator.setProgress((int) (100 * f));
                textView = CleanHomeFragmentDelegateB.this.v;
                if (textView == null) {
                    cr3.w("tvStorageProgress");
                    textView = null;
                }
                circularProgressIndicator2 = CleanHomeFragmentDelegateB.this.t;
                if (circularProgressIndicator2 == null) {
                    cr3.w("pbStorageSpace");
                    circularProgressIndicator2 = null;
                }
                textView.setText(String.valueOf(circularProgressIndicator2.getProgress()));
                textView2 = CleanHomeFragmentDelegateB.this.w;
                if (textView2 == null) {
                    cr3.w("tvStorageDetail");
                    textView2 = null;
                }
                Context context = CleanHomeFragmentDelegateB.this.A().getContext();
                textView2.setText(context != null ? context.getString(R$string.format_used, lc5.b(j, 0), lc5.b(longValue2, 0)) : null);
            }
        }));
        D().i(A(), new b(new vu2() { // from class: com.dayuwuxian.clean.ui.main.CleanHomeFragmentDelegateB$initEvent$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Pair) obj);
                return dd8.a;
            }

            public final void invoke(Pair<Long, Long> pair) {
                TextView textView;
                Context context = CleanHomeFragmentDelegateB.this.A().getContext();
                TextView textView2 = null;
                String string = context != null ? context.getString(R$string.format_used, AppUtil.n(new BigDecimal(pair.getFirst().longValue())), AppUtil.n(new BigDecimal(pair.getSecond().longValue()))) : null;
                Context context2 = CleanHomeFragmentDelegateB.this.A().getContext();
                String string2 = context2 != null ? context2.getString(R$string.clean_home_ram, string) : null;
                textView = CleanHomeFragmentDelegateB.this.z;
                if (textView == null) {
                    cr3.w("tvBoostDesc");
                } else {
                    textView2 = textView;
                }
                textView2.setText(string2);
            }
        }));
        x().i(A(), new b(new vu2() { // from class: com.dayuwuxian.clean.ui.main.CleanHomeFragmentDelegateB$initEvent$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return dd8.a;
            }

            public final void invoke(int i) {
                TextView textView;
                TextView textView2;
                textView = CleanHomeFragmentDelegateB.this.A;
                TextView textView3 = null;
                if (textView == null) {
                    cr3.w("tvBatteryDesc");
                    textView = null;
                }
                textView.setTextColor(ContextCompat.getColor(CleanHomeFragmentDelegateB.this.A().requireContext(), i <= 20 ? R$color.red_battery_one : R$color.clean_sub_text));
                textView2 = CleanHomeFragmentDelegateB.this.A;
                if (textView2 == null) {
                    cr3.w("tvBatteryDesc");
                } else {
                    textView3 = textView2;
                }
                textView3.setText(AppUtil.M(R$string.battery_hint2, i + "%"));
            }
        }));
        y().i(A(), new b(new vu2() { // from class: com.dayuwuxian.clean.ui.main.CleanHomeFragmentDelegateB$initEvent$4
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return dd8.a;
            }

            public final void invoke(boolean z) {
                CircularProgressIndicator circularProgressIndicator;
                CircularProgressIndicator circularProgressIndicator2;
                TextView textView;
                circularProgressIndicator = CleanHomeFragmentDelegateB.this.t;
                TextView textView2 = null;
                if (circularProgressIndicator == null) {
                    cr3.w("pbStorageSpace");
                    circularProgressIndicator = null;
                }
                circularProgressIndicator.setBackgroundResource(z ? R$drawable.ic_clean_home_progress_indicator_bg : R$drawable.ic_clean_home_progress_indicator_bg_cleaned);
                circularProgressIndicator2 = CleanHomeFragmentDelegateB.this.t;
                if (circularProgressIndicator2 == null) {
                    cr3.w("pbStorageSpace");
                    circularProgressIndicator2 = null;
                }
                circularProgressIndicator2.setIndicatorColor(ContextCompat.getColor(CleanHomeFragmentDelegateB.this.A().requireContext(), z ? R$color.clean_home_progress_indicator_normal : R$color.clean_home_progress_indicator_cleaned));
                textView = CleanHomeFragmentDelegateB.this.x;
                if (textView == null) {
                    cr3.w("tvCleanTip");
                } else {
                    textView2 = textView;
                }
                textView2.setText(z ? R$string.clean_home_desc : R$string.clean_home_desc_no_clean);
            }
        }));
        w().i(A(), new b(new vu2() { // from class: com.dayuwuxian.clean.ui.main.CleanHomeFragmentDelegateB$initEvent$5
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return dd8.a;
            }

            public final void invoke(int i) {
                TextView textView;
                textView = CleanHomeFragmentDelegateB.this.C;
                if (textView == null) {
                    cr3.w("tvAppManagerDesc");
                    textView = null;
                }
                textView.setText(i > 0 ? AppUtil.M(R$string.clean_manager_count, Integer.valueOf(i)) : "");
            }
        }));
        z().i(A(), new b(new vu2() { // from class: com.dayuwuxian.clean.ui.main.CleanHomeFragmentDelegateB$initEvent$6
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return dd8.a;
            }

            public final void invoke(long j) {
                TextView textView;
                TextView textView2;
                textView = CleanHomeFragmentDelegateB.this.D;
                TextView textView3 = null;
                if (textView == null) {
                    cr3.w("tvFilesManagerDesc");
                    textView = null;
                }
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                textView.setVisibility(i < 0 ? 8 : 0);
                textView2 = CleanHomeFragmentDelegateB.this.D;
                if (textView2 == null) {
                    cr3.w("tvFilesManagerDesc");
                } else {
                    textView3 = textView2;
                }
                textView3.setText(i > 0 ? AppUtil.m(new BigDecimal(j)) : "");
            }
        }));
        C().i(A(), new b(new vu2() { // from class: com.dayuwuxian.clean.ui.main.CleanHomeFragmentDelegateB$initEvent$7
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return dd8.a;
            }

            public final void invoke(long j) {
                TextView textView;
                textView = CleanHomeFragmentDelegateB.this.M;
                String str = null;
                if (textView == null) {
                    cr3.w("tvLargeFileDesc");
                    textView = null;
                }
                if (j <= 0) {
                    Context context = CleanHomeFragmentDelegateB.this.A().getContext();
                    if (context != null) {
                        str = context.getString(R$string.large_files_freeup);
                    }
                } else {
                    str = AppUtil.M(R$string.storage_release, AppUtil.m(new BigDecimal(j)));
                }
                textView.setText(str);
            }
        }));
    }

    @Override // com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate
    public void M(View view) {
        cr3.f(view, "root");
        View findViewById = view.findViewById(R$id.cv_clean_btn_container);
        cr3.e(findViewById, "root.findViewById(R.id.cv_clean_btn_container)");
        this.K = findViewById;
        View findViewById2 = view.findViewById(R$id.pb_storage);
        cr3.e(findViewById2, "root.findViewById(R.id.pb_storage)");
        this.t = (CircularProgressIndicator) findViewById2;
        View findViewById3 = view.findViewById(R$id.iv_storage_anim);
        cr3.e(findViewById3, "root.findViewById(R.id.iv_storage_anim)");
        this.u = (ImageView) findViewById3;
        View findViewById4 = view.findViewById(R$id.tv_progress);
        cr3.e(findViewById4, "root.findViewById(R.id.tv_progress)");
        this.v = (TextView) findViewById4;
        View findViewById5 = view.findViewById(R$id.tv_storage_detail);
        cr3.e(findViewById5, "root.findViewById(R.id.tv_storage_detail)");
        this.w = (TextView) findViewById5;
        View findViewById6 = view.findViewById(R$id.tv_clean_tip);
        cr3.e(findViewById6, "root.findViewById(R.id.tv_clean_tip)");
        this.x = (TextView) findViewById6;
        View findViewById7 = view.findViewById(R$id.tv_boost_title);
        cr3.e(findViewById7, "root.findViewById(R.id.tv_boost_title)");
        this.y = (TextView) findViewById7;
        View findViewById8 = view.findViewById(R$id.tv_boost_desc);
        cr3.e(findViewById8, "root.findViewById(R.id.tv_boost_desc)");
        this.z = (TextView) findViewById8;
        View findViewById9 = view.findViewById(R$id.tv_battery_desc);
        cr3.e(findViewById9, "root.findViewById(R.id.tv_battery_desc)");
        this.A = (TextView) findViewById9;
        View findViewById10 = view.findViewById(R$id.tv_wa_cleaner_desc);
        cr3.e(findViewById10, "root.findViewById(R.id.tv_wa_cleaner_desc)");
        this.B = (TextView) findViewById10;
        View findViewById11 = view.findViewById(R$id.tv_app_manager_desc);
        cr3.e(findViewById11, "root.findViewById(R.id.tv_app_manager_desc)");
        this.C = (TextView) findViewById11;
        View findViewById12 = view.findViewById(R$id.tv_files_manager_desc);
        cr3.e(findViewById12, "root.findViewById(R.id.tv_files_manager_desc)");
        this.D = (TextView) findViewById12;
        View findViewById13 = view.findViewById(R$id.tv_large_file_manager_desc);
        cr3.e(findViewById13, "root.findViewById(R.id.tv_large_file_manager_desc)");
        this.M = (TextView) findViewById13;
        View findViewById14 = view.findViewById(R$id.cl_clean_detail);
        cr3.e(findViewById14, "root.findViewById(R.id.cl_clean_detail)");
        this.E = findViewById14;
        View findViewById15 = view.findViewById(R$id.tv_clean_icon);
        cr3.e(findViewById15, "root.findViewById(R.id.tv_clean_icon)");
        this.F = findViewById15;
        View findViewById16 = view.findViewById(R$id.cv_boost);
        cr3.e(findViewById16, "root.findViewById(R.id.cv_boost)");
        this.G = findViewById16;
        View findViewById17 = view.findViewById(R$id.cv_battery);
        cr3.e(findViewById17, "root.findViewById(R.id.cv_battery)");
        this.H = findViewById17;
        View findViewById18 = view.findViewById(R$id.cv_wa_cleaner);
        cr3.e(findViewById18, "root.findViewById(R.id.cv_wa_cleaner)");
        this.I = findViewById18;
        View findViewById19 = view.findViewById(R$id.cv_app_manager);
        cr3.e(findViewById19, "root.findViewById(R.id.cv_app_manager)");
        this.J = findViewById19;
        View findViewById20 = view.findViewById(R$id.cv_large_file_manager);
        cr3.e(findViewById20, "root.findViewById(R.id.cv_large_file_manager)");
        this.L = findViewById20;
        View view2 = this.G;
        View view3 = null;
        if (view2 == null) {
            cr3.w("cvBoost");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: o.kq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                CleanHomeFragmentDelegateB.H0(CleanHomeFragmentDelegateB.this, view4);
            }
        });
        View view4 = this.H;
        if (view4 == null) {
            cr3.w("cvBattery");
            view4 = null;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: o.lq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                CleanHomeFragmentDelegateB.I0(CleanHomeFragmentDelegateB.this, view5);
            }
        });
        View view5 = this.I;
        if (view5 == null) {
            cr3.w("cvWaCleaner");
            view5 = null;
        }
        view5.setOnClickListener(new View.OnClickListener() { // from class: o.mq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                CleanHomeFragmentDelegateB.J0(CleanHomeFragmentDelegateB.this, view6);
            }
        });
        View view6 = this.J;
        if (view6 == null) {
            cr3.w("cvAppManager");
            view6 = null;
        }
        view6.setOnClickListener(new View.OnClickListener() { // from class: o.nq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                CleanHomeFragmentDelegateB.K0(CleanHomeFragmentDelegateB.this, view7);
            }
        });
        CircularProgressIndicator circularProgressIndicator = this.t;
        if (circularProgressIndicator == null) {
            cr3.w("pbStorageSpace");
            circularProgressIndicator = null;
        }
        circularProgressIndicator.setOnClickListener(new View.OnClickListener() { // from class: o.oq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                CleanHomeFragmentDelegateB.L0(CleanHomeFragmentDelegateB.this, view7);
            }
        });
        View view7 = this.K;
        if (view7 == null) {
            cr3.w("cleanContainer");
            view7 = null;
        }
        view7.setOnClickListener(new View.OnClickListener() { // from class: o.pq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view8) {
                CleanHomeFragmentDelegateB.M0(CleanHomeFragmentDelegateB.this, view8);
            }
        });
        View view8 = this.L;
        if (view8 == null) {
            cr3.w("cvLargeFile");
        } else {
            view3 = view8;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: o.qq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view9) {
                CleanHomeFragmentDelegateB.N0(CleanHomeFragmentDelegateB.this, view9);
            }
        });
        view.findViewById(R$id.cl_files_manager).setOnClickListener(new View.OnClickListener() { // from class: o.rq0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view9) {
                CleanHomeFragmentDelegateB.O0(CleanHomeFragmentDelegateB.this, view9);
            }
        });
        Q0();
        P0();
        S0();
        T0();
    }

    public final void P0() {
        View view = this.G;
        View view2 = null;
        if (view == null) {
            cr3.w("cvBoost");
            view = null;
        }
        OutlineProviderReceiver.a aVar = OutlineProviderReceiver.a;
        view.setOutlineProvider(aVar.a());
        View view3 = this.H;
        if (view3 == null) {
            cr3.w("cvBattery");
            view3 = null;
        }
        view3.setOutlineProvider(aVar.a());
        View view4 = this.I;
        if (view4 == null) {
            cr3.w("cvWaCleaner");
            view4 = null;
        }
        view4.setOutlineProvider(aVar.a());
        View view5 = this.L;
        if (view5 == null) {
            cr3.w("cvLargeFile");
            view5 = null;
        }
        view5.setOutlineProvider(aVar.a());
        View view6 = this.K;
        if (view6 == null) {
            cr3.w("cleanContainer");
        } else {
            view2 = view6;
        }
        view2.setOutlineProvider(aVar.a());
    }

    public final void Q0() {
        R0(a.b.a);
    }

    public final void R0(a aVar) {
        View view = null;
        if (cr3.a(aVar, a.C0199a.a)) {
            View view2 = this.E;
            if (view2 == null) {
                cr3.w("clCleanDetail");
                view2 = null;
            }
            view2.setScaleX(0.0f);
            view2.setScaleY(0.0f);
            view2.setAlpha(0.0f);
            View view3 = this.F;
            if (view3 == null) {
                cr3.w("tvCleanButton");
            } else {
                view = view3;
            }
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setAlpha(1.0f);
        } else if (cr3.a(aVar, a.b.a)) {
            View view4 = this.E;
            if (view4 == null) {
                cr3.w("clCleanDetail");
                view4 = null;
            }
            view4.setScaleX(1.0f);
            view4.setScaleY(1.0f);
            view4.setAlpha(1.0f);
            View view5 = this.F;
            if (view5 == null) {
                cr3.w("tvCleanButton");
            } else {
                view = view5;
            }
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
            view.setAlpha(0.0f);
        }
    }

    public final void S0() {
        ImageView imageView = this.u;
        if (imageView == null) {
            cr3.w("ivAnimStorageSpace");
            imageView = null;
        }
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(imageView, PropertyValuesHolder.ofFloat(View.SCALE_X, 1.0f, 0.95f), PropertyValuesHolder.ofFloat(View.SCALE_Y, 1.0f, 0.95f)).setDuration(1000L);
        duration.setRepeatCount(-1);
        duration.setRepeatMode(2);
        duration.start();
        this.P = duration;
    }

    @Override // o.q93
    public int b() {
        return R$layout.fragment_clean_home2;
    }

    @Override // com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate, o.q93
    public void onBackStackChanged() {
        super.onBackStackChanged();
    }

    @Override // com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate, o.q93
    public void onDestroy() {
        G0();
        super.onDestroy();
    }

    @Override // o.q93
    public void onPause() {
    }

    @Override // com.dayuwuxian.clean.ui.main.BaseCleanHomeFragmentDelegate, o.q93
    public void onResume() {
        super.onResume();
    }
}
