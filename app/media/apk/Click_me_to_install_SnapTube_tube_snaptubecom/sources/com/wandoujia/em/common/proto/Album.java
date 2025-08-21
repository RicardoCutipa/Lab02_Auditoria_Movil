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
public final class Album implements Externalizable, dr4, vu6 {
    static final Album DEFAULT_INSTANCE = new Album();
    private static final HashMap<String, Integer> __fieldMap;
    private AlbumMeta albumMeta;
    private ArtistMeta artistMeta;
    private AlbumList otherAlbums;
    private AlbumList relatedAlbums;
    private SongList songList;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("albumMeta", 1);
        hashMap.put("artistMeta", 2);
        hashMap.put("songList", 3);
        hashMap.put("otherAlbums", 4);
        hashMap.put("relatedAlbums", 5);
    }

    public Album() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Album getDefaultInstance() {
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
        if (obj == null || Album.class != obj.getClass()) {
            return false;
        }
        Album album = (Album) obj;
        if (a(this.albumMeta, album.albumMeta) && a(this.artistMeta, album.artistMeta) && a(this.songList, album.songList) && a(this.otherAlbums, album.otherAlbums) && a(this.relatedAlbums, album.relatedAlbums)) {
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
                    if (i != 4) {
                        if (i != 5) {
                            return null;
                        }
                        return "relatedAlbums";
                    }
                    return "otherAlbums";
                }
                return "songList";
            }
            return "artistMeta";
        }
        return "albumMeta";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public AlbumList getOtherAlbums() {
        return this.otherAlbums;
    }

    public AlbumList getRelatedAlbums() {
        return this.relatedAlbums;
    }

    public SongList getSongList() {
        return this.songList;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.albumMeta, this.artistMeta, this.songList, this.otherAlbums, this.relatedAlbums});
    }

    public String messageFullName() {
        return Album.class.getName();
    }

    public String messageName() {
        return Album.class.getSimpleName();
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

    public void setOtherAlbums(AlbumList albumList) {
        this.otherAlbums = albumList;
    }

    public void setRelatedAlbums(AlbumList albumList) {
        this.relatedAlbums = albumList;
    }

    public void setSongList(SongList songList) {
        this.songList = songList;
    }

    public String toString() {
        return "Album{albumMeta=" + this.albumMeta + ", artistMeta=" + this.artistMeta + ", songList=" + this.songList + ", otherAlbums=" + this.otherAlbums + ", relatedAlbums=" + this.relatedAlbums + '}';
    }

    public Class<Album> typeClass() {
        return Album.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public Album(AlbumMeta albumMeta) {
        this.albumMeta = albumMeta;
    }

    @Override // o.vu6
    public boolean isInitialized(Album album) {
        return album.albumMeta != null;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Album album) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                album.albumMeta = (AlbumMeta) pm3Var.c(album.albumMeta, AlbumMeta.getSchema());
            } else if (b == 2) {
                album.artistMeta = (ArtistMeta) pm3Var.c(album.artistMeta, ArtistMeta.getSchema());
            } else if (b == 3) {
                album.songList = (SongList) pm3Var.c(album.songList, SongList.getSchema());
            } else if (b == 4) {
                album.otherAlbums = (AlbumList) pm3Var.c(album.otherAlbums, AlbumList.getSchema());
            } else if (b != 5) {
                pm3Var.a(b, this);
            } else {
                album.relatedAlbums = (AlbumList) pm3Var.c(album.relatedAlbums, AlbumList.getSchema());
            }
        }
    }

    @Override // o.vu6
    public Album newMessage() {
        return new Album();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Album album) throws IOException {
        AlbumMeta albumMeta = album.albumMeta;
        if (albumMeta != null) {
            xj5Var.d(1, albumMeta, AlbumMeta.getSchema(), false);
            ArtistMeta artistMeta = album.artistMeta;
            if (artistMeta != null) {
                xj5Var.d(2, artistMeta, ArtistMeta.getSchema(), false);
            }
            SongList songList = album.songList;
            if (songList != null) {
                xj5Var.d(3, songList, SongList.getSchema(), false);
            }
            AlbumList albumList = album.otherAlbums;
            if (albumList != null) {
                xj5Var.d(4, albumList, AlbumList.getSchema(), false);
            }
            AlbumList albumList2 = album.relatedAlbums;
            if (albumList2 != null) {
                xj5Var.d(5, albumList2, AlbumList.getSchema(), false);
                return;
            }
            return;
        }
        throw new UninitializedMessageException(album);
    }
}
