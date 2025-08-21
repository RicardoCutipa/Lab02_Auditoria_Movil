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
public final class MediaFormatResult implements Externalizable, dr4, vu6 {
    static final MediaFormatResult DEFAULT_INSTANCE = new MediaFormatResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<MediaFormat> mediaInfo;
    private ResultStatus status;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("status", 1);
        hashMap.put("mediaInfo", 2);
    }

    public MediaFormatResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static MediaFormatResult getDefaultInstance() {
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
        if (obj == null || MediaFormatResult.class != obj.getClass()) {
            return false;
        }
        MediaFormatResult mediaFormatResult = (MediaFormatResult) obj;
        if (a(this.status, mediaFormatResult.status) && a(this.mediaInfo, mediaFormatResult.mediaInfo)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "mediaInfo";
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

    public List<MediaFormat> getMediaInfoList() {
        return this.mediaInfo;
    }

    public ResultStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.status, this.mediaInfo});
    }

    public String messageFullName() {
        return MediaFormatResult.class.getName();
    }

    public String messageName() {
        return MediaFormatResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setMediaInfoList(List<MediaFormat> list) {
        this.mediaInfo = list;
    }

    public void setStatus(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    public String toString() {
        return "MediaFormatResult{status=" + this.status + ", mediaInfo=" + this.mediaInfo + '}';
    }

    public Class<MediaFormatResult> typeClass() {
        return MediaFormatResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public MediaFormatResult(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    @Override // o.vu6
    public boolean isInitialized(MediaFormatResult mediaFormatResult) {
        return mediaFormatResult.status != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, MediaFormatResult mediaFormatResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                mediaFormatResult.status = (ResultStatus) pm3Var.c(mediaFormatResult.status, ResultStatus.getSchema());
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                if (mediaFormatResult.mediaInfo == null) {
                    mediaFormatResult.mediaInfo = new ArrayList();
                }
                mediaFormatResult.mediaInfo.add(pm3Var.c(null, MediaFormat.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public MediaFormatResult newMessage() {
        return new MediaFormatResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, MediaFormatResult mediaFormatResult) throws IOException {
        ResultStatus resultStatus = mediaFormatResult.status;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            List<MediaFormat> list = mediaFormatResult.mediaInfo;
            if (list != null) {
                for (MediaFormat mediaFormat : list) {
                    if (mediaFormat != null) {
                        xj5Var.d(2, mediaFormat, MediaFormat.getSchema(), true);
                    }
                }
                return;
            }
            return;
        }
        throw new UninitializedMessageException(mediaFormatResult);
    }
}
