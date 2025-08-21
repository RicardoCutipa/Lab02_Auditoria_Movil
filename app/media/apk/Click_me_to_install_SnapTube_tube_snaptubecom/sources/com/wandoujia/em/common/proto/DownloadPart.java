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
public final class DownloadPart implements Externalizable, dr4, vu6 {
    static final DownloadPart DEFAULT_INSTANCE = new DownloadPart();
    private static final HashMap<String, Integer> __fieldMap;
    private List<String> urls;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("urls", 1);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static DownloadPart getDefaultInstance() {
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
        if (obj != null && DownloadPart.class == obj.getClass()) {
            return a(this.urls, ((DownloadPart) obj).urls);
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            return null;
        }
        return "urls";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<String> getUrlsList() {
        return this.urls;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.urls});
    }

    @Override // o.vu6
    public boolean isInitialized(DownloadPart downloadPart) {
        return true;
    }

    public String messageFullName() {
        return DownloadPart.class.getName();
    }

    public String messageName() {
        return DownloadPart.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setUrlsList(List<String> list) {
        this.urls = list;
    }

    public String toString() {
        return "DownloadPart{urls=" + this.urls + '}';
    }

    public Class<DownloadPart> typeClass() {
        return DownloadPart.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, DownloadPart downloadPart) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b != 1) {
                pm3Var.a(b, this);
            } else {
                if (downloadPart.urls == null) {
                    downloadPart.urls = new ArrayList();
                }
                downloadPart.urls.add(pm3Var.readString());
            }
        }
    }

    @Override // o.vu6
    public DownloadPart newMessage() {
        return new DownloadPart();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, DownloadPart downloadPart) throws IOException {
        List<String> list = downloadPart.urls;
        if (list != null) {
            for (String str : list) {
                if (str != null) {
                    xj5Var.h(1, str, true);
                }
            }
        }
    }
}
