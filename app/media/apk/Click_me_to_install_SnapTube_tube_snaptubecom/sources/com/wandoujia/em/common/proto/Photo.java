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
public final class Photo implements Externalizable, dr4, vu6 {
    static final Photo DEFAULT_INSTANCE = new Photo();
    private static final HashMap<String, Integer> __fieldMap;
    private String album_120_180;
    private String album_375_120;
    private String artist_50_50;
    private String artist_80_80;
    private String song_120_50;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("artist_80_80", 1);
        hashMap.put("song_120_50", 2);
        hashMap.put("album_120_180", 3);
        hashMap.put("album_375_120", 4);
        hashMap.put("artist_50_50", 5);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Photo getDefaultInstance() {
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
        if (obj == null || Photo.class != obj.getClass()) {
            return false;
        }
        Photo photo = (Photo) obj;
        if (a(this.artist_80_80, photo.artist_80_80) && a(this.song_120_50, photo.song_120_50) && a(this.album_120_180, photo.album_120_180) && a(this.album_375_120, photo.album_375_120) && a(this.artist_50_50, photo.artist_50_50)) {
            return true;
        }
        return false;
    }

    public String getAlbum_120_180() {
        return this.album_120_180;
    }

    public String getAlbum_375_120() {
        return this.album_375_120;
    }

    public String getArtist_50_50() {
        return this.artist_50_50;
    }

    public String getArtist_80_80() {
        return this.artist_80_80;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return null;
                        }
                        return "artist_50_50";
                    }
                    return "album_375_120";
                }
                return "album_120_180";
            }
            return "song_120_50";
        }
        return "artist_80_80";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getSong_120_50() {
        return this.song_120_50;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.artist_80_80, this.song_120_50, this.album_120_180, this.album_375_120, this.artist_50_50});
    }

    @Override // o.vu6
    public boolean isInitialized(Photo photo) {
        return true;
    }

    public String messageFullName() {
        return Photo.class.getName();
    }

    public String messageName() {
        return Photo.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAlbum_120_180(String str) {
        this.album_120_180 = str;
    }

    public void setAlbum_375_120(String str) {
        this.album_375_120 = str;
    }

    public void setArtist_50_50(String str) {
        this.artist_50_50 = str;
    }

    public void setArtist_80_80(String str) {
        this.artist_80_80 = str;
    }

    public void setSong_120_50(String str) {
        this.song_120_50 = str;
    }

    public String toString() {
        return "Photo{artist_80_80=" + this.artist_80_80 + ", song_120_50=" + this.song_120_50 + ", album_120_180=" + this.album_120_180 + ", album_375_120=" + this.album_375_120 + ", artist_50_50=" + this.artist_50_50 + '}';
    }

    public Class<Photo> typeClass() {
        return Photo.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Photo photo) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                photo.artist_80_80 = pm3Var.readString();
            } else if (b == 2) {
                photo.song_120_50 = pm3Var.readString();
            } else if (b == 3) {
                photo.album_120_180 = pm3Var.readString();
            } else if (b == 4) {
                photo.album_375_120 = pm3Var.readString();
            } else if (b != 5) {
                pm3Var.a(b, this);
            } else {
                photo.artist_50_50 = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public Photo newMessage() {
        return new Photo();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Photo photo) throws IOException {
        String str = photo.artist_80_80;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = photo.song_120_50;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        String str3 = photo.album_120_180;
        if (str3 != null) {
            xj5Var.h(3, str3, false);
        }
        String str4 = photo.album_375_120;
        if (str4 != null) {
            xj5Var.h(4, str4, false);
        }
        String str5 = photo.artist_50_50;
        if (str5 != null) {
            xj5Var.h(5, str5, false);
        }
    }
}
