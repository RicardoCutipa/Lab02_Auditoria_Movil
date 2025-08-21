package com.snaptube.premium.files.downloading;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.premium.files.downloading.DownloadingHelper;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.d;
import o.ca8;
import o.cr3;
import o.dd8;
import o.ma8;
import o.qr7;
import o.vu0;
import o.vu2;
import o.wu1;
import o.yh;
import o.zu0;
import org.jetbrains.annotations.NotNull;
import rx.c;
/* loaded from: classes4.dex */
public final class DownloadingHelper {
    public static final DownloadingHelper a = new DownloadingHelper();
    public static final Map b = d.j(ca8.a(TaskInfo.TaskStatus.RUNNING, 0), ca8.a(TaskInfo.TaskStatus.PENDING, 1), ca8.a(TaskInfo.TaskStatus.PAUSED, 2), ca8.a(TaskInfo.TaskStatus.WARNING, 3), ca8.a(TaskInfo.TaskStatus.ERROR, 3), ca8.a(TaskInfo.TaskStatus.FINISH, 3), ca8.a(TaskInfo.TaskStatus.DELETED, 3));

    public static /* synthetic */ Integer c(DownloadingHelper downloadingHelper, List list, DownloadData downloadData, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return downloadingHelper.b(list, downloadData, i);
    }

    public static final int s(DownloadData downloadData, DownloadData downloadData2) {
        int i;
        Map map = b;
        Integer num = (Integer) map.get(((TaskCardModel) downloadData.d()).p().b().i);
        int i2 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        Integer num2 = (Integer) map.get(((TaskCardModel) downloadData2.d()).p().b().i);
        if (num2 != null) {
            i2 = num2.intValue();
        }
        if (i == i2) {
            return cr3.i(downloadData.f(), downloadData2.f());
        }
        return i - i2;
    }

    public final Integer b(List list, DownloadData downloadData, int i) {
        int i2;
        int i3;
        cr3.f(list, "dataList");
        cr3.f(downloadData, "downloadData");
        TaskInfo.TaskStatus taskStatus = ((TaskCardModel) downloadData.d()).p().b().i;
        cr3.e(taskStatus, "status");
        if (!e(taskStatus) || d(list, downloadData)) {
            return null;
        }
        if (taskStatus == TaskInfo.TaskStatus.RUNNING) {
            if (i < 0) {
                list.add(downloadData);
            } else {
                list.add(i, downloadData);
            }
        } else {
            i = list.size();
            Integer num = (Integer) b.get(taskStatus);
            if (num != null) {
                i2 = num.intValue();
            } else {
                i2 = Integer.MAX_VALUE;
            }
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    vu0.s();
                }
                Integer num2 = (Integer) b.get(((TaskCardModel) ((DownloadData) obj).d()).p().b().i);
                if (num2 != null) {
                    i3 = num2.intValue();
                } else {
                    i3 = 3;
                }
                if (i2 <= i3) {
                    i = i4;
                }
                i4 = i5;
            }
            list.add(i, downloadData);
        }
        return Integer.valueOf(i);
    }

    public final boolean d(List list, DownloadData downloadData) {
        Object obj;
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((DownloadData) obj).f() == downloadData.f()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final boolean e(TaskInfo.TaskStatus taskStatus) {
        if (taskStatus != TaskInfo.TaskStatus.DELETED) {
            return true;
        }
        return false;
    }

    public final List f(List list) {
        cr3.f(list, "downloadDataList");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            arrayList.add(i, ca8.a(Long.valueOf(((DownloadData) obj).f()), Integer.valueOf(i)));
            i = i2;
        }
        return arrayList;
    }

    public final List g(List list) {
        cr3.f(list, "dataList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (a.l(((TaskCardModel) ((DownloadData) obj).d()).p().b())) {
                arrayList.add(obj);
            }
        }
        List M0 = CollectionsKt___CollectionsKt.M0(arrayList);
        r(M0);
        return M0;
    }

    public final int h(List list, long j) {
        cr3.f(list, "dataList");
        Iterator it2 = list.iterator();
        int i = 0;
        while (it2.hasNext()) {
            if (((DownloadData) it2.next()).f() != j) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public final Map i() {
        return b;
    }

    public final boolean j(List list) {
        Object obj;
        cr3.f(list, "dataList");
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                DownloadingHelper downloadingHelper = a;
                TaskInfo.TaskStatus taskStatus = ((TaskCardModel) ((DownloadData) obj).d()).p().b().i;
                cr3.e(taskStatus, "it.data.taskModel.taskInfo.status");
                if (!downloadingHelper.m(taskStatus)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final boolean k(TaskInfo.TaskStatus taskStatus) {
        if (taskStatus != null && taskStatus != TaskInfo.TaskStatus.DELETED && taskStatus != TaskInfo.TaskStatus.FINISH) {
            return true;
        }
        return false;
    }

    public final boolean l(TaskInfo taskInfo) {
        TaskInfo.TaskStatus taskStatus;
        if (taskInfo != null) {
            taskStatus = taskInfo.i;
        } else {
            taskStatus = null;
        }
        if (taskStatus == null || !k(taskStatus) || !taskInfo.x) {
            return false;
        }
        return true;
    }

    public final boolean m(TaskInfo.TaskStatus taskStatus) {
        if (taskStatus != TaskInfo.TaskStatus.RUNNING && taskStatus != TaskInfo.TaskStatus.PENDING && taskStatus != TaskInfo.TaskStatus.DELETED && taskStatus != TaskInfo.TaskStatus.FINISH) {
            return false;
        }
        return true;
    }

    public final void n(List list, List list2, List list3) {
        cr3.f(list, "dataList");
        cr3.f(list2, "pathList");
        cr3.f(list3, "idList");
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            a.p(list, (String) it2.next());
        }
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            a.o(list, ((Number) it3.next()).longValue());
        }
    }

    public final boolean o(List list, long j) {
        Object obj;
        cr3.f(list, "dataList");
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((DownloadData) obj).f() == j) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return ma8.a(list).remove((DownloadData) obj);
    }

    public final boolean p(List list, String str) {
        Object obj;
        cr3.f(list, "dataList");
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((DownloadData) obj).c(str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return ma8.a(list).remove((DownloadData) obj);
    }

    public final qr7 q(final wu1 wu1Var) {
        cr3.f(wu1Var, "handler");
        c W = RxBus.d().c(1137, 1125, 1257, 2).W(yh.c());
        cr3.e(W, "getInstance().filter(\n  …dSchedulers.mainThread())");
        return ObservableKt.i(W, new vu2() { // from class: com.snaptube.premium.files.downloading.DownloadingHelper$setupSubscription$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull RxBus.d dVar) {
                cr3.f(dVar, NotificationCompat.CATEGORY_EVENT);
                int i = dVar.a;
                if (i != 2 && i != 1125) {
                    if (i == 1137) {
                        Object obj = dVar.d;
                        cr3.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        Object obj2 = dVar.e;
                        cr3.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Long>");
                        wu1.this.f((List) obj, (List) obj2);
                        return;
                    } else if (i != 1257) {
                        return;
                    }
                }
                wu1.this.e();
            }
        });
    }

    public final void r(List list) {
        cr3.f(list, "dataList");
        zu0.w(list, new Comparator() { // from class: o.zu1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int s;
                s = DownloadingHelper.s((DownloadData) obj, (DownloadData) obj2);
                return s;
            }
        });
    }

    public final Pair t(List list, DownloadData downloadData, boolean z) {
        int i;
        cr3.f(list, "dataList");
        cr3.f(downloadData, "downloadData");
        Iterator it2 = list.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = -1;
            if (it2.hasNext()) {
                if (((DownloadData) it2.next()).f() == downloadData.f()) {
                    break;
                }
                i3++;
            } else {
                i3 = -1;
                break;
            }
        }
        if (i3 < 0 || i3 >= list.size()) {
            return null;
        }
        DownloadData downloadData2 = (DownloadData) list.get(i3);
        if (((TaskCardModel) downloadData2.d()).p().b().i == ((TaskCardModel) downloadData.d()).p().b().i && TextUtils.equals(((TaskCardModel) downloadData2.d()).p().b().k, ((TaskCardModel) downloadData.d()).p().b().k)) {
            return null;
        }
        downloadData2.l(downloadData.d());
        if (z && list.size() > 1) {
            r(list);
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                } else if (((DownloadData) it3.next()).f() == downloadData.f()) {
                    i = i2;
                    break;
                } else {
                    i2++;
                }
            }
            return ca8.a(Integer.valueOf(i3), Integer.valueOf(i));
        }
        return ca8.a(Integer.valueOf(i3), Integer.valueOf(i3));
    }
}
