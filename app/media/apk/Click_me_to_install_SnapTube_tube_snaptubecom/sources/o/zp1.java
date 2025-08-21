package o;

import com.snaptube.taskManager.datasets.TaskInfo;
/* loaded from: classes4.dex */
public abstract class zp1 {
    public static final boolean a(TaskInfo taskInfo) {
        TaskInfo.TaskStatus taskStatus;
        cr3.f(taskInfo, "<this>");
        if (taskInfo.o0 && ((taskStatus = taskInfo.i) == TaskInfo.TaskStatus.PENDING || taskStatus == TaskInfo.TaskStatus.RUNNING)) {
            return true;
        }
        return false;
    }
}
