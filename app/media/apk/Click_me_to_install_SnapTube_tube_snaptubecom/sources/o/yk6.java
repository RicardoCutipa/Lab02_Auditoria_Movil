package o;

import android.content.Context;
import com.snaptube.premium.R;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
/* loaded from: classes3.dex */
public class yk6 implements u3 {
    public Context a;
    public TaskInfo b;

    public yk6(Context context, TaskInfo taskInfo) {
        this.b = taskInfo;
        this.a = context;
    }

    @Override // o.u3
    public void execute() {
        if (this.b != null) {
            if (!z35.B(this.a)) {
                q48.l(this.a, R.string.open_network_connect);
                return;
            }
            TaskInfoDBUtils.m(this.b.a, 0);
            TaskInfoDBUtils.t(this.b.a, TaskInfo.TaskStatus.PENDING);
        }
    }
}
