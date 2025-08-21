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
public final class MusicSearchResult implements Externalizable, dr4, vu6 {
    static final MusicSearchResult DEFAULT_INSTANCE = new MusicSearchResult();
    private static final HashMap<String, Integer> __fieldMap;
    private Album album;
    private Artist artist;
    private ResultType resultType;
    private Song song;

    /* loaded from: classes4.dex */
    public enum ResultType {
        ARTIST(0),
        ALBUM(1),
        SONG(2);
        
        public final int number;

        ResultType(int i) {
            this.number = i;
        }

        public int getNumber() {
            return this.number;
        }

        public static ResultType valueOf(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return null;
                    }
                    return SONG;
                }
                return ALBUM;
            }
            return ARTIST;
        }
    }

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("artist", 1);
        hashMap.put("album", 2);
        hashMap.put("song", 3);
        hashMap.put("resultType", 4);
    }

    public MusicSearchResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static MusicSearchResult getDefaultInstance() {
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
        if (obj == null || MusicSearchResult.class != obj.getClass()) {
            return false;
        }
        MusicSearchResult musicSearchResult = (MusicSearchResult) obj;
        if (a(this.artist, musicSearchResult.artist) && a(this.album, musicSearchResult.album) && a(this.song, musicSearchResult.song) && a(this.resultType, musicSearchResult.resultType)) {
            return true;
        }
        return false;
    }

    public Album getAlbum() {
        return this.album;
    }

    public Artist getArtist() {
        return this.artist;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "resultType";
                }
                return "song";
            }
            return "album";
        }
        return "artist";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public ResultType getResultType() {
        return this.resultType;
    }

    public Song getSong() {
        return this.song;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.artist, this.album, this.song, this.resultType});
    }

    public String messageFullName() {
        return MusicSearchResult.class.getName();
    }

    public String messageName() {
        return MusicSearchResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAlbum(Album album) {
        this.album = album;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public void setResultType(ResultType resultType) {
        this.resultType = resultType;
    }

    public void setSong(Song song) {
        this.song = song;
    }

    public String toString() {
        return "MusicSearchResult{artist=" + this.artist + ", album=" + this.album + ", song=" + this.song + ", resultType=" + this.resultType + '}';
    }

    public Class<MusicSearchResult> typeClass() {
        return MusicSearchResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public MusicSearchResult(ResultType resultType) {
        this.resultType = resultType;
    }

    @Override // o.vu6
    public boolean isInitialized(MusicSearchResult musicSearchResult) {
        return musicSearchResult.resultType != null;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, MusicSearchResult musicSearchResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                musicSearchResult.artist = (Artist) pm3Var.c(musicSearchResult.artist, Artist.getSchema());
            } else if (b == 2) {
                musicSearchResult.album = (Album) pm3Var.c(musicSearchResult.album, Album.getSchema());
            } else if (b == 3) {
                musicSearchResult.song = (Song) pm3Var.c(musicSearchResult.song, Song.getSchema());
            } else if (b != 4) {
                pm3Var.a(b, this);
            } else {
                musicSearchResult.resultType = ResultType.valueOf(pm3Var.readEnum());
            }
        }
    }

    @Override // o.vu6
    public MusicSearchResult newMessage() {
        return new MusicSearchResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, MusicSearchResult musicSearchResult) throws IOException {
        Artist artist = musicSearchResult.artist;
        if (artist != null) {
            xj5Var.d(1, artist, Artist.getSchema(), false);
        }
        Album album = musicSearchResult.album;
        if (album != null) {
            xj5Var.d(2, album, Album.getSchema(), false);
        }
        Song song = musicSearchResult.song;
        if (song != null) {
            xj5Var.d(3, song, Song.getSchema(), false);
        }
        ResultType resultType = musicSearchResult.resultType;
        if (resultType != null) {
            xj5Var.c(4, resultType.number, false);
            return;
        }
        throw new UninitializedMessageException(musicSearchResult);
    }
}
