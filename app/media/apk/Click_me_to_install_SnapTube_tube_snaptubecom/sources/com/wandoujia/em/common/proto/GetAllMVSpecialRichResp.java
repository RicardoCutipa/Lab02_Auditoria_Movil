package com.wandoujia.em.common.proto;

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
public final class GetAllMVSpecialRichResp implements Externalizable, dr4, vu6 {
    static final GetAllMVSpecialRichResp DEFAULT_INSTANCE = new GetAllMVSpecialRichResp();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer nextOffset;
    private List<GetMVSpecialDetailResp> videoSpecialDetail;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("videoSpecialDetail", 1);
        hashMap.put("nextOffset", 2);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static GetAllMVSpecialRichResp getDefaultInstance() {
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
        if (obj == null || GetAllMVSpecialRichResp.class != obj.getClass()) {
            return false;
        }
        GetAllMVSpecialRichResp getAllMVSpecialRichResp = (GetAllMVSpecialRichResp) obj;
        if (a(this.videoSpecialDetail, getAllMVSpecialRichResp.videoSpecialDetail) && a(this.nextOffset, getAllMVSpecialRichResp.nextOffset)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "nextOffset";
        }
        return "videoSpecialDetail";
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

    public List<GetMVSpecialDetailResp> getVideoSpecialDetailList() {
        return this.videoSpecialDetail;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.videoSpecialDetail, this.nextOffset});
    }

    @Override // o.vu6
    public boolean isInitialized(GetAllMVSpecialRichResp getAllMVSpecialRichResp) {
        return true;
    }

    public String messageFullName() {
        return GetAllMVSpecialRichResp.class.getName();
    }

    public String messageName() {
        return GetAllMVSpecialRichResp.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setNextOffset(Integer num) {
        this.nextOffset = num;
    }

    public void setVideoSpecialDetailList(List<GetMVSpecialDetailResp> list) {
        this.videoSpecialDetail = list;
    }

    public String toString() {
        return "GetAllMVSpecialRichResp{videoSpecialDetail=" + this.videoSpecialDetail + ", nextOffset=" + this.nextOffset + '}';
    }

    public Class<GetAllMVSpecialRichResp> typeClass() {
        return GetAllMVSpecialRichResp.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, GetAllMVSpecialRichResp getAllMVSpecialRichResp) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                if (getAllMVSpecialRichResp.videoSpecialDetail == null) {
                    getAllMVSpecialRichResp.videoSpecialDetail = new ArrayList();
                }
                getAllMVSpecialRichResp.videoSpecialDetail.add(pm3Var.c(null, GetMVSpecialDetailResp.getSchema()));
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                getAllMVSpecialRichResp.nextOffset = Integer.valueOf(pm3Var.readInt32());
            }
        }
    }

    @Override // o.vu6
    public GetAllMVSpecialRichResp newMessage() {
        return new GetAllMVSpecialRichResp();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, GetAllMVSpecialRichResp getAllMVSpecialRichResp) throws IOException {
        List<GetMVSpecialDetailResp> list = getAllMVSpecialRichResp.videoSpecialDetail;
        if (list != null) {
            for (GetMVSpecialDetailResp getMVSpecialDetailResp : list) {
                if (getMVSpecialDetailResp != null) {
                    xj5Var.d(1, getMVSpecialDetailResp, GetMVSpecialDetailResp.getSchema(), true);
                }
            }
        }
        Integer num = getAllMVSpecialRichResp.nextOffset;
        if (num != null) {
            xj5Var.f(2, num.intValue(), false);
        }
    }
}
