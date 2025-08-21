package com.snaptube.taskManager.task.video;

import com.phoenix.download.DownloadRequest;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.video.g;
import java.io.File;
import o.f15;
import o.r68;
/* loaded from: classes4.dex */
public class e implements g.c {
    public final g a;
    public final File b;
    public TaskInfo c;
    public VideoInfo d;
    public Format e;

    public e(g gVar, TaskInfo taskInfo) {
        this.a = gVar;
        this.b = new File(taskInfo.i());
        this.c = taskInfo;
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void a() {
        this.a.i1(r68.e(this.c.i()));
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void b() {
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public File c(int i) {
        return this.b;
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
        f15.a();
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void onDestroy() {
    }
}
