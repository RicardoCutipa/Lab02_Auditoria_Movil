package com.wandoujia.em.common.proto;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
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
public final class Mix implements Externalizable, dr4, vu6 {
    static final Mix DEFAULT_INSTANCE = new Mix();
    private static final HashMap<String, Integer> __fieldMap;
    private Picture picture;
    private String playlistId;
    private String subtitle;
    private String title;
    private String url;
    private String videoCountText;
    private String videoId;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("playlistId", 1);
        hashMap.put("title", 2);
        hashMap.put("picture", 3);
        hashMap.put("videoCountText", 4);
        hashMap.put("url", 5);
        hashMap.put("subtitle", 6);
        hashMap.put(IntentUtil.KEY_SNAPTUBE_VIDEO_ID, 7);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Mix getDefaultInstance() {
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
        if (obj == null || Mix.class != obj.getClass()) {
            return false;
        }
        Mix mix = (Mix) obj;
        if (a(this.playlistId, mix.playlistId) && a(this.title, mix.title) && a(this.picture, mix.picture) && a(this.videoCountText, mix.videoCountText) && a(this.url, mix.url) && a(this.subtitle, mix.subtitle) && a(this.videoId, mix.videoId)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "playlistId";
            case 2:
                return "title";
            case 3:
                return "picture";
            case 4:
                return "videoCountText";
            case 5:
                return "url";
            case 6:
                return "subtitle";
            case 7:
                return IntentUtil.KEY_SNAPTUBE_VIDEO_ID;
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

    public String getPlaylistId() {
        return this.playlistId;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public String getVideoCountText() {
        return this.videoCountText;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.playlistId, this.title, this.picture, this.videoCountText, this.url, this.subtitle, this.videoId});
    }

    @Override // o.vu6
    public boolean isInitialized(Mix mix) {
        return true;
    }

    public String messageFullName() {
        return Mix.class.getName();
    }

    public String messageName() {
        return Mix.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setPicture(Picture picture) {
        this.picture = picture;
    }

    public void setPlaylistId(String str) {
        this.playlistId = str;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVideoCountText(String str) {
        this.videoCountText = str;
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }

    public String toString() {
        return "Mix{playlistId=" + this.playlistId + ", title=" + this.title + ", picture=" + this.picture + ", videoCountText=" + this.videoCountText + ", url=" + this.url + ", subtitle=" + this.subtitle + ", videoId=" + this.videoId + '}';
    }

    public Class<Mix> typeClass() {
        return Mix.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Mix mix) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    mix.playlistId = pm3Var.readString();
                    break;
                case 2:
                    mix.title = pm3Var.readString();
                    break;
                case 3:
                    mix.picture = (Picture) pm3Var.c(mix.picture, Picture.getSchema());
                    break;
                case 4:
                    mix.videoCountText = pm3Var.readString();
                    break;
                case 5:
                    mix.url = pm3Var.readString();
                    break;
                case 6:
                    mix.subtitle = pm3Var.readString();
                    break;
                case 7:
                    mix.videoId = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public Mix newMessage() {
        return new Mix();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Mix mix) throws IOException {
        String str = mix.playlistId;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = mix.title;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        Picture picture = mix.picture;
        if (picture != null) {
            xj5Var.d(3, picture, Picture.getSchema(), false);
        }
        String str3 = mix.videoCountText;
        if (str3 != null) {
            xj5Var.h(4, str3, false);
        }
        String str4 = mix.url;
        if (str4 != null) {
            xj5Var.h(5, str4, false);
        }
        String str5 = mix.subtitle;
        if (str5 != null) {
            xj5Var.h(6, str5, false);
        }
        String str6 = mix.videoId;
        if (str6 != null) {
            xj5Var.h(7, str6, false);
        }
    }
}
