package com.snaptube.premium.model;

import android.text.TextUtils;
import com.phoenix.card.models.CardViewModel;
import com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleManager;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.wandoujia.base.utils.MediaScanUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import o.rh2;
import o.ws4;
import o.z74;
/* loaded from: classes4.dex */
public class LocalVideoAlbumInfo implements Serializable {
    private String contentType;
    private long createTime;
    private String filePath;
    private long finishTime;
    private Boolean hasSubtitleFile = null;
    private long id;
    private boolean isLock;
    private boolean isSystemFile;
    private NetVideoInfo netVideoInfo;
    private TaskInfo taskInfo;
    private List<LocalVideoEpisodeInfo> videoList;
    private List<LocalVideoEpisodeInfo> videoListForUi;
    private String videoTitle;

    public LocalVideoAlbumInfo(long j) {
        this.id = j;
    }

    public final int a(String str) {
        return MediaScanUtil.c(ws4.d(ws4.b(str)));
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getCover() {
        NetVideoInfo netVideoInfo = this.netVideoInfo;
        if (netVideoInfo != null) {
            return netVideoInfo.cover.l;
        }
        return "";
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDisplayName() {
        String videoTitle = getVideoTitle();
        if (videoTitle != null) {
            return videoTitle;
        }
        if (!TextUtils.isEmpty(getFilePath())) {
            return rh2.b(getFilePath());
        }
        return "";
    }

    public long getDuration() {
        NetVideoInfo netVideoInfo = this.netVideoInfo;
        if (netVideoInfo != null) {
            return netVideoInfo.getDuration();
        }
        return 0L;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public long getFinishTime() {
        return this.finishTime;
    }

    public long getId() {
        return this.id;
    }

    public NetVideoInfo getNetVideoInfo() {
        return this.netVideoInfo;
    }

    public TaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public List<LocalVideoEpisodeInfo> getVideoList() {
        return this.videoListForUi;
    }

    public String getVideoTitle() {
        NetVideoInfo netVideoInfo = this.netVideoInfo;
        if (netVideoInfo != null) {
            return netVideoInfo.getTitle();
        }
        return this.videoTitle;
    }

    public boolean hasSubtitle() {
        if (this.hasSubtitleFile == null) {
            initSubtitle();
        }
        return this.hasSubtitleFile.booleanValue();
    }

    public boolean hasUnreadEpisode() {
        List<LocalVideoEpisodeInfo> list = this.videoList;
        if (list == null) {
            return false;
        }
        for (LocalVideoEpisodeInfo localVideoEpisodeInfo : list) {
            if (localVideoEpisodeInfo.unread()) {
                return true;
            }
        }
        return false;
    }

    public void initSubtitle() {
        if (this.hasSubtitleFile != null) {
            return;
        }
        if (TextUtils.isEmpty(this.filePath)) {
            this.hasSubtitleFile = Boolean.FALSE;
            return;
        }
        TaskInfo taskInfo = this.taskInfo;
        if (taskInfo != null && taskInfo.B == TaskInfo.ContentType.VIDEO) {
            this.hasSubtitleFile = Boolean.valueOf(SubtitleManager.q(this.filePath));
        } else {
            this.hasSubtitleFile = Boolean.FALSE;
        }
    }

    public boolean isLock() {
        return this.isLock;
    }

    public boolean isSupportLockType() {
        if (TextUtils.isEmpty(this.filePath)) {
            return false;
        }
        int a = a(this.filePath);
        if (a != 2 && a != 1 && a != 3) {
            return false;
        }
        return true;
    }

    public boolean isSystemFile() {
        return this.isSystemFile;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setFinishTime(long j) {
        this.finishTime = j;
    }

    public void setLock(boolean z) {
        this.isLock = z;
    }

    public void setNetVideoInfo(NetVideoInfo netVideoInfo) {
        this.netVideoInfo = netVideoInfo;
    }

    public void setSystemFile(boolean z) {
        this.isSystemFile = z;
    }

    public void setTaskInfo(TaskInfo taskInfo) {
        this.taskInfo = taskInfo;
    }

    public DownloadData toDownloadData() {
        VideoMyThingsCardModel a = a.a(this);
        if (a != null && a.B() != null) {
            if (a.B().getMediaType() == CardViewModel.MediaType.APK) {
                return new DownloadData(101, a);
            }
            return new DownloadData(2, a);
        }
        return null;
    }

    public LocalVideoAlbumInfo(long j, String str, List<LocalVideoEpisodeInfo> list, String str2) {
        this.id = j;
        this.filePath = str;
        this.videoList = list;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            this.videoListForUi = arrayList;
            arrayList.addAll(list);
        }
        if (list != null && !list.isEmpty()) {
            this.videoTitle = z74.a(list.get(0).getFilePath());
        } else {
            this.videoTitle = String.valueOf(j);
        }
        this.contentType = str2;
    }
}
