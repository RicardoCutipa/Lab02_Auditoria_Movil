package com.snaptube.mixed_list.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.mixed_list.data.CacheControl;
import com.snaptube.mixed_list.fragment.NetworkMixedListFragment;
import com.snaptube.premium.log.NonFatalConsts;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.io.IOException;
import javax.inject.Inject;
import o.db3;
import o.fb1;
import o.k35;
import o.nf3;
import o.p34;
import o.q18;
import o.qr7;
import o.v3;
import o.vf3;
import o.vv7;
import o.w3;
import o.wc3;
import o.zf3;
/* loaded from: classes3.dex */
public class NetworkMixedListFragment extends MixedListFragment implements db3 {
    @Inject
    p34 N;
    @Inject
    wc3 O;
    @Inject
    protected k35 P;
    @Inject
    zf3 Q;
    @Inject
    vf3 R;
    public String S;
    public qr7 T;
    public String U;
    public final w3 V = new b();

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(ListPageResponse listPageResponse) {
            String str;
            long longValue;
            ListPageResponse W4 = NetworkMixedListFragment.this.W4(listPageResponse);
            if (W4 != null && W4.card != null) {
                Long l = W4.totalCount;
                if (l == null) {
                    longValue = 0;
                } else {
                    longValue = l.longValue();
                }
                long j = longValue;
                NetworkMixedListFragment networkMixedListFragment = NetworkMixedListFragment.this;
                networkMixedListFragment.Y3(W4.card, networkMixedListFragment.V4(W4), NetworkMixedListFragment.this.Y4(), this.a, j);
                NetworkMixedListFragment.this.g5(W4.nextOffset);
                NetworkMixedListFragment.this.c5();
                return;
            }
            if (W4 == null) {
                str = "page=null";
            } else {
                str = "page.card=null";
            }
            throw new RuntimeException(str);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            NetworkMixedListFragment.this.Z3(th);
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        void v(NetworkMixedListFragment networkMixedListFragment);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment
    public void I2(View view) {
        super.I2(view);
        p4(this.q);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.xe5
    public void M(boolean z, Intent intent) {
        super.M(z, intent);
        if (FragmentKt.d(this)) {
            ((c) fb1.a(requireContext())).v(this);
        }
    }

    public p34 R4() {
        return this.N;
    }

    public rx.c S4(boolean z, int i) {
        boolean z2;
        CacheControl cacheControl;
        p34 p34Var = this.N;
        String str = this.S;
        String str2 = this.U;
        int v3 = v3();
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            cacheControl = CacheControl.NORMAL;
        } else {
            cacheControl = CacheControl.NO_CACHE;
        }
        return p34Var.d(str, str2, v3, z2, cacheControl);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.yv6
    public void T0() {
        if (c3()) {
            b5();
        }
        super.T0();
    }

    public wc3 T4() {
        return this.O;
    }

    public String U4() {
        return this.U;
    }

    public boolean V4(ListPageResponse listPageResponse) {
        if (listPageResponse.nextOffset != null) {
            return true;
        }
        return false;
    }

    public ListPageResponse W4(ListPageResponse listPageResponse) {
        return listPageResponse;
    }

    public boolean Y4() {
        return TextUtils.isEmpty(this.U);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z3(Throwable th) {
        String str;
        super.Z3(th);
        if (!this.P.isConnected()) {
            return;
        }
        try {
            str = Uri.parse(this.S).getPath();
        } catch (Throwable unused) {
            str = this.S;
        }
        this.Q.g(new ReportPropertyBuilder().setEventName("AppError").setAction("list_error").setProperty("error", th.getMessage()).setProperty("error_no", String.valueOf(th instanceof IOException ? 1 : 0)).setProperty("list_url", this.S).setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, Log.getStackTraceString(th)));
        if (!NonFatalConsts.h(th)) {
            ProductionEnv.logException("HotQueryException", th);
        }
    }

    public boolean Z4() {
        qr7 qr7Var = this.T;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ void a5() {
        o4(false);
    }

    public void b5() {
        String path;
        if (TextUtils.isEmpty(this.S)) {
            path = "invalid-url";
        } else {
            path = Uri.parse(this.S).getPath();
        }
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setProperty("full_url", this.S);
        X4(reportPropertyBuilder);
        this.Q.h(path, reportPropertyBuilder);
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean c3() {
        vf3 vf3Var = this.R;
        if (vf3Var != null) {
            return vf3Var.b();
        }
        return super.c3();
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void c4(boolean z) {
        super.c4(z);
        this.U = null;
        d5(z, 0);
    }

    public void c5() {
    }

    public void d5(boolean z, int i) {
        d4();
        e5(z, i);
    }

    public void e5(boolean z, int i) {
        rx.c S4;
        if (!vv7.U(getContext()) || (S4 = S4(z, i)) == null) {
            return;
        }
        i5(S4.W(q18.a()).y(new v3() { // from class: o.h35
            @Override // o.v3
            public final void call() {
                NetworkMixedListFragment.this.a5();
            }
        }).s0(new a(i), this.V));
    }

    public NetworkMixedListFragment f5(boolean z) {
        Bundle arguments;
        if (getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = getArguments();
        }
        arguments.putBoolean("refresh", z);
        setArguments(arguments);
        return this;
    }

    public void g5(String str) {
        this.U = str;
    }

    public NetworkMixedListFragment h5(boolean z) {
        Bundle arguments;
        if (getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = getArguments();
        }
        arguments.putBoolean("refresh_on_resume", z);
        setArguments(arguments);
        return this;
    }

    public void i5(qr7 qr7Var) {
        qr7 qr7Var2 = this.T;
        if (qr7Var2 != null) {
            qr7Var2.unsubscribe();
        }
        this.T = qr7Var;
    }

    public NetworkMixedListFragment j5(String str) {
        Bundle arguments;
        if (getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = getArguments();
        }
        arguments.putString("url", str);
        setArguments(arguments);
        return this;
    }

    @Override // o.db3
    public String m() {
        return this.S;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        ((c) fb1.a(context)).v(this);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.S = arguments.getString("url");
            this.q = arguments.getBoolean("refresh", false);
            this.r = arguments.getBoolean("refresh_on_resume", false);
            this.s = arguments.getBoolean("show_list_divider", true);
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        qr7 qr7Var = this.T;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.T = null;
        }
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void onLoadMore() {
        d5(true, 1);
    }

    public void X4(nf3 nf3Var) {
    }
}
