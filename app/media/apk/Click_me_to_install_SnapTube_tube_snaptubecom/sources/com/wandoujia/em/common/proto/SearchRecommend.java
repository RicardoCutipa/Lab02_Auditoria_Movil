package com.wandoujia.em.common.proto;

import com.snaptube.extractor.pluginlib.models.Format;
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
public final class SearchRecommend implements Externalizable, dr4, vu6 {
    static final SearchRecommend DEFAULT_INSTANCE = new SearchRecommend();
    private static final HashMap<String, Integer> __fieldMap;
    private String query;
    private Picture thumbnail;
    private String url;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put(Format.Fields.THUMBNAIL, 1);
        hashMap.put("query", 2);
        hashMap.put("url", 3);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SearchRecommend getDefaultInstance() {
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
        if (obj == null || SearchRecommend.class != obj.getClass()) {
            return false;
        }
        SearchRecommend searchRecommend = (SearchRecommend) obj;
        if (a(this.thumbnail, searchRecommend.thumbnail) && a(this.query, searchRecommend.query) && a(this.url, searchRecommend.url)) {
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
                return "url";
            }
            return "query";
        }
        return Format.Fields.THUMBNAIL;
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

    public Picture getThumbnail() {
        return this.thumbnail;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.thumbnail, this.query, this.url});
    }

    @Override // o.vu6
    public boolean isInitialized(SearchRecommend searchRecommend) {
        return true;
    }

    public String messageFullName() {
        return SearchRecommend.class.getName();
    }

    public String messageName() {
        return SearchRecommend.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public void setThumbnail(Picture picture) {
        this.thumbnail = picture;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "SearchRecommend{thumbnail=" + this.thumbnail + ", query=" + this.query + ", url=" + this.url + '}';
    }

    public Class<SearchRecommend> typeClass() {
        return SearchRecommend.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SearchRecommend searchRecommend) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                searchRecommend.thumbnail = (Picture) pm3Var.c(searchRecommend.thumbnail, Picture.getSchema());
            } else if (b == 2) {
                searchRecommend.query = pm3Var.readString();
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                searchRecommend.url = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public SearchRecommend newMessage() {
        return new SearchRecommend();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SearchRecommend searchRecommend) throws IOException {
        Picture picture = searchRecommend.thumbnail;
        if (picture != null) {
            xj5Var.d(1, picture, Picture.getSchema(), false);
        }
        String str = searchRecommend.query;
        if (str != null) {
            xj5Var.h(2, str, false);
        }
        String str2 = searchRecommend.url;
        if (str2 != null) {
            xj5Var.h(3, str2, false);
        }
    }
}
