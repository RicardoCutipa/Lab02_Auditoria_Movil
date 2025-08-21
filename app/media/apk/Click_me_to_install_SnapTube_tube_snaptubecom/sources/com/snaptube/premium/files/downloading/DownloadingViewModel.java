package com.snaptube.premium.files.downloading;

import androidx.lifecycle.LiveData;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.files.DownloadTaskRepository;
import com.snaptube.premium.files.downloading.DownloadingViewModel;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.reyclerbin.DeleteHelper;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.utils.RxBus;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import o.ca8;
import o.cr3;
import o.cz4;
import o.dd8;
import o.fr7;
import o.ft1;
import o.gt8;
import o.io2;
import o.mg5;
import o.mo2;
import o.nn1;
import o.pu2;
import o.q18;
import o.qr7;
import o.qv1;
import o.vu2;
import o.w37;
import o.wu1;
import o.xz0;
import o.yh;
import o.zr7;
import rx.c;
import rx.subjects.PublishSubject;
/* loaded from: classes4.dex */
public final class DownloadingViewModel extends gt8 implements wu1, mg5 {
    public qr7 d;
    public final cz4 f;
    public final LiveData g;
    public final cz4 h;
    public final LiveData i;
    public final cz4 j;
    public final LiveData k;
    public final qv1 l;
    public final DownloadTaskRepository a = new DownloadTaskRepository();
    public final xz0 b = new xz0();
    public final fr7 c = new w37(PublishSubject.W0());
    public final Set e = new LinkedHashSet();

    public DownloadingViewModel() {
        cz4 cz4Var = new cz4();
        this.f = cz4Var;
        this.g = cz4Var;
        cz4 cz4Var2 = new cz4();
        this.h = cz4Var2;
        this.i = cz4Var2;
        cz4 cz4Var3 = new cz4();
        this.j = cz4Var3;
        this.k = cz4Var3;
        this.l = new qv1(this);
        b0();
        d0();
    }

    private final void Z() {
        PhoenixApplication.J().y(this.l);
    }

    private final void b0() {
        PhoenixApplication.J().x(this.l);
    }

    private final void d0() {
        this.b.a(DownloadingHelper.a.q(this));
        this.b.a(RxBus.d().c(Sdk.SDKError.Reason.AD_NO_FILL_VALUE).m0(300L, TimeUnit.MILLISECONDS).u0(this.c));
    }

    public static final Boolean f0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final List g0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (List) vu2Var.invoke(obj);
    }

    public final io2 N() {
        return mo2.I(this.a.p(), nn1.b());
    }

    public final LiveData S() {
        return this.i;
    }

    public final LiveData T() {
        return this.k;
    }

    public final LiveData V() {
        return this.g;
    }

    public final void W() {
        this.e.clear();
    }

    public final void X(long j) {
        this.e.add(Long.valueOf(j));
        this.j.p(ca8.a(this.e, Boolean.TRUE));
    }

    @Override // o.wu1
    public void d(DownloadData downloadData) {
        cr3.f(downloadData, NativeAdPresenter.DOWNLOAD);
        X(downloadData.f());
    }

    @Override // o.wu1
    public void e() {
        this.f.p(new ft1.d(true));
    }

    public final void e0() {
        zr7.a(this.d);
        fr7 fr7Var = this.c;
        final DownloadingViewModel$subscriptionRefresh$1 downloadingViewModel$subscriptionRefresh$1 = new vu2() { // from class: com.snaptube.premium.files.downloading.DownloadingViewModel$subscriptionRefresh$1
            @Override // o.vu2
            public final Boolean invoke(RxBus.d dVar) {
                return Boolean.valueOf(dVar.a == 10001);
            }
        };
        c W = fr7Var.C(new pu2() { // from class: o.uv1
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean f0;
                f0 = DownloadingViewModel.f0(vu2.this, obj);
                return f0;
            }
        }).W(q18.b);
        final DownloadingViewModel$subscriptionRefresh$2 downloadingViewModel$subscriptionRefresh$2 = new vu2() { // from class: com.snaptube.premium.files.downloading.DownloadingViewModel$subscriptionRefresh$2
            @Override // o.vu2
            public final List<DownloadData> invoke(RxBus.d dVar) {
                List A0 = TaskInfoDBUtils.A0();
                cr3.e(A0, "syncQueryDownloadingFiles()");
                return DownloadTaskRepository.a.a(A0);
            }
        };
        c W2 = W.S(new pu2() { // from class: o.vv1
            @Override // o.pu2
            public final Object call(Object obj) {
                List g0;
                g0 = DownloadingViewModel.g0(vu2.this, obj);
                return g0;
            }
        }).b0().W(yh.c());
        cr3.e(W2, "trigger\n      .filter { …dSchedulers.mainThread())");
        this.d = ObservableKt.i(W2, new vu2() { // from class: com.snaptube.premium.files.downloading.DownloadingViewModel$subscriptionRefresh$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(List<DownloadData> list) {
                cz4 cz4Var;
                qr7 qr7Var;
                cz4Var = DownloadingViewModel.this.h;
                cz4Var.p(list);
                qr7Var = DownloadingViewModel.this.d;
                zr7.a(qr7Var);
            }
        });
    }

    @Override // o.wu1
    public void f(List list, List list2) {
        cr3.f(list, "pathList");
        cr3.f(list2, "idList");
        this.f.p(new ft1.a(list, list2));
    }

    @Override // o.wu1
    public void h(DownloadData downloadData) {
        cr3.f(downloadData, NativeAdPresenter.DOWNLOAD);
        if (!DeleteHelper.a.b().contains(Long.valueOf(downloadData.f()))) {
            this.f.p(new ft1.b(downloadData));
        }
    }

    @Override // o.wu1
    public void i(DownloadData downloadData) {
        cr3.f(downloadData, NativeAdPresenter.DOWNLOAD);
        this.f.p(new ft1.c(downloadData));
    }

    @Override // o.mg5
    public void n(TaskInfo taskInfo) {
        cr3.f(taskInfo, "taskInfo");
        X(taskInfo.a);
    }

    @Override // o.wu1
    public void o(List list) {
        cr3.f(list, "taskId");
        this.e.addAll(list);
        this.j.p(ca8.a(this.e, Boolean.FALSE));
    }

    @Override // o.gt8
    public void onCleared() {
        this.b.b();
        Z();
        super.onCleared();
    }
}
