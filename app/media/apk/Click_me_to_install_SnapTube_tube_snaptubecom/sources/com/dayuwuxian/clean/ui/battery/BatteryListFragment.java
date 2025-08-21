package com.dayuwuxian.clean.ui.battery;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.R$layout;
import com.dayuwuxian.clean.bean.BatteryAppBean;
import com.dayuwuxian.clean.ui.battery.BatteryListFragment;
import com.dayuwuxian.clean.util.AppUtil;
import com.dayuwuxian.clean.util.BatteryUtil;
import com.snaptube.ads.base.CoroutineKt;
import com.snaptube.ktx.fragment.FragmentKt;
import com.wandoujia.base.R$string;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import o.do7;
import o.e51;
import o.ev8;
import o.ir0;
import o.jk1;
import o.nn1;
import o.qr7;
import o.r48;
import o.r92;
import o.u80;
import o.v80;
import o.xp0;
/* loaded from: classes2.dex */
public class BatteryListFragment extends BaseBatteryFragment implements View.OnClickListener {
    public qr7 A;
    public String B;
    public u80 C;
    public final r48 D = new r48(xp0.v());
    public TextView q;
    public TextView r;
    public ImageView s;
    public ProgressBar t;
    public TextView u;
    public TextView v;
    public ImageView w;
    public LinearLayout x;
    public ProgressBar y;
    public v80 z;

    /* loaded from: classes2.dex */
    public class a extends e51 {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        public static /* synthetic */ int f(BatteryAppBean batteryAppBean, BatteryAppBean batteryAppBean2) {
            return AppUtil.K(batteryAppBean.getTitle()).compareTo(AppUtil.K(batteryAppBean2.getTitle()));
        }

        @Override // o.e51
        public void c(Throwable th) {
        }

        @Override // o.e51
        /* renamed from: g */
        public void b(List list) {
            int i;
            int i2;
            if (!FragmentKt.d(BatteryListFragment.this)) {
                return;
            }
            if (list != null) {
                this.a.addAll(list);
            }
            Collections.sort(this.a, new Comparator() { // from class: o.y80
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int f;
                    f = BatteryListFragment.a.f((BatteryAppBean) obj, (BatteryAppBean) obj2);
                    return f;
                }
            });
            TextView textView = BatteryListFragment.this.r;
            if (this.a.size() == 0) {
                i = 8;
            } else {
                i = 0;
            }
            textView.setVisibility(i);
            ImageView imageView = BatteryListFragment.this.s;
            if (this.a.size() == 0) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            imageView.setVisibility(i2);
            BatteryListFragment.this.z.addData((Collection) this.a);
            BatteryListFragment.this.y.setVisibility(8);
            BatteryListFragment.this.O3();
            ir0.h(BatteryListFragment.this.B, BatteryListFragment.this.C.b(), 0);
            xp0.A0(System.currentTimeMillis());
        }

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.INSTANCE;
        }
    }

    public static Fragment K3(String str) {
        BatteryListFragment batteryListFragment = new BatteryListFragment();
        batteryListFragment.M3(str);
        return batteryListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O3() {
        boolean z;
        int i;
        List n = this.z.n();
        LinearLayout linearLayout = this.x;
        if (n.size() != 0) {
            z = true;
        } else {
            z = false;
        }
        ev8.f(linearLayout, z);
        String m = r92.m(n.size());
        this.q.setText(AppUtil.M(R$string.battery_freeze_apps, m));
        this.r.setText(AppUtil.M(R$string.battery_draining_apps, m));
        ImageView imageView = this.s;
        if (n.size() == 0) {
            i = R$drawable.ic_uncheck;
        } else if (n.size() == this.z.getData().size()) {
            i = com.snaptube.premium.base.ui.R$drawable.ic_check;
        } else {
            i = R$drawable.ic_part_selected;
        }
        imageView.setImageResource(i);
    }

    public final /* synthetic */ void I3() {
        BatteryUtil.i(new a(new ArrayList()));
    }

    public final /* synthetic */ void J3(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ((BatteryAppBean) this.z.getData().get(i)).setCheck(!((BatteryAppBean) this.z.getData().get(i)).isCheck());
        baseQuickAdapter.notifyItemChanged(i);
        O3();
    }

    public final void L3() {
        I2(BatteryLoadingFragment.W3(this.z.n(), this.B), false);
        this.D.c("key_battery_freeze_count_today");
    }

    public void M3(String str) {
        this.B = str;
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void N2() {
        super.N2();
        CoroutineKt.b(new Runnable() { // from class: o.w80
            @Override // java.lang.Runnable
            public final void run() {
                BatteryListFragment.this.I3();
            }
        }, nn1.c());
    }

    public final void N3(u80 u80Var) {
        int i;
        int i2;
        int i3;
        this.C = u80Var;
        int b = (int) (((u80Var.b() * 1.0f) / u80Var.c()) * 100.0f);
        this.t.setProgress(b);
        this.u.setText(r92.m(b));
        if (b <= 20) {
            ProgressBar progressBar = this.t;
            progressBar.setProgressDrawable(ContextCompat.getDrawable(progressBar.getContext(), R$drawable.progress_battery_low));
            TextView textView = this.v;
            if (u80Var.f()) {
                i3 = R$string.battery_hint_charging;
            } else {
                i3 = R$string.battery_hint_low;
            }
            textView.setText(i3);
        } else if (b < 50) {
            ProgressBar progressBar2 = this.t;
            progressBar2.setProgressDrawable(ContextCompat.getDrawable(progressBar2.getContext(), R$drawable.progress_battery_middle));
            TextView textView2 = this.v;
            int i4 = R$string.battery_hint_normal;
            textView2.setText(i4);
            TextView textView3 = this.v;
            if (u80Var.f()) {
                i4 = R$string.battery_hint_charging;
            }
            textView3.setText(i4);
        } else {
            ProgressBar progressBar3 = this.t;
            progressBar3.setProgressDrawable(ContextCompat.getDrawable(progressBar3.getContext(), R$drawable.progress_battery_high));
            TextView textView4 = this.v;
            if (u80Var.f()) {
                i = R$string.battery_hint_charging;
            } else {
                i = R$string.battery_hint_normal;
            }
            textView4.setText(i);
        }
        ImageView imageView = this.w;
        int i5 = 0;
        if (u80Var.f()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        if (u80Var.f()) {
            this.v.setText(R$string.battery_hint_charging);
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) this.u.getLayoutParams();
        if (u80Var.f()) {
            i5 = jk1.b(this.u.getContext(), 8);
        }
        ((ViewGroup.MarginLayoutParams) bVar).leftMargin = i5;
        this.u.requestLayout();
    }

    @Override // com.dayuwuxian.clean.ui.battery.BaseBatteryFragment, com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public int Q2() {
        return R$layout.fragment_battery_list;
    }

    @Override // com.dayuwuxian.clean.ui.battery.BaseBatteryFragment, com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public void Y2() {
        RecyclerView recyclerView = (RecyclerView) O2(R$id.rcv_fragment_battery_list_display);
        this.r = (TextView) O2(R$id.tv_fragment_battery_list_selected_number);
        this.s = (ImageView) O2(R$id.iv_fragment_battery_list_check);
        O2(R$id.ll_fragment_battery_list_container).setOnClickListener(this);
        int i = R$id.ll_freeze;
        O2(i).setOnClickListener(this);
        this.q = (TextView) O2(R$id.tv_fragment_battery_list_freeze);
        this.t = (ProgressBar) O2(R$id.pb_fragment_battery_list_progress);
        this.u = (TextView) O2(R$id.tv_fragment_battery_list_percent);
        this.v = (TextView) O2(R$id.tv_fragment_battery_list_subtitle);
        this.z = new v80(R$layout.item_fragment_battery_list);
        this.w = (ImageView) O2(R$id.iv_fragment_battery_list_charging);
        this.x = (LinearLayout) O2(i);
        this.y = (ProgressBar) O2(R$id.pg_loading);
        this.z.setOnItemClickListener(new OnItemClickListener() { // from class: o.x80
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                BatteryListFragment.this.J3(baseQuickAdapter, view, i2);
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(this.z);
        N3(BatteryUtil.k(getActivity()));
        p3(R$string.battery_saver);
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean d3() {
        return !do7.c(getActivity());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z;
        int id = view.getId();
        if (id == R$id.ll_freeze) {
            L3();
        } else if (id == R$id.ll_fragment_battery_list_container) {
            v80 v80Var = this.z;
            if (v80Var.n().size() != this.z.getData().size()) {
                z = true;
            } else {
                z = false;
            }
            v80Var.o(z);
            O3();
        }
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        qr7 qr7Var = this.A;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.A = null;
        }
        BatteryUtil.u();
        super.onDestroy();
    }

    @Override // com.dayuwuxian.clean.ui.base.BaseCleanFragment
    public boolean s3() {
        return false;
    }

    @Override // com.dayuwuxian.clean.ui.battery.BaseBatteryFragment
    public void w3(u80 u80Var) {
        N3(u80Var);
    }
}
