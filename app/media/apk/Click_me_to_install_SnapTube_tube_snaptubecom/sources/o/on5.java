package o;

import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
/* loaded from: classes3.dex */
public class on5 implements u3 {
    public TaskInfo a;

    public on5(TaskInfo taskInfo) {
        this.a = taskInfo;
    }

    @Override // o.u3
    public void execute() {
        TaskInfoDBUtils.t(this.a.a, TaskInfo.TaskStatus.PAUSED);
    }
}
