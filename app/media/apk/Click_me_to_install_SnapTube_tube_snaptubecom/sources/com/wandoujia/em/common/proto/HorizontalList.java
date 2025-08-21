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
public final class HorizontalList implements Externalizable, dr4, vu6 {
    static final HorizontalList DEFAULT_INSTANCE = new HorizontalList();
    private static final HashMap<String, Integer> __fieldMap;
    private List<SearchRecommend> cards;
    private String title;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("title", 1);
        hashMap.put("cards", 2);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static HorizontalList getDefaultInstance() {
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
        if (obj == null || HorizontalList.class != obj.getClass()) {
            return false;
        }
        HorizontalList horizontalList = (HorizontalList) obj;
        if (a(this.title, horizontalList.title) && a(this.cards, horizontalList.cards)) {
            return true;
        }
        return false;
    }

    public List<SearchRecommend> getCardsList() {
        return this.cards;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "cards";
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

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.title, this.cards});
    }

    @Override // o.vu6
    public boolean isInitialized(HorizontalList horizontalList) {
        return true;
    }

    public String messageFullName() {
        return HorizontalList.class.getName();
    }

    public String messageName() {
        return HorizontalList.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setCardsList(List<SearchRecommend> list) {
        this.cards = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "HorizontalList{title=" + this.title + ", cards=" + this.cards + '}';
    }

    public Class<HorizontalList> typeClass() {
        return HorizontalList.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, HorizontalList horizontalList) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                horizontalList.title = pm3Var.readString();
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                if (horizontalList.cards == null) {
                    horizontalList.cards = new ArrayList();
                }
                horizontalList.cards.add(pm3Var.c(null, SearchRecommend.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public HorizontalList newMessage() {
        return new HorizontalList();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, HorizontalList horizontalList) throws IOException {
        String str = horizontalList.title;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        List<SearchRecommend> list = horizontalList.cards;
        if (list != null) {
            for (SearchRecommend searchRecommend : list) {
                if (searchRecommend != null) {
                    xj5Var.d(2, searchRecommend, SearchRecommend.getSchema(), true);
                }
            }
        }
    }
}
