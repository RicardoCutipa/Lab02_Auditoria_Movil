package o;

import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.vault.LockManager;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.util.Date;
/* loaded from: classes4.dex */
public abstract class p84 {
    public static final m84 a(IMediaFile iMediaFile) {
        long currentTimeMillis;
        cr3.f(iMediaFile, "<this>");
        String z = iMediaFile.z();
        if (z != null && !wq7.A(z) && iMediaFile.t0()) {
            String p0 = iMediaFile.p0();
            if (p0 != null) {
                iMediaFile.p0();
            } else {
                LockManager lockManager = LockManager.a;
                String z2 = iMediaFile.z();
                cr3.e(z2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                p0 = lockManager.G(z2);
            }
            String str = p0;
            if (str != null && !wq7.A(str)) {
                String z3 = iMediaFile.z();
                cr3.e(z3, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                int a = y94.a(mc3.b(str));
                Date A = iMediaFile.A();
                if (A != null) {
                    currentTimeMillis = A.getTime();
                } else {
                    currentTimeMillis = System.currentTimeMillis();
                }
                return new m84(z3, str, a, currentTimeMillis);
            }
        }
        return null;
    }

    public static final m84 b(TaskInfo taskInfo) {
        String str;
        long currentTimeMillis;
        cr3.f(taskInfo, "<this>");
        String i = taskInfo.i();
        if (i != null && !wq7.A(i) && (str = taskInfo.M) != null && !wq7.A(str) && taskInfo.G) {
            String i2 = taskInfo.i();
            cr3.e(i2, "filePath");
            String str2 = taskInfo.M;
            cr3.e(str2, "originPath");
            LockManager lockManager = LockManager.a;
            String i3 = taskInfo.i();
            cr3.e(i3, "filePath");
            int a = y94.a(mc3.b(lockManager.G(i3)));
            long j = taskInfo.m;
            if (j > 0) {
                currentTimeMillis = j * 1000;
            } else {
                currentTimeMillis = System.currentTimeMillis();
            }
            return new m84(i2, str2, a, currentTimeMillis);
        }
        return null;
    }
}
