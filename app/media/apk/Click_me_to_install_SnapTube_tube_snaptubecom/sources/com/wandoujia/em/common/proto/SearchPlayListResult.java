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
public final class SearchPlayListResult implements Externalizable, dr4, vu6 {
    static final SearchPlayListResult DEFAULT_INSTANCE = new SearchPlayListResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<PlayList> item;
    private String nextPageToken;
    private String prevPageToken;
    private String query;
    private String sessionId;
    private List<SearchSummary> summary;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("item", 1);
        hashMap.put("summary", 2);
        hashMap.put("query", 3);
        hashMap.put("sessionId", 4);
        hashMap.put("nextPageToken", 5);
        hashMap.put("prevPageToken", 6);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SearchPlayListResult getDefaultInstance() {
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
        if (obj == null || SearchPlayListResult.class != obj.getClass()) {
            return false;
        }
        SearchPlayListResult searchPlayListResult = (SearchPlayListResult) obj;
        if (a(this.item, searchPlayListResult.item) && a(this.summary, searchPlayListResult.summary) && a(this.query, searchPlayListResult.query) && a(this.sessionId, searchPlayListResult.sessionId) && a(this.nextPageToken, searchPlayListResult.nextPageToken) && a(this.prevPageToken, searchPlayListResult.prevPageToken)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "item";
            case 2:
                return "summary";
            case 3:
                return "query";
            case 4:
                return "sessionId";
            case 5:
                return "nextPageToken";
            case 6:
                return "prevPageToken";
            default:
                return null;
        }
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<PlayList> getItemList() {
        return this.item;
    }

    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public String getPrevPageToken() {
        return this.prevPageToken;
    }

    public String getQuery() {
        return this.query;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public List<SearchSummary> getSummaryList() {
        return this.summary;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.item, this.summary, this.query, this.sessionId, this.nextPageToken, this.prevPageToken});
    }

    @Override // o.vu6
    public boolean isInitialized(SearchPlayListResult searchPlayListResult) {
        return true;
    }

    public String messageFullName() {
        return SearchPlayListResult.class.getName();
    }

    public String messageName() {
        return SearchPlayListResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setItemList(List<PlayList> list) {
        this.item = list;
    }

    public void setNextPageToken(String str) {
        this.nextPageToken = str;
    }

    public void setPrevPageToken(String str) {
        this.prevPageToken = str;
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setSummaryList(List<SearchSummary> list) {
        this.summary = list;
    }

    public String toString() {
        return "SearchPlayListResult{item=" + this.item + ", summary=" + this.summary + ", query=" + this.query + ", sessionId=" + this.sessionId + ", nextPageToken=" + this.nextPageToken + ", prevPageToken=" + this.prevPageToken + '}';
    }

    public Class<SearchPlayListResult> typeClass() {
        return SearchPlayListResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SearchPlayListResult searchPlayListResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    if (searchPlayListResult.item == null) {
                        searchPlayListResult.item = new ArrayList();
                    }
                    searchPlayListResult.item.add(pm3Var.c(null, PlayList.getSchema()));
                    break;
                case 2:
                    if (searchPlayListResult.summary == null) {
                        searchPlayListResult.summary = new ArrayList();
                    }
                    searchPlayListResult.summary.add(pm3Var.c(null, SearchSummary.getSchema()));
                    break;
                case 3:
                    searchPlayListResult.query = pm3Var.readString();
                    break;
                case 4:
                    searchPlayListResult.sessionId = pm3Var.readString();
                    break;
                case 5:
                    searchPlayListResult.nextPageToken = pm3Var.readString();
                    break;
                case 6:
                    searchPlayListResult.prevPageToken = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public SearchPlayListResult newMessage() {
        return new SearchPlayListResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SearchPlayListResult searchPlayListResult) throws IOException {
        List<PlayList> list = searchPlayListResult.item;
        if (list != null) {
            for (PlayList playList : list) {
                if (playList != null) {
                    xj5Var.d(1, playList, PlayList.getSchema(), true);
                }
            }
        }
        List<SearchSummary> list2 = searchPlayListResult.summary;
        if (list2 != null) {
            for (SearchSummary searchSummary : list2) {
                if (searchSummary != null) {
                    xj5Var.d(2, searchSummary, SearchSummary.getSchema(), true);
                }
            }
        }
        String str = searchPlayListResult.query;
        if (str != null) {
            xj5Var.h(3, str, false);
        }
        String str2 = searchPlayListResult.sessionId;
        if (str2 != null) {
            xj5Var.h(4, str2, false);
        }
        String str3 = searchPlayListResult.nextPageToken;
        if (str3 != null) {
            xj5Var.h(5, str3, false);
        }
        String str4 = searchPlayListResult.prevPageToken;
        if (str4 != null) {
            xj5Var.h(6, str4, false);
        }
    }
}
