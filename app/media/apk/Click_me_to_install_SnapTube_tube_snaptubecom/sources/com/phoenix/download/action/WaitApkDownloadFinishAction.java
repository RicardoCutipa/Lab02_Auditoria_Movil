package com.phoenix.download.action;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.h;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Arrays;
import java.util.Iterator;
import o.ho3;
import o.m03;
/* loaded from: classes3.dex */
public class WaitApkDownloadFinishAction {
    public PlayerGuideAdPos a;

    /* loaded from: classes3.dex */
    public enum ExecutionResult {
        TRUE,
        FALSE,
        TRUE_WITH_ACTION
    }

    public WaitApkDownloadFinishAction(PlayerGuideAdPos playerGuideAdPos) {
        this.a = playerGuideAdPos;
    }

    public static boolean b(TaskInfo taskInfo, TaskInfo.TaskStatus... taskStatusArr) {
        if (taskInfo != null && taskStatusArr != null && taskStatusArr.length > 0) {
            return Arrays.asList(taskStatusArr).contains(taskInfo.i);
        }
        return false;
    }

    public ExecutionResult a() {
        IPlayerGuideConfig.a p = m03.p(this.a);
        if (this.a == null) {
            return ExecutionResult.FALSE;
        }
        Context appContext = GlobalConfig.getAppContext();
        TaskInfo taskInfo = null;
        String g = h.g(p, IPlayerGuideConfig.Key.PACKAGE_NAME.getName(), null);
        boolean booleanValue = h.b(p, IPlayerGuideConfig.Key.WAIT_APK_DOWNLOAD_FINISH.getName(), Boolean.FALSE).booleanValue();
        String g2 = h.g(p, IPlayerGuideConfig.Key.TYPE.getName(), null);
        if (booleanValue && TextUtils.equals(g2, "apk") && !TextUtils.isEmpty(g) && !ho3.k(appContext, g)) {
            Iterator it2 = TaskInfoDBUtils.u0().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                TaskInfo taskInfo2 = (TaskInfo) it2.next();
                if ((taskInfo2 instanceof com.snaptube.taskManager.datasets.a) && TextUtils.equals(((com.snaptube.taskManager.datasets.a) taskInfo2).getPackageName(), g)) {
                    taskInfo = taskInfo2;
                    break;
                }
            }
            if (taskInfo != null && !b(taskInfo, TaskInfo.TaskStatus.ERROR, TaskInfo.TaskStatus.DELETED, TaskInfo.TaskStatus.WARNING)) {
                TaskInfo.TaskStatus taskStatus = TaskInfo.TaskStatus.PAUSED;
                TaskInfo.TaskStatus taskStatus2 = TaskInfo.TaskStatus.PENDING;
                if (b(taskInfo, TaskInfo.TaskStatus.RUNNING, taskStatus, taskStatus2)) {
                    if (taskInfo.i == taskStatus) {
                        TaskInfoDBUtils.t(taskInfo.a, taskStatus2);
                    }
                    return ExecutionResult.TRUE;
                }
            } else {
                return ExecutionResult.TRUE_WITH_ACTION;
            }
        }
        return ExecutionResult.FALSE;
    }
}
