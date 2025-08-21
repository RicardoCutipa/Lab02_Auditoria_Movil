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
public final class GoogleTrendResult implements Externalizable, dr4, vu6 {
    static final GoogleTrendResult DEFAULT_INSTANCE = new GoogleTrendResult();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer nextOffset;
    private Integer total;
    private List<Video> video;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("total", 1);
        hashMap.put("video", 2);
        hashMap.put("nextOffset", 3);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static GoogleTrendResult getDefaultInstance() {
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
        if (obj == null || GoogleTrendResult.class != obj.getClass()) {
            return false;
        }
        GoogleTrendResult googleTrendResult = (GoogleTrendResult) obj;
        if (a(this.total, googleTrendResult.total) && a(this.video, googleTrendResult.video) && a(this.nextOffset, googleTrendResult.nextOffset)) {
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
                return "nextOffset";
            }
            return "video";
        }
        return "total";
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

    public Integer getTotal() {
        return this.total;
    }

    public List<Video> getVideoList() {
        return this.video;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.total, this.video, this.nextOffset});
    }

    @Override // o.vu6
    public boolean isInitialized(GoogleTrendResult googleTrendResult) {
        return true;
    }

    public String messageFullName() {
        return GoogleTrendResult.class.getName();
    }

    public String messageName() {
        return GoogleTrendResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setNextOffset(Integer num) {
        this.nextOffset = num;
    }

    public void setTotal(Integer num) {
        this.total = num;
    }

    public void setVideoList(List<Video> list) {
        this.video = list;
    }

    public String toString() {
        return "GoogleTrendResult{total=" + this.total + ", video=" + this.video + ", nextOffset=" + this.nextOffset + '}';
    }

    public Class<GoogleTrendResult> typeClass() {
        return GoogleTrendResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, GoogleTrendResult googleTrendResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                googleTrendResult.total = Integer.valueOf(pm3Var.readInt32());
            } else if (b == 2) {
                if (googleTrendResult.video == null) {
                    googleTrendResult.video = new ArrayList();
                }
                googleTrendResult.video.add(pm3Var.c(null, Video.getSchema()));
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                googleTrendResult.nextOffset = Integer.valueOf(pm3Var.readInt32());
            }
        }
    }

    @Override // o.vu6
    public GoogleTrendResult newMessage() {
        return new GoogleTrendResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, GoogleTrendResult googleTrendResult) throws IOException {
        Integer num = googleTrendResult.total;
        if (num != null) {
            xj5Var.f(1, num.intValue(), false);
        }
        List<Video> list = googleTrendResult.video;
        if (list != null) {
            for (Video video : list) {
                if (video != null) {
                    xj5Var.d(2, video, Video.getSchema(), true);
                }
            }
        }
        Integer num2 = googleTrendResult.nextOffset;
        if (num2 != null) {
            xj5Var.f(3, num2.intValue(), false);
        }
    }
}
