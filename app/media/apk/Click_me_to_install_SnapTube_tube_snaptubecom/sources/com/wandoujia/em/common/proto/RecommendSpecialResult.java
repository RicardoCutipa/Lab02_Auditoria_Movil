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
public final class RecommendSpecialResult implements Externalizable, dr4, vu6 {
    static final RecommendSpecialResult DEFAULT_INSTANCE = new RecommendSpecialResult();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer nextOffset;
    private List<RecommendSpecial> special;
    private ResultStatus status;
    private Integer total;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("status", 1);
        hashMap.put("total", 2);
        hashMap.put("nextOffset", 3);
        hashMap.put("special", 4);
    }

    public RecommendSpecialResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static RecommendSpecialResult getDefaultInstance() {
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
        if (obj == null || RecommendSpecialResult.class != obj.getClass()) {
            return false;
        }
        RecommendSpecialResult recommendSpecialResult = (RecommendSpecialResult) obj;
        if (a(this.status, recommendSpecialResult.status) && a(this.total, recommendSpecialResult.total) && a(this.nextOffset, recommendSpecialResult.nextOffset) && a(this.special, recommendSpecialResult.special)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "special";
                }
                return "nextOffset";
            }
            return "total";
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

    public Integer getNextOffset() {
        return this.nextOffset;
    }

    public List<RecommendSpecial> getSpecialList() {
        return this.special;
    }

    public ResultStatus getStatus() {
        return this.status;
    }

    public Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.status, this.total, this.nextOffset, this.special});
    }

    public String messageFullName() {
        return RecommendSpecialResult.class.getName();
    }

    public String messageName() {
        return RecommendSpecialResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setNextOffset(Integer num) {
        this.nextOffset = num;
    }

    public void setSpecialList(List<RecommendSpecial> list) {
        this.special = list;
    }

    public void setStatus(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    public void setTotal(Integer num) {
        this.total = num;
    }

    public String toString() {
        return "RecommendSpecialResult{status=" + this.status + ", total=" + this.total + ", nextOffset=" + this.nextOffset + ", special=" + this.special + '}';
    }

    public Class<RecommendSpecialResult> typeClass() {
        return RecommendSpecialResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public RecommendSpecialResult(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    @Override // o.vu6
    public boolean isInitialized(RecommendSpecialResult recommendSpecialResult) {
        return recommendSpecialResult.status != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, RecommendSpecialResult recommendSpecialResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                recommendSpecialResult.status = (ResultStatus) pm3Var.c(recommendSpecialResult.status, ResultStatus.getSchema());
            } else if (b == 2) {
                recommendSpecialResult.total = Integer.valueOf(pm3Var.readInt32());
            } else if (b == 3) {
                recommendSpecialResult.nextOffset = Integer.valueOf(pm3Var.readInt32());
            } else if (b != 4) {
                pm3Var.a(b, this);
            } else {
                if (recommendSpecialResult.special == null) {
                    recommendSpecialResult.special = new ArrayList();
                }
                recommendSpecialResult.special.add(pm3Var.c(null, RecommendSpecial.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public RecommendSpecialResult newMessage() {
        return new RecommendSpecialResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, RecommendSpecialResult recommendSpecialResult) throws IOException {
        ResultStatus resultStatus = recommendSpecialResult.status;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            Integer num = recommendSpecialResult.total;
            if (num != null) {
                xj5Var.f(2, num.intValue(), false);
            }
            Integer num2 = recommendSpecialResult.nextOffset;
            if (num2 != null) {
                xj5Var.f(3, num2.intValue(), false);
            }
            List<RecommendSpecial> list = recommendSpecialResult.special;
            if (list != null) {
                for (RecommendSpecial recommendSpecial : list) {
                    if (recommendSpecial != null) {
                        xj5Var.d(4, recommendSpecial, RecommendSpecial.getSchema(), true);
                    }
                }
                return;
            }
            return;
        }
        throw new UninitializedMessageException(recommendSpecialResult);
    }
}
