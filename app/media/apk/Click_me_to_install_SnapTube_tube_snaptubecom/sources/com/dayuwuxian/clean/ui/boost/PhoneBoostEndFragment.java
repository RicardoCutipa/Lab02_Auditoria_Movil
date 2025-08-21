package com.dayuwuxian.clean.ui.boost;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.dayuwuxian.clean.R$color;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.cleanconnect.CleanResultConnectViewModel;
import com.dayuwuxian.clean.ui.base.BaseCleanFragment;
import com.dayuwuxian.clean.ui.boost.PhoneBoostEndFragment;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.R$string;
import com.wandoujia.base.utils.RxBus;
import o.br3;
import o.f90;
import o.ir0;
import o.pc4;
import o.qr7;
import o.rs0;
import o.sd4;
import o.w3;
import o.wp0;
import o.xp0;
import o.yc4;
import o.yh;
/* loaded from: classes2.dex */
public class PhoneBoostEndFragment extends BaseCleanFragment implements View.OnClickListener {
    public LottieAnimationView n;

    /* renamed from: o  reason: collision with root package name */
    public ImageView f93o;
    public TextView p;
    public TextView q;
    public rs0 r;
    public CleanResultConnectViewModel s;
    public ViewStub t;
    public String u;
    public qr7 v;

    /* loaded from: classes2.dex */
    public class a implements sd4 {
        public a() {
        }

        @Override // o.sd4
        /* renamed from: b */
        public void a(Throwable th) {
            ProductionEnv.logException("LottieException", th);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements sd4 {

        /* loaded from: classes2.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                PhoneBoostEndFragment.this.n.x();
            }
        }

        public b() {
        }

        @Override // o.sd4
        /* renamed from: b */
        public void a(pc4 pc4Var) {
            PhoneBoostEndFragment.this.n.setComposition(pc4Var);
            PhoneBoostEndFragment.this.n.post(new a());
        }
    }

    private void w3() {
        this.v = RxBus.d().c(1181, 1182).W(yh.c()).s0(new w3() { // from class: o.ep5
            @Override // o.w3
            public final void call(Object obj) {
                PhoneBoostEndFragment.this.y3((RxBus.d) obj);
            }
        }, new f90());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x3() {
        z3();
        if (this.s.x0()) {
            A3();
            this.q.setVisibility(8);
            return;
        }
        q3();
    }

    private void z3() {
        br3.d(br3.c(), this);
    }

    public final void A3() {
        this.r.e(this.n, this.f93o, null, this.p, this.s.p0());
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void N2() {
        super.N2();
        if (this.s.y0()) {
            xp0.y0(false);
            u2(PlayerGuideAdPos.ClEANER_UPGRADE_PHONE_BOOST_RESULT);
        }
        ir0.k("clean_phone_boost_result_page_exposure", this.s.a0(), this.s.c0(), this.u, 0.0f, "boost_end");
        xp0.B0(System.currentTimeMillis());
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public int Q2() {
        return R$layout.fragment_phone_boost_end;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void Y2() {
        TextView textView = (TextView) O2(R$id.tv_fragment_scan_junk_file_clean_finish);
        this.q = textView;
        textView.setOnClickListener(this);
        this.n = (LottieAnimationView) O2(R$id.lottie_end_animation);
        this.t = (ViewStub) O2(R$id.stub_cleaner_list);
        this.f93o = (ImageView) O2(R$id.iv_boost_end);
        this.p = (TextView) O2(R$id.tv_fragment_scan_junk_temp_desc);
        this.s = new CleanResultConnectViewModel(this, PlayerGuideAdPos.ClEANER_UPGRADE_PHONE_BOOST_RESULT);
        this.r = new rs0(getContext());
        this.s.B0(this, this.t, 1, (wp0) getActivity());
        this.b.setBackgroundColor(ContextCompat.getColor(this.n.getContext(), R$color.clean_second_color));
        yc4.j(this.n.getContext(), "animation_boost_noting.lottie").d(new b()).c(new a());
        this.n.post(new Runnable() { // from class: o.dp5
            @Override // java.lang.Runnable
            public final void run() {
                PhoneBoostEndFragment.this.x3();
            }
        });
        if (getActivity() != null && getActivity().getIntent() != null) {
            this.u = getActivity().getIntent().getStringExtra("clean_from");
        }
        p3(R$string.phone_boost);
        w3();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (getActivity() != null) {
            getActivity().onBackPressed();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        CleanResultConnectViewModel cleanResultConnectViewModel = this.s;
        if (cleanResultConnectViewModel != null) {
            cleanResultConnectViewModel.R();
        }
        qr7 qr7Var = this.v;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        super.onDestroy();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.r.a();
        super.onDestroyView();
    }

    public final /* synthetic */ void y3(RxBus.d dVar) {
        if (dVar.a == 1181) {
            this.r.b(this.n, this.f93o, null, this.p, this.s.p0());
        }
    }
}
