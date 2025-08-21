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
public final class Song implements Externalizable, dr4, vu6 {
    static final Song DEFAULT_INSTANCE = new Song();
    private static final HashMap<String, Integer> __fieldMap;
    private SongList relatedSongs;
    private SingleSong song;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("song", 1);
        hashMap.put("relatedSongs", 2);
    }

    public Song() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Song getDefaultInstance() {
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
        if (obj == null || Song.class != obj.getClass()) {
            return false;
        }
        Song song = (Song) obj;
        if (a(this.song, song.song) && a(this.relatedSongs, song.relatedSongs)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "relatedSongs";
        }
        return "song";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public SongList getRelatedSongs() {
        return this.relatedSongs;
    }

    public SingleSong getSong() {
        return this.song;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.song, this.relatedSongs});
    }

    public String messageFullName() {
        return Song.class.getName();
    }

    public String messageName() {
        return Song.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setRelatedSongs(SongList songList) {
        this.relatedSongs = songList;
    }

    public void setSong(SingleSong singleSong) {
        this.song = singleSong;
    }

    public String toString() {
        return "Song{song=" + this.song + ", relatedSongs=" + this.relatedSongs + '}';
    }

    public Class<Song> typeClass() {
        return Song.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public Song(SingleSong singleSong) {
        this.song = singleSong;
    }

    @Override // o.vu6
    public boolean isInitialized(Song song) {
        return song.song != null;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Song song) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                song.song = (SingleSong) pm3Var.c(song.song, SingleSong.getSchema());
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                song.relatedSongs = (SongList) pm3Var.c(song.relatedSongs, SongList.getSchema());
            }
        }
    }

    @Override // o.vu6
    public Song newMessage() {
        return new Song();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Song song) throws IOException {
        SingleSong singleSong = song.song;
        if (singleSong != null) {
            xj5Var.d(1, singleSong, SingleSong.getSchema(), false);
            SongList songList = song.relatedSongs;
            if (songList != null) {
                xj5Var.d(2, songList, SongList.getSchema(), false);
                return;
            }
            return;
        }
        throw new UninitializedMessageException(song);
    }
}
