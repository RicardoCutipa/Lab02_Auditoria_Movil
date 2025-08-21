package com.snaptube.premium.files;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.player_guide.apkFileManager.ApkManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.files.DownloadTaskRepository;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.reyclerbin.DeleteHelper;
import com.snaptube.premium.reyclerbin.MediaBakProvider;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.download.storage.DownloadRootDirStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.ap7;
import o.bn5;
import o.cr3;
import o.dd8;
import o.io2;
import o.jv2;
import o.l31;
import o.l74;
import o.lk4;
import o.ma8;
import o.mo2;
import o.mx7;
import o.nf1;
import o.pm4;
import o.pu2;
import o.qu2;
import o.tm6;
import o.tu2;
import o.ud1;
import o.vc5;
import o.vu2;
import o.wq7;
import o.wu0;
import o.wx7;
import o.yp1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.c;
/* loaded from: classes4.dex */
public final class DownloadTaskRepository {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final List a(List list) {
            cr3.f(list, "taskInfoList");
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                TaskInfo taskInfo = (TaskInfo) it2.next();
                if (!DeleteHelper.a.b().contains(Long.valueOf(taskInfo.a)) && !taskInfo.o0) {
                    arrayList.add(new DownloadData(1, mx7.a(taskInfo)));
                }
            }
            return arrayList;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void k(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void l(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final List r(jv2 jv2Var, Object obj, Object obj2) {
        cr3.f(jv2Var, "$tmp0");
        return (List) jv2Var.invoke(obj, obj2);
    }

    public static /* synthetic */ c u(DownloadTaskRepository downloadTaskRepository, ud1 ud1Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return downloadTaskRepository.t(ud1Var, z);
    }

    public static final List v(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (List) vu2Var.invoke(obj);
    }

    public final void i(List list, List list2) {
        cr3.f(list, "infoList");
        cr3.f(list2, "mediaBakList");
        if (list2.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            LocalVideoAlbumInfo localVideoAlbumInfo = (LocalVideoAlbumInfo) it2.next();
            if (!TextUtils.isEmpty(localVideoAlbumInfo.getFilePath())) {
                String filePath = localVideoAlbumInfo.getFilePath();
                cr3.e(filePath, "info.filePath");
                hashSet.add(filePath);
            }
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            lk4 lk4Var = (lk4) it3.next();
            if (!hashSet.contains(lk4Var.g())) {
                linkedList.add(lk4Var.k());
            } else {
                linkedList2.add(lk4Var);
            }
        }
        list.addAll(linkedList);
        if (!linkedList2.isEmpty()) {
            MediaBakProvider.b(linkedList2);
        }
    }

    public final void j(Context context, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String filePath = ((LocalVideoAlbumInfo) it2.next()).getFilePath();
            if (!new File(filePath).exists()) {
                ProductionEnv.d("DownloadTaskRepository", "deleteUnExistsFiles filePath = " + filePath);
                it2.remove();
                if (!ap7.n().r(filePath)) {
                    cr3.e(filePath, "filePath");
                    arrayList.add(filePath);
                }
            } else {
                bn5.c().a(context, filePath);
            }
        }
        vc5 b = vc5.m(arrayList).b(50);
        final DownloadTaskRepository$deleteUnExistsFiles$1 downloadTaskRepository$deleteUnExistsFiles$1 = new vu2() { // from class: com.snaptube.premium.files.DownloadTaskRepository$deleteUnExistsFiles$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable List<String> list2) {
                pm4.o(list2, false);
            }
        };
        l31 l31Var = new l31() { // from class: o.ys1
            @Override // o.l31
            public final void accept(Object obj) {
                DownloadTaskRepository.k(vu2.this, obj);
            }
        };
        final DownloadTaskRepository$deleteUnExistsFiles$2 downloadTaskRepository$deleteUnExistsFiles$2 = new vu2() { // from class: com.snaptube.premium.files.DownloadTaskRepository$deleteUnExistsFiles$2
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                ProductionEnv.errorLog("DownloadTaskRepository", th);
            }
        };
        b.x(l31Var, new l31() { // from class: o.zs1
            @Override // o.l31
            public final void accept(Object obj) {
                DownloadTaskRepository.l(vu2.this, obj);
            }
        });
    }

    public final boolean m(String str) {
        if (!DownloadRootDirStore.a.p(str) && !wq7.M(str, ApkManager.b.a().o(), false, 2, null)) {
            return false;
        }
        return true;
    }

    public final c n(final long j) {
        return tm6.g(null, new tu2() { // from class: com.snaptube.premium.files.DownloadTaskRepository$getDownloadDataTaskById$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final DownloadData invoke() {
                DownloadData w;
                TaskInfo M0 = TaskInfoDBUtils.M0(j);
                if (M0 != null) {
                    DownloadTaskRepository downloadTaskRepository = this;
                    LocalVideoAlbumInfo S = M0.S();
                    cr3.e(S, "taskInfo.toAlbumInfo()");
                    w = downloadTaskRepository.w(S);
                    return w;
                }
                return null;
            }
        }, 1, null);
    }

    public final c o() {
        return tm6.g(null, new tu2() { // from class: com.snaptube.premium.files.DownloadTaskRepository$getDownloadingInfoList$1
            @Override // o.tu2
            @NotNull
            public final List<DownloadData> invoke() {
                List A0 = TaskInfoDBUtils.A0();
                cr3.e(A0, "syncQueryDownloadingFiles()");
                Collections.sort(A0, l74.e);
                return DownloadTaskRepository.a.a(A0);
            }
        }, 1, null);
    }

    public final io2 p() {
        return mo2.E(new DownloadTaskRepository$getDownloadingTasksFlow$1(null));
    }

    public final c q() {
        c g = tm6.g(null, new tu2() { // from class: com.snaptube.premium.files.DownloadTaskRepository$loadAllDownloadedInfoList$1
            @Override // o.tu2
            @NotNull
            public final List<LocalVideoAlbumInfo> invoke() {
                return wx7.f(TaskInfoDBUtils.y0(null));
            }
        }, 1, null);
        c g2 = tm6.g(null, new tu2() { // from class: com.snaptube.premium.files.DownloadTaskRepository$loadAllDownloadedInfoList$2
            @Override // o.tu2
            @NotNull
            public final List<lk4> invoke() {
                return MediaBakProvider.c();
            }
        }, 1, null);
        final jv2 jv2Var = new jv2() { // from class: com.snaptube.premium.files.DownloadTaskRepository$loadAllDownloadedInfoList$3
            {
                super(2);
            }

            @Override // o.jv2
            public final List<DownloadData> invoke(List<LocalVideoAlbumInfo> list, List<lk4> list2) {
                DownloadData w;
                boolean m;
                DownloadTaskRepository downloadTaskRepository = DownloadTaskRepository.this;
                Context y = PhoenixApplication.y();
                cr3.e(list, "t1");
                downloadTaskRepository.j(y, list);
                DownloadTaskRepository downloadTaskRepository2 = DownloadTaskRepository.this;
                cr3.e(list2, "t2");
                downloadTaskRepository2.i(list, list2);
                DownloadTaskRepository downloadTaskRepository3 = DownloadTaskRepository.this;
                ArrayList<LocalVideoAlbumInfo> arrayList = new ArrayList();
                for (Object obj : list) {
                    String filePath = ((LocalVideoAlbumInfo) obj).getFilePath();
                    cr3.e(filePath, "it.filePath");
                    m = downloadTaskRepository3.m(filePath);
                    if (m) {
                        arrayList.add(obj);
                    }
                }
                List A0 = TaskInfoDBUtils.A0();
                cr3.e(A0, "syncQueryDownloadingFiles()");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : A0) {
                    if (((TaskInfo) obj2).o0) {
                        arrayList2.add(obj2);
                    }
                }
                List c = ma8.c(arrayList);
                List f = wx7.f(arrayList2);
                cr3.e(f, "toAlbumInfoList(localCovertList)");
                c.addAll(f);
                DownloadTaskRepository downloadTaskRepository4 = DownloadTaskRepository.this;
                ArrayList arrayList3 = new ArrayList(wu0.t(arrayList, 10));
                for (LocalVideoAlbumInfo localVideoAlbumInfo : arrayList) {
                    cr3.e(localVideoAlbumInfo, "it");
                    w = downloadTaskRepository4.w(localVideoAlbumInfo);
                    arrayList3.add(w);
                }
                return arrayList3;
            }
        };
        c S0 = c.S0(g, g2, new qu2() { // from class: o.at1
            @Override // o.qu2
            public final Object a(Object obj, Object obj2) {
                List r;
                r = DownloadTaskRepository.r(jv2.this, obj, obj2);
                return r;
            }
        });
        cr3.e(S0, "fun loadAllDownloadedInf…dedInfo(it)\n      }\n    }");
        return S0;
    }

    public final c s() {
        return tm6.g(null, new tu2() { // from class: com.snaptube.premium.files.DownloadTaskRepository$loadBakDownloadedInfoList$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final List<DownloadData> invoke() {
                DownloadData w;
                List<lk4> c = MediaBakProvider.c();
                DownloadTaskRepository downloadTaskRepository = DownloadTaskRepository.this;
                ArrayList arrayList = new ArrayList(wu0.t(c, 10));
                for (lk4 lk4Var : c) {
                    w = downloadTaskRepository.w(lk4Var.k());
                    arrayList.add(w);
                }
                return arrayList;
            }
        }, 1, null);
    }

    public final c t(final ud1 ud1Var, final boolean z) {
        c g = tm6.g(null, new tu2() { // from class: com.snaptube.premium.files.DownloadTaskRepository$loadDownloadedInfoList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final List<LocalVideoAlbumInfo> invoke() {
                boolean m;
                List y0 = TaskInfoDBUtils.y0(ud1.this);
                ud1 ud1Var2 = ud1.this;
                if (ud1Var2 != null) {
                    int size = y0.size();
                    ud1 ud1Var3 = ud1.this;
                    ud1Var2.d(size >= (ud1Var3 != null ? ud1Var3.a() : 0));
                }
                ud1 ud1Var4 = ud1.this;
                if (ud1Var4 != null) {
                    ud1Var4.e(ud1Var4.c() + ud1.this.a());
                }
                List f = wx7.f(y0);
                cr3.e(f, "toAlbumInfoList(taskInfoList)");
                DownloadTaskRepository downloadTaskRepository = this;
                ArrayList arrayList = new ArrayList();
                for (Object obj : f) {
                    String filePath = ((LocalVideoAlbumInfo) obj).getFilePath();
                    cr3.e(filePath, "it.filePath");
                    m = downloadTaskRepository.m(filePath);
                    if (m) {
                        arrayList.add(obj);
                    }
                }
                List<LocalVideoAlbumInfo> M0 = CollectionsKt___CollectionsKt.M0(arrayList);
                this.j(PhoenixApplication.y(), M0);
                if (z) {
                    List A0 = TaskInfoDBUtils.A0();
                    cr3.e(A0, "syncQueryDownloadingFiles()");
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : A0) {
                        if (((TaskInfo) obj2).o0) {
                            arrayList2.add(obj2);
                        }
                    }
                    List f2 = wx7.f(arrayList2);
                    cr3.e(f2, "toAlbumInfoList(localCovertList)");
                    M0.addAll(f2);
                }
                return M0;
            }
        }, 1, null);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.files.DownloadTaskRepository$loadDownloadedInfoList$2
            {
                super(1);
            }

            @Override // o.vu2
            public final List<DownloadData> invoke(List<? extends LocalVideoAlbumInfo> list) {
                List<DownloadData> x;
                DownloadTaskRepository downloadTaskRepository = DownloadTaskRepository.this;
                cr3.e(list, "localAlbumList");
                x = downloadTaskRepository.x(list);
                return x;
            }
        };
        c S = g.S(new pu2() { // from class: o.xs1
            @Override // o.pu2
            public final Object call(Object obj) {
                List v;
                v = DownloadTaskRepository.v(vu2.this, obj);
                return v;
            }
        });
        cr3.e(S, "fun loadDownloadedInfoLi…nfoList(localAlbumList) }");
        return S;
    }

    public final DownloadData w(LocalVideoAlbumInfo localVideoAlbumInfo) {
        return yp1.a.f(localVideoAlbumInfo);
    }

    public final List x(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            LocalVideoAlbumInfo localVideoAlbumInfo = (LocalVideoAlbumInfo) it2.next();
            localVideoAlbumInfo.initSubtitle();
            arrayList.add(w(localVideoAlbumInfo));
        }
        return arrayList;
    }
}
