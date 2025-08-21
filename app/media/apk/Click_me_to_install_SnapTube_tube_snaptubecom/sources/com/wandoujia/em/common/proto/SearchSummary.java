package com.wandoujia.em.common.proto;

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
public final class SearchSummary implements Externalizable, dr4, vu6 {
    static final SearchSummary DEFAULT_INSTANCE = new SearchSummary();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer total;
    private String type;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("total", 1);
        hashMap.put("type", 2);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SearchSummary getDefaultInstance() {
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
        if (obj == null || SearchSummary.class != obj.getClass()) {
            return false;
        }
        SearchSummary searchSummary = (SearchSummary) obj;
        if (a(this.total, searchSummary.total) && a(this.type, searchSummary.type)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "type";
        }
        return "total";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public Integer getTotal() {
        return this.total;
    }

    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.total, this.type});
    }

    @Override // o.vu6
    public boolean isInitialized(SearchSummary searchSummary) {
        return true;
    }

    public String messageFullName() {
        return SearchSummary.class.getName();
    }

    public String messageName() {
        return SearchSummary.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setTotal(Integer num) {
        this.total = num;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "SearchSummary{total=" + this.total + ", type=" + this.type + '}';
    }

    public Class<SearchSummary> typeClass() {
        return SearchSummary.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SearchSummary searchSummary) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                searchSummary.total = Integer.valueOf(pm3Var.readInt32());
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                searchSummary.type = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public SearchSummary newMessage() {
        return new SearchSummary();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SearchSummary searchSummary) throws IOException {
        Integer num = searchSummary.total;
        if (num != null) {
            xj5Var.f(1, num.intValue(), false);
        }
        String str = searchSummary.type;
        if (str != null) {
            xj5Var.h(2, str, false);
        }
    }
}
