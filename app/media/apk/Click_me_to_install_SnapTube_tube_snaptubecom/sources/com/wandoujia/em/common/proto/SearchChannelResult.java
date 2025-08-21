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
public final class SearchChannelResult implements Externalizable, dr4, vu6 {
    static final SearchChannelResult DEFAULT_INSTANCE = new SearchChannelResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<Channel> item;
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

    public static SearchChannelResult getDefaultInstance() {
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
        if (obj == null || SearchChannelResult.class != obj.getClass()) {
            return false;
        }
        SearchChannelResult searchChannelResult = (SearchChannelResult) obj;
        if (a(this.item, searchChannelResult.item) && a(this.summary, searchChannelResult.summary) && a(this.query, searchChannelResult.query) && a(this.sessionId, searchChannelResult.sessionId) && a(this.nextPageToken, searchChannelResult.nextPageToken) && a(this.prevPageToken, searchChannelResult.prevPageToken)) {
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

    public List<Channel> getItemList() {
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
    public boolean isInitialized(SearchChannelResult searchChannelResult) {
        return true;
    }

    public String messageFullName() {
        return SearchChannelResult.class.getName();
    }

    public String messageName() {
        return SearchChannelResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setItemList(List<Channel> list) {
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
        return "SearchChannelResult{item=" + this.item + ", summary=" + this.summary + ", query=" + this.query + ", sessionId=" + this.sessionId + ", nextPageToken=" + this.nextPageToken + ", prevPageToken=" + this.prevPageToken + '}';
    }

    public Class<SearchChannelResult> typeClass() {
        return SearchChannelResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SearchChannelResult searchChannelResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    if (searchChannelResult.item == null) {
                        searchChannelResult.item = new ArrayList();
                    }
                    searchChannelResult.item.add(pm3Var.c(null, Channel.getSchema()));
                    break;
                case 2:
                    if (searchChannelResult.summary == null) {
                        searchChannelResult.summary = new ArrayList();
                    }
                    searchChannelResult.summary.add(pm3Var.c(null, SearchSummary.getSchema()));
                    break;
                case 3:
                    searchChannelResult.query = pm3Var.readString();
                    break;
                case 4:
                    searchChannelResult.sessionId = pm3Var.readString();
                    break;
                case 5:
                    searchChannelResult.nextPageToken = pm3Var.readString();
                    break;
                case 6:
                    searchChannelResult.prevPageToken = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public SearchChannelResult newMessage() {
        return new SearchChannelResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SearchChannelResult searchChannelResult) throws IOException {
        List<Channel> list = searchChannelResult.item;
        if (list != null) {
            for (Channel channel : list) {
                if (channel != null) {
                    xj5Var.d(1, channel, Channel.getSchema(), true);
                }
            }
        }
        List<SearchSummary> list2 = searchChannelResult.summary;
        if (list2 != null) {
            for (SearchSummary searchSummary : list2) {
                if (searchSummary != null) {
                    xj5Var.d(2, searchSummary, SearchSummary.getSchema(), true);
                }
            }
        }
        String str = searchChannelResult.query;
        if (str != null) {
            xj5Var.h(3, str, false);
        }
        String str2 = searchChannelResult.sessionId;
        if (str2 != null) {
            xj5Var.h(4, str2, false);
        }
        String str3 = searchChannelResult.nextPageToken;
        if (str3 != null) {
            xj5Var.h(5, str3, false);
        }
        String str4 = searchChannelResult.prevPageToken;
        if (str4 != null) {
            xj5Var.h(6, str4, false);
        }
    }
}
