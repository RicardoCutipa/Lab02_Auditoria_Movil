package com.wandoujia.em.common.proto;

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
public final class PlaylistRichHeader implements Externalizable, dr4, vu6 {
    static final PlaylistRichHeader DEFAULT_INSTANCE = new PlaylistRichHeader();
    private static final HashMap<String, Integer> __fieldMap;
    private String subtitle;
    private Picture thumbnail;
    private String title;
    private String url;
    private String videoCountText;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("title", 1);
        hashMap.put("url", 2);
        hashMap.put("subtitle", 3);
        hashMap.put(Format.Fields.THUMBNAIL, 4);
        hashMap.put("videoCountText", 5);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static PlaylistRichHeader getDefaultInstance() {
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
        if (obj == null || PlaylistRichHeader.class != obj.getClass()) {
            return false;
        }
        PlaylistRichHeader playlistRichHeader = (PlaylistRichHeader) obj;
        if (a(this.title, playlistRichHeader.title) && a(this.url, playlistRichHeader.url) && a(this.subtitle, playlistRichHeader.subtitle) && a(this.thumbnail, playlistRichHeader.thumbnail) && a(this.videoCountText, playlistRichHeader.videoCountText)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return null;
                        }
                        return "videoCountText";
                    }
                    return Format.Fields.THUMBNAIL;
                }
                return "subtitle";
            }
            return "url";
        }
        return "title";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public Picture getThumbnail() {
        return this.thumbnail;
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

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.title, this.url, this.subtitle, this.thumbnail, this.videoCountText});
    }

    @Override // o.vu6
    public boolean isInitialized(PlaylistRichHeader playlistRichHeader) {
        return true;
    }

    public String messageFullName() {
        return PlaylistRichHeader.class.getName();
    }

    public String messageName() {
        return PlaylistRichHeader.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public void setThumbnail(Picture picture) {
        this.thumbnail = picture;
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

    public String toString() {
        return "PlaylistRichHeader{title=" + this.title + ", url=" + this.url + ", subtitle=" + this.subtitle + ", thumbnail=" + this.thumbnail + ", videoCountText=" + this.videoCountText + '}';
    }

    public Class<PlaylistRichHeader> typeClass() {
        return PlaylistRichHeader.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, PlaylistRichHeader playlistRichHeader) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                playlistRichHeader.title = pm3Var.readString();
            } else if (b == 2) {
                playlistRichHeader.url = pm3Var.readString();
            } else if (b == 3) {
                playlistRichHeader.subtitle = pm3Var.readString();
            } else if (b == 4) {
                playlistRichHeader.thumbnail = (Picture) pm3Var.c(playlistRichHeader.thumbnail, Picture.getSchema());
            } else if (b != 5) {
                pm3Var.a(b, this);
            } else {
                playlistRichHeader.videoCountText = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public PlaylistRichHeader newMessage() {
        return new PlaylistRichHeader();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, PlaylistRichHeader playlistRichHeader) throws IOException {
        String str = playlistRichHeader.title;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = playlistRichHeader.url;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        String str3 = playlistRichHeader.subtitle;
        if (str3 != null) {
            xj5Var.h(3, str3, false);
        }
        Picture picture = playlistRichHeader.thumbnail;
        if (picture != null) {
            xj5Var.d(4, picture, Picture.getSchema(), false);
        }
        String str4 = playlistRichHeader.videoCountText;
        if (str4 != null) {
            xj5Var.h(5, str4, false);
        }
    }
}
