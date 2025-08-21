package com.snaptube.premium.files;

import android.app.Activity;
import androidx.lifecycle.LiveData;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.permission.PermissionHelper;
import com.snaptube.permission.a;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.files.FilesViewModel;
import com.snaptube.premium.files.downloading.DownloadingHelper;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.reyclerbin.DeleteHelper;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.utils.RxBus;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import o.ay7;
import o.cr3;
import o.cz4;
import o.dd8;
import o.gt8;
import o.jj5;
import o.lo5;
import o.nf1;
import o.no5;
import o.ps1;
import o.pu2;
import o.qv1;
import o.tu2;
import o.vu0;
import o.vu1;
import o.vu2;
import o.w3;
import o.wu1;
import o.xz0;
import o.yh;
import rx.c;
/* loaded from: classes4.dex */
public final class FilesViewModel extends gt8 implements wu1 {
    public boolean c;
    public boolean d;
    public final cz4 g;
    public final LiveData h;
    public final cz4 i;
    public final LiveData j;
    public final cz4 k;
    public final qv1 l;
    public final DownloadTaskRepository a = new DownloadTaskRepository();
    public final xz0 b = new xz0();
    public List e = new ArrayList();
    public final Set f = new LinkedHashSet();

    /* loaded from: classes4.dex */
    public static final class a {
        public Boolean a;
        public Boolean b;
        public boolean c;

        public a() {
            this(null, null, 3, null);
        }

        public final Boolean a() {
            return this.b;
        }

        public final Boolean b() {
            return this.a;
        }

        public final boolean c() {
            return this.c;
        }

        public final boolean d() {
            Boolean bool = this.b;
            if (bool != null && !cr3.a(bool, Boolean.TRUE)) {
                return false;
            }
            return true;
        }

        public final boolean e() {
            Boolean bool = this.a;
            if (bool != null && !cr3.a(bool, Boolean.TRUE)) {
                return false;
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                return cr3.a(this.a, aVar.a) && cr3.a(this.b, aVar.b);
            }
            return false;
        }

        public final boolean f() {
            if (e() && d()) {
                return true;
            }
            return false;
        }

        public final void g(Boolean bool) {
            this.b = bool;
        }

        public final void h(Boolean bool) {
            this.a = bool;
        }

        public int hashCode() {
            Boolean bool = this.a;
            int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.b;
            return hashCode + (bool2 != null ? bool2.hashCode() : 0);
        }

        public final void i(boolean z) {
            this.c = z;
        }

        public String toString() {
            Boolean bool = this.a;
            Boolean bool2 = this.b;
            return "EmptyValue(downloadingValue=" + bool + ", downloadedValue=" + bool2 + ")";
        }

        public a(Boolean bool, Boolean bool2) {
            this.a = bool;
            this.b = bool2;
        }

        public /* synthetic */ a(Boolean bool, Boolean bool2, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends lo5.a {
        public final /* synthetic */ tu2 a;

        public b(tu2 tu2Var) {
            this.a = tu2Var;
        }

        @Override // o.lo5.a, com.snaptube.permission.PermissionHelper.a
        public void b() {
            super.b();
            this.a.invoke();
        }
    }

    public FilesViewModel() {
        cz4 cz4Var = new cz4();
        this.g = cz4Var;
        this.h = cz4Var;
        cz4 cz4Var2 = new cz4();
        this.i = cz4Var2;
        this.j = cz4Var2;
        this.k = new cz4(new a(null, null, 3, null));
        this.l = new qv1(this);
        q0();
        r0();
        p0();
    }

    public static final List j0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (List) vu2Var.invoke(obj);
    }

    public static final void k0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void l0(FilesViewModel filesViewModel, Throwable th) {
        cr3.f(filesViewModel, "this$0");
        filesViewModel.c = false;
        ProductionEnv.errorLog("FilesViewModel", th);
    }

    public final void W(Activity activity, tu2 tu2Var) {
        cr3.f(activity, "activity");
        cr3.f(tu2Var, "onGranted");
        if (!no5.g()) {
            com.snaptube.permission.a a2 = new a.C0382a().g(no5.e()).d(1).b(true).e(R.string.allow_files_access_to_save_downloaded_files).i("myfiles_download").a();
            cr3.e(a2, "Builder()\n        .setPe…OWNLOAD)\n        .build()");
            PermissionHelper.a.i(activity, a2, new b(tu2Var));
        }
    }

    public final boolean X() {
        return this.d;
    }

    public final void Z() {
        a aVar = (a) this.k.f();
        if (aVar != null) {
            aVar.i(true);
        }
    }

    public final LiveData b0() {
        return this.j;
    }

    @Override // o.wu1
    public void d(DownloadData downloadData) {
        cr3.f(downloadData, NativeAdPresenter.DOWNLOAD);
        DownloadingHelper.a.o(this.e, downloadData.f());
        this.f.add(Long.valueOf(downloadData.f()));
        this.i.p(this.f);
    }

    public final LiveData d0() {
        return this.h;
    }

    @Override // o.wu1
    public void e() {
        i0();
    }

    public final LiveData e0() {
        return this.k;
    }

    @Override // o.wu1
    public void f(List list, List list2) {
        cr3.f(list, "pathList");
        cr3.f(list2, "idList");
        DownloadingHelper.a.n(this.e, list, list2);
        this.g.m(new vu1(this.e, null, 2, null));
    }

    public final TaskInfo f0() {
        TaskInfo taskInfo;
        Iterator it2 = new ArrayList(this.e).iterator();
        while (true) {
            TaskInfo.TaskStatus taskStatus = null;
            if (!it2.hasNext()) {
                return null;
            }
            ay7 p = ((TaskCardModel) ((DownloadData) it2.next()).d()).p();
            if (p != null) {
                taskInfo = p.b();
            } else {
                taskInfo = null;
            }
            if (taskInfo != null) {
                taskStatus = taskInfo.i;
            }
            if (taskStatus == TaskInfo.TaskStatus.ERROR) {
                if (!com.phoenix.download.b.e(ps1.c(new File(taskInfo.i())), taskInfo.d - taskInfo.e)) {
                    return taskInfo;
                }
            }
        }
    }

    public final boolean g0() {
        a aVar = (a) this.k.f();
        if (aVar == null || !aVar.d()) {
            return false;
        }
        return true;
    }

    @Override // o.wu1
    public void h(DownloadData downloadData) {
        cr3.f(downloadData, NativeAdPresenter.DOWNLOAD);
        if (!DeleteHelper.a.b().contains(Long.valueOf(downloadData.f()))) {
            DownloadingHelper downloadingHelper = DownloadingHelper.a;
            if (DownloadingHelper.c(downloadingHelper, this.e, downloadData, 0, 4, null) != null) {
                downloadingHelper.r(this.e);
                this.g.m(new vu1(this.e, null, 2, null));
            }
        }
    }

    public final boolean h0() {
        a aVar = (a) this.k.f();
        if (aVar == null || !aVar.e()) {
            return false;
        }
        return true;
    }

    @Override // o.wu1
    public void i(DownloadData downloadData) {
        cr3.f(downloadData, NativeAdPresenter.DOWNLOAD);
        TaskInfo.TaskStatus taskStatus = ((TaskCardModel) downloadData.d()).p().b().i;
        if (taskStatus != TaskInfo.TaskStatus.DELETED && taskStatus != TaskInfo.TaskStatus.FINISH && !DeleteHelper.a.b().contains(Long.valueOf(downloadData.f()))) {
            DownloadingHelper downloadingHelper = DownloadingHelper.a;
            if (DownloadingHelper.c(downloadingHelper, this.e, downloadData, 0, 4, null) != null) {
                downloadingHelper.r(this.e);
                this.g.m(new vu1(this.e, null, 2, null));
                return;
            }
        }
        Pair t = DownloadingHelper.a.t(this.e, downloadData, true);
        if (t != null) {
            this.g.m(new vu1(this.e, new jj5(3, ((Number) t.getFirst()).intValue(), ((Number) t.getSecond()).intValue())));
        }
    }

    public final void i0() {
        this.d = false;
        if (this.c) {
            return;
        }
        this.c = true;
        c o2 = this.a.o();
        final FilesViewModel$loadDownloadingData$1 filesViewModel$loadDownloadingData$1 = new vu2() { // from class: com.snaptube.premium.files.FilesViewModel$loadDownloadingData$1
            @Override // o.vu2
            public final List<DownloadData> invoke(List<DownloadData> list) {
                cr3.e(list, "it");
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (DownloadingHelper.a.l(((TaskCardModel) ((DownloadData) obj).d()).p().b())) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        };
        c W = o2.S(new pu2() { // from class: o.wi2
            @Override // o.pu2
            public final Object call(Object obj) {
                List j0;
                j0 = FilesViewModel.j0(vu2.this, obj);
                return j0;
            }
        }).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.files.FilesViewModel$loadDownloadingData$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(List<DownloadData> list) {
                List list2;
                List list3;
                cz4 cz4Var;
                List list4;
                FilesViewModel.this.t0(list.isEmpty());
                list2 = FilesViewModel.this.e;
                list2.clear();
                list3 = FilesViewModel.this.e;
                cr3.e(list, "res");
                list3.addAll(list);
                cz4Var = FilesViewModel.this.g;
                list4 = FilesViewModel.this.e;
                cz4Var.m(new vu1(list4, null, 2, null));
                FilesViewModel.this.c = false;
            }
        };
        W.s0(new w3() { // from class: o.xi2
            @Override // o.w3
            public final void call(Object obj) {
                FilesViewModel.k0(vu2.this, obj);
            }
        }, new w3() { // from class: o.yi2
            @Override // o.w3
            public final void call(Object obj) {
                FilesViewModel.l0(FilesViewModel.this, (Throwable) obj);
            }
        });
    }

    public final void m0() {
        this.f.clear();
    }

    public final void n0() {
        PhoenixApplication.J().y(this.l);
    }

    @Override // o.wu1
    public void o(List list) {
        cr3.f(list, "taskIds");
        DownloadingHelper.a.n(this.e, vu0.j(), list);
        this.f.addAll(list);
        this.i.p(this.f);
    }

    public final void o0() {
        PhoenixApplication.J().x(this.l);
    }

    @Override // o.gt8
    public void onCleared() {
        this.b.b();
        n0();
        super.onCleared();
    }

    public final void p0() {
        xz0 xz0Var = this.b;
        c c = RxBus.d().c(1251);
        cr3.e(c, "getInstance()\n      .fil…NT_DOWNLOAD_BATCH_UPDATE)");
        xz0Var.a(ObservableKt.i(c, new vu2() { // from class: com.snaptube.premium.files.FilesViewModel$setupSubscriptionForBatchUpdate$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                FilesViewModel.this.d = true;
            }
        }));
    }

    public final void q0() {
        this.b.a(DownloadingHelper.a.q(this));
        o0();
    }

    public final void r0() {
        xz0 xz0Var = this.b;
        c c = RxBus.d().c(1248);
        cr3.e(c, "getInstance()\n      .fil…K_DOWNLOADED_EMPTY_STATE)");
        xz0Var.a(ObservableKt.i(c, new vu2() { // from class: com.snaptube.premium.files.FilesViewModel$setupSubscriptionForEmpty$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                FilesViewModel filesViewModel = FilesViewModel.this;
                Object obj = dVar.d;
                cr3.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
                filesViewModel.s0(((Boolean) obj).booleanValue());
            }
        }));
    }

    public final void s0(boolean z) {
        a aVar = (a) this.k.f();
        if (aVar != null) {
            if (aVar.c() || !cr3.a(aVar.a(), Boolean.valueOf(z))) {
                boolean z2 = false;
                aVar.i(false);
                Boolean b2 = aVar.b();
                if (b2 != null) {
                    z2 = b2.booleanValue();
                }
                u0(z2, z);
            }
        }
    }

    public final void t0(boolean z) {
        boolean z2;
        a aVar = (a) this.k.f();
        if (aVar != null && !cr3.a(aVar.b(), Boolean.valueOf(z))) {
            Boolean a2 = aVar.a();
            if (a2 != null) {
                z2 = a2.booleanValue();
            } else {
                z2 = false;
            }
            u0(z, z2);
        }
    }

    public final void u0(boolean z, boolean z2) {
        a aVar = (a) this.k.f();
        if (aVar != null) {
            aVar.h(Boolean.valueOf(z));
            aVar.g(Boolean.valueOf(z2));
            this.k.m(aVar);
        }
    }
}
