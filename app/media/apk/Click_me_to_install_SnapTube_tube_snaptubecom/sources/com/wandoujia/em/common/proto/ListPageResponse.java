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
public final class ListPageResponse implements Externalizable, dr4, vu6 {
    private static final HashMap<String, Integer> __fieldMap;
    private List<Card> card;
    private Boolean clear = DEFAULT_CLEAR;
    private String nextOffset;
    static final ListPageResponse DEFAULT_INSTANCE = new ListPageResponse();
    static final Boolean DEFAULT_CLEAR = new Boolean(false);

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("card", 1);
        hashMap.put("nextOffset", 2);
        hashMap.put("clear", 3);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static ListPageResponse getDefaultInstance() {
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
        if (obj == null || ListPageResponse.class != obj.getClass()) {
            return false;
        }
        ListPageResponse listPageResponse = (ListPageResponse) obj;
        if (a(this.card, listPageResponse.card) && a(this.nextOffset, listPageResponse.nextOffset) && a(this.clear, listPageResponse.clear)) {
            return true;
        }
        return false;
    }

    public List<Card> getCardList() {
        return this.card;
    }

    public Boolean getClear() {
        return this.clear;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return "clear";
            }
            return "nextOffset";
        }
        return "card";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getNextOffset() {
        return this.nextOffset;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.card, this.nextOffset, this.clear});
    }

    @Override // o.vu6
    public boolean isInitialized(ListPageResponse listPageResponse) {
        return true;
    }

    public String messageFullName() {
        return ListPageResponse.class.getName();
    }

    public String messageName() {
        return ListPageResponse.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setCardList(List<Card> list) {
        this.card = list;
    }

    public void setClear(Boolean bool) {
        this.clear = bool;
    }

    public void setNextOffset(String str) {
        this.nextOffset = str;
    }

    public String toString() {
        return "ListPageResponse{card=" + this.card + ", nextOffset=" + this.nextOffset + ", clear=" + this.clear + '}';
    }

    public Class<ListPageResponse> typeClass() {
        return ListPageResponse.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, ListPageResponse listPageResponse) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                if (listPageResponse.card == null) {
                    listPageResponse.card = new ArrayList();
                }
                listPageResponse.card.add(pm3Var.c(null, Card.getSchema()));
            } else if (b == 2) {
                listPageResponse.nextOffset = pm3Var.readString();
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                listPageResponse.clear = Boolean.valueOf(pm3Var.readBool());
            }
        }
    }

    @Override // o.vu6
    public ListPageResponse newMessage() {
        return new ListPageResponse();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, ListPageResponse listPageResponse) throws IOException {
        List<Card> list = listPageResponse.card;
        if (list != null) {
            for (Card card : list) {
                if (card != null) {
                    xj5Var.d(1, card, Card.getSchema(), true);
                }
            }
        }
        String str = listPageResponse.nextOffset;
        if (str != null) {
            xj5Var.h(2, str, false);
        }
        Boolean bool = listPageResponse.clear;
        if (bool == null || bool == DEFAULT_CLEAR) {
            return;
        }
        xj5Var.e(3, bool.booleanValue(), false);
    }
}
