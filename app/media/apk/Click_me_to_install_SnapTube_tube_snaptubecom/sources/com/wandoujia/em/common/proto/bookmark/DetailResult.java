package com.wandoujia.em.common.proto.bookmark;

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
public final class DetailResult implements Externalizable, dr4, vu6 {
    static final DetailResult DEFAULT_INSTANCE = new DetailResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<Site> detail;
    private ResultStatus status;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("status", 1);
        hashMap.put("detail", 2);
    }

    public DetailResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static DetailResult getDefaultInstance() {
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
        if (obj == null || DetailResult.class != obj.getClass()) {
            return false;
        }
        DetailResult detailResult = (DetailResult) obj;
        if (a(this.status, detailResult.status) && a(this.detail, detailResult.detail)) {
            return true;
        }
        return false;
    }

    public List<Site> getDetailList() {
        return this.detail;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "detail";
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

    public ResultStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.status, this.detail});
    }

    public String messageFullName() {
        return DetailResult.class.getName();
    }

    public String messageName() {
        return DetailResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setDetailList(List<Site> list) {
        this.detail = list;
    }

    public void setStatus(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    public String toString() {
        return "DetailResult{status=" + this.status + ", detail=" + this.detail + '}';
    }

    public Class<DetailResult> typeClass() {
        return DetailResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public DetailResult(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    @Override // o.vu6
    public boolean isInitialized(DetailResult detailResult) {
        return detailResult.status != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, DetailResult detailResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                detailResult.status = (ResultStatus) pm3Var.c(detailResult.status, ResultStatus.getSchema());
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                if (detailResult.detail == null) {
                    detailResult.detail = new ArrayList();
                }
                detailResult.detail.add(pm3Var.c(null, Site.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public DetailResult newMessage() {
        return new DetailResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, DetailResult detailResult) throws IOException {
        ResultStatus resultStatus = detailResult.status;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            List<Site> list = detailResult.detail;
            if (list != null) {
                for (Site site : list) {
                    if (site != null) {
                        xj5Var.d(2, site, Site.getSchema(), true);
                    }
                }
                return;
            }
            return;
        }
        throw new UninitializedMessageException(detailResult);
    }
}
