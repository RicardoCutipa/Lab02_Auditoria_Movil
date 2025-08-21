package com.wandoujia.em.common.proto;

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
public final class HotQueryResult implements Externalizable, dr4, vu6 {
    static final HotQueryResult DEFAULT_INSTANCE = new HotQueryResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<HotQueryItem> queries;
    private ResultStatus status;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("status", 1);
        hashMap.put("queries", 2);
    }

    public HotQueryResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static HotQueryResult getDefaultInstance() {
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
        if (obj == null || HotQueryResult.class != obj.getClass()) {
            return false;
        }
        HotQueryResult hotQueryResult = (HotQueryResult) obj;
        if (a(this.status, hotQueryResult.status) && a(this.queries, hotQueryResult.queries)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "queries";
        }
        return "status";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<HotQueryItem> getQueriesList() {
        return this.queries;
    }

    public ResultStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.status, this.queries});
    }

    public String messageFullName() {
        return HotQueryResult.class.getName();
    }

    public String messageName() {
        return HotQueryResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setQueriesList(List<HotQueryItem> list) {
        this.queries = list;
    }

    public void setStatus(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    public String toString() {
        return "HotQueryResult{status=" + this.status + ", queries=" + this.queries + '}';
    }

    public Class<HotQueryResult> typeClass() {
        return HotQueryResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public HotQueryResult(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    @Override // o.vu6
    public boolean isInitialized(HotQueryResult hotQueryResult) {
        return hotQueryResult.status != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, HotQueryResult hotQueryResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                hotQueryResult.status = (ResultStatus) pm3Var.c(hotQueryResult.status, ResultStatus.getSchema());
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                if (hotQueryResult.queries == null) {
                    hotQueryResult.queries = new ArrayList();
                }
                hotQueryResult.queries.add(pm3Var.c(null, HotQueryItem.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public HotQueryResult newMessage() {
        return new HotQueryResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, HotQueryResult hotQueryResult) throws IOException {
        ResultStatus resultStatus = hotQueryResult.status;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            List<HotQueryItem> list = hotQueryResult.queries;
            if (list != null) {
                for (HotQueryItem hotQueryItem : list) {
                    if (hotQueryItem != null) {
                        xj5Var.d(2, hotQueryItem, HotQueryItem.getSchema(), true);
                    }
                }
                return;
            }
            return;
        }
        throw new UninitializedMessageException(hotQueryResult);
    }
}
