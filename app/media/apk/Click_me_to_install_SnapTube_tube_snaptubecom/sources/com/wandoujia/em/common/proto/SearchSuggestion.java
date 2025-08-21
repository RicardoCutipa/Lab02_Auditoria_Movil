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
public final class SearchSuggestion implements Externalizable, dr4, vu6 {
    static final SearchSuggestion DEFAULT_INSTANCE = new SearchSuggestion();
    private static final HashMap<String, Integer> __fieldMap;
    private String query;
    private String type;
    private Integer weight;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("query", 1);
        hashMap.put("type", 2);
        hashMap.put("weight", 3);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SearchSuggestion getDefaultInstance() {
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
        if (obj == null || SearchSuggestion.class != obj.getClass()) {
            return false;
        }
        SearchSuggestion searchSuggestion = (SearchSuggestion) obj;
        if (a(this.query, searchSuggestion.query) && a(this.type, searchSuggestion.type) && a(this.weight, searchSuggestion.weight)) {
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
                return "weight";
            }
            return "type";
        }
        return "query";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getQuery() {
        return this.query;
    }

    public String getType() {
        return this.type;
    }

    public Integer getWeight() {
        return this.weight;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.query, this.type, this.weight});
    }

    @Override // o.vu6
    public boolean isInitialized(SearchSuggestion searchSuggestion) {
        return true;
    }

    public String messageFullName() {
        return SearchSuggestion.class.getName();
    }

    public String messageName() {
        return SearchSuggestion.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setWeight(Integer num) {
        this.weight = num;
    }

    public String toString() {
        return "SearchSuggestion{query=" + this.query + ", type=" + this.type + ", weight=" + this.weight + '}';
    }

    public Class<SearchSuggestion> typeClass() {
        return SearchSuggestion.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SearchSuggestion searchSuggestion) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                searchSuggestion.query = pm3Var.readString();
            } else if (b == 2) {
                searchSuggestion.type = pm3Var.readString();
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                searchSuggestion.weight = Integer.valueOf(pm3Var.readInt32());
            }
        }
    }

    @Override // o.vu6
    public SearchSuggestion newMessage() {
        return new SearchSuggestion();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SearchSuggestion searchSuggestion) throws IOException {
        String str = searchSuggestion.query;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = searchSuggestion.type;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        Integer num = searchSuggestion.weight;
        if (num != null) {
            xj5Var.f(3, num.intValue(), false);
        }
    }
}
