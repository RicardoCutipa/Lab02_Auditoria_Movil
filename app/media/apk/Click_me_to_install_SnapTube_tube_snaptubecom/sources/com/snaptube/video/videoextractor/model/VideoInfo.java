package com.snaptube.video.videoextractor.model;

import java.io.Serializable;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class VideoInfo implements Serializable {
    public static final int EXPIRES_IMMEDIATELY = -1;
    private static final long serialVersionUID = -5919173235661947305L;
    private String artist;
    private String avatar;
    private List<DownloadInfo> downloadInfoList;
    private int duration;
    private int expires;
    private String extractType;
    private boolean jsMultiFormatParsed;
    private String metaKey;
    private boolean multiMedia;
    private String parseType;
    private List<DownloadInfo> singleVideoAllDownloadInfoList;
    private String source;
    private String thumbnail;
    private String title;
    private long viewCount;

    public VideoInfo() {
        this.expires = (int) TimeUnit.DAYS.toSeconds(1L);
    }

    public boolean canEqual(Object obj) {
        return obj instanceof VideoInfo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoInfo)) {
            return false;
        }
        VideoInfo videoInfo = (VideoInfo) obj;
        if (!videoInfo.canEqual(this)) {
            return false;
        }
        String source = getSource();
        String source2 = videoInfo.getSource();
        if (source != null ? !source.equals(source2) : source2 != null) {
            return false;
        }
        String title = getTitle();
        String title2 = videoInfo.getTitle();
        if (title != null ? !title.equals(title2) : title2 != null) {
            return false;
        }
        String artist = getArtist();
        String artist2 = videoInfo.getArtist();
        if (artist != null ? !artist.equals(artist2) : artist2 != null) {
            return false;
        }
        String avatar = getAvatar();
        String avatar2 = videoInfo.getAvatar();
        if (avatar != null ? !avatar.equals(avatar2) : avatar2 != null) {
            return false;
        }
        String thumbnail = getThumbnail();
        String thumbnail2 = videoInfo.getThumbnail();
        if (thumbnail != null ? !thumbnail.equals(thumbnail2) : thumbnail2 != null) {
            return false;
        }
        if (getDuration() != videoInfo.getDuration() || getExpires() != videoInfo.getExpires()) {
            return false;
        }
        String metaKey = getMetaKey();
        String metaKey2 = videoInfo.getMetaKey();
        if (metaKey != null ? !metaKey.equals(metaKey2) : metaKey2 != null) {
            return false;
        }
        if (getViewCount() != videoInfo.getViewCount()) {
            return false;
        }
        String extractType = getExtractType();
        String extractType2 = videoInfo.getExtractType();
        if (extractType != null ? !extractType.equals(extractType2) : extractType2 != null) {
            return false;
        }
        String parseType = getParseType();
        String parseType2 = videoInfo.getParseType();
        if (parseType != null ? !parseType.equals(parseType2) : parseType2 != null) {
            return false;
        }
        if (isMultiMedia() != videoInfo.isMultiMedia() || isJsMultiFormatParsed() != videoInfo.isJsMultiFormatParsed()) {
            return false;
        }
        List<DownloadInfo> downloadInfoList = getDownloadInfoList();
        List<DownloadInfo> downloadInfoList2 = videoInfo.getDownloadInfoList();
        if (downloadInfoList != null ? !downloadInfoList.equals(downloadInfoList2) : downloadInfoList2 != null) {
            return false;
        }
        List<DownloadInfo> singleVideoAllDownloadInfoList = getSingleVideoAllDownloadInfoList();
        List<DownloadInfo> singleVideoAllDownloadInfoList2 = videoInfo.getSingleVideoAllDownloadInfoList();
        if (singleVideoAllDownloadInfoList != null ? singleVideoAllDownloadInfoList.equals(singleVideoAllDownloadInfoList2) : singleVideoAllDownloadInfoList2 == null) {
            return true;
        }
        return false;
    }

    public String getArtist() {
        return this.artist;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public List<DownloadInfo> getDownloadInfoList() {
        return this.downloadInfoList;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getExpires() {
        return this.expires;
    }

    public String getExtractType() {
        return this.extractType;
    }

    public String getMetaKey() {
        return this.metaKey;
    }

    public String getParseType() {
        return this.parseType;
    }

    public List<DownloadInfo> getSingleVideoAllDownloadInfoList() {
        return this.singleVideoAllDownloadInfoList;
    }

    public String getSource() {
        return this.source;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public String getTitle() {
        return this.title;
    }

    public long getViewCount() {
        return this.viewCount;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int i;
        int hashCode9;
        String source = getSource();
        int i2 = 0;
        if (source == null) {
            hashCode = 0;
        } else {
            hashCode = source.hashCode();
        }
        String title = getTitle();
        int i3 = (hashCode + 31) * 31;
        if (title == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = title.hashCode();
        }
        int i4 = i3 + hashCode2;
        String artist = getArtist();
        int i5 = i4 * 31;
        if (artist == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = artist.hashCode();
        }
        int i6 = i5 + hashCode3;
        String avatar = getAvatar();
        int i7 = i6 * 31;
        if (avatar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = avatar.hashCode();
        }
        int i8 = i7 + hashCode4;
        String thumbnail = getThumbnail();
        int i9 = i8 * 31;
        if (thumbnail == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = thumbnail.hashCode();
        }
        int duration = ((((i9 + hashCode5) * 31) + getDuration()) * 31) + getExpires();
        String metaKey = getMetaKey();
        int i10 = duration * 31;
        if (metaKey == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = metaKey.hashCode();
        }
        int i11 = i10 + hashCode6;
        long viewCount = getViewCount();
        String extractType = getExtractType();
        int i12 = ((i11 * 31) + ((int) (viewCount ^ (viewCount >>> 32)))) * 31;
        if (extractType == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = extractType.hashCode();
        }
        int i13 = i12 + hashCode7;
        String parseType = getParseType();
        int i14 = i13 * 31;
        if (parseType == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = parseType.hashCode();
        }
        int i15 = (i14 + hashCode8) * 31;
        int i16 = 1237;
        if (isMultiMedia()) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i17 = (i15 + i) * 31;
        if (isJsMultiFormatParsed()) {
            i16 = 1231;
        }
        List<DownloadInfo> downloadInfoList = getDownloadInfoList();
        int i18 = (i17 + i16) * 31;
        if (downloadInfoList == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = downloadInfoList.hashCode();
        }
        int i19 = i18 + hashCode9;
        List<DownloadInfo> singleVideoAllDownloadInfoList = getSingleVideoAllDownloadInfoList();
        int i20 = i19 * 31;
        if (singleVideoAllDownloadInfoList != null) {
            i2 = singleVideoAllDownloadInfoList.hashCode();
        }
        return i20 + i2;
    }

    public boolean isJsMultiFormatParsed() {
        return this.jsMultiFormatParsed;
    }

    public boolean isMultiMedia() {
        return this.multiMedia;
    }

    public void setArtist(String str) {
        this.artist = str;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setDownloadInfoList(List<DownloadInfo> list) {
        this.downloadInfoList = list;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setExpires(int i) {
        this.expires = i;
    }

    public void setExtractType(String str) {
        this.extractType = str;
    }

    public void setJsMultiFormatParsed(boolean z) {
        this.jsMultiFormatParsed = z;
    }

    public void setMetaKey(String str) {
        this.metaKey = str;
    }

    public void setMultiMedia(boolean z) {
        this.multiMedia = z;
    }

    public void setParseType(String str) {
        this.parseType = str;
    }

    public void setSingleVideoAllDownloadInfoList(List<DownloadInfo> list) {
        this.singleVideoAllDownloadInfoList = list;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setViewCount(long j) {
        this.viewCount = j;
    }

    public String toString() {
        return "VideoInfo(source=" + getSource() + ", title=" + getTitle() + ", artist=" + getArtist() + ", avatar=" + getAvatar() + ", thumbnail=" + getThumbnail() + ", duration=" + getDuration() + ", expires=" + getExpires() + ", metaKey=" + getMetaKey() + ", viewCount=" + getViewCount() + ", extractType=" + getExtractType() + ", parseType=" + getParseType() + ", multiMedia=" + isMultiMedia() + ", jsMultiFormatParsed=" + isJsMultiFormatParsed() + ", downloadInfoList=" + getDownloadInfoList() + ", singleVideoAllDownloadInfoList=" + getSingleVideoAllDownloadInfoList() + ")";
    }

    public VideoInfo(String str, String str2, int i) {
        this();
        this.title = str;
        this.thumbnail = str2;
        this.duration = i;
    }
}
