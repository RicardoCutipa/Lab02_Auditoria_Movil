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
public final class WebCommandMetadata implements Externalizable, dr4, vu6 {
    static final WebCommandMetadata DEFAULT_INSTANCE = new WebCommandMetadata();
    private static final HashMap<String, Integer> __fieldMap;
    private Boolean sendPost;
    private String url;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("url", 1);
        hashMap.put("sendPost", 2);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static WebCommandMetadata getDefaultInstance() {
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
        if (obj == null || WebCommandMetadata.class != obj.getClass()) {
            return false;
        }
        WebCommandMetadata webCommandMetadata = (WebCommandMetadata) obj;
        if (a(this.url, webCommandMetadata.url) && a(this.sendPost, webCommandMetadata.sendPost)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "sendPost";
        }
        return "url";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public Boolean getSendPost() {
        return this.sendPost;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.url, this.sendPost});
    }

    @Override // o.vu6
    public boolean isInitialized(WebCommandMetadata webCommandMetadata) {
        return true;
    }

    public String messageFullName() {
        return WebCommandMetadata.class.getName();
    }

    public String messageName() {
        return WebCommandMetadata.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setSendPost(Boolean bool) {
        this.sendPost = bool;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "WebCommandMetadata{url=" + this.url + ", sendPost=" + this.sendPost + '}';
    }

    public Class<WebCommandMetadata> typeClass() {
        return WebCommandMetadata.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, WebCommandMetadata webCommandMetadata) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                webCommandMetadata.url = pm3Var.readString();
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                webCommandMetadata.sendPost = Boolean.valueOf(pm3Var.readBool());
            }
        }
    }

    @Override // o.vu6
    public WebCommandMetadata newMessage() {
        return new WebCommandMetadata();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, WebCommandMetadata webCommandMetadata) throws IOException {
        String str = webCommandMetadata.url;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        Boolean bool = webCommandMetadata.sendPost;
        if (bool != null) {
            xj5Var.e(2, bool.booleanValue(), false);
        }
    }
}
