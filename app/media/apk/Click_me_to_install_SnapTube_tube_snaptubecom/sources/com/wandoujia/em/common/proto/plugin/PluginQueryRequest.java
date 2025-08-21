package com.wandoujia.em.common.proto.plugin;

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
public final class PluginQueryRequest implements Externalizable, dr4, vu6 {
    static final PluginQueryRequest DEFAULT_INSTANCE = new PluginQueryRequest();
    private static final HashMap<String, Integer> __fieldMap;
    private List<String> cpuAbis;
    private List<PluginQuery> plugins;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("cpuAbis", 1);
        hashMap.put("plugins", 2);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static PluginQueryRequest getDefaultInstance() {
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
        if (obj == null || PluginQueryRequest.class != obj.getClass()) {
            return false;
        }
        PluginQueryRequest pluginQueryRequest = (PluginQueryRequest) obj;
        if (a(this.cpuAbis, pluginQueryRequest.cpuAbis) && a(this.plugins, pluginQueryRequest.plugins)) {
            return true;
        }
        return false;
    }

    public List<String> getCpuAbisList() {
        return this.cpuAbis;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "plugins";
        }
        return "cpuAbis";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<PluginQuery> getPluginsList() {
        return this.plugins;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.cpuAbis, this.plugins});
    }

    @Override // o.vu6
    public boolean isInitialized(PluginQueryRequest pluginQueryRequest) {
        return true;
    }

    public String messageFullName() {
        return PluginQueryRequest.class.getName();
    }

    public String messageName() {
        return PluginQueryRequest.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setCpuAbisList(List<String> list) {
        this.cpuAbis = list;
    }

    public void setPluginsList(List<PluginQuery> list) {
        this.plugins = list;
    }

    public String toString() {
        return "PluginQueryRequest{cpuAbis=" + this.cpuAbis + ", plugins=" + this.plugins + '}';
    }

    public Class<PluginQueryRequest> typeClass() {
        return PluginQueryRequest.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, PluginQueryRequest pluginQueryRequest) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                if (pluginQueryRequest.cpuAbis == null) {
                    pluginQueryRequest.cpuAbis = new ArrayList();
                }
                pluginQueryRequest.cpuAbis.add(pm3Var.readString());
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                if (pluginQueryRequest.plugins == null) {
                    pluginQueryRequest.plugins = new ArrayList();
                }
                pluginQueryRequest.plugins.add(pm3Var.c(null, PluginQuery.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public PluginQueryRequest newMessage() {
        return new PluginQueryRequest();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, PluginQueryRequest pluginQueryRequest) throws IOException {
        List<String> list = pluginQueryRequest.cpuAbis;
        if (list != null) {
            for (String str : list) {
                if (str != null) {
                    xj5Var.h(1, str, true);
                }
            }
        }
        List<PluginQuery> list2 = pluginQueryRequest.plugins;
        if (list2 != null) {
            for (PluginQuery pluginQuery : list2) {
                if (pluginQuery != null) {
                    xj5Var.d(2, pluginQuery, PluginQuery.getSchema(), true);
                }
            }
        }
    }
}
