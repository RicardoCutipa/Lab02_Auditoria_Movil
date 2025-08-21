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
public final class RecommendResult implements Externalizable, dr4, vu6 {
    static final RecommendResult DEFAULT_INSTANCE = new RecommendResult();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer nextOffset;
    private ResultStatus status;
    private List<RecommendVideo> topVideo;
    private Integer total;
    private List<RecommendVideo> video;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("status", 1);
        hashMap.put("total", 2);
        hashMap.put("nextOffset", 3);
        hashMap.put("video", 4);
        hashMap.put("topVideo", 5);
    }

    public RecommendResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static RecommendResult getDefaultInstance() {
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
        if (obj == null || RecommendResult.class != obj.getClass()) {
            return false;
        }
        RecommendResult recommendResult = (RecommendResult) obj;
        if (a(this.status, recommendResult.status) && a(this.total, recommendResult.total) && a(this.nextOffset, recommendResult.nextOffset) && a(this.video, recommendResult.video) && a(this.topVideo, recommendResult.topVideo)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return null;
                        }
                        return "topVideo";
                    }
                    return "video";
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

    public ResultStatus getStatus() {
        return this.status;
    }

    public List<RecommendVideo> getTopVideoList() {
        return this.topVideo;
    }

    public Integer getTotal() {
        return this.total;
    }

    public List<RecommendVideo> getVideoList() {
        return this.video;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.status, this.total, this.nextOffset, this.video, this.topVideo});
    }

    public String messageFullName() {
        return RecommendResult.class.getName();
    }

    public String messageName() {
        return RecommendResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setNextOffset(Integer num) {
        this.nextOffset = num;
    }

    public void setStatus(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    public void setTopVideoList(List<RecommendVideo> list) {
        this.topVideo = list;
    }

    public void setTotal(Integer num) {
        this.total = num;
    }

    public void setVideoList(List<RecommendVideo> list) {
        this.video = list;
    }

    public String toString() {
        return "RecommendResult{status=" + this.status + ", total=" + this.total + ", nextOffset=" + this.nextOffset + ", video=" + this.video + ", topVideo=" + this.topVideo + '}';
    }

    public Class<RecommendResult> typeClass() {
        return RecommendResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public RecommendResult(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    @Override // o.vu6
    public boolean isInitialized(RecommendResult recommendResult) {
        return recommendResult.status != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, RecommendResult recommendResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                recommendResult.status = (ResultStatus) pm3Var.c(recommendResult.status, ResultStatus.getSchema());
            } else if (b == 2) {
                recommendResult.total = Integer.valueOf(pm3Var.readInt32());
            } else if (b == 3) {
                recommendResult.nextOffset = Integer.valueOf(pm3Var.readInt32());
            } else if (b == 4) {
                if (recommendResult.video == null) {
                    recommendResult.video = new ArrayList();
                }
                recommendResult.video.add(pm3Var.c(null, RecommendVideo.getSchema()));
            } else if (b != 5) {
                pm3Var.a(b, this);
            } else {
                if (recommendResult.topVideo == null) {
                    recommendResult.topVideo = new ArrayList();
                }
                recommendResult.topVideo.add(pm3Var.c(null, RecommendVideo.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public RecommendResult newMessage() {
        return new RecommendResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, RecommendResult recommendResult) throws IOException {
        ResultStatus resultStatus = recommendResult.status;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            Integer num = recommendResult.total;
            if (num != null) {
                xj5Var.f(2, num.intValue(), false);
            }
            Integer num2 = recommendResult.nextOffset;
            if (num2 != null) {
                xj5Var.f(3, num2.intValue(), false);
            }
            List<RecommendVideo> list = recommendResult.video;
            if (list != null) {
                for (RecommendVideo recommendVideo : list) {
                    if (recommendVideo != null) {
                        xj5Var.d(4, recommendVideo, RecommendVideo.getSchema(), true);
                    }
                }
            }
            List<RecommendVideo> list2 = recommendResult.topVideo;
            if (list2 != null) {
                for (RecommendVideo recommendVideo2 : list2) {
                    if (recommendVideo2 != null) {
                        xj5Var.d(5, recommendVideo2, RecommendVideo.getSchema(), true);
                    }
                }
                return;
            }
            return;
        }
        throw new UninitializedMessageException(recommendResult);
    }
}
