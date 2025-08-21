package o;

import com.snaptube.taskManager.datasets.TaskInfo;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class px7 {
    public static final a a = new a(null);
    public static Map b = new HashMap();

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(long j, TaskInfo taskInfo) {
            cr3.f(taskInfo, "taskInfo");
            px7.b.put(Long.valueOf(j), taskInfo);
        }

        public final TaskInfo b(long j) {
            return (TaskInfo) px7.b.get(Long.valueOf(j));
        }

        public final void c(long j) {
            px7.b.remove(Long.valueOf(j));
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void b(long j, TaskInfo taskInfo) {
        a.a(j, taskInfo);
    }

    public static final TaskInfo c(long j) {
        return a.b(j);
    }

    public static final void d(long j) {
        a.c(j);
    }
}
