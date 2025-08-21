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
public final class AlbumList2 implements Externalizable, dr4, vu6 {
    static final AlbumList2 DEFAULT_INSTANCE = new AlbumList2();
    private static final HashMap<String, Integer> __fieldMap;
    private List<Album2> items;
    private String title;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("title", 1);
        hashMap.put("items", 2);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static AlbumList2 getDefaultInstance() {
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
        if (obj == null || AlbumList2.class != obj.getClass()) {
            return false;
        }
        AlbumList2 albumList2 = (AlbumList2) obj;
        if (a(this.title, albumList2.title) && a(this.items, albumList2.items)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "items";
        }
        return "title";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<Album2> getItemsList() {
        return this.items;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.title, this.items});
    }

    @Override // o.vu6
    public boolean isInitialized(AlbumList2 albumList2) {
        return true;
    }

    public String messageFullName() {
        return AlbumList2.class.getName();
    }

    public String messageName() {
        return AlbumList2.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setItemsList(List<Album2> list) {
        this.items = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "AlbumList2{title=" + this.title + ", items=" + this.items + '}';
    }

    public Class<AlbumList2> typeClass() {
        return AlbumList2.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, AlbumList2 albumList2) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                albumList2.title = pm3Var.readString();
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                if (albumList2.items == null) {
                    albumList2.items = new ArrayList();
                }
                albumList2.items.add(pm3Var.c(null, Album2.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public AlbumList2 newMessage() {
        return new AlbumList2();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, AlbumList2 albumList2) throws IOException {
        String str = albumList2.title;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        List<Album2> list = albumList2.items;
        if (list != null) {
            for (Album2 album2 : list) {
                if (album2 != null) {
                    xj5Var.d(2, album2, Album2.getSchema(), true);
                }
            }
        }
    }
}
