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
public final class SpeedDialListResult implements Externalizable, dr4, vu6 {
    static final SpeedDialListResult DEFAULT_INSTANCE = new SpeedDialListResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<Site> speedDials;
    private ResultStatus status;
    private String version;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("status", 1);
        hashMap.put("speedDials", 2);
        hashMap.put("version", 3);
    }

    public SpeedDialListResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SpeedDialListResult getDefaultInstance() {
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
        if (obj == null || SpeedDialListResult.class != obj.getClass()) {
            return false;
        }
        SpeedDialListResult speedDialListResult = (SpeedDialListResult) obj;
        if (a(this.status, speedDialListResult.status) && a(this.speedDials, speedDialListResult.speedDials) && a(this.version, speedDialListResult.version)) {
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
                return "version";
            }
            return "speedDials";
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

    public List<Site> getSpeedDialsList() {
        return this.speedDials;
    }

    public ResultStatus getStatus() {
        return this.status;
    }

    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.status, this.speedDials, this.version});
    }

    public String messageFullName() {
        return SpeedDialListResult.class.getName();
    }

    public String messageName() {
        return SpeedDialListResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setSpeedDialsList(List<Site> list) {
        this.speedDials = list;
    }

    public void setStatus(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "SpeedDialListResult{status=" + this.status + ", speedDials=" + this.speedDials + ", version=" + this.version + '}';
    }

    public Class<SpeedDialListResult> typeClass() {
        return SpeedDialListResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public SpeedDialListResult(ResultStatus resultStatus, String str) {
        this.status = resultStatus;
        this.version = str;
    }

    @Override // o.vu6
    public boolean isInitialized(SpeedDialListResult speedDialListResult) {
        return (speedDialListResult.status == null || speedDialListResult.version == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SpeedDialListResult speedDialListResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                speedDialListResult.status = (ResultStatus) pm3Var.c(speedDialListResult.status, ResultStatus.getSchema());
            } else if (b == 2) {
                if (speedDialListResult.speedDials == null) {
                    speedDialListResult.speedDials = new ArrayList();
                }
                speedDialListResult.speedDials.add(pm3Var.c(null, Site.getSchema()));
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                speedDialListResult.version = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public SpeedDialListResult newMessage() {
        return new SpeedDialListResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SpeedDialListResult speedDialListResult) throws IOException {
        ResultStatus resultStatus = speedDialListResult.status;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            List<Site> list = speedDialListResult.speedDials;
            if (list != null) {
                for (Site site : list) {
                    if (site != null) {
                        xj5Var.d(2, site, Site.getSchema(), true);
                    }
                }
            }
            String str = speedDialListResult.version;
            if (str != null) {
                xj5Var.h(3, str, false);
                return;
            }
            throw new UninitializedMessageException(speedDialListResult);
        }
        throw new UninitializedMessageException(speedDialListResult);
    }
}
