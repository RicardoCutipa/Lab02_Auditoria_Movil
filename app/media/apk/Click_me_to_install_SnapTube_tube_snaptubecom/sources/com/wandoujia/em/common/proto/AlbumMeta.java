package com.wandoujia.em.common.proto;

import io.protostuff.UninitializedMessageException;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class AlbumMeta implements Externalizable, dr4, vu6 {
    static final AlbumMeta DEFAULT_INSTANCE = new AlbumMeta();
    private static final HashMap<String, Integer> __fieldMap;
    private String albumAlias;
    private List<String> albumGenre;
    private Integer albumId;
    private String albumIntro;
    private Integer artistId;
    private String artistName;
    private Photo photo;
    private Long publishDate;
    private String publishDateStr;
    private Integer songCount;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("albumId", 1);
        hashMap.put("albumAlias", 2);
        hashMap.put("photo", 3);
        hashMap.put("albumGenre", 4);
        hashMap.put("albumIntro", 5);
        hashMap.put("publishDate", 6);
        hashMap.put("songCount", 7);
        hashMap.put("publishDateStr", 8);
        hashMap.put("artistId", 9);
        hashMap.put("artistName", 10);
    }

    public AlbumMeta() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static AlbumMeta getDefaultInstance() {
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
        if (obj == null || AlbumMeta.class != obj.getClass()) {
            return false;
        }
        AlbumMeta albumMeta = (AlbumMeta) obj;
        if (a(this.albumId, albumMeta.albumId) && a(this.albumAlias, albumMeta.albumAlias) && a(this.photo, albumMeta.photo) && a(this.albumGenre, albumMeta.albumGenre) && a(this.albumIntro, albumMeta.albumIntro) && a(this.publishDate, albumMeta.publishDate) && a(this.songCount, albumMeta.songCount) && a(this.publishDateStr, albumMeta.publishDateStr) && a(this.artistId, albumMeta.artistId) && a(this.artistName, albumMeta.artistName)) {
            return true;
        }
        return false;
    }

    public String getAlbumAlias() {
        return this.albumAlias;
    }

    public List<String> getAlbumGenreList() {
        return this.albumGenre;
    }

    public Integer getAlbumId() {
        return this.albumId;
    }

    public String getAlbumIntro() {
        return this.albumIntro;
    }

    public Integer getArtistId() {
        return this.artistId;
    }

    public String getArtistName() {
        return this.artistName;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "albumId";
            case 2:
                return "albumAlias";
            case 3:
                return "photo";
            case 4:
                return "albumGenre";
            case 5:
                return "albumIntro";
            case 6:
                return "publishDate";
            case 7:
                return "songCount";
            case 8:
                return "publishDateStr";
            case 9:
                return "artistId";
            case 10:
                return "artistName";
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

    public Long getPublishDate() {
        return this.publishDate;
    }

    public String getPublishDateStr() {
        return this.publishDateStr;
    }

    public Integer getSongCount() {
        return this.songCount;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.albumId, this.albumAlias, this.photo, this.albumGenre, this.albumIntro, this.publishDate, this.songCount, this.publishDateStr, this.artistId, this.artistName});
    }

    public String messageFullName() {
        return AlbumMeta.class.getName();
    }

    public String messageName() {
        return AlbumMeta.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAlbumAlias(String str) {
        this.albumAlias = str;
    }

    public void setAlbumGenreList(List<String> list) {
        this.albumGenre = list;
    }

    public void setAlbumId(Integer num) {
        this.albumId = num;
    }

    public void setAlbumIntro(String str) {
        this.albumIntro = str;
    }

    public void setArtistId(Integer num) {
        this.artistId = num;
    }

    public void setArtistName(String str) {
        this.artistName = str;
    }

    public void setPhoto(Photo photo) {
        this.photo = photo;
    }

    public void setPublishDate(Long l) {
        this.publishDate = l;
    }

    public void setPublishDateStr(String str) {
        this.publishDateStr = str;
    }

    public void setSongCount(Integer num) {
        this.songCount = num;
    }

    public String toString() {
        return "AlbumMeta{albumId=" + this.albumId + ", albumAlias=" + this.albumAlias + ", photo=" + this.photo + ", albumGenre=" + this.albumGenre + ", albumIntro=" + this.albumIntro + ", publishDate=" + this.publishDate + ", songCount=" + this.songCount + ", publishDateStr=" + this.publishDateStr + ", artistId=" + this.artistId + ", artistName=" + this.artistName + '}';
    }

    public Class<AlbumMeta> typeClass() {
        return AlbumMeta.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public AlbumMeta(Integer num, String str) {
        this.albumId = num;
        this.albumAlias = str;
    }

    @Override // o.vu6
    public boolean isInitialized(AlbumMeta albumMeta) {
        return (albumMeta.albumId == null || albumMeta.albumAlias == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, AlbumMeta albumMeta) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    albumMeta.albumId = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 2:
                    albumMeta.albumAlias = pm3Var.readString();
                    break;
                case 3:
                    albumMeta.photo = (Photo) pm3Var.c(albumMeta.photo, Photo.getSchema());
                    break;
                case 4:
                    if (albumMeta.albumGenre == null) {
                        albumMeta.albumGenre = new ArrayList();
                    }
                    albumMeta.albumGenre.add(pm3Var.readString());
                    break;
                case 5:
                    albumMeta.albumIntro = pm3Var.readString();
                    break;
                case 6:
                    albumMeta.publishDate = Long.valueOf(pm3Var.readInt64());
                    break;
                case 7:
                    albumMeta.songCount = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 8:
                    albumMeta.publishDateStr = pm3Var.readString();
                    break;
                case 9:
                    albumMeta.artistId = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 10:
                    albumMeta.artistName = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public AlbumMeta newMessage() {
        return new AlbumMeta();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, AlbumMeta albumMeta) throws IOException {
        Integer num = albumMeta.albumId;
        if (num != null) {
            xj5Var.f(1, num.intValue(), false);
            String str = albumMeta.albumAlias;
            if (str != null) {
                xj5Var.h(2, str, false);
                Photo photo = albumMeta.photo;
                if (photo != null) {
                    xj5Var.d(3, photo, Photo.getSchema(), false);
                }
                List<String> list = albumMeta.albumGenre;
                if (list != null) {
                    for (String str2 : list) {
                        if (str2 != null) {
                            xj5Var.h(4, str2, true);
                        }
                    }
                }
                String str3 = albumMeta.albumIntro;
                if (str3 != null) {
                    xj5Var.h(5, str3, false);
                }
                Long l = albumMeta.publishDate;
                if (l != null) {
                    xj5Var.b(6, l.longValue(), false);
                }
                Integer num2 = albumMeta.songCount;
                if (num2 != null) {
                    xj5Var.f(7, num2.intValue(), false);
                }
                String str4 = albumMeta.publishDateStr;
                if (str4 != null) {
                    xj5Var.h(8, str4, false);
                }
                Integer num3 = albumMeta.artistId;
                if (num3 != null) {
                    xj5Var.f(9, num3.intValue(), false);
                }
                String str5 = albumMeta.artistName;
                if (str5 != null) {
                    xj5Var.h(10, str5, false);
                    return;
                }
                return;
            }
            throw new UninitializedMessageException(albumMeta);
        }
        throw new UninitializedMessageException(albumMeta);
    }
}
