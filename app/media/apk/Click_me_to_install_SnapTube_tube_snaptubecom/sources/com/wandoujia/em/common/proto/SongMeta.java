package com.wandoujia.em.common.proto;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import io.protostuff.UninitializedMessageException;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Arrays;
import java.util.HashMap;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class SongMeta implements Externalizable, dr4, vu6 {
    static final SongMeta DEFAULT_INSTANCE = new SongMeta();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer duration;
    private String durationStr;
    private Photo photo;
    private String songAlias;
    private Integer songId;
    private Integer trackIndex;
    private Integer videoId;
    private Video videoInfo;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("songId", 1);
        hashMap.put("songAlias", 2);
        hashMap.put("photo", 3);
        hashMap.put(IntentUtil.DURATION, 4);
        hashMap.put("trackIndex", 5);
        hashMap.put(IntentUtil.KEY_SNAPTUBE_VIDEO_ID, 6);
        hashMap.put("videoInfo", 7);
        hashMap.put("durationStr", 8);
    }

    public SongMeta() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SongMeta getDefaultInstance() {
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
        if (obj == null || SongMeta.class != obj.getClass()) {
            return false;
        }
        SongMeta songMeta = (SongMeta) obj;
        if (a(this.songId, songMeta.songId) && a(this.songAlias, songMeta.songAlias) && a(this.photo, songMeta.photo) && a(this.duration, songMeta.duration) && a(this.trackIndex, songMeta.trackIndex) && a(this.videoId, songMeta.videoId) && a(this.videoInfo, songMeta.videoInfo) && a(this.durationStr, songMeta.durationStr)) {
            return true;
        }
        return false;
    }

    public Integer getDuration() {
        return this.duration;
    }

    public String getDurationStr() {
        return this.durationStr;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "songId";
            case 2:
                return "songAlias";
            case 3:
                return "photo";
            case 4:
                return IntentUtil.DURATION;
            case 5:
                return "trackIndex";
            case 6:
                return IntentUtil.KEY_SNAPTUBE_VIDEO_ID;
            case 7:
                return "videoInfo";
            case 8:
                return "durationStr";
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

    public Photo getPhoto() {
        return this.photo;
    }

    public String getSongAlias() {
        return this.songAlias;
    }

    public Integer getSongId() {
        return this.songId;
    }

    public Integer getTrackIndex() {
        return this.trackIndex;
    }

    public Integer getVideoId() {
        return this.videoId;
    }

    public Video getVideoInfo() {
        return this.videoInfo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.songId, this.songAlias, this.photo, this.duration, this.trackIndex, this.videoId, this.videoInfo, this.durationStr});
    }

    public String messageFullName() {
        return SongMeta.class.getName();
    }

    public String messageName() {
        return SongMeta.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setDuration(Integer num) {
        this.duration = num;
    }

    public void setDurationStr(String str) {
        this.durationStr = str;
    }

    public void setPhoto(Photo photo) {
        this.photo = photo;
    }

    public void setSongAlias(String str) {
        this.songAlias = str;
    }

    public void setSongId(Integer num) {
        this.songId = num;
    }

    public void setTrackIndex(Integer num) {
        this.trackIndex = num;
    }

    public void setVideoId(Integer num) {
        this.videoId = num;
    }

    public void setVideoInfo(Video video) {
        this.videoInfo = video;
    }

    public String toString() {
        return "SongMeta{songId=" + this.songId + ", songAlias=" + this.songAlias + ", photo=" + this.photo + ", duration=" + this.duration + ", trackIndex=" + this.trackIndex + ", videoId=" + this.videoId + ", videoInfo=" + this.videoInfo + ", durationStr=" + this.durationStr + '}';
    }

    public Class<SongMeta> typeClass() {
        return SongMeta.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public SongMeta(Integer num, String str) {
        this.songId = num;
        this.songAlias = str;
    }

    @Override // o.vu6
    public boolean isInitialized(SongMeta songMeta) {
        return (songMeta.songId == null || songMeta.songAlias == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SongMeta songMeta) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    songMeta.songId = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 2:
                    songMeta.songAlias = pm3Var.readString();
                    break;
                case 3:
                    songMeta.photo = (Photo) pm3Var.c(songMeta.photo, Photo.getSchema());
                    break;
                case 4:
                    songMeta.duration = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 5:
                    songMeta.trackIndex = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 6:
                    songMeta.videoId = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 7:
                    songMeta.videoInfo = (Video) pm3Var.c(songMeta.videoInfo, Video.getSchema());
                    break;
                case 8:
                    songMeta.durationStr = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public SongMeta newMessage() {
        return new SongMeta();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SongMeta songMeta) throws IOException {
        Integer num = songMeta.songId;
        if (num != null) {
            xj5Var.f(1, num.intValue(), false);
            String str = songMeta.songAlias;
            if (str != null) {
                xj5Var.h(2, str, false);
                Photo photo = songMeta.photo;
                if (photo != null) {
                    xj5Var.d(3, photo, Photo.getSchema(), false);
                }
                Integer num2 = songMeta.duration;
                if (num2 != null) {
                    xj5Var.f(4, num2.intValue(), false);
                }
                Integer num3 = songMeta.trackIndex;
                if (num3 != null) {
                    xj5Var.f(5, num3.intValue(), false);
                }
                Integer num4 = songMeta.videoId;
                if (num4 != null) {
                    xj5Var.f(6, num4.intValue(), false);
                }
                Video video = songMeta.videoInfo;
                if (video != null) {
                    xj5Var.d(7, video, Video.getSchema(), false);
                }
                String str2 = songMeta.durationStr;
                if (str2 != null) {
                    xj5Var.h(8, str2, false);
                    return;
                }
                return;
            }
            throw new UninitializedMessageException(songMeta);
        }
        throw new UninitializedMessageException(songMeta);
    }
}
