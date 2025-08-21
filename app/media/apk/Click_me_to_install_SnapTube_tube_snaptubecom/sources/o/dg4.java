package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.TaskError;
import java.io.File;
import java.util.Arrays;
/* loaded from: classes4.dex */
public class dg4 extends com.snaptube.taskManager.task.video.e {
    public File f;
    public kc2 g;
    public Context h;

    public dg4(com.snaptube.taskManager.task.video.g gVar, TaskInfo taskInfo) {
        super(gVar, taskInfo);
        this.h = PhoenixApplication.y();
    }

    private void m() {
        kc2 kc2Var = this.g;
        if (kc2Var != null) {
            kc2Var.e();
            this.g = null;
        }
    }

    private File o() {
        if (this.f == null) {
            this.f = new File(ps1.a(this.c.i()), com.snaptube.taskManager.task.video.g.r1(this.c));
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File p() {
        return new File(o(), "result.m4a");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        di2.q(o());
    }

    @Override // com.snaptube.taskManager.task.video.e, com.snaptube.taskManager.task.video.g.c
    public void a() {
        m();
        n();
    }

    @Override // com.snaptube.taskManager.task.video.e, com.snaptube.taskManager.task.video.g.c
    public void b() {
        super.b();
        o18.i(new Runnable() { // from class: o.cg4
            @Override // java.lang.Runnable
            public final void run() {
                dg4.this.q();
            }
        });
    }

    @Override // com.snaptube.taskManager.task.video.e, com.snaptube.taskManager.task.video.g.c
    public void g(VideoInfo videoInfo, Format format) {
        super.g(videoInfo, format);
        File o2 = o();
        if (!o2.exists()) {
            o2.mkdirs();
        }
    }

    public final void n() {
        String[] h;
        if (!PluginId.FFMPEG.isSupported()) {
            this.a.K0("ffmpeg not support");
            tc2.c(this.c, "process_m4a", 0L, "ffmpeg_not_start", "");
            return;
        }
        tc2.c(this.c, "process_m4a", 0L, "ffmpeg_pre_start", "");
        this.a.l0(this.h.getResources().getString(R.string.converting), true);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            this.g = new kc2(PhoenixApplication.y());
            if (YoutubeCodec.M4A_MOCK_WITH_MP4.getTag().equals(this.c.q)) {
                h = wg2.g(this.c.i(), p().getPath());
            } else {
                h = wg2.h(this.c.i(), p().getPath());
            }
            String[] a2 = wg2.a(h);
            this.g.d(a2, new a(currentTimeMillis, a2));
        } catch (Throwable th) {
            tc2.c(this.c, "process_m4a", System.currentTimeMillis() - currentTimeMillis, "ffmpeg_fail", th.toString());
            this.a.x(TaskError.M4A_CONVERT_MPEG_FAILED, th.toString());
            if (this.g != null) {
                this.g = null;
            }
            tc2.c(this.c, "process_m4a", System.currentTimeMillis() - currentTimeMillis, "ffmpeg_finish", "");
        }
    }

    @Override // com.snaptube.taskManager.task.video.e, com.snaptube.taskManager.task.video.g.c
    public void onDestroy() {
        m();
        super.onDestroy();
    }

    /* loaded from: classes4.dex */
    public class a implements nc2 {
        public final /* synthetic */ long a;
        public final /* synthetic */ String[] b;

        /* renamed from: o.dg4$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0506a implements Runnable {
            public final /* synthetic */ String a;

            public RunnableC0506a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    String string = dg4.this.h.getResources().getString(R.string.converting);
                    dg4.this.a.m0((int) (Float.parseFloat(this.a) * 100.0f), string, true);
                } catch (Exception unused) {
                }
            }
        }

        public a(long j, String[] strArr) {
            this.a = j;
            this.b = strArr;
        }

        @Override // o.jk6
        public void a(boolean z) {
            if (dg4.this.g != null) {
                dg4.this.g = null;
            }
            tc2.c(dg4.this.c, "process_m4a", System.currentTimeMillis() - this.a, "ffmpeg_finish", "");
        }

        @Override // o.nc2
        public void c(String str) {
            o18.e(new RunnableC0506a(str));
        }

        @Override // o.nc2
        public void onFailure(String str) {
            String str2 = str + ", cmd" + Arrays.toString(this.b);
            TaskInfo taskInfo = dg4.this.c;
            if (taskInfo != null && !TextUtils.isEmpty(taskInfo.i())) {
                str2 = r68.c(dg4.this.c.i(), dg4.this.p().getPath(), str);
            }
            tc2.c(dg4.this.c, "process_m4a", System.currentTimeMillis() - this.a, "ffmpeg_fail", str2);
            dg4.this.a.x(TaskError.M4A_CONVERT_MPEG_FAILED, str2);
        }

        @Override // o.jk6
        public void onStart() {
            tc2.c(dg4.this.c, "process_m4a", 0L, "ffmpeg_start", "");
        }

        @Override // o.nc2
        public void onSuccess(String str) {
            long j;
            if (dg4.this.g == null) {
                return;
            }
            File file = new File(dg4.this.p().getPath());
            File file2 = new File(dg4.this.c.i());
            if (file.exists()) {
                j = file.length();
            } else {
                j = 0;
            }
            long j2 = j;
            dg4.this.a.P1(file, file2, "m4aTask", TaskError.M4A_RENAME_FILE_FAILED);
            tc2.d(dg4.this.c, "process_m4a", System.currentTimeMillis() - this.a, "ffmpeg_succ", "", j2);
        }

        @Override // o.nc2
        public void b(String str) {
        }
    }
}
