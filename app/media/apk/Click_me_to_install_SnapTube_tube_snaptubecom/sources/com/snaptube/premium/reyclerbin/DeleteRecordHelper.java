package com.snaptube.premium.reyclerbin;

import android.text.TextUtils;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.MediaScanUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import o.cr3;
import o.dd8;
import o.ek1;
import o.ep4;
import o.fb1;
import o.hk1;
import o.no5;
import o.pm4;
import o.tm6;
import o.tn4;
import o.tu2;
import o.wu0;
/* loaded from: classes4.dex */
public final class DeleteRecordHelper {
    public static final DeleteRecordHelper a = new DeleteRecordHelper();
    public static tn4 b;
    public static final Set c;

    /* loaded from: classes4.dex */
    public static final class a implements tn4 {
        @Override // o.tn4
        public void a(List list) {
            cr3.f(list, "mediaFiles");
            DeleteRecordHelper.a.m(list);
        }

        @Override // o.tn4
        public void b(List list) {
            cr3.f(list, "tasks");
            DeleteRecordHelper.a.n(list);
        }
    }

    static {
        Set synchronizedSet = Collections.synchronizedSet(new HashSet());
        cr3.e(synchronizedSet, "synchronizedSet(hashSetOf())");
        c = synchronizedSet;
    }

    public static final boolean h(TaskInfo taskInfo) {
        cr3.f(taskInfo, "taskInfo");
        String str = taskInfo.k;
        if (str != null && str.length() > 0 && !TextUtils.equals(taskInfo.p, "extract_audio") && taskInfo.i == TaskInfo.TaskStatus.FINISH && taskInfo.B.ordinal() <= TaskInfo.ContentType.APK.ordinal() && no5.c()) {
            return true;
        }
        return false;
    }

    public final ek1 f(IMediaFile iMediaFile) {
        long currentTimeMillis = System.currentTimeMillis();
        String M = iMediaFile.M();
        long v0 = iMediaFile.v0();
        long duration = iMediaFile.getDuration();
        String z = iMediaFile.z();
        String P = iMediaFile.P();
        String y0 = iMediaFile.y0();
        if (y0 == null) {
            y0 = "";
        }
        String str = y0;
        int i = i(iMediaFile.getMediaType());
        boolean t0 = iMediaFile.t0();
        cr3.e(M, "displayName");
        return new ek1(0L, currentTimeMillis, "", M, v0, duration, P, z, str, i, t0 ? 1 : 0, null);
    }

    public final ek1 g(TaskInfo taskInfo) {
        String str;
        String str2;
        String str3;
        com.snaptube.taskManager.datasets.a aVar = null;
        if (!h(taskInfo) || !c.add(Long.valueOf(taskInfo.a))) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String str4 = taskInfo.k;
        String n = taskInfo.n();
        if (n == null) {
            str = "";
        } else {
            str = n;
        }
        long j = taskInfo.d;
        long j2 = taskInfo.s;
        String i = taskInfo.i();
        String str5 = taskInfo.l;
        if (taskInfo instanceof com.snaptube.taskManager.datasets.a) {
            aVar = (com.snaptube.taskManager.datasets.a) taskInfo;
        }
        if (aVar == null || (str2 = aVar.r0) == null) {
            str2 = taskInfo.p;
        }
        if (str2 == null) {
            str3 = "";
        } else {
            str3 = str2;
        }
        int ordinal = taskInfo.B.ordinal();
        boolean z = taskInfo.G;
        cr3.e(str4, "title");
        return new ek1(0L, currentTimeMillis, str, str4, j, j2, str5, i, str3, ordinal, z ? 1 : 0, null, 2048, null);
    }

    public final int i(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return ep4.a.a();
                }
                return ep4.a.d();
            }
            return ep4.a.b();
        }
        return ep4.a.c();
    }

    public final void j(List list) {
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((TaskInfo) it2.next()).i());
        }
        MediaScanUtil.f(GlobalConfig.getAppContext(), (String[]) arrayList.toArray(new String[0]));
    }

    public final hk1 k() {
        hk1 Q = ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).Q();
        cr3.e(Q, "get<AppComponent>(Phoeni….deleteRecordDataSource()");
        return Q;
    }

    public final void l() {
        a aVar = new a();
        b = aVar;
        pm4.n(aVar);
    }

    public final void m(final List list) {
        tm6.d(null, new tu2() { // from class: com.snaptube.premium.reyclerbin.DeleteRecordHelper$saveMediaFile2Record$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m180invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m180invoke() {
                hk1 k;
                ek1 f;
                List<IMediaFile> list2 = list;
                ArrayList arrayList = new ArrayList();
                for (IMediaFile iMediaFile : list2) {
                    f = DeleteRecordHelper.a.f(iMediaFile);
                    if (f != null) {
                        arrayList.add(f);
                    }
                }
                k = DeleteRecordHelper.a.k();
                k.a(arrayList);
            }
        }, 1, null);
    }

    public final void n(final List list) {
        cr3.f(list, "tasks");
        tm6.d(null, new tu2() { // from class: com.snaptube.premium.reyclerbin.DeleteRecordHelper$saveRecord$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m181invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m181invoke() {
                hk1 k;
                ek1 g;
                DeleteRecordHelper.a.j(list);
                List<TaskInfo> list2 = list;
                ArrayList arrayList = new ArrayList();
                for (TaskInfo taskInfo : list2) {
                    g = DeleteRecordHelper.a.g(taskInfo);
                    if (g != null) {
                        arrayList.add(g);
                    }
                }
                if (!arrayList.isEmpty()) {
                    k = DeleteRecordHelper.a.k();
                    k.a(arrayList);
                }
            }
        }, 1, null);
    }
}
