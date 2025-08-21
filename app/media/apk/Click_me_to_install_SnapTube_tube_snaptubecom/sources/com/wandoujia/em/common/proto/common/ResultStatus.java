package com.wandoujia.em.common.proto.common;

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
public final class ResultStatus implements Externalizable, dr4, vu6 {
    static final ResultStatus DEFAULT_INSTANCE = new ResultStatus();
    static final Integer DEFAULT_STATUS_CODE = new Integer(0);
    static final String DEFAULT_STATUS_DESCRIPTION = ze0.c("success");
    private static final HashMap<String, Integer> __fieldMap;
    private Integer statusCode;
    private String statusDescription;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("statusCode", 1);
        hashMap.put("statusDescription", 2);
    }

    public ResultStatus() {
        this.statusCode = DEFAULT_STATUS_CODE;
        this.statusDescription = DEFAULT_STATUS_DESCRIPTION;
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static ResultStatus getDefaultInstance() {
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
        if (obj == null || ResultStatus.class != obj.getClass()) {
            return false;
        }
        ResultStatus resultStatus = (ResultStatus) obj;
        if (a(this.statusCode, resultStatus.statusCode) && a(this.statusDescription, resultStatus.statusDescription)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "statusDescription";
        }
        return "statusCode";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public Integer getStatusCode() {
        return this.statusCode;
    }

    public String getStatusDescription() {
        return this.statusDescription;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.statusCode, this.statusDescription});
    }

    public String messageFullName() {
        return ResultStatus.class.getName();
    }

    public String messageName() {
        return ResultStatus.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public void setStatusDescription(String str) {
        this.statusDescription = str;
    }

    public String toString() {
        return "ResultStatus{statusCode=" + this.statusCode + ", statusDescription=" + this.statusDescription + '}';
    }

    public Class<ResultStatus> typeClass() {
        return ResultStatus.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public boolean isInitialized(ResultStatus resultStatus) {
        return resultStatus.statusCode != null;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, ResultStatus resultStatus) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                resultStatus.statusCode = Integer.valueOf(pm3Var.readInt32());
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                resultStatus.statusDescription = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public ResultStatus newMessage() {
        return new ResultStatus();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, ResultStatus resultStatus) throws IOException {
        Integer num = resultStatus.statusCode;
        if (num != null) {
            xj5Var.f(1, num.intValue(), false);
            String str = resultStatus.statusDescription;
            if (str == null || str == DEFAULT_STATUS_DESCRIPTION) {
                return;
            }
            xj5Var.h(2, str, false);
            return;
        }
        throw new UninitializedMessageException(resultStatus);
    }

    public ResultStatus(Integer num) {
        this.statusDescription = DEFAULT_STATUS_DESCRIPTION;
        this.statusCode = num;
    }
}
