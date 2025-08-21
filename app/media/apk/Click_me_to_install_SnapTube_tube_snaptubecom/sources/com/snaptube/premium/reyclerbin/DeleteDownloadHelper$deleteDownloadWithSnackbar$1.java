package com.snaptube.premium.reyclerbin;

import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.o18;
import o.tu2;
import o.vu0;
import o.wu0;
import o.yp1;
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo/dd8;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDeleteDownloadHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeleteDownloadHelper.kt\ncom/snaptube/premium/reyclerbin/DeleteDownloadHelper$deleteDownloadWithSnackbar$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1477#2:188\n1502#2,3:189\n1505#2,3:199\n1549#2:203\n1620#2,3:204\n1855#2,2:207\n1855#2,2:209\n372#3,7:192\n1#4:202\n*S KotlinDebug\n*F\n+ 1 DeleteDownloadHelper.kt\ncom/snaptube/premium/reyclerbin/DeleteDownloadHelper$deleteDownloadWithSnackbar$1\n*L\n46#1:188\n46#1:189,3\n46#1:199,3\n53#1:203\n53#1:204,3\n60#1:207,2\n64#1:209,2\n46#1:192,7\n*E\n"})
/* loaded from: classes4.dex */
public final class DeleteDownloadHelper$deleteDownloadWithSnackbar$1 extends Lambda implements tu2 {
    final /* synthetic */ long $snackBarDelayShowTime;
    final /* synthetic */ DeleteDownloadHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteDownloadHelper$deleteDownloadWithSnackbar$1(DeleteDownloadHelper deleteDownloadHelper, long j) {
        super(0);
        this.this$0 = deleteDownloadHelper;
        this.$snackBarDelayShowTime = j;
    }

    public static final void c(DeleteDownloadHelper deleteDownloadHelper) {
        cr3.f(deleteDownloadHelper, "this$0");
        deleteDownloadHelper.s();
    }

    public static final void d(DeleteDownloadHelper deleteDownloadHelper) {
        cr3.f(deleteDownloadHelper, "this$0");
        deleteDownloadHelper.s();
    }

    @Override // o.tu2
    public /* bridge */ /* synthetic */ Object invoke() {
        m174invoke();
        return dd8.a;
    }

    /* renamed from: invoke  reason: collision with other method in class */
    public final void m174invoke() {
        List list;
        DownloadData g;
        List<TaskInfo> list2;
        List w0 = TaskInfoDBUtils.w0(this.this$0.l());
        cr3.e(w0, "tasks");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : w0) {
            TaskInfo taskInfo = (TaskInfo) obj;
            cr3.e(taskInfo, "it");
            Boolean valueOf = Boolean.valueOf(DeleteRecordHelper.h(taskInfo));
            Object obj2 = linkedHashMap.get(valueOf);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(valueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        List<TaskInfo> list3 = (List) linkedHashMap.get(Boolean.TRUE);
        List<TaskInfo> list4 = null;
        if (list3 != null) {
            this.this$0.d = list3;
        } else {
            list3 = null;
        }
        List list5 = (List) linkedHashMap.get(Boolean.FALSE);
        if (list5 != null) {
            this.this$0.e = list5;
            list4 = list5;
        }
        List j = vu0.j();
        ArrayList arrayList = new ArrayList();
        if (list3 != null && (!list3.isEmpty())) {
            j = new ArrayList(wu0.t(list3, 10));
            for (TaskInfo taskInfo2 : list3) {
                j.add(taskInfo2.i());
            }
        }
        if (j.isEmpty()) {
            j = this.this$0.l();
        }
        if (list4 != null && (!list4.isEmpty())) {
            for (TaskInfo taskInfo3 : list4) {
                arrayList.add(Long.valueOf(taskInfo3.a));
            }
        }
        list = this.this$0.c;
        if (list != null && (!list.isEmpty())) {
            list2 = this.this$0.c;
            for (TaskInfo taskInfo4 : list2) {
                arrayList.add(Long.valueOf(taskInfo4.a));
            }
        }
        this.this$0.m(j, arrayList);
        if (w0.size() == 1) {
            DeleteHelper deleteHelper = DeleteHelper.a;
            deleteHelper.d().clear();
            TaskInfo taskInfo5 = (TaskInfo) w0.get(0);
            if (taskInfo5 != null && (g = yp1.a.g(taskInfo5)) != null) {
                deleteHelper.d().add(g);
            }
        }
        DeleteHelper deleteHelper2 = DeleteHelper.a;
        deleteHelper2.c().addAll(j);
        deleteHelper2.b().addAll(arrayList);
        if (this.$snackBarDelayShowTime > 0) {
            final DeleteDownloadHelper deleteDownloadHelper = this.this$0;
            o18.j(new Runnable() { // from class: com.snaptube.premium.reyclerbin.a
                @Override // java.lang.Runnable
                public final void run() {
                    DeleteDownloadHelper$deleteDownloadWithSnackbar$1.c(DeleteDownloadHelper.this);
                }
            }, this.$snackBarDelayShowTime);
            return;
        }
        final DeleteDownloadHelper deleteDownloadHelper2 = this.this$0;
        o18.k(new Runnable() { // from class: com.snaptube.premium.reyclerbin.b
            @Override // java.lang.Runnable
            public final void run() {
                DeleteDownloadHelper$deleteDownloadWithSnackbar$1.d(DeleteDownloadHelper.this);
            }
        });
    }
}
