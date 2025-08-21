package com.wandoujia.em.common.proto;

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
public final class PlayList implements Externalizable, dr4, vu6 {
    static final PlayList DEFAULT_INSTANCE = new PlayList();
    private static final HashMap<String, Integer> __fieldMap;
    private String author;
    private Picture picture;
    private String playListId;
    private String title;
    private Integer videoCount;
    private String videoKeyUrl;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("title", 1);
        hashMap.put("author", 2);
        hashMap.put("picture", 3);
        hashMap.put("playListId", 4);
        hashMap.put("videoCount", 5);
        hashMap.put("videoKeyUrl", 6);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static PlayList getDefaultInstance() {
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
        if (obj == null || PlayList.class != obj.getClass()) {
            return false;
        }
        PlayList playList = (PlayList) obj;
        if (a(this.title, playList.title) && a(this.author, playList.author) && a(this.picture, playList.picture) && a(this.playListId, playList.playListId) && a(this.videoCount, playList.videoCount) && a(this.videoKeyUrl, playList.videoKeyUrl)) {
            return true;
        }
        return false;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "title";
            case 2:
                return "author";
            case 3:
                return "picture";
            case 4:
                return "playListId";
            case 5:
                return "videoCount";
            case 6:
                return "videoKeyUrl";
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

    public Picture getPicture() {
        return this.picture;
    }

    public String getPlayListId() {
        return this.playListId;
    }

    public String getTitle() {
        return this.title;
    }

    public Integer getVideoCount() {
        return this.videoCount;
    }

    public String getVideoKeyUrl() {
        return this.videoKeyUrl;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.title, this.author, this.picture, this.playListId, this.videoCount, this.videoKeyUrl});
    }

    @Override // o.vu6
    public boolean isInitialized(PlayList playList) {
        return true;
    }

    public String messageFullName() {
        return PlayList.class.getName();
    }

    public String messageName() {
        return PlayList.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public void setPicture(Picture picture) {
        this.picture = picture;
    }

    public void setPlayListId(String str) {
        this.playListId = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVideoCount(Integer num) {
        this.videoCount = num;
    }

    public void setVideoKeyUrl(String str) {
        this.videoKeyUrl = str;
    }

    public String toString() {
        return "PlayList{title=" + this.title + ", author=" + this.author + ", picture=" + this.picture + ", playListId=" + this.playListId + ", videoCount=" + this.videoCount + ", videoKeyUrl=" + this.videoKeyUrl + '}';
    }

    public Class<PlayList> typeClass() {
        return PlayList.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, PlayList playList) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    playList.title = pm3Var.readString();
                    break;
                case 2:
                    playList.author = pm3Var.readString();
                    break;
                case 3:
                    playList.picture = (Picture) pm3Var.c(playList.picture, Picture.getSchema());
                    break;
                case 4:
                    playList.playListId = pm3Var.readString();
                    break;
                case 5:
                    playList.videoCount = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 6:
                    playList.videoKeyUrl = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public PlayList newMessage() {
        return new PlayList();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, PlayList playList) throws IOException {
        String str = playList.title;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = playList.author;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        Picture picture = playList.picture;
        if (picture != null) {
            xj5Var.d(3, picture, Picture.getSchema(), false);
        }
        String str3 = playList.playListId;
        if (str3 != null) {
            xj5Var.h(4, str3, false);
        }
        Integer num = playList.videoCount;
        if (num != null) {
            xj5Var.f(5, num.intValue(), false);
        }
        String str4 = playList.videoKeyUrl;
        if (str4 != null) {
            xj5Var.h(6, str4, false);
        }
    }
}
