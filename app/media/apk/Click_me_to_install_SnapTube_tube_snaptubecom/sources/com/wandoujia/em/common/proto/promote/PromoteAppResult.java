package com.wandoujia.em.common.proto.promote;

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
public final class PromoteAppResult implements Externalizable, dr4, vu6 {
    static final PromoteAppResult DEFAULT_INSTANCE = new PromoteAppResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<PromoteAppBean> items;
    private String nextToken;
    private ResultStatus resultStatus;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("resultStatus", 1);
        hashMap.put("nextToken", 2);
        hashMap.put("items", 3);
    }

    public PromoteAppResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static PromoteAppResult getDefaultInstance() {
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
        if (obj == null || PromoteAppResult.class != obj.getClass()) {
            return false;
        }
        PromoteAppResult promoteAppResult = (PromoteAppResult) obj;
        if (a(this.resultStatus, promoteAppResult.resultStatus) && a(this.nextToken, promoteAppResult.nextToken) && a(this.items, promoteAppResult.items)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return "items";
            }
            return "nextToken";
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

    public List<PromoteAppBean> getItemsList() {
        return this.items;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public ResultStatus getResultStatus() {
        return this.resultStatus;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.resultStatus, this.nextToken, this.items});
    }

    public String messageFullName() {
        return PromoteAppResult.class.getName();
    }

    public String messageName() {
        return PromoteAppResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setItemsList(List<PromoteAppBean> list) {
        this.items = list;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public void setResultStatus(ResultStatus resultStatus) {
        this.resultStatus = resultStatus;
    }

    public String toString() {
        return "PromoteAppResult{resultStatus=" + this.resultStatus + ", nextToken=" + this.nextToken + ", items=" + this.items + '}';
    }

    public Class<PromoteAppResult> typeClass() {
        return PromoteAppResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public PromoteAppResult(ResultStatus resultStatus) {
        this.resultStatus = resultStatus;
    }

    @Override // o.vu6
    public boolean isInitialized(PromoteAppResult promoteAppResult) {
        return promoteAppResult.resultStatus != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, PromoteAppResult promoteAppResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                promoteAppResult.resultStatus = (ResultStatus) pm3Var.c(promoteAppResult.resultStatus, ResultStatus.getSchema());
            } else if (b == 2) {
                promoteAppResult.nextToken = pm3Var.readString();
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                if (promoteAppResult.items == null) {
                    promoteAppResult.items = new ArrayList();
                }
                promoteAppResult.items.add(pm3Var.c(null, PromoteAppBean.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public PromoteAppResult newMessage() {
        return new PromoteAppResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, PromoteAppResult promoteAppResult) throws IOException {
        ResultStatus resultStatus = promoteAppResult.resultStatus;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            String str = promoteAppResult.nextToken;
            if (str != null) {
                xj5Var.h(2, str, false);
            }
            List<PromoteAppBean> list = promoteAppResult.items;
            if (list != null) {
                for (PromoteAppBean promoteAppBean : list) {
                    if (promoteAppBean != null) {
                        xj5Var.d(3, promoteAppBean, PromoteAppBean.getSchema(), true);
                    }
                }
                return;
            }
            return;
        }
        throw new UninitializedMessageException(promoteAppResult);
    }
}
