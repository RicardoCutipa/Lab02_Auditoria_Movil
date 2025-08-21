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
public final class SingleSong implements Externalizable, dr4, vu6 {
    static final SingleSong DEFAULT_INSTANCE = new SingleSong();
    private static final HashMap<String, Integer> __fieldMap;
    private AlbumMeta albumMeta;
    private ArtistMeta artistMeta;
    private SongMeta songMeta;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("songMeta", 1);
        hashMap.put("albumMeta", 2);
        hashMap.put("artistMeta", 3);
    }

    public SingleSong() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SingleSong getDefaultInstance() {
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
        if (obj == null || SingleSong.class != obj.getClass()) {
            return false;
        }
        SingleSong singleSong = (SingleSong) obj;
        if (a(this.songMeta, singleSong.songMeta) && a(this.albumMeta, singleSong.albumMeta) && a(this.artistMeta, singleSong.artistMeta)) {
            return true;
        }
        return false;
    }

    public AlbumMeta getAlbumMeta() {
        return this.albumMeta;
    }

    public ArtistMeta getArtistMeta() {
        return this.artistMeta;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return "artistMeta";
            }
            return "albumMeta";
        }
        return "songMeta";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public SongMeta getSongMeta() {
        return this.songMeta;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.songMeta, this.albumMeta, this.artistMeta});
    }

    public String messageFullName() {
        return SingleSong.class.getName();
    }

    public String messageName() {
        return SingleSong.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAlbumMeta(AlbumMeta albumMeta) {
        this.albumMeta = albumMeta;
    }

    public void setArtistMeta(ArtistMeta artistMeta) {
        this.artistMeta = artistMeta;
    }

    public void setSongMeta(SongMeta songMeta) {
        this.songMeta = songMeta;
    }

    public String toString() {
        return "SingleSong{songMeta=" + this.songMeta + ", albumMeta=" + this.albumMeta + ", artistMeta=" + this.artistMeta + '}';
    }

    public Class<SingleSong> typeClass() {
        return SingleSong.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public SingleSong(SongMeta songMeta) {
        this.songMeta = songMeta;
    }

    @Override // o.vu6
    public boolean isInitialized(SingleSong singleSong) {
        return singleSong.songMeta != null;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SingleSong singleSong) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                singleSong.songMeta = (SongMeta) pm3Var.c(singleSong.songMeta, SongMeta.getSchema());
            } else if (b == 2) {
                singleSong.albumMeta = (AlbumMeta) pm3Var.c(singleSong.albumMeta, AlbumMeta.getSchema());
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                singleSong.artistMeta = (ArtistMeta) pm3Var.c(singleSong.artistMeta, ArtistMeta.getSchema());
            }
        }
    }

    @Override // o.vu6
    public SingleSong newMessage() {
        return new SingleSong();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SingleSong singleSong) throws IOException {
        SongMeta songMeta = singleSong.songMeta;
        if (songMeta != null) {
            xj5Var.d(1, songMeta, SongMeta.getSchema(), false);
            AlbumMeta albumMeta = singleSong.albumMeta;
            if (albumMeta != null) {
                xj5Var.d(2, albumMeta, AlbumMeta.getSchema(), false);
            }
            ArtistMeta artistMeta = singleSong.artistMeta;
            if (artistMeta != null) {
                xj5Var.d(3, artistMeta, ArtistMeta.getSchema(), false);
                return;
            }
            return;
        }
        throw new UninitializedMessageException(singleSong);
    }
}
