package com.wandoujia.em.common.proto.plugin;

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
import o.ze0;
/* loaded from: classes4.dex */
public final class PluginInfo implements Externalizable, dr4, vu6 {
    private static final HashMap<String, Integer> __fieldMap;
    private String cpuAbi;
    private String md5;
    private String name;
    private Long size;
    private Boolean supported;
    private String url;
    private String version;
    static final PluginInfo DEFAULT_INSTANCE = new PluginInfo();
    static final String DEFAULT_CPU_ABI = ze0.c("");
    static final String DEFAULT_URL = ze0.c("");
    static final Long DEFAULT_SIZE = new Long(0);
    static final String DEFAULT_MD5 = ze0.c("");

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("name", 1);
        hashMap.put("version", 2);
        hashMap.put("supported", 3);
        hashMap.put("cpuAbi", 4);
        hashMap.put("url", 5);
        hashMap.put(Format.Fields.SIZE, 6);
        hashMap.put("md5", 7);
    }

    public PluginInfo() {
        this.cpuAbi = DEFAULT_CPU_ABI;
        this.url = DEFAULT_URL;
        this.size = DEFAULT_SIZE;
        this.md5 = DEFAULT_MD5;
    }

    public static PluginInfo getDefaultInstance() {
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
        if (obj == null || PluginInfo.class != obj.getClass()) {
            return false;
        }
        PluginInfo pluginInfo = (PluginInfo) obj;
        return equals(this.name, pluginInfo.name) && equals(this.version, pluginInfo.version) && equals(this.supported, pluginInfo.supported) && equals(this.cpuAbi, pluginInfo.cpuAbi) && equals(this.url, pluginInfo.url) && equals(this.size, pluginInfo.size) && equals(this.md5, pluginInfo.md5);
    }

    public String getCpuAbi() {
        return this.cpuAbi;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "name";
            case 2:
                return "version";
            case 3:
                return "supported";
            case 4:
                return "cpuAbi";
            case 5:
                return "url";
            case 6:
                return Format.Fields.SIZE;
            case 7:
                return "md5";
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

    public String getMd5() {
        return this.md5;
    }

    public String getName() {
        return this.name;
    }

    public Long getSize() {
        return this.size;
    }

    public Boolean getSupported() {
        return this.supported;
    }

    public String getUrl() {
        return this.url;
    }

    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.version, this.supported, this.cpuAbi, this.url, this.size, this.md5});
    }

    public String messageFullName() {
        return PluginInfo.class.getName();
    }

    public String messageName() {
        return PluginInfo.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setCpuAbi(String str) {
        this.cpuAbi = str;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSize(Long l) {
        this.size = l;
    }

    public void setSupported(Boolean bool) {
        this.supported = bool;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "PluginInfo{name=" + this.name + ", version=" + this.version + ", supported=" + this.supported + ", cpuAbi=" + this.cpuAbi + ", url=" + this.url + ", size=" + this.size + ", md5=" + this.md5 + '}';
    }

    public Class<PluginInfo> typeClass() {
        return PluginInfo.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public boolean isInitialized(PluginInfo pluginInfo) {
        return (pluginInfo.name == null || pluginInfo.version == null || pluginInfo.supported == null || pluginInfo.cpuAbi == null || pluginInfo.url == null || pluginInfo.size == null || pluginInfo.md5 == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, PluginInfo pluginInfo) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    pluginInfo.name = pm3Var.readString();
                    break;
                case 2:
                    pluginInfo.version = pm3Var.readString();
                    break;
                case 3:
                    pluginInfo.supported = Boolean.valueOf(pm3Var.readBool());
                    break;
                case 4:
                    pluginInfo.cpuAbi = pm3Var.readString();
                    break;
                case 5:
                    pluginInfo.url = pm3Var.readString();
                    break;
                case 6:
                    pluginInfo.size = Long.valueOf(pm3Var.readInt64());
                    break;
                case 7:
                    pluginInfo.md5 = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public PluginInfo newMessage() {
        return new PluginInfo();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, PluginInfo pluginInfo) throws IOException {
        String str = pluginInfo.name;
        if (str != null) {
            xj5Var.h(1, str, false);
            String str2 = pluginInfo.version;
            if (str2 != null) {
                xj5Var.h(2, str2, false);
                Boolean bool = pluginInfo.supported;
                if (bool != null) {
                    xj5Var.e(3, bool.booleanValue(), false);
                    String str3 = pluginInfo.cpuAbi;
                    if (str3 != null) {
                        xj5Var.h(4, str3, false);
                        String str4 = pluginInfo.url;
                        if (str4 != null) {
                            xj5Var.h(5, str4, false);
                            Long l = pluginInfo.size;
                            if (l != null) {
                                xj5Var.b(6, l.longValue(), false);
                                String str5 = pluginInfo.md5;
                                if (str5 != null) {
                                    xj5Var.h(7, str5, false);
                                    return;
                                }
                                throw new UninitializedMessageException(pluginInfo);
                            }
                            throw new UninitializedMessageException(pluginInfo);
                        }
                        throw new UninitializedMessageException(pluginInfo);
                    }
                    throw new UninitializedMessageException(pluginInfo);
                }
                throw new UninitializedMessageException(pluginInfo);
            }
            throw new UninitializedMessageException(pluginInfo);
        }
        throw new UninitializedMessageException(pluginInfo);
    }

    public PluginInfo(String str, String str2, Boolean bool, String str3, String str4, Long l, String str5) {
        this.name = str;
        this.version = str2;
        this.supported = bool;
        this.cpuAbi = str3;
        this.url = str4;
        this.size = l;
        this.md5 = str5;
    }

    private boolean equals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
