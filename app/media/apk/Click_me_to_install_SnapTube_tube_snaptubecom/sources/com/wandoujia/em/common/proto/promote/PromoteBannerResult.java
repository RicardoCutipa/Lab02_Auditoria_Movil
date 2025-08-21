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
public final class PromoteBannerResult implements Externalizable, dr4, vu6 {
    static final PromoteBannerResult DEFAULT_INSTANCE = new PromoteBannerResult();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer interval;
    private List<PromoteBanner> items;
    private ResultStatus resultStatus;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("resultStatus", 1);
        hashMap.put("items", 2);
        hashMap.put("interval", 3);
    }

    public PromoteBannerResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static PromoteBannerResult getDefaultInstance() {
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
        if (obj == null || PromoteBannerResult.class != obj.getClass()) {
            return false;
        }
        PromoteBannerResult promoteBannerResult = (PromoteBannerResult) obj;
        if (a(this.resultStatus, promoteBannerResult.resultStatus) && a(this.items, promoteBannerResult.items) && a(this.interval, promoteBannerResult.interval)) {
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
                return "interval";
            }
            return "items";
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

    public Integer getInterval() {
        return this.interval;
    }

    public List<PromoteBanner> getItemsList() {
        return this.items;
    }

    public ResultStatus getResultStatus() {
        return this.resultStatus;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.resultStatus, this.items, this.interval});
    }

    public String messageFullName() {
        return PromoteBannerResult.class.getName();
    }

    public String messageName() {
        return PromoteBannerResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setInterval(Integer num) {
        this.interval = num;
    }

    public void setItemsList(List<PromoteBanner> list) {
        this.items = list;
    }

    public void setResultStatus(ResultStatus resultStatus) {
        this.resultStatus = resultStatus;
    }

    public String toString() {
        return "PromoteBannerResult{resultStatus=" + this.resultStatus + ", items=" + this.items + ", interval=" + this.interval + '}';
    }

    public Class<PromoteBannerResult> typeClass() {
        return PromoteBannerResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public PromoteBannerResult(ResultStatus resultStatus, Integer num) {
        this.resultStatus = resultStatus;
        this.interval = num;
    }

    @Override // o.vu6
    public boolean isInitialized(PromoteBannerResult promoteBannerResult) {
        return (promoteBannerResult.resultStatus == null || promoteBannerResult.interval == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, PromoteBannerResult promoteBannerResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                promoteBannerResult.resultStatus = (ResultStatus) pm3Var.c(promoteBannerResult.resultStatus, ResultStatus.getSchema());
            } else if (b == 2) {
                if (promoteBannerResult.items == null) {
                    promoteBannerResult.items = new ArrayList();
                }
                promoteBannerResult.items.add(pm3Var.c(null, PromoteBanner.getSchema()));
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                promoteBannerResult.interval = Integer.valueOf(pm3Var.readInt32());
            }
        }
    }

    @Override // o.vu6
    public PromoteBannerResult newMessage() {
        return new PromoteBannerResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, PromoteBannerResult promoteBannerResult) throws IOException {
        ResultStatus resultStatus = promoteBannerResult.resultStatus;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            List<PromoteBanner> list = promoteBannerResult.items;
            if (list != null) {
                for (PromoteBanner promoteBanner : list) {
                    if (promoteBanner != null) {
                        xj5Var.d(2, promoteBanner, PromoteBanner.getSchema(), true);
                    }
                }
            }
            Integer num = promoteBannerResult.interval;
            if (num != null) {
                xj5Var.f(3, num.intValue(), false);
                return;
            }
            throw new UninitializedMessageException(promoteBannerResult);
        }
        throw new UninitializedMessageException(promoteBannerResult);
    }
}
