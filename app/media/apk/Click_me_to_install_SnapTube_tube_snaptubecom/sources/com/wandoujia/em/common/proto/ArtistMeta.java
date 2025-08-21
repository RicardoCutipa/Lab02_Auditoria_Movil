package com.wandoujia.em.common.proto;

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
public final class ArtistMeta implements Externalizable, dr4, vu6 {
    static final ArtistMeta DEFAULT_INSTANCE = new ArtistMeta();
    private static final HashMap<String, Integer> __fieldMap;
    private String artistAlias;
    private String artistBorn;
    private String artistHeight;
    private Integer artistId;
    private String artistIntro;
    private Photo photo;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("artistId", 1);
        hashMap.put("artistAlias", 2);
        hashMap.put("photo", 3);
        hashMap.put("artistIntro", 4);
        hashMap.put("artistBorn", 5);
        hashMap.put("artistHeight", 6);
    }

    public ArtistMeta() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static ArtistMeta getDefaultInstance() {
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
        if (obj == null || ArtistMeta.class != obj.getClass()) {
            return false;
        }
        ArtistMeta artistMeta = (ArtistMeta) obj;
        if (a(this.artistId, artistMeta.artistId) && a(this.artistAlias, artistMeta.artistAlias) && a(this.photo, artistMeta.photo) && a(this.artistIntro, artistMeta.artistIntro) && a(this.artistBorn, artistMeta.artistBorn) && a(this.artistHeight, artistMeta.artistHeight)) {
            return true;
        }
        return false;
    }

    public String getArtistAlias() {
        return this.artistAlias;
    }

    public String getArtistBorn() {
        return this.artistBorn;
    }

    public String getArtistHeight() {
        return this.artistHeight;
    }

    public Integer getArtistId() {
        return this.artistId;
    }

    public String getArtistIntro() {
        return this.artistIntro;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "artistId";
            case 2:
                return "artistAlias";
            case 3:
                return "photo";
            case 4:
                return "artistIntro";
            case 5:
                return "artistBorn";
            case 6:
                return "artistHeight";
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

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.artistId, this.artistAlias, this.photo, this.artistIntro, this.artistBorn, this.artistHeight});
    }

    public String messageFullName() {
        return ArtistMeta.class.getName();
    }

    public String messageName() {
        return ArtistMeta.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setArtistAlias(String str) {
        this.artistAlias = str;
    }

    public void setArtistBorn(String str) {
        this.artistBorn = str;
    }

    public void setArtistHeight(String str) {
        this.artistHeight = str;
    }

    public void setArtistId(Integer num) {
        this.artistId = num;
    }

    public void setArtistIntro(String str) {
        this.artistIntro = str;
    }

    public void setPhoto(Photo photo) {
        this.photo = photo;
    }

    public String toString() {
        return "ArtistMeta{artistId=" + this.artistId + ", artistAlias=" + this.artistAlias + ", photo=" + this.photo + ", artistIntro=" + this.artistIntro + ", artistBorn=" + this.artistBorn + ", artistHeight=" + this.artistHeight + '}';
    }

    public Class<ArtistMeta> typeClass() {
        return ArtistMeta.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public ArtistMeta(Integer num, String str) {
        this.artistId = num;
        this.artistAlias = str;
    }

    @Override // o.vu6
    public boolean isInitialized(ArtistMeta artistMeta) {
        return (artistMeta.artistId == null || artistMeta.artistAlias == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, ArtistMeta artistMeta) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    artistMeta.artistId = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 2:
                    artistMeta.artistAlias = pm3Var.readString();
                    break;
                case 3:
                    artistMeta.photo = (Photo) pm3Var.c(artistMeta.photo, Photo.getSchema());
                    break;
                case 4:
                    artistMeta.artistIntro = pm3Var.readString();
                    break;
                case 5:
                    artistMeta.artistBorn = pm3Var.readString();
                    break;
                case 6:
                    artistMeta.artistHeight = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public ArtistMeta newMessage() {
        return new ArtistMeta();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, ArtistMeta artistMeta) throws IOException {
        Integer num = artistMeta.artistId;
        if (num != null) {
            xj5Var.f(1, num.intValue(), false);
            String str = artistMeta.artistAlias;
            if (str != null) {
                xj5Var.h(2, str, false);
                Photo photo = artistMeta.photo;
                if (photo != null) {
                    xj5Var.d(3, photo, Photo.getSchema(), false);
                }
                String str2 = artistMeta.artistIntro;
                if (str2 != null) {
                    xj5Var.h(4, str2, false);
                }
                String str3 = artistMeta.artistBorn;
                if (str3 != null) {
                    xj5Var.h(5, str3, false);
                }
                String str4 = artistMeta.artistHeight;
                if (str4 != null) {
                    xj5Var.h(6, str4, false);
                    return;
                }
                return;
            }
            throw new UninitializedMessageException(artistMeta);
        }
        throw new UninitializedMessageException(artistMeta);
    }
}
