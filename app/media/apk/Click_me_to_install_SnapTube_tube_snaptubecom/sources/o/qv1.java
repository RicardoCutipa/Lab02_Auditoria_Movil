package o;

import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.util.List;
/* loaded from: classes4.dex */
public final class qv1 extends TaskMessageCenter.c {
    public final wu1 b;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TaskInfo.TaskStatus.values().length];
            try {
                iArr[TaskInfo.TaskStatus.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TaskInfo.TaskStatus.FINISH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public qv1(wu1 wu1Var) {
        cr3.f(wu1Var, "eventHandler");
        this.b = wu1Var;
    }

    @Override // com.snaptube.taskManager.TaskMessageCenter.c, com.snaptube.taskManager.TaskMessageCenter.d
    public void f(List list) {
        cr3.f(list, "taskIds");
        this.b.o(list);
    }

    @Override // com.snaptube.taskManager.TaskMessageCenter.c, com.snaptube.taskManager.TaskMessageCenter.d
    public void i(TaskInfo taskInfo) {
        int i;
        cr3.f(taskInfo, "taskInfo");
        TaskInfo.TaskStatus taskStatus = taskInfo.i;
        if (taskStatus == null) {
            i = -1;
        } else {
            i = a.a[taskStatus.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                k(taskInfo);
            } else if (yp1.a.l(taskInfo)) {
                wu1 wu1Var = this.b;
                TaskCardModel a2 = mx7.a(taskInfo);
                cr3.e(a2, "convertFromTaskInfo(taskInfo)");
                wu1Var.d(new DownloadData(1, a2));
            }
        } else if (yp1.a.l(taskInfo)) {
            this.b.h(new DownloadData(1, mx7.a(taskInfo)));
        }
    }

    @Override // com.snaptube.taskManager.TaskMessageCenter.c, com.snaptube.taskManager.TaskMessageCenter.d
    public void j(TaskInfo taskInfo) {
        k(taskInfo);
    }

    public final void k(TaskInfo taskInfo) {
        if (yp1.a.l(taskInfo)) {
            this.b.i(new DownloadData(1, mx7.a(taskInfo)));
        }
    }
}
