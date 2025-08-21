package com.wandoujia.em.common.proto;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class VideoEpisode implements Externalizable, dr4, vu6 {
    static final VideoEpisode DEFAULT_INSTANCE = new VideoEpisode();
    private static final HashMap<String, Integer> __fieldMap;
    private List<DownloadInfo> downloadInfos;
    private String duration;
    private Integer episodeNum;
    private Integer height;
    private List<PlayInfo> playInfos;
    private String title;
    private Integer width;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("title", 1);
        hashMap.put("episodeNum", 2);
        hashMap.put(IntentUtil.DURATION, 3);
        hashMap.put("playInfos", 4);
        hashMap.put("downloadInfos", 5);
        hashMap.put("width", 6);
        hashMap.put("height", 7);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static VideoEpisode getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static vu6 getSchema() {
        return DEFAULT_INSTANCE;
    }

    @Override // o.dr4
    public vu6 cachedSchema() {
        return DEFAULT_INSTANCE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || VideoEpisode.class != obj.getClass()) {
            return false;
        }
        VideoEpisode videoEpisode = (VideoEpisode) obj;
        if (a(this.title, videoEpisode.title) && a(this.episodeNum, videoEpisode.episodeNum) && a(this.duration, videoEpisode.duration) && a(this.playInfos, videoEpisode.playInfos) && a(this.downloadInfos, videoEpisode.downloadInfos) && a(this.width, videoEpisode.width) && a(this.height, videoEpisode.height)) {
            return true;
        }
        return false;
    }

    public List<DownloadInfo> getDownloadInfosList() {
        return this.downloadInfos;
    }

    public String getDuration() {
        return this.duration;
    }

    public Integer getEpisodeNum() {
        return this.episodeNum;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "title";
            case 2:
                return "episodeNum";
            case 3:
                return IntentUtil.DURATION;
            case 4:
                return "playInfos";
            case 5:
                return "downloadInfos";
            case 6:
                return "width";
            case 7:
                return "height";
            default:
                return null;
        }
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public Integer getHeight() {
        return this.height;
    }

    public List<PlayInfo> getPlayInfosList() {
        return this.playInfos;
    }

    public String getTitle() {
        return this.title;
    }

    public Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.title, this.episodeNum, this.duration, this.playInfos, this.downloadInfos, this.width, this.height});
    }

    @Override // o.vu6
    public boolean isInitialized(VideoEpisode videoEpisode) {
        return true;
    }

    public String messageFullName() {
        return VideoEpisode.class.getName();
    }

    public String messageName() {
        return VideoEpisode.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setDownloadInfosList(List<DownloadInfo> list) {
        this.downloadInfos = list;
    }

    public void setDuration(String str) {
        this.duration = str;
    }

    public void setEpisodeNum(Integer num) {
        this.episodeNum = num;
    }

    public void setHeight(Integer num) {
        this.height = num;
    }

    public void setPlayInfosList(List<PlayInfo> list) {
        this.playInfos = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setWidth(Integer num) {
        this.width = num;
    }

    public String toString() {
        return "VideoEpisode{title=" + this.title + ", episodeNum=" + this.episodeNum + ", duration=" + this.duration + ", playInfos=" + this.playInfos + ", downloadInfos=" + this.downloadInfos + ", width=" + this.width + ", height=" + this.height + '}';
    }

    public Class<VideoEpisode> typeClass() {
        return VideoEpisode.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, VideoEpisode videoEpisode) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    videoEpisode.title = pm3Var.readString();
                    break;
                case 2:
                    videoEpisode.episodeNum = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 3:
                    videoEpisode.duration = pm3Var.readString();
                    break;
                case 4:
                    if (videoEpisode.playInfos == null) {
                        videoEpisode.playInfos = new ArrayList();
                    }
                    videoEpisode.playInfos.add(pm3Var.c(null, PlayInfo.getSchema()));
                    break;
                case 5:
                    if (videoEpisode.downloadInfos == null) {
                        videoEpisode.downloadInfos = new ArrayList();
                    }
                    videoEpisode.downloadInfos.add(pm3Var.c(null, DownloadInfo.getSchema()));
                    break;
                case 6:
                    videoEpisode.width = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 7:
                    videoEpisode.height = Integer.valueOf(pm3Var.readInt32());
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public VideoEpisode newMessage() {
        return new VideoEpisode();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, VideoEpisode videoEpisode) throws IOException {
        String str = videoEpisode.title;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        Integer num = videoEpisode.episodeNum;
        if (num != null) {
            xj5Var.f(2, num.intValue(), false);
        }
        String str2 = videoEpisode.duration;
        if (str2 != null) {
            xj5Var.h(3, str2, false);
        }
        List<PlayInfo> list = videoEpisode.playInfos;
        if (list != null) {
            for (PlayInfo playInfo : list) {
                if (playInfo != null) {
                    xj5Var.d(4, playInfo, PlayInfo.getSchema(), true);
                }
            }
        }
        List<DownloadInfo> list2 = videoEpisode.downloadInfos;
        if (list2 != null) {
            for (DownloadInfo downloadInfo : list2) {
                if (downloadInfo != null) {
                    xj5Var.d(5, downloadInfo, DownloadInfo.getSchema(), true);
                }
            }
        }
        Integer num2 = videoEpisode.width;
        if (num2 != null) {
            xj5Var.f(6, num2.intValue(), false);
        }
        Integer num3 = videoEpisode.height;
        if (num3 != null) {
            xj5Var.f(7, num3.intValue(), false);
        }
    }
}
