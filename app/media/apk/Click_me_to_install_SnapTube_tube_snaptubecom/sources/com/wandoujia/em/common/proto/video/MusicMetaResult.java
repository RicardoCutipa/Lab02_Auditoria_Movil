package com.wandoujia.em.common.proto.video;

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
public final class MusicMetaResult implements Externalizable, dr4, vu6 {
    static final MusicMetaResult DEFAULT_INSTANCE = new MusicMetaResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<MusicMetaBean> meta;
    private ResultStatus resultStatus;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("resultStatus", 1);
        hashMap.put("meta", 2);
    }

    public MusicMetaResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static MusicMetaResult getDefaultInstance() {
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
        if (obj == null || MusicMetaResult.class != obj.getClass()) {
            return false;
        }
        MusicMetaResult musicMetaResult = (MusicMetaResult) obj;
        if (a(this.resultStatus, musicMetaResult.resultStatus) && a(this.meta, musicMetaResult.meta)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "meta";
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

    public List<MusicMetaBean> getMetaList() {
        return this.meta;
    }

    public ResultStatus getResultStatus() {
        return this.resultStatus;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.resultStatus, this.meta});
    }

    public String messageFullName() {
        return MusicMetaResult.class.getName();
    }

    public String messageName() {
        return MusicMetaResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setMetaList(List<MusicMetaBean> list) {
        this.meta = list;
    }

    public void setResultStatus(ResultStatus resultStatus) {
        this.resultStatus = resultStatus;
    }

    public String toString() {
        return "MusicMetaResult{resultStatus=" + this.resultStatus + ", meta=" + this.meta + '}';
    }

    public Class<MusicMetaResult> typeClass() {
        return MusicMetaResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public MusicMetaResult(ResultStatus resultStatus) {
        this.resultStatus = resultStatus;
    }

    @Override // o.vu6
    public boolean isInitialized(MusicMetaResult musicMetaResult) {
        return musicMetaResult.resultStatus != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, MusicMetaResult musicMetaResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                musicMetaResult.resultStatus = (ResultStatus) pm3Var.c(musicMetaResult.resultStatus, ResultStatus.getSchema());
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                if (musicMetaResult.meta == null) {
                    musicMetaResult.meta = new ArrayList();
                }
                musicMetaResult.meta.add(pm3Var.c(null, MusicMetaBean.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public MusicMetaResult newMessage() {
        return new MusicMetaResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, MusicMetaResult musicMetaResult) throws IOException {
        ResultStatus resultStatus = musicMetaResult.resultStatus;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            List<MusicMetaBean> list = musicMetaResult.meta;
            if (list != null) {
                for (MusicMetaBean musicMetaBean : list) {
                    if (musicMetaBean != null) {
                        xj5Var.d(2, musicMetaBean, MusicMetaBean.getSchema(), true);
                    }
                }
                return;
            }
            return;
        }
        throw new UninitializedMessageException(musicMetaResult);
    }
}
