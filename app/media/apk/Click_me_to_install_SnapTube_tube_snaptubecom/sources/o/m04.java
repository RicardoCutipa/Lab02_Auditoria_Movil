package o;

import com.snaptube.premium.NavigationManager;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.wandoujia.base.config.GlobalConfig;
/* loaded from: classes3.dex */
public class m04 extends jo3 {
    public m04(TaskInfo taskInfo) {
        super(taskInfo);
    }

    public final boolean b(TaskInfo taskInfo) {
        if (!(taskInfo instanceof com.snaptube.taskManager.datasets.a)) {
            return false;
        }
        String packageName = ((com.snaptube.taskManager.datasets.a) taskInfo).getPackageName();
        if (!ho3.k(GlobalConfig.getAppContext(), packageName)) {
            return false;
        }
        return NavigationManager.v1(GlobalConfig.getAppContext(), packageName);
    }

    @Override // o.jo3, o.u3
    public void execute() {
        if (!b(this.a)) {
            super.execute();
        }
    }
}
