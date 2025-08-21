package com.wandoujia.em.common.proto;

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
public final class MultiMatchMusicResult implements Externalizable, dr4, vu6 {
    static final MultiMatchMusicResult DEFAULT_INSTANCE = new MultiMatchMusicResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<AlbumMeta> albums;
    private List<ArtistMeta> artists;
    private List<SingleSong> songs;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("artists", 1);
        hashMap.put("albums", 2);
        hashMap.put("songs", 3);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static MultiMatchMusicResult getDefaultInstance() {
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
        if (obj == null || MultiMatchMusicResult.class != obj.getClass()) {
            return false;
        }
        MultiMatchMusicResult multiMatchMusicResult = (MultiMatchMusicResult) obj;
        if (a(this.artists, multiMatchMusicResult.artists) && a(this.albums, multiMatchMusicResult.albums) && a(this.songs, multiMatchMusicResult.songs)) {
            return true;
        }
        return false;
    }

    public List<AlbumMeta> getAlbumsList() {
        return this.albums;
    }

    public List<ArtistMeta> getArtistsList() {
        return this.artists;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return "songs";
            }
            return "albums";
        }
        return "artists";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<SingleSong> getSongsList() {
        return this.songs;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.artists, this.albums, this.songs});
    }

    @Override // o.vu6
    public boolean isInitialized(MultiMatchMusicResult multiMatchMusicResult) {
        return true;
    }

    public String messageFullName() {
        return MultiMatchMusicResult.class.getName();
    }

    public String messageName() {
        return MultiMatchMusicResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAlbumsList(List<AlbumMeta> list) {
        this.albums = list;
    }

    public void setArtistsList(List<ArtistMeta> list) {
        this.artists = list;
    }

    public void setSongsList(List<SingleSong> list) {
        this.songs = list;
    }

    public String toString() {
        return "MultiMatchMusicResult{artists=" + this.artists + ", albums=" + this.albums + ", songs=" + this.songs + '}';
    }

    public Class<MultiMatchMusicResult> typeClass() {
        return MultiMatchMusicResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, MultiMatchMusicResult multiMatchMusicResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                if (multiMatchMusicResult.artists == null) {
                    multiMatchMusicResult.artists = new ArrayList();
                }
                multiMatchMusicResult.artists.add(pm3Var.c(null, ArtistMeta.getSchema()));
            } else if (b == 2) {
                if (multiMatchMusicResult.albums == null) {
                    multiMatchMusicResult.albums = new ArrayList();
                }
                multiMatchMusicResult.albums.add(pm3Var.c(null, AlbumMeta.getSchema()));
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                if (multiMatchMusicResult.songs == null) {
                    multiMatchMusicResult.songs = new ArrayList();
                }
                multiMatchMusicResult.songs.add(pm3Var.c(null, SingleSong.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public MultiMatchMusicResult newMessage() {
        return new MultiMatchMusicResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, MultiMatchMusicResult multiMatchMusicResult) throws IOException {
        List<ArtistMeta> list = multiMatchMusicResult.artists;
        if (list != null) {
            for (ArtistMeta artistMeta : list) {
                if (artistMeta != null) {
                    xj5Var.d(1, artistMeta, ArtistMeta.getSchema(), true);
                }
            }
        }
        List<AlbumMeta> list2 = multiMatchMusicResult.albums;
        if (list2 != null) {
            for (AlbumMeta albumMeta : list2) {
                if (albumMeta != null) {
                    xj5Var.d(2, albumMeta, AlbumMeta.getSchema(), true);
                }
            }
        }
        List<SingleSong> list3 = multiMatchMusicResult.songs;
        if (list3 != null) {
            for (SingleSong singleSong : list3) {
                if (singleSong != null) {
                    xj5Var.d(3, singleSong, SingleSong.getSchema(), true);
                }
            }
        }
    }
}
