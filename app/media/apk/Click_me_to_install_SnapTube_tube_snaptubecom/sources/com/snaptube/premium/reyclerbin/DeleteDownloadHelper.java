package com.snaptube.premium.reyclerbin;

import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.material.snackbar.Snackbar;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.reyclerbin.DeleteDownloadHelper;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.dd8;
import o.dr1;
import o.gx7;
import o.no5;
import o.pm4;
import o.q48;
import o.tm6;
import o.tu2;
import o.ve7;
import o.w3;
/* loaded from: classes4.dex */
public final class DeleteDownloadHelper {
    public final Context a;
    public final List b;
    public final List c;
    public List d;
    public List e;
    public boolean f;

    /* loaded from: classes4.dex */
    public static final class a extends Snackbar.b {
        public a() {
        }

        @Override // com.google.android.material.snackbar.Snackbar.b, com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        /* renamed from: c */
        public void a(Snackbar snackbar, int i) {
            cr3.f(snackbar, "transientBottomBar");
            if (!DeleteDownloadHelper.this.f) {
                DeleteDownloadHelper.this.n();
                return;
            }
            DeleteDownloadHelper.this.p(DeleteDownloadHelper.r(DeleteDownloadHelper.this, false, 1, null));
        }
    }

    public DeleteDownloadHelper(Context context, List list, List list2) {
        cr3.f(context, "context");
        cr3.f(list, "pathList");
        this.a = context;
        this.b = list;
        this.c = list2;
    }

    public static /* synthetic */ void j(DeleteDownloadHelper deleteDownloadHelper, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        deleteDownloadHelper.i(j);
    }

    public static final void o(DeleteDownloadHelper deleteDownloadHelper, Integer num) {
        cr3.f(deleteDownloadHelper, "this$0");
        List list = deleteDownloadHelper.e;
        if (list != null && (!list.isEmpty())) {
            deleteDownloadHelper.k(list);
        }
        deleteDownloadHelper.k(deleteDownloadHelper.c);
        deleteDownloadHelper.q(false);
    }

    public static /* synthetic */ List r(DeleteDownloadHelper deleteDownloadHelper, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return deleteDownloadHelper.q(z);
    }

    public static final void t(DeleteDownloadHelper deleteDownloadHelper, View view) {
        cr3.f(deleteDownloadHelper, "this$0");
        deleteDownloadHelper.f = true;
    }

    public final void i(long j) {
        if (!no5.c()) {
            q48.l(this.a, R.string.tip_delete_file_fail);
        } else {
            tm6.d(null, new DeleteDownloadHelper$deleteDownloadWithSnackbar$1(this, j), 1, null);
        }
    }

    public final void k(final List list) {
        if (list != null && (!list.isEmpty())) {
            DeleteRecordHelper.a.n(list);
            tm6.d(null, new tu2() { // from class: com.snaptube.premium.reyclerbin.DeleteDownloadHelper$deleteTaskList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m175invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m175invoke() {
                    for (TaskInfo taskInfo : list) {
                        gx7.w(taskInfo);
                        TaskInfoDBUtils.h1(taskInfo.a, TaskInfo.TaskStatus.DELETED);
                        DeleteHelper.a.b().remove(Long.valueOf(taskInfo.a));
                        if (taskInfo.u > 0) {
                            dr1.A().q(taskInfo.u);
                        }
                    }
                }
            }, 1, null);
        }
    }

    public final List l() {
        return this.b;
    }

    public final void m(List list, List list2) {
        RxBus.d().i(new RxBus.d(1137, list, list2));
    }

    public final void n() {
        PhoenixApplication.B().K().S(this.c);
        ArrayList arrayList = new ArrayList(this.b);
        List<TaskInfo> list = this.c;
        if (list != null) {
            for (TaskInfo taskInfo : list) {
                arrayList.add(taskInfo.i());
            }
        }
        pm4.f(arrayList, false, new w3() { // from class: o.jj1
            @Override // o.w3
            public final void call(Object obj) {
                DeleteDownloadHelper.o(DeleteDownloadHelper.this, (Integer) obj);
            }
        });
        RxBus.d().f(1267);
    }

    public final void p(List list) {
        RxBus.d().f(Sdk.SDKError.Reason.AD_NO_FILL_VALUE);
        RxBus.d().f(1061);
        RxBus.d().i(new RxBus.d(1257, list));
    }

    public final List q(boolean z) {
        HashSet hashSet;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet2 = new HashSet();
        for (String str : this.b) {
            DeleteHelper.a.c().remove(str);
            hashSet2.add(str);
        }
        List<TaskInfo> list = this.e;
        if (list != null) {
            for (TaskInfo taskInfo : list) {
                DeleteHelper.a.b().remove(Long.valueOf(taskInfo.a));
            }
        }
        if (z) {
            hashSet = new HashSet();
            List<TaskInfo> list2 = this.c;
            if (list2 != null) {
                for (TaskInfo taskInfo2 : list2) {
                    DeleteHelper.a.b().remove(Long.valueOf(taskInfo2.a));
                    hashSet.add(Long.valueOf(taskInfo2.a));
                }
            }
        } else {
            hashSet = null;
        }
        Iterator it2 = DeleteHelper.a.d().iterator();
        while (it2.hasNext()) {
            DownloadData downloadData = (DownloadData) it2.next();
            if (CollectionsKt___CollectionsKt.P(hashSet2, downloadData.e()) || (hashSet != null && hashSet.contains(Long.valueOf(downloadData.f())))) {
                it2.remove();
                arrayList.add(downloadData);
            }
        }
        return arrayList;
    }

    public final void s() {
        Context context = this.a;
        ve7.e(context, context.getString(R.string.delete_item_success), AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS).c(R.string.undo, new View.OnClickListener() { // from class: o.ij1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeleteDownloadHelper.t(DeleteDownloadHelper.this, view);
            }
        }).e(ContextCompat.getColor(this.a, R.color.content_main)).d(ContextCompat.getColor(this.a, R.color.bg)).a(new a()).f();
    }
}
