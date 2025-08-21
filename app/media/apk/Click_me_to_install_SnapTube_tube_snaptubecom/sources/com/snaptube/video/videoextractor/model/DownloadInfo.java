package com.snaptube.video.videoextractor.model;

import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import o.su0;
/* loaded from: classes4.dex */
public class DownloadInfo implements Serializable {
    public static final String ALIAS_MP3 = "MP3";
    public static final String ALIAS_MP4 = "MP4";
    public static final int DEFAULT_CODEC = 1;
    public static final String EXT_MP3 = "mp3";
    public static final String EXT_MP4 = "mp4";
    public static final String TAG_SUFFIX_NO_WM = "_no_wm";
    public static final String TAG_SUFFIX_WM = "_wm";
    private static final long serialVersionUID = 8008208045087329062L;
    private String alias;
    private Integer codec;
    private String codecStandard;
    private String formatExt;
    private String mime;
    private List<DownloadPartInfo> partList;
    private Integer quality;
    private long size;
    private String tag = "default";
    private String thumbnail;

    /* loaded from: classes4.dex */
    public enum Quality {
        QUALITY_720P("720p", 14),
        QUALITY_480P("480p", 13),
        QUALITY_360P("360p", 12);
        
        private String format;
        private int quality;

        Quality(String str, int i) {
            this.format = str;
            this.quality = i;
        }

        public String getFormat() {
            return this.format;
        }

        public int getQuality() {
            return this.quality;
        }

        public static int getQuality(String str) {
            Quality[] values;
            for (Quality quality : values()) {
                if (quality.getFormat().equals(str)) {
                    return quality.getQuality();
                }
            }
            return 0;
        }
    }

    public DownloadInfo() {
    }

    public boolean canEqual(Object obj) {
        return obj instanceof DownloadInfo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DownloadInfo)) {
            return false;
        }
        DownloadInfo downloadInfo = (DownloadInfo) obj;
        if (!downloadInfo.canEqual(this)) {
            return false;
        }
        String formatExt = getFormatExt();
        String formatExt2 = downloadInfo.getFormatExt();
        if (formatExt != null ? !formatExt.equals(formatExt2) : formatExt2 != null) {
            return false;
        }
        String tag = getTag();
        String tag2 = downloadInfo.getTag();
        if (tag != null ? !tag.equals(tag2) : tag2 != null) {
            return false;
        }
        String alias = getAlias();
        String alias2 = downloadInfo.getAlias();
        if (alias != null ? !alias.equals(alias2) : alias2 != null) {
            return false;
        }
        if (getSize() != downloadInfo.getSize()) {
            return false;
        }
        String mime = getMime();
        String mime2 = downloadInfo.getMime();
        if (mime != null ? !mime.equals(mime2) : mime2 != null) {
            return false;
        }
        Integer codec = getCodec();
        Integer codec2 = downloadInfo.getCodec();
        if (codec != null ? !codec.equals(codec2) : codec2 != null) {
            return false;
        }
        Integer quality = getQuality();
        Integer quality2 = downloadInfo.getQuality();
        if (quality != null ? !quality.equals(quality2) : quality2 != null) {
            return false;
        }
        String thumbnail = getThumbnail();
        String thumbnail2 = downloadInfo.getThumbnail();
        if (thumbnail != null ? !thumbnail.equals(thumbnail2) : thumbnail2 != null) {
            return false;
        }
        String codecStandard = getCodecStandard();
        String codecStandard2 = downloadInfo.getCodecStandard();
        if (codecStandard != null ? !codecStandard.equals(codecStandard2) : codecStandard2 != null) {
            return false;
        }
        List<DownloadPartInfo> partList = getPartList();
        List<DownloadPartInfo> partList2 = downloadInfo.getPartList();
        if (partList != null ? partList.equals(partList2) : partList2 == null) {
            return true;
        }
        return false;
    }

    public String getAlias() {
        return this.alias;
    }

    public Integer getCodec() {
        return this.codec;
    }

    public String getCodecStandard() {
        return this.codecStandard;
    }

    public String getDownloadUrl() {
        List<DownloadPartInfo> partList = getPartList();
        if (su0.d(partList)) {
            return null;
        }
        List<String> urlList = partList.get(0).getUrlList();
        if (su0.d(urlList)) {
            return null;
        }
        return urlList.get(0);
    }

    public String getFormatExt() {
        return this.formatExt;
    }

    public String getMime() {
        return this.mime;
    }

    public List<DownloadPartInfo> getPartList() {
        return this.partList;
    }

    public Integer getQuality() {
        return this.quality;
    }

    public String getReferer() {
        Map<String, String> headers;
        List<DownloadPartInfo> partList = getPartList();
        if (su0.d(partList) || (headers = partList.get(0).getHeaders()) == null || headers.isEmpty()) {
            return null;
        }
        return headers.get(HttpHeader.KEY_REFERER);
    }

    public long getSize() {
        return this.size;
    }

    public String getTag() {
        return this.tag;
    }

    public String getThumbnail() {
        return this.thumbnail;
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
        String formatExt = getFormatExt();
        int i = 0;
        if (formatExt == null) {
            hashCode = 0;
        } else {
            hashCode = formatExt.hashCode();
        }
        String tag = getTag();
        int i2 = (hashCode + 31) * 31;
        if (tag == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = tag.hashCode();
        }
        int i3 = i2 + hashCode2;
        String alias = getAlias();
        int i4 = i3 * 31;
        if (alias == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = alias.hashCode();
        }
        int i5 = i4 + hashCode3;
        long size = getSize();
        String mime = getMime();
        int i6 = ((i5 * 31) + ((int) (size ^ (size >>> 32)))) * 31;
        if (mime == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = mime.hashCode();
        }
        int i7 = i6 + hashCode4;
        Integer codec = getCodec();
        int i8 = i7 * 31;
        if (codec == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = codec.hashCode();
        }
        int i9 = i8 + hashCode5;
        Integer quality = getQuality();
        int i10 = i9 * 31;
        if (quality == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = quality.hashCode();
        }
        int i11 = i10 + hashCode6;
        String thumbnail = getThumbnail();
        int i12 = i11 * 31;
        if (thumbnail == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = thumbnail.hashCode();
        }
        int i13 = i12 + hashCode7;
        String codecStandard = getCodecStandard();
        int i14 = i13 * 31;
        if (codecStandard == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = codecStandard.hashCode();
        }
        int i15 = i14 + hashCode8;
        List<DownloadPartInfo> partList = getPartList();
        int i16 = i15 * 31;
        if (partList != null) {
            i = partList.hashCode();
        }
        return i16 + i;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setCodec(Integer num) {
        this.codec = num;
    }

    public void setCodecStandard(String str) {
        this.codecStandard = str;
    }

    public void setFormatExt(String str) {
        this.formatExt = str;
    }

    public void setMime(String str) {
        this.mime = str;
    }

    public void setPartList(List<DownloadPartInfo> list) {
        this.partList = list;
    }

    public void setQuality(Integer num) {
        this.quality = num;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public String toString() {
        return "DownloadInfo(formatExt=" + getFormatExt() + ", tag=" + getTag() + ", alias=" + getAlias() + ", size=" + getSize() + ", mime=" + getMime() + ", codec=" + getCodec() + ", quality=" + getQuality() + ", thumbnail=" + getThumbnail() + ", codecStandard=" + getCodecStandard() + ", partList=" + getPartList() + ")";
    }

    public DownloadInfo(String str, String str2) {
        this.alias = str;
        this.formatExt = str2;
    }

    public DownloadInfo(String str, String str2, long j, List<DownloadPartInfo> list) {
        this.formatExt = str;
        this.alias = str2;
        this.size = j;
        this.partList = list;
    }
}
