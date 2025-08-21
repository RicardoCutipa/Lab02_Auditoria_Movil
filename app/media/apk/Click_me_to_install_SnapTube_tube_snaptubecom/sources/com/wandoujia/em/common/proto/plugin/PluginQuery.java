package com.wandoujia.em.common.proto.plugin;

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
public final class PluginQuery implements Externalizable, dr4, vu6 {
    static final PluginQuery DEFAULT_INSTANCE = new PluginQuery();
    private static final HashMap<String, Integer> __fieldMap;
    private String name;
    private String version;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("name", 1);
        hashMap.put("version", 2);
    }

    public PluginQuery() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static PluginQuery getDefaultInstance() {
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
        if (obj == null || PluginQuery.class != obj.getClass()) {
            return false;
        }
        PluginQuery pluginQuery = (PluginQuery) obj;
        if (a(this.name, pluginQuery.name) && a(this.version, pluginQuery.version)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "version";
        }
        return "name";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.version});
    }

    public String messageFullName() {
        return PluginQuery.class.getName();
    }

    public String messageName() {
        return PluginQuery.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "PluginQuery{name=" + this.name + ", version=" + this.version + '}';
    }

    public Class<PluginQuery> typeClass() {
        return PluginQuery.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public PluginQuery(String str, String str2) {
        this.name = str;
        this.version = str2;
    }

    @Override // o.vu6
    public boolean isInitialized(PluginQuery pluginQuery) {
        return (pluginQuery.name == null || pluginQuery.version == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, PluginQuery pluginQuery) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                pluginQuery.name = pm3Var.readString();
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                pluginQuery.version = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public PluginQuery newMessage() {
        return new PluginQuery();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, PluginQuery pluginQuery) throws IOException {
        String str = pluginQuery.name;
        if (str != null) {
            xj5Var.h(1, str, false);
            String str2 = pluginQuery.version;
            if (str2 != null) {
                xj5Var.h(2, str2, false);
                return;
            }
            throw new UninitializedMessageException(pluginQuery);
        }
        throw new UninitializedMessageException(pluginQuery);
    }
}
