package com.snaptube.taskManager.task.video;

import android.content.Context;
import com.phoenix.download.DownloadRequest;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.taskManager.task.video.g;
import java.io.File;
import o.di2;
import o.eg4;
import o.o18;
import o.oc3;
import o.ps1;
import o.q99;
/* loaded from: classes4.dex */
public class d implements g.c {
    public final Context a;
    public final g b;
    public final TaskInfo c;
    public VideoInfo d;
    public Format e;
    public File f;
    public eg4 g;
    public int h = 128;

    /* loaded from: classes4.dex */
    public class a implements oc3.a {
        public final /* synthetic */ File a;

        public a(File file) {
            this.a = file;
        }

        @Override // o.oc3.a
        public void a(boolean z, String str) {
            if (z) {
                d.this.b.P1(this.a, new File(d.this.c.i()), "M4aToMp3Task", TaskError.MP3_RENAME_FILE_FAILED);
                return;
            }
            boolean z2 = false;
            long length = d.this.c(0).length();
            if (length > 0 && length == d.this.c.d) {
                z2 = true;
            }
            g gVar = d.this.b;
            TaskError taskError = TaskError.MP3_CONVERT_M4A_FAILED;
            gVar.x(taskError, str + " equal:" + z2 + " dsize:" + length + " dtsize:" + d.this.c.d);
        }
    }

    public d(Context context, g gVar, TaskInfo taskInfo) {
        this.a = context;
        this.b = gVar;
        this.c = taskInfo;
    }

    private void k() {
        eg4 eg4Var = this.g;
        if (eg4Var != null) {
            eg4Var.a();
            this.g = null;
        }
    }

    private File l() {
        if (this.f == null) {
            this.f = new File(ps1.a(this.c.i()), g.r1(this.c));
        }
        return this.f;
    }

    private File m() {
        return new File(l(), "result.tmp");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        di2.q(l());
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void a() {
        k();
        this.g = new eg4();
        File m = m();
        this.g.b(this.b, c(0).getPath(), m.getPath(), this.h, new a(m));
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void b() {
        o18.i(new Runnable() { // from class: o.fg4
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.taskManager.task.video.d.this.n();
            }
        });
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public File c(int i) {
        return new File(l(), "audio.tmp");
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public DownloadRequest d(int i) {
        return g.k1(this.d, this.e);
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void e() {
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public int f() {
        return 1;
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void g(VideoInfo videoInfo, Format format) {
        this.d = videoInfo;
        this.e = format;
        this.h = YoutubeCodec.getMp3Bitrate(format.getAlias());
        q99.h(l());
        FfmpegTaskScheduler.y().E();
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void onDestroy() {
        k();
    }
}
