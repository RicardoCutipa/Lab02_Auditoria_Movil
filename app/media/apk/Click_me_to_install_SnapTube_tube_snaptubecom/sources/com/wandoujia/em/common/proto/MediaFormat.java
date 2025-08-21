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
public final class MediaFormat implements Externalizable, dr4, vu6 {
    static final MediaFormat DEFAULT_INSTANCE = new MediaFormat();
    private static final HashMap<String, Integer> __fieldMap;
    private String formatAlias;
    private String formatExt;
    private Long size;
    private String tag;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("formatExt", 1);
        hashMap.put("formatAlias", 2);
        hashMap.put(Format.Fields.SIZE, 3);
        hashMap.put(Format.Fields.TAG, 4);
    }

    public MediaFormat() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static MediaFormat getDefaultInstance() {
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
        if (obj == null || MediaFormat.class != obj.getClass()) {
            return false;
        }
        MediaFormat mediaFormat = (MediaFormat) obj;
        if (a(this.formatExt, mediaFormat.formatExt) && a(this.formatAlias, mediaFormat.formatAlias) && a(this.size, mediaFormat.size) && a(this.tag, mediaFormat.tag)) {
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
                    return Format.Fields.TAG;
                }
                return Format.Fields.SIZE;
            }
            return "formatAlias";
        }
        return "formatExt";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getFormatAlias() {
        return this.formatAlias;
    }

    public String getFormatExt() {
        return this.formatExt;
    }

    public Long getSize() {
        return this.size;
    }

    public String getTag() {
        return this.tag;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.formatExt, this.formatAlias, this.size, this.tag});
    }

    public String messageFullName() {
        return MediaFormat.class.getName();
    }

    public String messageName() {
        return MediaFormat.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setFormatAlias(String str) {
        this.formatAlias = str;
    }

    public void setFormatExt(String str) {
        this.formatExt = str;
    }

    public void setSize(Long l) {
        this.size = l;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public String toString() {
        return "MediaFormat{formatExt=" + this.formatExt + ", formatAlias=" + this.formatAlias + ", size=" + this.size + ", tag=" + this.tag + '}';
    }

    public Class<MediaFormat> typeClass() {
        return MediaFormat.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public MediaFormat(String str, String str2, Long l, String str3) {
        this.formatExt = str;
        this.formatAlias = str2;
        this.size = l;
        this.tag = str3;
    }

    @Override // o.vu6
    public boolean isInitialized(MediaFormat mediaFormat) {
        return (mediaFormat.formatExt == null || mediaFormat.formatAlias == null || mediaFormat.size == null || mediaFormat.tag == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, MediaFormat mediaFormat) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                mediaFormat.formatExt = pm3Var.readString();
            } else if (b == 2) {
                mediaFormat.formatAlias = pm3Var.readString();
            } else if (b == 3) {
                mediaFormat.size = Long.valueOf(pm3Var.readInt64());
            } else if (b != 4) {
                pm3Var.a(b, this);
            } else {
                mediaFormat.tag = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public MediaFormat newMessage() {
        return new MediaFormat();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, MediaFormat mediaFormat) throws IOException {
        String str = mediaFormat.formatExt;
        if (str != null) {
            xj5Var.h(1, str, false);
            String str2 = mediaFormat.formatAlias;
            if (str2 != null) {
                xj5Var.h(2, str2, false);
                Long l = mediaFormat.size;
                if (l != null) {
                    xj5Var.b(3, l.longValue(), false);
                    String str3 = mediaFormat.tag;
                    if (str3 != null) {
                        xj5Var.h(4, str3, false);
                        return;
                    }
                    throw new UninitializedMessageException(mediaFormat);
                }
                throw new UninitializedMessageException(mediaFormat);
            }
            throw new UninitializedMessageException(mediaFormat);
        }
        throw new UninitializedMessageException(mediaFormat);
    }
}
