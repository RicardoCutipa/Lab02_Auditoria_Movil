package com.wandoujia.em.common.proto;

import io.intercom.android.sdk.metrics.MetricTracker;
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
public final class SearchSuggestResult implements Externalizable, dr4, vu6 {
    static final SearchSuggestResult DEFAULT_INSTANCE = new SearchSuggestResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<SearchSuggestion> suggestion;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put(MetricTracker.Object.SUGGESTION, 1);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SearchSuggestResult getDefaultInstance() {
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
        if (obj != null && SearchSuggestResult.class == obj.getClass()) {
            return a(this.suggestion, ((SearchSuggestResult) obj).suggestion);
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            return null;
        }
        return MetricTracker.Object.SUGGESTION;
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<SearchSuggestion> getSuggestionList() {
        return this.suggestion;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.suggestion});
    }

    @Override // o.vu6
    public boolean isInitialized(SearchSuggestResult searchSuggestResult) {
        return true;
    }

    public String messageFullName() {
        return SearchSuggestResult.class.getName();
    }

    public String messageName() {
        return SearchSuggestResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setSuggestionList(List<SearchSuggestion> list) {
        this.suggestion = list;
    }

    public String toString() {
        return "SearchSuggestResult{suggestion=" + this.suggestion + '}';
    }

    public Class<SearchSuggestResult> typeClass() {
        return SearchSuggestResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SearchSuggestResult searchSuggestResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b != 1) {
                pm3Var.a(b, this);
            } else {
                if (searchSuggestResult.suggestion == null) {
                    searchSuggestResult.suggestion = new ArrayList();
                }
                searchSuggestResult.suggestion.add(pm3Var.c(null, SearchSuggestion.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public SearchSuggestResult newMessage() {
        return new SearchSuggestResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SearchSuggestResult searchSuggestResult) throws IOException {
        List<SearchSuggestion> list = searchSuggestResult.suggestion;
        if (list != null) {
            for (SearchSuggestion searchSuggestion : list) {
                if (searchSuggestion != null) {
                    xj5Var.d(1, searchSuggestion, SearchSuggestion.getSchema(), true);
                }
            }
        }
    }
}
