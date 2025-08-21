package com.wandoujia.em.common.proto;

import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.Constants;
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
public final class ExtensionMeta implements Externalizable, dr4, vu6 {
    static final ExtensionMeta DEFAULT_INSTANCE = new ExtensionMeta();
    private static final HashMap<String, Integer> __fieldMap;
    private String clickUrl;
    private String downloadUrl;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put(Constants.CLICK_URL, 1);
        hashMap.put(Format.Fields.DOWNLOAD_URL, 2);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static ExtensionMeta getDefaultInstance() {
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
        if (obj == null || ExtensionMeta.class != obj.getClass()) {
            return false;
        }
        ExtensionMeta extensionMeta = (ExtensionMeta) obj;
        if (a(this.clickUrl, extensionMeta.clickUrl) && a(this.downloadUrl, extensionMeta.downloadUrl)) {
            return true;
        }
        return false;
    }

    public String getClickUrl() {
        return this.clickUrl;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return Format.Fields.DOWNLOAD_URL;
        }
        return Constants.CLICK_URL;
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.clickUrl, this.downloadUrl});
    }

    @Override // o.vu6
    public boolean isInitialized(ExtensionMeta extensionMeta) {
        return true;
    }

    public String messageFullName() {
        return ExtensionMeta.class.getName();
    }

    public String messageName() {
        return ExtensionMeta.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setClickUrl(String str) {
        this.clickUrl = str;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public String toString() {
        return "ExtensionMeta{clickUrl=" + this.clickUrl + ", downloadUrl=" + this.downloadUrl + '}';
    }

    public Class<ExtensionMeta> typeClass() {
        return ExtensionMeta.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, ExtensionMeta extensionMeta) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                extensionMeta.clickUrl = pm3Var.readString();
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                extensionMeta.downloadUrl = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public ExtensionMeta newMessage() {
        return new ExtensionMeta();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, ExtensionMeta extensionMeta) throws IOException {
        String str = extensionMeta.clickUrl;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = extensionMeta.downloadUrl;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
    }
}
