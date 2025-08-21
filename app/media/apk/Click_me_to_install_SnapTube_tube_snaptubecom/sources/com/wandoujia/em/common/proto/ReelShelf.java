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
public final class ReelShelf implements Externalizable, dr4, vu6 {
    static final ReelShelf DEFAULT_INSTANCE = new ReelShelf();
    private static final HashMap<String, Integer> __fieldMap;
    private List<Video> items;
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

    public static ReelShelf getDefaultInstance() {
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
        if (obj == null || ReelShelf.class != obj.getClass()) {
            return false;
        }
        ReelShelf reelShelf = (ReelShelf) obj;
        if (a(this.title, reelShelf.title) && a(this.items, reelShelf.items)) {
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

    public List<Video> getItemsList() {
        return this.items;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.title, this.items});
    }

    @Override // o.vu6
    public boolean isInitialized(ReelShelf reelShelf) {
        return true;
    }

    public String messageFullName() {
        return ReelShelf.class.getName();
    }

    public String messageName() {
        return ReelShelf.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setItemsList(List<Video> list) {
        this.items = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "ReelShelf{title=" + this.title + ", items=" + this.items + '}';
    }

    public Class<ReelShelf> typeClass() {
        return ReelShelf.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, ReelShelf reelShelf) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                reelShelf.title = pm3Var.readString();
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                if (reelShelf.items == null) {
                    reelShelf.items = new ArrayList();
                }
                reelShelf.items.add(pm3Var.c(null, Video.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public ReelShelf newMessage() {
        return new ReelShelf();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, ReelShelf reelShelf) throws IOException {
        String str = reelShelf.title;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        List<Video> list = reelShelf.items;
        if (list != null) {
            for (Video video : list) {
                if (video != null) {
                    xj5Var.d(2, video, Video.getSchema(), true);
                }
            }
        }
    }
}
