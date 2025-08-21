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
public final class Album2 implements Externalizable, dr4, vu6 {
    static final Album2 DEFAULT_INSTANCE = new Album2();
    private static final HashMap<String, Integer> __fieldMap;
    private String playlistId;
    private Picture thumbnail;
    private String title;
    private String url;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("playlistId", 1);
        hashMap.put("title", 2);
        hashMap.put(Format.Fields.THUMBNAIL, 3);
        hashMap.put("url", 4);
    }

    public static Album2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static vu6 getSchema() {
        return DEFAULT_INSTANCE;
    }

    public final boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    @Override // o.dr4
    public vu6 cachedSchema() {
        return DEFAULT_INSTANCE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Album2.class != obj.getClass()) {
            return false;
        }
        Album2 album2 = (Album2) obj;
        if (a(this.playlistId, album2.playlistId) && a(this.title, album2.title) && a(this.thumbnail, album2.thumbnail) && a(this.url, album2.url)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "url";
                }
                return Format.Fields.THUMBNAIL;
            }
            return "title";
        }
        return "playlistId";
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

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.playlistId, this.title, this.thumbnail, this.url});
    }

    @Override // o.vu6
    public boolean isInitialized(Album2 album2) {
        return true;
    }

    public String messageFullName() {
        return Album2.class.getName();
    }

    public String messageName() {
        return Album2.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setPlaylistId(String str) {
        this.playlistId = str;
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

    public String toString() {
        return "Album2{playlistId=" + this.playlistId + ", title=" + this.title + ", thumbnail=" + this.thumbnail + ", url=" + this.url + '}';
    }

    public Class<Album2> typeClass() {
        return Album2.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Album2 album2) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                album2.playlistId = pm3Var.readString();
            } else if (b == 2) {
                album2.title = pm3Var.readString();
            } else if (b == 3) {
                album2.thumbnail = (Picture) pm3Var.c(album2.thumbnail, Picture.getSchema());
            } else if (b != 4) {
                pm3Var.a(b, this);
            } else {
                album2.url = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public Album2 newMessage() {
        return new Album2();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Album2 album2) throws IOException {
        String str = album2.playlistId;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = album2.title;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        Picture picture = album2.thumbnail;
        if (picture != null) {
            xj5Var.d(3, picture, Picture.getSchema(), false);
        }
        String str3 = album2.url;
        if (str3 != null) {
            xj5Var.h(4, str3, false);
        }
    }
}
