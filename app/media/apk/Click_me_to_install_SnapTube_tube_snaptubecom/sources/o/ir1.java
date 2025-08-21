package o;

import android.content.Intent;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.utils.CopyLinkDownloadUtils;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
/* loaded from: classes4.dex */
public abstract class ir1 extends AsyncTask {
    public static void a(String str, String str2) {
        String a = sr8.a(str);
        if (TextUtils.isEmpty(a)) {
            a = "NewVideo.mp4";
        }
        String P = q99.P(a);
        TaskInfo taskInfo = new TaskInfo(TaskInfo.TaskType.TASK_DIRECT_DOWNLOAD);
        taskInfo.k = P;
        taskInfo.f487o = str;
        taskInfo.r = DownloadInfo.ContentType.VIDEO_YOUTUBE;
        taskInfo.P(q99.T(P).getPath());
        taskInfo.w = TaskInfo.r(taskInfo);
        taskInfo.B = TaskInfo.J(di2.C(taskInfo.i()));
        taskInfo.V = str2;
        TaskInfoDBUtils.j(taskInfo, null);
    }

    public static String b(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return CopyLinkDownloadUtils.a.i(stringExtra);
    }
}
