package com.wandoujia.em.common.proto;

import com.wandoujia.em.common.proto.common.ResultStatus;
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
/* loaded from: classes4.dex */
public final class VideoDetailResult implements Externalizable, dr4, vu6 {
    static final VideoDetailResult DEFAULT_INSTANCE = new VideoDetailResult();
    private static final HashMap<String, Integer> __fieldMap;
    private ResultStatus status;
    private Video video;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("status", 1);
        hashMap.put("video", 2);
    }

    public VideoDetailResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static VideoDetailResult getDefaultInstance() {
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
        if (obj == null || VideoDetailResult.class != obj.getClass()) {
            return false;
        }
        VideoDetailResult videoDetailResult = (VideoDetailResult) obj;
        if (a(this.status, videoDetailResult.status) && a(this.video, videoDetailResult.video)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "video";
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

    public Video getVideo() {
        return this.video;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.status, this.video});
    }

    public String messageFullName() {
        return VideoDetailResult.class.getName();
    }

    public String messageName() {
        return VideoDetailResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setStatus(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public String toString() {
        return "VideoDetailResult{status=" + this.status + ", video=" + this.video + '}';
    }

    public Class<VideoDetailResult> typeClass() {
        return VideoDetailResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public VideoDetailResult(ResultStatus resultStatus, Video video) {
        this.status = resultStatus;
        this.video = video;
    }

    @Override // o.vu6
    public boolean isInitialized(VideoDetailResult videoDetailResult) {
        return (videoDetailResult.status == null || videoDetailResult.video == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, VideoDetailResult videoDetailResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                videoDetailResult.status = (ResultStatus) pm3Var.c(videoDetailResult.status, ResultStatus.getSchema());
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                videoDetailResult.video = (Video) pm3Var.c(videoDetailResult.video, Video.getSchema());
            }
        }
    }

    @Override // o.vu6
    public VideoDetailResult newMessage() {
        return new VideoDetailResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, VideoDetailResult videoDetailResult) throws IOException {
        ResultStatus resultStatus = videoDetailResult.status;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            Video video = videoDetailResult.video;
            if (video != null) {
                xj5Var.d(2, video, Video.getSchema(), false);
                return;
            }
            throw new UninitializedMessageException(videoDetailResult);
        }
        throw new UninitializedMessageException(videoDetailResult);
    }
}
