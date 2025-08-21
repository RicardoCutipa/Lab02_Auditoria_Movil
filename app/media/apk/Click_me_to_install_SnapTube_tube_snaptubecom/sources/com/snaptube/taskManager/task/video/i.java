package com.snaptube.taskManager.task.video;

import com.phoenix.download.DownloadRequest;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.R;
import com.snaptube.taskManager.CombinTask;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.taskManager.task.video.g;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import o.cq2;
import o.dd8;
import o.di2;
import o.gx7;
import o.jv2;
import o.o18;
import o.oc3;
import o.ps1;
import o.q99;
import o.tu2;
import o.w13;
/* loaded from: classes4.dex */
public class i implements g.c {
    public final gx7 a;
    public final TaskInfo b;
    public VideoInfo c;
    public final Format[] d = new Format[2];
    public File e;
    public w13 f;
    public VideoMetaInfoHelper g;

    public i(gx7 gx7Var, TaskInfo taskInfo) {
        this.a = gx7Var;
        this.b = taskInfo;
    }

    private File l() {
        if (this.e == null) {
            this.e = new File(ps1.a(this.b.i()), g.r1(this.b));
        }
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(boolean z, String str) {
        if (z) {
            q(str);
        } else {
            this.a.x(TaskError.HD_FAILED_TO_MUX, str);
        }
    }

    public static /* synthetic */ dd8 o() {
        return null;
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void a() {
        w13 w13Var = this.f;
        if (w13Var != null) {
            w13Var.a();
        } else {
            this.f = new w13();
        }
        this.f.b(this.a, c(1).getPath(), c(0).getPath(), this.b.i(), new oc3.a() { // from class: o.w99
            @Override // o.oc3.a
            public final void a(boolean z, String str) {
                com.snaptube.taskManager.task.video.i.this.n(z, str);
            }
        });
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void b() {
        o18.i(new Runnable() { // from class: o.v99
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.taskManager.task.video.i.this.m();
            }
        });
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public File c(int i) {
        String str;
        if (i == 1) {
            str = "audio.tmp";
        } else {
            str = "video.tmp";
        }
        return new File(l(), str);
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public DownloadRequest d(int i) {
        VideoInfo videoInfo = this.c;
        Format format = this.d[i];
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        return g.l1(videoInfo, format, z);
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void e() {
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public int f() {
        return 2;
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void g(VideoInfo videoInfo, Format format) {
        if (!CombinTask.isSupported()) {
            this.a.x(TaskError.HD_COMBINE_NOT_SUPPORTED, null);
            return;
        }
        this.c = videoInfo;
        try {
            Format[] k = cq2.k(true, videoInfo.getFormats(), format);
            Format[] formatArr = this.d;
            formatArr[1] = k[1];
            formatArr[0] = k[0];
            q99.h(l());
            FfmpegTaskScheduler.y().E();
            VideoMetaInfoHelper videoMetaInfoHelper = new VideoMetaInfoHelper(this.b, videoInfo, this.d[0]);
            this.g = videoMetaInfoHelper;
            videoMetaInfoHelper.J();
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
            StringBuilder sb = new StringBuilder();
            sb.append("resolveHD: ");
            Format[] formatArr2 = this.d;
            sb.append(cq2.h(format, formatArr2[0], formatArr2[1], videoInfo.getFormats()));
            this.a.y(TaskError.RESOLVE_FORMAT_ERROR, "resolveHD failed!", sb.toString());
        }
    }

    public final /* synthetic */ void m() {
        di2.q(l());
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void onDestroy() {
        w13 w13Var = this.f;
        if (w13Var != null) {
            w13Var.a();
        }
    }

    public final /* synthetic */ dd8 p(String str, Boolean bool, Throwable th) {
        if (bool.booleanValue()) {
            this.a.m0(100, GlobalConfig.getAppContext().getResources().getString(R.string.converting), true);
            this.a.A();
            return null;
        }
        this.a.x(TaskError.HD_FAILED_TO_MUX, str);
        return null;
    }

    public final void q(final String str) {
        this.g.E(new tu2() { // from class: o.x99
            @Override // o.tu2
            public final Object invoke() {
                dd8 o2;
                o2 = com.snaptube.taskManager.task.video.i.o();
                return o2;
            }
        }, new jv2() { // from class: o.y99
            @Override // o.jv2
            public final Object invoke(Object obj, Object obj2) {
                dd8 p;
                p = com.snaptube.taskManager.task.video.i.this.p(str, (Boolean) obj, (Throwable) obj2);
                return p;
            }
        });
    }
}
