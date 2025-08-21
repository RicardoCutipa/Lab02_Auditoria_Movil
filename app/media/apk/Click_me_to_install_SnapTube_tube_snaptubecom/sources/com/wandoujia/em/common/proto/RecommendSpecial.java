package com.wandoujia.em.common.proto;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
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
public final class RecommendSpecial implements Externalizable, dr4, vu6 {
    static final RecommendSpecial DEFAULT_INSTANCE = new RecommendSpecial();
    private static final HashMap<String, Integer> __fieldMap;
    private String serverTag;
    private VideoSpecial videoSpecial;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("videoSpecial", 1);
        hashMap.put(IntentUtil.SERVER_TAG, 2);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static RecommendSpecial getDefaultInstance() {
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
        if (obj == null || RecommendSpecial.class != obj.getClass()) {
            return false;
        }
        RecommendSpecial recommendSpecial = (RecommendSpecial) obj;
        if (a(this.videoSpecial, recommendSpecial.videoSpecial) && a(this.serverTag, recommendSpecial.serverTag)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return IntentUtil.SERVER_TAG;
        }
        return "videoSpecial";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getServerTag() {
        return this.serverTag;
    }

    public VideoSpecial getVideoSpecial() {
        return this.videoSpecial;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.videoSpecial, this.serverTag});
    }

    @Override // o.vu6
    public boolean isInitialized(RecommendSpecial recommendSpecial) {
        return true;
    }

    public String messageFullName() {
        return RecommendSpecial.class.getName();
    }

    public String messageName() {
        return RecommendSpecial.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setServerTag(String str) {
        this.serverTag = str;
    }

    public void setVideoSpecial(VideoSpecial videoSpecial) {
        this.videoSpecial = videoSpecial;
    }

    public String toString() {
        return "RecommendSpecial{videoSpecial=" + this.videoSpecial + ", serverTag=" + this.serverTag + '}';
    }

    public Class<RecommendSpecial> typeClass() {
        return RecommendSpecial.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, RecommendSpecial recommendSpecial) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                recommendSpecial.videoSpecial = (VideoSpecial) pm3Var.c(recommendSpecial.videoSpecial, VideoSpecial.getSchema());
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                recommendSpecial.serverTag = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public RecommendSpecial newMessage() {
        return new RecommendSpecial();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, RecommendSpecial recommendSpecial) throws IOException {
        VideoSpecial videoSpecial = recommendSpecial.videoSpecial;
        if (videoSpecial != null) {
            xj5Var.d(1, videoSpecial, VideoSpecial.getSchema(), false);
        }
        String str = recommendSpecial.serverTag;
        if (str != null) {
            xj5Var.h(2, str, false);
        }
    }
}
