package com.wandoujia.em.common.proto;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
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
public final class SingleHeroMix implements Externalizable, dr4, vu6 {
    static final SingleHeroMix DEFAULT_INSTANCE = new SingleHeroMix();
    private static final HashMap<String, Integer> __fieldMap;
    private String callToActionButton;
    private String playlistId;
    private Picture thumbnail;
    private String url;
    private String videoId;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("url", 1);
        hashMap.put(IntentUtil.KEY_SNAPTUBE_VIDEO_ID, 2);
        hashMap.put("playlistId", 3);
        hashMap.put(Format.Fields.THUMBNAIL, 4);
        hashMap.put("callToActionButton", 5);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SingleHeroMix getDefaultInstance() {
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
        if (obj == null || SingleHeroMix.class != obj.getClass()) {
            return false;
        }
        SingleHeroMix singleHeroMix = (SingleHeroMix) obj;
        if (a(this.url, singleHeroMix.url) && a(this.videoId, singleHeroMix.videoId) && a(this.playlistId, singleHeroMix.playlistId) && a(this.thumbnail, singleHeroMix.thumbnail) && a(this.callToActionButton, singleHeroMix.callToActionButton)) {
            return true;
        }
        return false;
    }

    public String getCallToActionButton() {
        return this.callToActionButton;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return null;
                        }
                        return "callToActionButton";
                    }
                    return Format.Fields.THUMBNAIL;
                }
                return "playlistId";
            }
            return IntentUtil.KEY_SNAPTUBE_VIDEO_ID;
        }
        return "url";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getPlaylistId() {
        return this.playlistId;
    }

    public Picture getThumbnail() {
        return this.thumbnail;
    }

    public String getUrl() {
        return this.url;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.url, this.videoId, this.playlistId, this.thumbnail, this.callToActionButton});
    }

    @Override // o.vu6
    public boolean isInitialized(SingleHeroMix singleHeroMix) {
        return true;
    }

    public String messageFullName() {
        return SingleHeroMix.class.getName();
    }

    public String messageName() {
        return SingleHeroMix.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setCallToActionButton(String str) {
        this.callToActionButton = str;
    }

    public void setPlaylistId(String str) {
        this.playlistId = str;
    }

    public void setThumbnail(Picture picture) {
        this.thumbnail = picture;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }

    public String toString() {
        return "SingleHeroMix{url=" + this.url + ", videoId=" + this.videoId + ", playlistId=" + this.playlistId + ", thumbnail=" + this.thumbnail + ", callToActionButton=" + this.callToActionButton + '}';
    }

    public Class<SingleHeroMix> typeClass() {
        return SingleHeroMix.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SingleHeroMix singleHeroMix) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                singleHeroMix.url = pm3Var.readString();
            } else if (b == 2) {
                singleHeroMix.videoId = pm3Var.readString();
            } else if (b == 3) {
                singleHeroMix.playlistId = pm3Var.readString();
            } else if (b == 4) {
                singleHeroMix.thumbnail = (Picture) pm3Var.c(singleHeroMix.thumbnail, Picture.getSchema());
            } else if (b != 5) {
                pm3Var.a(b, this);
            } else {
                singleHeroMix.callToActionButton = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public SingleHeroMix newMessage() {
        return new SingleHeroMix();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SingleHeroMix singleHeroMix) throws IOException {
        String str = singleHeroMix.url;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = singleHeroMix.videoId;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        String str3 = singleHeroMix.playlistId;
        if (str3 != null) {
            xj5Var.h(3, str3, false);
        }
        Picture picture = singleHeroMix.thumbnail;
        if (picture != null) {
            xj5Var.d(4, picture, Picture.getSchema(), false);
        }
        String str4 = singleHeroMix.callToActionButton;
        if (str4 != null) {
            xj5Var.h(5, str4, false);
        }
    }
}
