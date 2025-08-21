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
public final class SongList implements Externalizable, dr4, vu6 {
    static final SongList DEFAULT_INSTANCE = new SongList();
    static final Integer DEFAULT_NEXT_OFFSET = new Integer(0);
    private static final HashMap<String, Integer> __fieldMap;
    private Integer nextOffset = DEFAULT_NEXT_OFFSET;
    private List<SingleSong> song;
    private Integer total;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("song", 1);
        hashMap.put("nextOffset", 2);
        hashMap.put("total", 3);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SongList getDefaultInstance() {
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
        if (obj == null || SongList.class != obj.getClass()) {
            return false;
        }
        SongList songList = (SongList) obj;
        if (a(this.song, songList.song) && a(this.nextOffset, songList.nextOffset) && a(this.total, songList.total)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return "total";
            }
            return "nextOffset";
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

    public Integer getNextOffset() {
        return this.nextOffset;
    }

    public List<SingleSong> getSongList() {
        return this.song;
    }

    public Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.song, this.nextOffset, this.total});
    }

    @Override // o.vu6
    public boolean isInitialized(SongList songList) {
        return true;
    }

    public String messageFullName() {
        return SongList.class.getName();
    }

    public String messageName() {
        return SongList.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setNextOffset(Integer num) {
        this.nextOffset = num;
    }

    public void setSongList(List<SingleSong> list) {
        this.song = list;
    }

    public void setTotal(Integer num) {
        this.total = num;
    }

    public String toString() {
        return "SongList{song=" + this.song + ", nextOffset=" + this.nextOffset + ", total=" + this.total + '}';
    }

    public Class<SongList> typeClass() {
        return SongList.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SongList songList) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                if (songList.song == null) {
                    songList.song = new ArrayList();
                }
                songList.song.add(pm3Var.c(null, SingleSong.getSchema()));
            } else if (b == 2) {
                songList.nextOffset = Integer.valueOf(pm3Var.readInt32());
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                songList.total = Integer.valueOf(pm3Var.readInt32());
            }
        }
    }

    @Override // o.vu6
    public SongList newMessage() {
        return new SongList();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SongList songList) throws IOException {
        List<SingleSong> list = songList.song;
        if (list != null) {
            for (SingleSong singleSong : list) {
                if (singleSong != null) {
                    xj5Var.d(1, singleSong, SingleSong.getSchema(), true);
                }
            }
        }
        Integer num = songList.nextOffset;
        if (num != null && num != DEFAULT_NEXT_OFFSET) {
            xj5Var.f(2, num.intValue(), false);
        }
        Integer num2 = songList.total;
        if (num2 != null) {
            xj5Var.f(3, num2.intValue(), false);
        }
    }
}
