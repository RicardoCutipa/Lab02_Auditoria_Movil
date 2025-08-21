package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.taskManager.datasets.TaskInfo;
/* loaded from: classes4.dex */
public abstract class vx7 {
    public static final VideoInfo a(TaskInfo taskInfo) {
        String n;
        cr3.f(taskInfo, "<this>");
        String str = taskInfo.f487o;
        if (str == null || wq7.A(str) || (n = taskInfo.n()) == null || wq7.A(n) || taskInfo.e <= 0 || !hb9.m(taskInfo.f487o)) {
            return null;
        }
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setTitle(taskInfo.k);
        videoInfo.setThumbnailUrl(taskInfo.l);
        videoInfo.setSource(taskInfo.n());
        videoInfo.setDurationInSecond(taskInfo.s);
        videoInfo.setMetaKey(taskInfo.y);
        Format.Builder builder = new Format.Builder();
        builder.g(taskInfo.d);
        builder.h(taskInfo.p);
        builder.c(taskInfo.f487o);
        videoInfo.setFormats(uu0.d(builder.a()));
        videoInfo.setExtractorType("extractor_task_map");
        return videoInfo;
    }
}
