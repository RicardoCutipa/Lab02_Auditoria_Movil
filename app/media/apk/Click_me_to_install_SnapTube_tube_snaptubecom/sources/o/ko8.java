package o;

import android.content.Context;
import com.phoenix.download.DownloadRequest;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.taskManager.datasets.TaskInfo;
/* loaded from: classes4.dex */
public final class ko8 extends com.snaptube.taskManager.task.video.b {
    public VideoInfo g;
    public Format h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko8(Context context, qs1 qs1Var, TaskInfo taskInfo) {
        super(context, qs1Var, taskInfo);
        cr3.f(context, "context");
        cr3.f(qs1Var, "task");
        cr3.f(taskInfo, "taskInfo");
    }

    @Override // com.snaptube.taskManager.task.video.b, com.snaptube.taskManager.task.video.g.c
    public DownloadRequest d(int i) {
        DownloadRequest k1 = com.snaptube.taskManager.task.video.g.k1(this.g, this.h);
        cr3.e(k1, "createDownloadRequest(videoInfo, format)");
        return k1;
    }

    @Override // com.snaptube.taskManager.task.video.b, com.snaptube.taskManager.task.video.g.c
    public void g(VideoInfo videoInfo, Format format) {
        cr3.f(videoInfo, "videoInfo");
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        super.g(videoInfo, format);
        this.g = videoInfo;
        this.h = format;
    }

    @Override // com.snaptube.taskManager.task.video.b
    public String p() {
        String path = c(0).getPath();
        cr3.e(path, "getFile(0).path");
        return path;
    }
}
