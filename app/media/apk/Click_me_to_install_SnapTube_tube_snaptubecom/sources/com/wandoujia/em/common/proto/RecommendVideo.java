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
public final class RecommendVideo implements Externalizable, dr4, vu6 {
    static final RecommendVideo DEFAULT_INSTANCE = new RecommendVideo();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer attributeCount;
    private String category;
    private Integer contentTagCount;
    private String creatorId;
    private Long feedSourceCategoryId;
    private String feedSourceIcon;
    private Integer feedSourceId;
    private String feedSourceTitle;
    private String modification;
    private String serverTag;
    private Video video;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("video", 1);
        hashMap.put("feedSourceId", 2);
        hashMap.put("feedSourceTitle", 3);
        hashMap.put("feedSourceCategoryId", 4);
        hashMap.put(IntentUtil.SERVER_TAG, 5);
        hashMap.put("feedSourceIcon", 6);
        hashMap.put("creatorId", 7);
        hashMap.put("category", 8);
        hashMap.put("attributeCount", 9);
        hashMap.put("contentTagCount", 10);
        hashMap.put("modification", 11);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static RecommendVideo getDefaultInstance() {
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
        if (obj == null || RecommendVideo.class != obj.getClass()) {
            return false;
        }
        RecommendVideo recommendVideo = (RecommendVideo) obj;
        if (a(this.video, recommendVideo.video) && a(this.feedSourceId, recommendVideo.feedSourceId) && a(this.feedSourceTitle, recommendVideo.feedSourceTitle) && a(this.feedSourceCategoryId, recommendVideo.feedSourceCategoryId) && a(this.serverTag, recommendVideo.serverTag) && a(this.feedSourceIcon, recommendVideo.feedSourceIcon) && a(this.creatorId, recommendVideo.creatorId) && a(this.category, recommendVideo.category) && a(this.attributeCount, recommendVideo.attributeCount) && a(this.contentTagCount, recommendVideo.contentTagCount) && a(this.modification, recommendVideo.modification)) {
            return true;
        }
        return false;
    }

    public Integer getAttributeCount() {
        return this.attributeCount;
    }

    public String getCategory() {
        return this.category;
    }

    public Integer getContentTagCount() {
        return this.contentTagCount;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public Long getFeedSourceCategoryId() {
        return this.feedSourceCategoryId;
    }

    public String getFeedSourceIcon() {
        return this.feedSourceIcon;
    }

    public Integer getFeedSourceId() {
        return this.feedSourceId;
    }

    public String getFeedSourceTitle() {
        return this.feedSourceTitle;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "video";
            case 2:
                return "feedSourceId";
            case 3:
                return "feedSourceTitle";
            case 4:
                return "feedSourceCategoryId";
            case 5:
                return IntentUtil.SERVER_TAG;
            case 6:
                return "feedSourceIcon";
            case 7:
                return "creatorId";
            case 8:
                return "category";
            case 9:
                return "attributeCount";
            case 10:
                return "contentTagCount";
            case 11:
                return "modification";
            default:
                return null;
        }
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getModification() {
        return this.modification;
    }

    public String getServerTag() {
        return this.serverTag;
    }

    public Video getVideo() {
        return this.video;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.video, this.feedSourceId, this.feedSourceTitle, this.feedSourceCategoryId, this.serverTag, this.feedSourceIcon, this.creatorId, this.category, this.attributeCount, this.contentTagCount, this.modification});
    }

    @Override // o.vu6
    public boolean isInitialized(RecommendVideo recommendVideo) {
        return true;
    }

    public String messageFullName() {
        return RecommendVideo.class.getName();
    }

    public String messageName() {
        return RecommendVideo.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAttributeCount(Integer num) {
        this.attributeCount = num;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setContentTagCount(Integer num) {
        this.contentTagCount = num;
    }

    public void setCreatorId(String str) {
        this.creatorId = str;
    }

    public void setFeedSourceCategoryId(Long l) {
        this.feedSourceCategoryId = l;
    }

    public void setFeedSourceIcon(String str) {
        this.feedSourceIcon = str;
    }

    public void setFeedSourceId(Integer num) {
        this.feedSourceId = num;
    }

    public void setFeedSourceTitle(String str) {
        this.feedSourceTitle = str;
    }

    public void setModification(String str) {
        this.modification = str;
    }

    public void setServerTag(String str) {
        this.serverTag = str;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public String toString() {
        return "RecommendVideo{video=" + this.video + ", feedSourceId=" + this.feedSourceId + ", feedSourceTitle=" + this.feedSourceTitle + ", feedSourceCategoryId=" + this.feedSourceCategoryId + ", serverTag=" + this.serverTag + ", feedSourceIcon=" + this.feedSourceIcon + ", creatorId=" + this.creatorId + ", category=" + this.category + ", attributeCount=" + this.attributeCount + ", contentTagCount=" + this.contentTagCount + ", modification=" + this.modification + '}';
    }

    public Class<RecommendVideo> typeClass() {
        return RecommendVideo.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, RecommendVideo recommendVideo) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    recommendVideo.video = (Video) pm3Var.c(recommendVideo.video, Video.getSchema());
                    break;
                case 2:
                    recommendVideo.feedSourceId = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 3:
                    recommendVideo.feedSourceTitle = pm3Var.readString();
                    break;
                case 4:
                    recommendVideo.feedSourceCategoryId = Long.valueOf(pm3Var.readInt64());
                    break;
                case 5:
                    recommendVideo.serverTag = pm3Var.readString();
                    break;
                case 6:
                    recommendVideo.feedSourceIcon = pm3Var.readString();
                    break;
                case 7:
                    recommendVideo.creatorId = pm3Var.readString();
                    break;
                case 8:
                    recommendVideo.category = pm3Var.readString();
                    break;
                case 9:
                    recommendVideo.attributeCount = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 10:
                    recommendVideo.contentTagCount = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 11:
                    recommendVideo.modification = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public RecommendVideo newMessage() {
        return new RecommendVideo();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, RecommendVideo recommendVideo) throws IOException {
        Video video = recommendVideo.video;
        if (video != null) {
            xj5Var.d(1, video, Video.getSchema(), false);
        }
        Integer num = recommendVideo.feedSourceId;
        if (num != null) {
            xj5Var.f(2, num.intValue(), false);
        }
        String str = recommendVideo.feedSourceTitle;
        if (str != null) {
            xj5Var.h(3, str, false);
        }
        Long l = recommendVideo.feedSourceCategoryId;
        if (l != null) {
            xj5Var.b(4, l.longValue(), false);
        }
        String str2 = recommendVideo.serverTag;
        if (str2 != null) {
            xj5Var.h(5, str2, false);
        }
        String str3 = recommendVideo.feedSourceIcon;
        if (str3 != null) {
            xj5Var.h(6, str3, false);
        }
        String str4 = recommendVideo.creatorId;
        if (str4 != null) {
            xj5Var.h(7, str4, false);
        }
        String str5 = recommendVideo.category;
        if (str5 != null) {
            xj5Var.h(8, str5, false);
        }
        Integer num2 = recommendVideo.attributeCount;
        if (num2 != null) {
            xj5Var.f(9, num2.intValue(), false);
        }
        Integer num3 = recommendVideo.contentTagCount;
        if (num3 != null) {
            xj5Var.f(10, num3.intValue(), false);
        }
        String str6 = recommendVideo.modification;
        if (str6 != null) {
            xj5Var.h(11, str6, false);
        }
    }
}
