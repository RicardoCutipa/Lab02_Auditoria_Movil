package com.wandoujia.em.common.proto;

import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.Constants;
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
public final class Video implements Externalizable, dr4, vu6 {
    static final Video DEFAULT_INSTANCE = new Video();
    private static final HashMap<String, Integer> __fieldMap;
    private String clickUrl;
    private Long createDate;
    private String detailParam;
    private Long downloadCount;
    private String downloadUrl;
    private Long id;
    private Long monthlyDownloadCount;
    private Long mp3DownloadCount;
    private Long mp3MonthlyDownloadCount;
    private Long mp3WeeklyDownloadCount;
    private Picture pictures;
    private Long playCount;
    private Thumbnail thumbnail;
    private String title;
    private Integer totalEpisodesNum;
    private Long updateDate;
    private List<VideoEpisode> videoEpisodes;
    private String viewCountText;
    private Long weeklyDownloadCount;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("id", 1);
        hashMap.put("title", 2);
        hashMap.put("pictures", 3);
        hashMap.put("playCount", 4);
        hashMap.put("totalEpisodesNum", 5);
        hashMap.put("videoEpisodes", 6);
        hashMap.put("downloadCount", 7);
        hashMap.put("weeklyDownloadCount", 8);
        hashMap.put("monthlyDownloadCount", 9);
        hashMap.put("updateDate", 10);
        hashMap.put("createDate", 11);
        hashMap.put("mp3DownloadCount", 12);
        hashMap.put("mp3WeeklyDownloadCount", 13);
        hashMap.put("mp3MonthlyDownloadCount", 14);
        hashMap.put("detailParam", 15);
        hashMap.put(Constants.CLICK_URL, 16);
        hashMap.put(Format.Fields.DOWNLOAD_URL, 17);
        hashMap.put("viewCountText", 18);
        hashMap.put(Format.Fields.THUMBNAIL, 19);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Video getDefaultInstance() {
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
        if (obj == null || Video.class != obj.getClass()) {
            return false;
        }
        Video video = (Video) obj;
        if (a(this.id, video.id) && a(this.title, video.title) && a(this.pictures, video.pictures) && a(this.playCount, video.playCount) && a(this.totalEpisodesNum, video.totalEpisodesNum) && a(this.videoEpisodes, video.videoEpisodes) && a(this.downloadCount, video.downloadCount) && a(this.weeklyDownloadCount, video.weeklyDownloadCount) && a(this.monthlyDownloadCount, video.monthlyDownloadCount) && a(this.updateDate, video.updateDate) && a(this.createDate, video.createDate) && a(this.mp3DownloadCount, video.mp3DownloadCount) && a(this.mp3WeeklyDownloadCount, video.mp3WeeklyDownloadCount) && a(this.mp3MonthlyDownloadCount, video.mp3MonthlyDownloadCount) && a(this.detailParam, video.detailParam) && a(this.clickUrl, video.clickUrl) && a(this.downloadUrl, video.downloadUrl) && a(this.viewCountText, video.viewCountText) && a(this.thumbnail, video.thumbnail)) {
            return true;
        }
        return false;
    }

    public String getClickUrl() {
        return this.clickUrl;
    }

    public Long getCreateDate() {
        return this.createDate;
    }

    public String getDetailParam() {
        return this.detailParam;
    }

    public Long getDownloadCount() {
        return this.downloadCount;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "id";
            case 2:
                return "title";
            case 3:
                return "pictures";
            case 4:
                return "playCount";
            case 5:
                return "totalEpisodesNum";
            case 6:
                return "videoEpisodes";
            case 7:
                return "downloadCount";
            case 8:
                return "weeklyDownloadCount";
            case 9:
                return "monthlyDownloadCount";
            case 10:
                return "updateDate";
            case 11:
                return "createDate";
            case 12:
                return "mp3DownloadCount";
            case 13:
                return "mp3WeeklyDownloadCount";
            case 14:
                return "mp3MonthlyDownloadCount";
            case 15:
                return "detailParam";
            case 16:
                return Constants.CLICK_URL;
            case 17:
                return Format.Fields.DOWNLOAD_URL;
            case 18:
                return "viewCountText";
            case 19:
                return Format.Fields.THUMBNAIL;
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

    public Long getId() {
        return this.id;
    }

    public Long getMonthlyDownloadCount() {
        return this.monthlyDownloadCount;
    }

    public Long getMp3DownloadCount() {
        return this.mp3DownloadCount;
    }

    public Long getMp3MonthlyDownloadCount() {
        return this.mp3MonthlyDownloadCount;
    }

    public Long getMp3WeeklyDownloadCount() {
        return this.mp3WeeklyDownloadCount;
    }

    public Picture getPictures() {
        return this.pictures;
    }

    public Long getPlayCount() {
        return this.playCount;
    }

    public Thumbnail getThumbnail() {
        return this.thumbnail;
    }

    public String getTitle() {
        return this.title;
    }

    public Integer getTotalEpisodesNum() {
        return this.totalEpisodesNum;
    }

    public Long getUpdateDate() {
        return this.updateDate;
    }

    public List<VideoEpisode> getVideoEpisodesList() {
        return this.videoEpisodes;
    }

    public String getViewCountText() {
        return this.viewCountText;
    }

    public Long getWeeklyDownloadCount() {
        return this.weeklyDownloadCount;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.title, this.pictures, this.playCount, this.totalEpisodesNum, this.videoEpisodes, this.downloadCount, this.weeklyDownloadCount, this.monthlyDownloadCount, this.updateDate, this.createDate, this.mp3DownloadCount, this.mp3WeeklyDownloadCount, this.mp3MonthlyDownloadCount, this.detailParam, this.clickUrl, this.downloadUrl, this.viewCountText, this.thumbnail});
    }

    @Override // o.vu6
    public boolean isInitialized(Video video) {
        return true;
    }

    public String messageFullName() {
        return Video.class.getName();
    }

    public String messageName() {
        return Video.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setClickUrl(String str) {
        this.clickUrl = str;
    }

    public void setCreateDate(Long l) {
        this.createDate = l;
    }

    public void setDetailParam(String str) {
        this.detailParam = str;
    }

    public void setDownloadCount(Long l) {
        this.downloadCount = l;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setMonthlyDownloadCount(Long l) {
        this.monthlyDownloadCount = l;
    }

    public void setMp3DownloadCount(Long l) {
        this.mp3DownloadCount = l;
    }

    public void setMp3MonthlyDownloadCount(Long l) {
        this.mp3MonthlyDownloadCount = l;
    }

    public void setMp3WeeklyDownloadCount(Long l) {
        this.mp3WeeklyDownloadCount = l;
    }

    public void setPictures(Picture picture) {
        this.pictures = picture;
    }

    public void setPlayCount(Long l) {
        this.playCount = l;
    }

    public void setThumbnail(Thumbnail thumbnail) {
        this.thumbnail = thumbnail;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTotalEpisodesNum(Integer num) {
        this.totalEpisodesNum = num;
    }

    public void setUpdateDate(Long l) {
        this.updateDate = l;
    }

    public void setVideoEpisodesList(List<VideoEpisode> list) {
        this.videoEpisodes = list;
    }

    public void setViewCountText(String str) {
        this.viewCountText = str;
    }

    public void setWeeklyDownloadCount(Long l) {
        this.weeklyDownloadCount = l;
    }

    public String toString() {
        return "Video{id=" + this.id + ", title=" + this.title + ", pictures=" + this.pictures + ", playCount=" + this.playCount + ", totalEpisodesNum=" + this.totalEpisodesNum + ", videoEpisodes=" + this.videoEpisodes + ", downloadCount=" + this.downloadCount + ", weeklyDownloadCount=" + this.weeklyDownloadCount + ", monthlyDownloadCount=" + this.monthlyDownloadCount + ", updateDate=" + this.updateDate + ", createDate=" + this.createDate + ", mp3DownloadCount=" + this.mp3DownloadCount + ", mp3WeeklyDownloadCount=" + this.mp3WeeklyDownloadCount + ", mp3MonthlyDownloadCount=" + this.mp3MonthlyDownloadCount + ", detailParam=" + this.detailParam + ", clickUrl=" + this.clickUrl + ", downloadUrl=" + this.downloadUrl + ", viewCountText=" + this.viewCountText + ", thumbnail=" + this.thumbnail + '}';
    }

    public Class<Video> typeClass() {
        return Video.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Video video) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    video.id = Long.valueOf(pm3Var.readInt64());
                    break;
                case 2:
                    video.title = pm3Var.readString();
                    break;
                case 3:
                    video.pictures = (Picture) pm3Var.c(video.pictures, Picture.getSchema());
                    break;
                case 4:
                    video.playCount = Long.valueOf(pm3Var.readInt64());
                    break;
                case 5:
                    video.totalEpisodesNum = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 6:
                    if (video.videoEpisodes == null) {
                        video.videoEpisodes = new ArrayList();
                    }
                    video.videoEpisodes.add(pm3Var.c(null, VideoEpisode.getSchema()));
                    break;
                case 7:
                    video.downloadCount = Long.valueOf(pm3Var.readInt64());
                    break;
                case 8:
                    video.weeklyDownloadCount = Long.valueOf(pm3Var.readInt64());
                    break;
                case 9:
                    video.monthlyDownloadCount = Long.valueOf(pm3Var.readInt64());
                    break;
                case 10:
                    video.updateDate = Long.valueOf(pm3Var.readInt64());
                    break;
                case 11:
                    video.createDate = Long.valueOf(pm3Var.readInt64());
                    break;
                case 12:
                    video.mp3DownloadCount = Long.valueOf(pm3Var.readInt64());
                    break;
                case 13:
                    video.mp3WeeklyDownloadCount = Long.valueOf(pm3Var.readInt64());
                    break;
                case 14:
                    video.mp3MonthlyDownloadCount = Long.valueOf(pm3Var.readInt64());
                    break;
                case 15:
                    video.detailParam = pm3Var.readString();
                    break;
                case 16:
                    video.clickUrl = pm3Var.readString();
                    break;
                case 17:
                    video.downloadUrl = pm3Var.readString();
                    break;
                case 18:
                    video.viewCountText = pm3Var.readString();
                    break;
                case 19:
                    video.thumbnail = (Thumbnail) pm3Var.c(video.thumbnail, Thumbnail.getSchema());
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public Video newMessage() {
        return new Video();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Video video) throws IOException {
        Long l = video.id;
        if (l != null) {
            xj5Var.b(1, l.longValue(), false);
        }
        String str = video.title;
        if (str != null) {
            xj5Var.h(2, str, false);
        }
        Picture picture = video.pictures;
        if (picture != null) {
            xj5Var.d(3, picture, Picture.getSchema(), false);
        }
        Long l2 = video.playCount;
        if (l2 != null) {
            xj5Var.b(4, l2.longValue(), false);
        }
        Integer num = video.totalEpisodesNum;
        if (num != null) {
            xj5Var.f(5, num.intValue(), false);
        }
        List<VideoEpisode> list = video.videoEpisodes;
        if (list != null) {
            for (VideoEpisode videoEpisode : list) {
                if (videoEpisode != null) {
                    xj5Var.d(6, videoEpisode, VideoEpisode.getSchema(), true);
                }
            }
        }
        Long l3 = video.downloadCount;
        if (l3 != null) {
            xj5Var.b(7, l3.longValue(), false);
        }
        Long l4 = video.weeklyDownloadCount;
        if (l4 != null) {
            xj5Var.b(8, l4.longValue(), false);
        }
        Long l5 = video.monthlyDownloadCount;
        if (l5 != null) {
            xj5Var.b(9, l5.longValue(), false);
        }
        Long l6 = video.updateDate;
        if (l6 != null) {
            xj5Var.b(10, l6.longValue(), false);
        }
        Long l7 = video.createDate;
        if (l7 != null) {
            xj5Var.b(11, l7.longValue(), false);
        }
        Long l8 = video.mp3DownloadCount;
        if (l8 != null) {
            xj5Var.b(12, l8.longValue(), false);
        }
        Long l9 = video.mp3WeeklyDownloadCount;
        if (l9 != null) {
            xj5Var.b(13, l9.longValue(), false);
        }
        Long l10 = video.mp3MonthlyDownloadCount;
        if (l10 != null) {
            xj5Var.b(14, l10.longValue(), false);
        }
        String str2 = video.detailParam;
        if (str2 != null) {
            xj5Var.h(15, str2, false);
        }
        String str3 = video.clickUrl;
        if (str3 != null) {
            xj5Var.h(16, str3, false);
        }
        String str4 = video.downloadUrl;
        if (str4 != null) {
            xj5Var.h(17, str4, false);
        }
        String str5 = video.viewCountText;
        if (str5 != null) {
            xj5Var.h(18, str5, false);
        }
        Thumbnail thumbnail = video.thumbnail;
        if (thumbnail != null) {
            xj5Var.d(19, thumbnail, Thumbnail.getSchema(), false);
        }
    }
}
