package o;

import android.content.Context;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.security.NoSuchAlgorithmException;
/* loaded from: classes3.dex */
public class ea2 implements u3 {
    public lc3 a = PhoenixApplication.B().C();
    public Context b;
    public String c;
    public String d;
    public String e;
    public long f;
    public String g;

    public ea2(Context context, String str, String str2, String str3, long j, String str4) {
        this.b = context;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.g = str4;
        this.f = j;
    }

    public static /* synthetic */ void d(int i) {
        q48.e(GlobalConfig.getAppContext(), i);
    }

    public final /* synthetic */ void c(TaskInfoDBUtils.m mVar) {
        TaskInfo taskInfo;
        if (mVar != null) {
            if (mVar.a && (taskInfo = mVar.b) != null && taskInfo.i.isFinishedStatus()) {
                f(R.string.toast_file_exist);
            } else {
                f(R.string.start_converting);
            }
        }
    }

    public final String e(String str) {
        String str2;
        MediaMetadataCompat o2;
        TaskInfo v0;
        if (this.a == null || TextUtils.isEmpty(str)) {
            return "";
        }
        IMediaFile E = this.a.E(str);
        if (E != null) {
            str2 = E.f0();
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2) && (v0 = TaskInfoDBUtils.v0(str)) != null) {
            str2 = v0.n();
        }
        if (TextUtils.isEmpty(str2) && (o2 = jn4.o(str)) != null) {
            str2 = o2.getString("com.snaptube.metadata.REFERRER_URL");
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    @Override // o.u3
    public void execute() {
        if (!TextUtils.isEmpty(this.c) && di2.v(this.c)) {
            String y = q99.y("", q99.E("audio/mp3"));
            TaskInfo taskInfo = new TaskInfo(TaskInfo.TaskType.TASK_EXTRACT_AUDIO);
            String str = this.c;
            taskInfo.f487o = str;
            try {
                taskInfo.w = q99.M(str);
            } catch (NoSuchAlgorithmException e) {
                ProductionEnv.throwExceptForDebugging(e);
                taskInfo.w = taskInfo.f487o;
            }
            String P = q99.P(this.d);
            this.d = P;
            this.d = q99.i(P, org.mozilla.javascript.Context.VERSION_1_7);
            taskInfo.k = this.d + "(mp3)";
            if (TextUtils.isEmpty(this.e)) {
                taskInfo.l = this.c;
            } else {
                taskInfo.l = this.e;
            }
            taskInfo.r = DownloadInfo.ContentType.AUDIO;
            taskInfo.B = TaskInfo.ContentType.AUDIO;
            taskInfo.x = true;
            taskInfo.s = this.f;
            taskInfo.p = "extract_audio";
            taskInfo.q = "extract_audio";
            long length = new File(this.c).length() / 4;
            taskInfo.d = length;
            taskInfo.e = length;
            taskInfo.c = 0;
            taskInfo.P(y + File.separator + taskInfo.k + ".mp3");
            taskInfo.V = this.g;
            taskInfo.o0 = true;
            taskInfo.m = System.currentTimeMillis() / 1000;
            taskInfo.h0 = System.currentTimeMillis();
            taskInfo.Q(e(this.c));
            if (FfmpegTaskScheduler.k(this.c, taskInfo.i()) > 0) {
                TaskInfoDBUtils.l(taskInfo, null, y, taskInfo.k, new TaskInfoDBUtils.n() { // from class: o.ca2
                    @Override // com.snaptube.taskManager.provider.TaskInfoDBUtils.n
                    public final void a(TaskInfoDBUtils.m mVar) {
                        ea2.this.c(mVar);
                    }
                });
            } else {
                f(R.string.convert_media_file_warning);
            }
        }
        Config.y6(false);
        NavigationManager.h0(this.b);
        new ReportPropertyBuilder().setEventName("Click").setAction("click_video_to_audio").setProperty("position_source", this.g).reportEvent();
    }

    public final void f(final int i) {
        o18.k(new Runnable() { // from class: o.da2
            @Override // java.lang.Runnable
            public final void run() {
                ea2.d(i);
            }
        });
    }
}
