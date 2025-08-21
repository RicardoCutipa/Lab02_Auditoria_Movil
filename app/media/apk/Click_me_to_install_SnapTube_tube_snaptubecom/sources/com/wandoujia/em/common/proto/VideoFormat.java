package com.wandoujia.em.common.proto;

import com.snaptube.extractor.pluginlib.models.Format;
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
public final class VideoFormat implements Externalizable, dr4, vu6 {
    static final VideoFormat DEFAULT_INSTANCE = new VideoFormat();
    private static final HashMap<String, Integer> __fieldMap;
    private Long size;
    private String tag;
    private String title;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put(Format.Fields.TAG, 1);
        hashMap.put("title", 2);
        hashMap.put(Format.Fields.SIZE, 3);
    }

    public VideoFormat() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static VideoFormat getDefaultInstance() {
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
        if (obj == null || VideoFormat.class != obj.getClass()) {
            return false;
        }
        VideoFormat videoFormat = (VideoFormat) obj;
        if (a(this.tag, videoFormat.tag) && a(this.title, videoFormat.title) && a(this.size, videoFormat.size)) {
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
                return Format.Fields.SIZE;
            }
            return "title";
        }
        return Format.Fields.TAG;
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public Long getSize() {
        return this.size;
    }

    public String getTag() {
        return this.tag;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.tag, this.title, this.size});
    }

    public String messageFullName() {
        return VideoFormat.class.getName();
    }

    public String messageName() {
        return VideoFormat.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setSize(Long l) {
        this.size = l;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "VideoFormat{tag=" + this.tag + ", title=" + this.title + ", size=" + this.size + '}';
    }

    public Class<VideoFormat> typeClass() {
        return VideoFormat.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public VideoFormat(String str, String str2) {
        this.tag = str;
        this.title = str2;
    }

    @Override // o.vu6
    public boolean isInitialized(VideoFormat videoFormat) {
        return (videoFormat.tag == null || videoFormat.title == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, VideoFormat videoFormat) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                videoFormat.tag = pm3Var.readString();
            } else if (b == 2) {
                videoFormat.title = pm3Var.readString();
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                videoFormat.size = Long.valueOf(pm3Var.readInt64());
            }
        }
    }

    @Override // o.vu6
    public VideoFormat newMessage() {
        return new VideoFormat();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, VideoFormat videoFormat) throws IOException {
        String str = videoFormat.tag;
        if (str != null) {
            xj5Var.h(1, str, false);
            String str2 = videoFormat.title;
            if (str2 != null) {
                xj5Var.h(2, str2, false);
                Long l = videoFormat.size;
                if (l != null) {
                    xj5Var.b(3, l.longValue(), false);
                    return;
                }
                return;
            }
            throw new UninitializedMessageException(videoFormat);
        }
        throw new UninitializedMessageException(videoFormat);
    }
}
