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
public final class HeroMix implements Externalizable, dr4, vu6 {
    static final HeroMix DEFAULT_INSTANCE = new HeroMix();
    private static final HashMap<String, Integer> __fieldMap;
    private Picture bottomRightThumbnail;
    private String callToActionButton;
    private Picture leftThumbnail;
    private String playlistId;
    private Picture topRightThumbnail;
    private String url;
    private String videoId;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("url", 1);
        hashMap.put(IntentUtil.KEY_SNAPTUBE_VIDEO_ID, 2);
        hashMap.put("playlistId", 3);
        hashMap.put("leftThumbnail", 4);
        hashMap.put("topRightThumbnail", 5);
        hashMap.put("bottomRightThumbnail", 6);
        hashMap.put("callToActionButton", 7);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static HeroMix getDefaultInstance() {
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
        if (obj == null || HeroMix.class != obj.getClass()) {
            return false;
        }
        HeroMix heroMix = (HeroMix) obj;
        if (a(this.url, heroMix.url) && a(this.videoId, heroMix.videoId) && a(this.playlistId, heroMix.playlistId) && a(this.leftThumbnail, heroMix.leftThumbnail) && a(this.topRightThumbnail, heroMix.topRightThumbnail) && a(this.bottomRightThumbnail, heroMix.bottomRightThumbnail) && a(this.callToActionButton, heroMix.callToActionButton)) {
            return true;
        }
        return false;
    }

    public Picture getBottomRightThumbnail() {
        return this.bottomRightThumbnail;
    }

    public String getCallToActionButton() {
        return this.callToActionButton;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "url";
            case 2:
                return IntentUtil.KEY_SNAPTUBE_VIDEO_ID;
            case 3:
                return "playlistId";
            case 4:
                return "leftThumbnail";
            case 5:
                return "topRightThumbnail";
            case 6:
                return "bottomRightThumbnail";
            case 7:
                return "callToActionButton";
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

    public Picture getLeftThumbnail() {
        return this.leftThumbnail;
    }

    public String getPlaylistId() {
        return this.playlistId;
    }

    public Picture getTopRightThumbnail() {
        return this.topRightThumbnail;
    }

    public String getUrl() {
        return this.url;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.url, this.videoId, this.playlistId, this.leftThumbnail, this.topRightThumbnail, this.bottomRightThumbnail, this.callToActionButton});
    }

    @Override // o.vu6
    public boolean isInitialized(HeroMix heroMix) {
        return true;
    }

    public String messageFullName() {
        return HeroMix.class.getName();
    }

    public String messageName() {
        return HeroMix.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setBottomRightThumbnail(Picture picture) {
        this.bottomRightThumbnail = picture;
    }

    public void setCallToActionButton(String str) {
        this.callToActionButton = str;
    }

    public void setLeftThumbnail(Picture picture) {
        this.leftThumbnail = picture;
    }

    public void setPlaylistId(String str) {
        this.playlistId = str;
    }

    public void setTopRightThumbnail(Picture picture) {
        this.topRightThumbnail = picture;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }

    public String toString() {
        return "HeroMix{url=" + this.url + ", videoId=" + this.videoId + ", playlistId=" + this.playlistId + ", leftThumbnail=" + this.leftThumbnail + ", topRightThumbnail=" + this.topRightThumbnail + ", bottomRightThumbnail=" + this.bottomRightThumbnail + ", callToActionButton=" + this.callToActionButton + '}';
    }

    public Class<HeroMix> typeClass() {
        return HeroMix.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, HeroMix heroMix) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    heroMix.url = pm3Var.readString();
                    break;
                case 2:
                    heroMix.videoId = pm3Var.readString();
                    break;
                case 3:
                    heroMix.playlistId = pm3Var.readString();
                    break;
                case 4:
                    heroMix.leftThumbnail = (Picture) pm3Var.c(heroMix.leftThumbnail, Picture.getSchema());
                    break;
                case 5:
                    heroMix.topRightThumbnail = (Picture) pm3Var.c(heroMix.topRightThumbnail, Picture.getSchema());
                    break;
                case 6:
                    heroMix.bottomRightThumbnail = (Picture) pm3Var.c(heroMix.bottomRightThumbnail, Picture.getSchema());
                    break;
                case 7:
                    heroMix.callToActionButton = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public HeroMix newMessage() {
        return new HeroMix();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, HeroMix heroMix) throws IOException {
        String str = heroMix.url;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = heroMix.videoId;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        String str3 = heroMix.playlistId;
        if (str3 != null) {
            xj5Var.h(3, str3, false);
        }
        Picture picture = heroMix.leftThumbnail;
        if (picture != null) {
            xj5Var.d(4, picture, Picture.getSchema(), false);
        }
        Picture picture2 = heroMix.topRightThumbnail;
        if (picture2 != null) {
            xj5Var.d(5, picture2, Picture.getSchema(), false);
        }
        Picture picture3 = heroMix.bottomRightThumbnail;
        if (picture3 != null) {
            xj5Var.d(6, picture3, Picture.getSchema(), false);
        }
        String str4 = heroMix.callToActionButton;
        if (str4 != null) {
            xj5Var.h(7, str4, false);
        }
    }
}
