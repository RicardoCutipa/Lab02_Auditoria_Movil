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
public final class ServiceEndpoint implements Externalizable, dr4, vu6 {
    static final ServiceEndpoint DEFAULT_INSTANCE = new ServiceEndpoint();
    private static final HashMap<String, Integer> __fieldMap;
    private String data;
    private WebCommandMetadata webCommandMetadata;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("data", 1);
        hashMap.put("webCommandMetadata", 2);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static ServiceEndpoint getDefaultInstance() {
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
        if (obj == null || ServiceEndpoint.class != obj.getClass()) {
            return false;
        }
        ServiceEndpoint serviceEndpoint = (ServiceEndpoint) obj;
        if (a(this.data, serviceEndpoint.data) && a(this.webCommandMetadata, serviceEndpoint.webCommandMetadata)) {
            return true;
        }
        return false;
    }

    public String getData() {
        return this.data;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "webCommandMetadata";
        }
        return "data";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public WebCommandMetadata getWebCommandMetadata() {
        return this.webCommandMetadata;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.data, this.webCommandMetadata});
    }

    @Override // o.vu6
    public boolean isInitialized(ServiceEndpoint serviceEndpoint) {
        return true;
    }

    public String messageFullName() {
        return ServiceEndpoint.class.getName();
    }

    public String messageName() {
        return ServiceEndpoint.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setWebCommandMetadata(WebCommandMetadata webCommandMetadata) {
        this.webCommandMetadata = webCommandMetadata;
    }

    public String toString() {
        return "ServiceEndpoint{data=" + this.data + ", webCommandMetadata=" + this.webCommandMetadata + '}';
    }

    public Class<ServiceEndpoint> typeClass() {
        return ServiceEndpoint.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, ServiceEndpoint serviceEndpoint) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                serviceEndpoint.data = pm3Var.readString();
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                serviceEndpoint.webCommandMetadata = (WebCommandMetadata) pm3Var.c(serviceEndpoint.webCommandMetadata, WebCommandMetadata.getSchema());
            }
        }
    }

    @Override // o.vu6
    public ServiceEndpoint newMessage() {
        return new ServiceEndpoint();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, ServiceEndpoint serviceEndpoint) throws IOException {
        String str = serviceEndpoint.data;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        WebCommandMetadata webCommandMetadata = serviceEndpoint.webCommandMetadata;
        if (webCommandMetadata != null) {
            xj5Var.d(2, webCommandMetadata, WebCommandMetadata.getSchema(), false);
        }
    }
}
