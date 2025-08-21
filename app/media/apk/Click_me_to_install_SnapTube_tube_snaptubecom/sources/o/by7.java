package o;

import com.snaptube.taskManager.datasets.TaskInfo;
/* loaded from: classes3.dex */
public abstract class by7 {

    /* loaded from: classes3.dex */
    public class a implements ay7 {
        public final /* synthetic */ TaskInfo a;

        public a(TaskInfo taskInfo) {
            this.a = taskInfo;
        }

        @Override // o.ay7
        public TaskInfo b() {
            return this.a;
        }
    }

    public static ay7 a(TaskInfo taskInfo) {
        return new a(taskInfo);
    }
}
