package com.snaptube.taskManager.task.video;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.taskManager.datasets.TaskInfo;
import o.cr3;
import o.xp2;
/* loaded from: classes4.dex */
public final class a extends MetaInfoHelper {
    public final Format f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(TaskInfo taskInfo, VideoInfo videoInfo, Format format) {
        super(taskInfo, videoInfo);
        cr3.f(taskInfo, "taskInfo");
        cr3.f(videoInfo, "videoInfo");
        this.f = format;
    }

    public final boolean N() {
        Format format = this.f;
        if (format != null) {
            return xp2.q(format);
        }
        return false;
    }

    @Override // com.snaptube.taskManager.task.video.MetaInfoHelper
    public boolean m() {
        if (A().isYoutube() && N()) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.taskManager.task.video.MetaInfoHelper
    public boolean n() {
        return g.S1(z());
    }
}
