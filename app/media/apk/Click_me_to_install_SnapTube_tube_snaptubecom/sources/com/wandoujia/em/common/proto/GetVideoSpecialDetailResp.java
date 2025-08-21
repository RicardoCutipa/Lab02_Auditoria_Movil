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
public final class GetVideoSpecialDetailResp implements Externalizable, dr4, vu6 {
    static final GetVideoSpecialDetailResp DEFAULT_INSTANCE = new GetVideoSpecialDetailResp();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer nextOffset;
    private List<Video> video;
    private VideoSpecial videoSpecial;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("videoSpecial", 1);
        hashMap.put("video", 2);
        hashMap.put("nextOffset", 3);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static GetVideoSpecialDetailResp getDefaultInstance() {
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
        if (obj == null || GetVideoSpecialDetailResp.class != obj.getClass()) {
            return false;
        }
        GetVideoSpecialDetailResp getVideoSpecialDetailResp = (GetVideoSpecialDetailResp) obj;
        if (a(this.videoSpecial, getVideoSpecialDetailResp.videoSpecial) && a(this.video, getVideoSpecialDetailResp.video) && a(this.nextOffset, getVideoSpecialDetailResp.nextOffset)) {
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
        return "videoSpecial";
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

    public List<Video> getVideoList() {
        return this.video;
    }

    public VideoSpecial getVideoSpecial() {
        return this.videoSpecial;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.videoSpecial, this.video, this.nextOffset});
    }

    @Override // o.vu6
    public boolean isInitialized(GetVideoSpecialDetailResp getVideoSpecialDetailResp) {
        return true;
    }

    public String messageFullName() {
        return GetVideoSpecialDetailResp.class.getName();
    }

    public String messageName() {
        return GetVideoSpecialDetailResp.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setNextOffset(Integer num) {
        this.nextOffset = num;
    }

    public void setVideoList(List<Video> list) {
        this.video = list;
    }

    public void setVideoSpecial(VideoSpecial videoSpecial) {
        this.videoSpecial = videoSpecial;
    }

    public String toString() {
        return "GetVideoSpecialDetailResp{videoSpecial=" + this.videoSpecial + ", video=" + this.video + ", nextOffset=" + this.nextOffset + '}';
    }

    public Class<GetVideoSpecialDetailResp> typeClass() {
        return GetVideoSpecialDetailResp.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, GetVideoSpecialDetailResp getVideoSpecialDetailResp) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                getVideoSpecialDetailResp.videoSpecial = (VideoSpecial) pm3Var.c(getVideoSpecialDetailResp.videoSpecial, VideoSpecial.getSchema());
            } else if (b == 2) {
                if (getVideoSpecialDetailResp.video == null) {
                    getVideoSpecialDetailResp.video = new ArrayList();
                }
                getVideoSpecialDetailResp.video.add(pm3Var.c(null, Video.getSchema()));
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                getVideoSpecialDetailResp.nextOffset = Integer.valueOf(pm3Var.readInt32());
            }
        }
    }

    @Override // o.vu6
    public GetVideoSpecialDetailResp newMessage() {
        return new GetVideoSpecialDetailResp();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, GetVideoSpecialDetailResp getVideoSpecialDetailResp) throws IOException {
        VideoSpecial videoSpecial = getVideoSpecialDetailResp.videoSpecial;
        if (videoSpecial != null) {
            xj5Var.d(1, videoSpecial, VideoSpecial.getSchema(), false);
        }
        List<Video> list = getVideoSpecialDetailResp.video;
        if (list != null) {
            for (Video video : list) {
                if (video != null) {
                    xj5Var.d(2, video, Video.getSchema(), true);
                }
            }
        }
        Integer num = getVideoSpecialDetailResp.nextOffset;
        if (num != null) {
            xj5Var.f(3, num.intValue(), false);
        }
    }
}
