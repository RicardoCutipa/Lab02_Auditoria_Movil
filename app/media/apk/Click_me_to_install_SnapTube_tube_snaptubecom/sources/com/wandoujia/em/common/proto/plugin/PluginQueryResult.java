package com.wandoujia.em.common.proto.plugin;

import com.wandoujia.em.common.proto.common.ResultStatus;
import io.protostuff.UninitializedMessageException;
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
public final class PluginQueryResult implements Externalizable, dr4, vu6 {
    static final PluginQueryResult DEFAULT_INSTANCE = new PluginQueryResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<PluginInfo> plugins;
    private ResultStatus resultStatus;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("resultStatus", 1);
        hashMap.put("plugins", 2);
    }

    public PluginQueryResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static PluginQueryResult getDefaultInstance() {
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
        if (obj == null || PluginQueryResult.class != obj.getClass()) {
            return false;
        }
        PluginQueryResult pluginQueryResult = (PluginQueryResult) obj;
        if (a(this.resultStatus, pluginQueryResult.resultStatus) && a(this.plugins, pluginQueryResult.plugins)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "plugins";
        }
        return "resultStatus";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<PluginInfo> getPluginsList() {
        return this.plugins;
    }

    public ResultStatus getResultStatus() {
        return this.resultStatus;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.resultStatus, this.plugins});
    }

    public String messageFullName() {
        return PluginQueryResult.class.getName();
    }

    public String messageName() {
        return PluginQueryResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setPluginsList(List<PluginInfo> list) {
        this.plugins = list;
    }

    public void setResultStatus(ResultStatus resultStatus) {
        this.resultStatus = resultStatus;
    }

    public String toString() {
        return "PluginQueryResult{resultStatus=" + this.resultStatus + ", plugins=" + this.plugins + '}';
    }

    public Class<PluginQueryResult> typeClass() {
        return PluginQueryResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public PluginQueryResult(ResultStatus resultStatus) {
        this.resultStatus = resultStatus;
    }

    @Override // o.vu6
    public boolean isInitialized(PluginQueryResult pluginQueryResult) {
        return pluginQueryResult.resultStatus != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, PluginQueryResult pluginQueryResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                pluginQueryResult.resultStatus = (ResultStatus) pm3Var.c(pluginQueryResult.resultStatus, ResultStatus.getSchema());
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                if (pluginQueryResult.plugins == null) {
                    pluginQueryResult.plugins = new ArrayList();
                }
                pluginQueryResult.plugins.add(pm3Var.c(null, PluginInfo.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public PluginQueryResult newMessage() {
        return new PluginQueryResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, PluginQueryResult pluginQueryResult) throws IOException {
        ResultStatus resultStatus = pluginQueryResult.resultStatus;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            List<PluginInfo> list = pluginQueryResult.plugins;
            if (list != null) {
                for (PluginInfo pluginInfo : list) {
                    if (pluginInfo != null) {
                        xj5Var.d(2, pluginInfo, PluginInfo.getSchema(), true);
                    }
                }
                return;
            }
            return;
        }
        throw new UninitializedMessageException(pluginQueryResult);
    }
}
