package com.wandoujia.em.common.proto.video;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Arrays;
import java.util.HashMap;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class MusicMetaBean implements Externalizable, dr4, vu6 {
    static final MusicMetaBean DEFAULT_INSTANCE = new MusicMetaBean();
    private static final HashMap<String, Integer> __fieldMap;
    private String album;
    private String artist;
    private String artwork;
    private String audioId;
    private String genre;
    private String lyric;
    private String provider;
    private String providerLink;
    private String providerName;
    private String title;
    private String year;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put(MediationEventBus.PARAM_PROVIDER, 1);
        hashMap.put("providerName", 2);
        hashMap.put("providerLink", 3);
        hashMap.put("title", 4);
        hashMap.put("artist", 5);
        hashMap.put("album", 6);
        hashMap.put("year", 7);
        hashMap.put("genre", 8);
        hashMap.put("lyric", 9);
        hashMap.put("artwork", 10);
        hashMap.put("audioId", 11);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static MusicMetaBean getDefaultInstance() {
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
        if (obj == null || MusicMetaBean.class != obj.getClass()) {
            return false;
        }
        MusicMetaBean musicMetaBean = (MusicMetaBean) obj;
        if (a(this.provider, musicMetaBean.provider) && a(this.providerName, musicMetaBean.providerName) && a(this.providerLink, musicMetaBean.providerLink) && a(this.title, musicMetaBean.title) && a(this.artist, musicMetaBean.artist) && a(this.album, musicMetaBean.album) && a(this.year, musicMetaBean.year) && a(this.genre, musicMetaBean.genre) && a(this.lyric, musicMetaBean.lyric) && a(this.artwork, musicMetaBean.artwork) && a(this.audioId, musicMetaBean.audioId)) {
            return true;
        }
        return false;
    }

    public String getAlbum() {
        return this.album;
    }

    public String getArtist() {
        return this.artist;
    }

    public String getArtwork() {
        return this.artwork;
    }

    public String getAudioId() {
        return this.audioId;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return MediationEventBus.PARAM_PROVIDER;
            case 2:
                return "providerName";
            case 3:
                return "providerLink";
            case 4:
                return "title";
            case 5:
                return "artist";
            case 6:
                return "album";
            case 7:
                return "year";
            case 8:
                return "genre";
            case 9:
                return "lyric";
            case 10:
                return "artwork";
            case 11:
                return "audioId";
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

    public String getGenre() {
        return this.genre;
    }

    public String getLyric() {
        return this.lyric;
    }

    public String getProvider() {
        return this.provider;
    }

    public String getProviderLink() {
        return this.providerLink;
    }

    public String getProviderName() {
        return this.providerName;
    }

    public String getTitle() {
        return this.title;
    }

    public String getYear() {
        return this.year;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.provider, this.providerName, this.providerLink, this.title, this.artist, this.album, this.year, this.genre, this.lyric, this.artwork, this.audioId});
    }

    @Override // o.vu6
    public boolean isInitialized(MusicMetaBean musicMetaBean) {
        return true;
    }

    public String messageFullName() {
        return MusicMetaBean.class.getName();
    }

    public String messageName() {
        return MusicMetaBean.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAlbum(String str) {
        this.album = str;
    }

    public void setArtist(String str) {
        this.artist = str;
    }

    public void setArtwork(String str) {
        this.artwork = str;
    }

    public void setAudioId(String str) {
        this.audioId = str;
    }

    public void setGenre(String str) {
        this.genre = str;
    }

    public void setLyric(String str) {
        this.lyric = str;
    }

    public void setProvider(String str) {
        this.provider = str;
    }

    public void setProviderLink(String str) {
        this.providerLink = str;
    }

    public void setProviderName(String str) {
        this.providerName = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setYear(String str) {
        this.year = str;
    }

    public String toString() {
        return "MusicMetaBean{provider=" + this.provider + ", providerName=" + this.providerName + ", providerLink=" + this.providerLink + ", title=" + this.title + ", artist=" + this.artist + ", album=" + this.album + ", year=" + this.year + ", genre=" + this.genre + ", lyric=" + this.lyric + ", artwork=" + this.artwork + ", audioId=" + this.audioId + '}';
    }

    public Class<MusicMetaBean> typeClass() {
        return MusicMetaBean.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, MusicMetaBean musicMetaBean) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    musicMetaBean.provider = pm3Var.readString();
                    break;
                case 2:
                    musicMetaBean.providerName = pm3Var.readString();
                    break;
                case 3:
                    musicMetaBean.providerLink = pm3Var.readString();
                    break;
                case 4:
                    musicMetaBean.title = pm3Var.readString();
                    break;
                case 5:
                    musicMetaBean.artist = pm3Var.readString();
                    break;
                case 6:
                    musicMetaBean.album = pm3Var.readString();
                    break;
                case 7:
                    musicMetaBean.year = pm3Var.readString();
                    break;
                case 8:
                    musicMetaBean.genre = pm3Var.readString();
                    break;
                case 9:
                    musicMetaBean.lyric = pm3Var.readString();
                    break;
                case 10:
                    musicMetaBean.artwork = pm3Var.readString();
                    break;
                case 11:
                    musicMetaBean.audioId = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public MusicMetaBean newMessage() {
        return new MusicMetaBean();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, MusicMetaBean musicMetaBean) throws IOException {
        String str = musicMetaBean.provider;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = musicMetaBean.providerName;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        String str3 = musicMetaBean.providerLink;
        if (str3 != null) {
            xj5Var.h(3, str3, false);
        }
        String str4 = musicMetaBean.title;
        if (str4 != null) {
            xj5Var.h(4, str4, false);
        }
        String str5 = musicMetaBean.artist;
        if (str5 != null) {
            xj5Var.h(5, str5, false);
        }
        String str6 = musicMetaBean.album;
        if (str6 != null) {
            xj5Var.h(6, str6, false);
        }
        String str7 = musicMetaBean.year;
        if (str7 != null) {
            xj5Var.h(7, str7, false);
        }
        String str8 = musicMetaBean.genre;
        if (str8 != null) {
            xj5Var.h(8, str8, false);
        }
        String str9 = musicMetaBean.lyric;
        if (str9 != null) {
            xj5Var.h(9, str9, false);
        }
        String str10 = musicMetaBean.artwork;
        if (str10 != null) {
            xj5Var.h(10, str10, false);
        }
        String str11 = musicMetaBean.audioId;
        if (str11 != null) {
            xj5Var.h(11, str11, false);
        }
    }
}
