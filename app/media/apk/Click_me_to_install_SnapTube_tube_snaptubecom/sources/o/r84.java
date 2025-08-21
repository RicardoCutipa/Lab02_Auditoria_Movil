package o;

import com.dayuwuxian.safebox.exception.VaultError;
import com.dayuwuxian.safebox.exception.VaultException;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public final class r84 extends q84 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.q84
    public void d(it7 it7Var) {
        cr3.f(it7Var, "db");
        ProductionEnv.d("LockFileMigrateCallback", "onMigrate");
        it7Var.B();
        try {
            try {
                List<TaskInfo> D0 = TaskInfoDBUtils.D0();
                cr3.e(D0, "syncQueryFinishedTasks()");
                ArrayList<m84> arrayList = new ArrayList();
                for (TaskInfo taskInfo : D0) {
                    cr3.e(taskInfo, "it");
                    m84 b = p84.b(taskInfo);
                    if (b != null) {
                        arrayList.add(b);
                    }
                }
                for (m84 m84Var : arrayList) {
                    e(it7Var, m84Var);
                }
                List<IMediaFile> p = PhoenixApplication.D().o().p();
                cr3.e(p, "lockMediaFiles");
                ArrayList<m84> arrayList2 = new ArrayList();
                for (IMediaFile iMediaFile : p) {
                    cr3.e(iMediaFile, "it");
                    m84 a2 = p84.a(iMediaFile);
                    if (a2 != null) {
                        arrayList2.add(a2);
                    }
                }
                for (m84 m84Var2 : arrayList2) {
                    e(it7Var, m84Var2);
                }
                it7Var.J();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging("VaultLockDbException", new VaultException(VaultError.LOG_ERROR, null, e, null, null, false, 58, null));
            }
            it7Var.P();
        } catch (Throwable th) {
            it7Var.P();
            throw th;
        }
    }

    public final void e(it7 it7Var, m84 m84Var) {
        it7Var.j0("lock_file", 5, m84Var.e());
    }
}
