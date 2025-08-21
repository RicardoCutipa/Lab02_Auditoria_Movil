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
public final class AlbumList implements Externalizable, dr4, vu6 {
    static final AlbumList DEFAULT_INSTANCE = new AlbumList();
    static final Integer DEFAULT_NEXT_OFFSET = new Integer(0);
    private static final HashMap<String, Integer> __fieldMap;
    private List<AlbumMeta> albumMeta;
    private Integer nextOffset = DEFAULT_NEXT_OFFSET;
    private Integer total;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("albumMeta", 1);
        hashMap.put("nextOffset", 2);
        hashMap.put("total", 3);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static AlbumList getDefaultInstance() {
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
        if (obj == null || AlbumList.class != obj.getClass()) {
            return false;
        }
        AlbumList albumList = (AlbumList) obj;
        if (a(this.albumMeta, albumList.albumMeta) && a(this.nextOffset, albumList.nextOffset) && a(this.total, albumList.total)) {
            return true;
        }
        return false;
    }

    public List<AlbumMeta> getAlbumMetaList() {
        return this.albumMeta;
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
        return "albumMeta";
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

    public Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.albumMeta, this.nextOffset, this.total});
    }

    @Override // o.vu6
    public boolean isInitialized(AlbumList albumList) {
        return true;
    }

    public String messageFullName() {
        return AlbumList.class.getName();
    }

    public String messageName() {
        return AlbumList.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAlbumMetaList(List<AlbumMeta> list) {
        this.albumMeta = list;
    }

    public void setNextOffset(Integer num) {
        this.nextOffset = num;
    }

    public void setTotal(Integer num) {
        this.total = num;
    }

    public String toString() {
        return "AlbumList{albumMeta=" + this.albumMeta + ", nextOffset=" + this.nextOffset + ", total=" + this.total + '}';
    }

    public Class<AlbumList> typeClass() {
        return AlbumList.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, AlbumList albumList) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                if (albumList.albumMeta == null) {
                    albumList.albumMeta = new ArrayList();
                }
                albumList.albumMeta.add(pm3Var.c(null, AlbumMeta.getSchema()));
            } else if (b == 2) {
                albumList.nextOffset = Integer.valueOf(pm3Var.readInt32());
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                albumList.total = Integer.valueOf(pm3Var.readInt32());
            }
        }
    }

    @Override // o.vu6
    public AlbumList newMessage() {
        return new AlbumList();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, AlbumList albumList) throws IOException {
        List<AlbumMeta> list = albumList.albumMeta;
        if (list != null) {
            for (AlbumMeta albumMeta : list) {
                if (albumMeta != null) {
                    xj5Var.d(1, albumMeta, AlbumMeta.getSchema(), true);
                }
            }
        }
        Integer num = albumList.nextOffset;
        if (num != null && num != DEFAULT_NEXT_OFFSET) {
            xj5Var.f(2, num.intValue(), false);
        }
        Integer num2 = albumList.total;
        if (num2 != null) {
            xj5Var.f(3, num2.intValue(), false);
        }
    }
}
