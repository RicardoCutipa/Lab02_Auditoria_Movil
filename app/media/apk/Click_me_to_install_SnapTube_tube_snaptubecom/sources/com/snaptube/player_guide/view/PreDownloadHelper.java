package com.snaptube.player_guide.view;

import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.apkFileManager.ApkManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import java.util.List;
import o.cr3;
import o.d61;
import o.di2;
import o.m03;
import o.nn1;
import o.t9;
import o.vq7;
import o.wq7;
import o.z35;
import o.zd0;
/* loaded from: classes3.dex */
public final class PreDownloadHelper {
    public static final PreDownloadHelper a = new PreDownloadHelper();

    public static final TaskInfo a(PlayerGuideAdPos playerGuideAdPos) {
        if (playerGuideAdPos == null) {
            return null;
        }
        return b(m03.y(playerGuideAdPos, ""));
    }

    public static final TaskInfo b(String str) {
        String i;
        if (str == null || str.length() == 0) {
            return null;
        }
        List<TaskInfo> C0 = TaskInfoDBUtils.C0();
        cr3.e(C0, "syncQueryFinishedApkTasks()");
        com.snaptube.taskManager.datasets.a aVar = null;
        for (TaskInfo taskInfo : C0) {
            if (taskInfo instanceof com.snaptube.taskManager.datasets.a) {
                com.snaptube.taskManager.datasets.a aVar2 = (com.snaptube.taskManager.datasets.a) taskInfo;
                if (cr3.a(str, aVar2.r0) && (i = aVar2.i()) != null) {
                    cr3.e(i, "filePath");
                    if (wq7.M(i, ApkManager.b.a().o(), false, 2, null) && di2.v(aVar2.i())) {
                        if (aVar != null) {
                            String version = aVar.getVersion();
                            cr3.e(version, "matchTaskInfo!!.version");
                            Integer m = vq7.m(version);
                            String version2 = aVar2.getVersion();
                            cr3.e(version2, "taskInfo.version");
                            Integer m2 = vq7.m(version2);
                            if (m2 != null) {
                                if (m != null && m.intValue() >= m2.intValue()) {
                                }
                            }
                        }
                        aVar = taskInfo;
                    }
                }
            }
        }
        return aVar;
    }

    public static final synchronized void c() {
        synchronized (PreDownloadHelper.class) {
            if (!z35.G(PhoenixApplication.y())) {
                ProductionEnv.d("PreDownloadHelper", "非 Wifi 下不进行静默下载");
            } else if (t9.a.a()) {
                zd0.d(d61.a(nn1.b()), null, null, new PreDownloadHelper$preDownloadApk$1(null), 3, null);
            } else {
                ProductionEnv.d("PreDownloadHelper", "不是新手期不进行静默下载");
            }
        }
    }
}
