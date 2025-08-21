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
public final class Artist implements Externalizable, dr4, vu6 {
    static final Artist DEFAULT_INSTANCE = new Artist();
    private static final HashMap<String, Integer> __fieldMap;
    private AlbumList albumList;
    private ArtistMeta artistMeta;
    private ArtistList relatedtArtists;
    private SongList songList;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("artistMeta", 1);
        hashMap.put("albumList", 2);
        hashMap.put("songList", 3);
        hashMap.put("relatedtArtists", 4);
    }

    public Artist() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Artist getDefaultInstance() {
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
        if (obj == null || Artist.class != obj.getClass()) {
            return false;
        }
        Artist artist = (Artist) obj;
        if (a(this.artistMeta, artist.artistMeta) && a(this.albumList, artist.albumList) && a(this.songList, artist.songList) && a(this.relatedtArtists, artist.relatedtArtists)) {
            return true;
        }
        return false;
    }

    public AlbumList getAlbumList() {
        return this.albumList;
    }

    public ArtistMeta getArtistMeta() {
        return this.artistMeta;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "relatedtArtists";
                }
                return "songList";
            }
            return "albumList";
        }
        return "artistMeta";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public ArtistList getRelatedtArtists() {
        return this.relatedtArtists;
    }

    public SongList getSongList() {
        return this.songList;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.artistMeta, this.albumList, this.songList, this.relatedtArtists});
    }

    public String messageFullName() {
        return Artist.class.getName();
    }

    public String messageName() {
        return Artist.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAlbumList(AlbumList albumList) {
        this.albumList = albumList;
    }

    public void setArtistMeta(ArtistMeta artistMeta) {
        this.artistMeta = artistMeta;
    }

    public void setRelatedtArtists(ArtistList artistList) {
        this.relatedtArtists = artistList;
    }

    public void setSongList(SongList songList) {
        this.songList = songList;
    }

    public String toString() {
        return "Artist{artistMeta=" + this.artistMeta + ", albumList=" + this.albumList + ", songList=" + this.songList + ", relatedtArtists=" + this.relatedtArtists + '}';
    }

    public Class<Artist> typeClass() {
        return Artist.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public Artist(ArtistMeta artistMeta) {
        this.artistMeta = artistMeta;
    }

    @Override // o.vu6
    public boolean isInitialized(Artist artist) {
        return artist.artistMeta != null;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Artist artist) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                artist.artistMeta = (ArtistMeta) pm3Var.c(artist.artistMeta, ArtistMeta.getSchema());
            } else if (b == 2) {
                artist.albumList = (AlbumList) pm3Var.c(artist.albumList, AlbumList.getSchema());
            } else if (b == 3) {
                artist.songList = (SongList) pm3Var.c(artist.songList, SongList.getSchema());
            } else if (b != 4) {
                pm3Var.a(b, this);
            } else {
                artist.relatedtArtists = (ArtistList) pm3Var.c(artist.relatedtArtists, ArtistList.getSchema());
            }
        }
    }

    @Override // o.vu6
    public Artist newMessage() {
        return new Artist();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Artist artist) throws IOException {
        ArtistMeta artistMeta = artist.artistMeta;
        if (artistMeta != null) {
            xj5Var.d(1, artistMeta, ArtistMeta.getSchema(), false);
            AlbumList albumList = artist.albumList;
            if (albumList != null) {
                xj5Var.d(2, albumList, AlbumList.getSchema(), false);
            }
            SongList songList = artist.songList;
            if (songList != null) {
                xj5Var.d(3, songList, SongList.getSchema(), false);
            }
            ArtistList artistList = artist.relatedtArtists;
            if (artistList != null) {
                xj5Var.d(4, artistList, ArtistList.getSchema(), false);
                return;
            }
            return;
        }
        throw new UninitializedMessageException(artist);
    }
}
