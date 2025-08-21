package o;

import android.content.SharedPreferences;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes4.dex */
public final class vp1 {
    public static final vp1 a = new vp1();
    public static final SharedPreferences b;
    public static final AtomicLong c;
    public static int d;
    public static final LinkedList e;
    public static final HashSet f;
    public static final b g;

    /* loaded from: classes4.dex */
    public interface a {
        void a(int i);
    }

    static {
        SharedPreferences c0 = Config.c0();
        b = c0;
        c = new AtomicLong(c0.getLong("key_create_download", 0L));
        e = new LinkedList();
        f = new HashSet();
        g = new b();
    }

    public static final int f() {
        return b.getInt("download_finish_count", 0);
    }

    public static final void g() {
        b.edit().putLong("key_create_download", c.incrementAndGet()).apply();
    }

    public static final void k(int i) {
        b.edit().putInt("download_finish_count", i).apply();
    }

    public final void d(a aVar) {
        cr3.f(aVar, "l");
        e.add(aVar);
    }

    public final void e() {
        int f2 = f() + 1;
        d = f2;
        k(f2);
    }

    public final void h() {
        PhoenixApplication.J().x(g);
    }

    public final void i() {
        for (a aVar : e) {
            aVar.a(d);
        }
    }

    public final void j(a aVar) {
        cr3.f(aVar, "l");
        e.remove(aVar);
    }

    /* loaded from: classes4.dex */
    public static final class b extends TaskMessageCenter.d {
        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
            cr3.f(list, "taskIds");
            vp1.f.removeAll(CollectionsKt___CollectionsKt.O0(list));
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
            cr3.f(taskInfo, "taskInfo");
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            cr3.f(taskInfo, "taskInfo");
            if (taskInfo.x && taskInfo.i == TaskInfo.TaskStatus.FINISH && vp1.f.add(Long.valueOf(taskInfo.a))) {
                vp1 vp1Var = vp1.a;
                vp1Var.e();
                vp1Var.i();
            }
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void j(TaskInfo taskInfo) {
            cr3.f(taskInfo, "taskInfo");
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void g(long j) {
        }
    }
}
