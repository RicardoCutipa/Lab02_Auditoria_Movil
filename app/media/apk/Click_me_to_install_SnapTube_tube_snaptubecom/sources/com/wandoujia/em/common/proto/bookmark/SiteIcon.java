package com.wandoujia.em.common.proto.bookmark;

import com.snaptube.extractor.pluginlib.models.Format;
import io.protostuff.UninitializedMessageException;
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
public final class SiteIcon implements Externalizable, dr4, vu6 {
    static final SiteIcon DEFAULT_INSTANCE = new SiteIcon();
    private static final HashMap<String, Integer> __fieldMap;
    private String size;
    private String url;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put(Format.Fields.SIZE, 1);
        hashMap.put("url", 2);
    }

    public SiteIcon() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SiteIcon getDefaultInstance() {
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
        if (obj == null || SiteIcon.class != obj.getClass()) {
            return false;
        }
        SiteIcon siteIcon = (SiteIcon) obj;
        if (a(this.size, siteIcon.size) && a(this.url, siteIcon.url)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "url";
        }
        return Format.Fields.SIZE;
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getSize() {
        return this.size;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.size, this.url});
    }

    public String messageFullName() {
        return SiteIcon.class.getName();
    }

    public String messageName() {
        return SiteIcon.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setSize(String str) {
        this.size = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "SiteIcon{size=" + this.size + ", url=" + this.url + '}';
    }

    public Class<SiteIcon> typeClass() {
        return SiteIcon.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public SiteIcon(String str, String str2) {
        this.size = str;
        this.url = str2;
    }

    @Override // o.vu6
    public boolean isInitialized(SiteIcon siteIcon) {
        return (siteIcon.size == null || siteIcon.url == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SiteIcon siteIcon) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                siteIcon.size = pm3Var.readString();
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                siteIcon.url = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public SiteIcon newMessage() {
        return new SiteIcon();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SiteIcon siteIcon) throws IOException {
        String str = siteIcon.size;
        if (str != null) {
            xj5Var.h(1, str, false);
            String str2 = siteIcon.url;
            if (str2 != null) {
                xj5Var.h(2, str2, false);
                return;
            }
            throw new UninitializedMessageException(siteIcon);
        }
        throw new UninitializedMessageException(siteIcon);
    }
}
