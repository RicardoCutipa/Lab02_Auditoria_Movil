package com.wandoujia.em.common.proto;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Arrays;
import java.util.HashMap;
import net.pubnative.library.request.PubnativeAsset;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class VideoSpecial implements Externalizable, dr4, vu6 {
    static final VideoSpecial DEFAULT_INSTANCE = new VideoSpecial();
    private static final HashMap<String, Integer> __fieldMap;
    private SpecialCategory category;
    private String clickLogUrl;
    private String creationDate;
    private String description;
    private String horizontalBanner;
    private Long id;
    private String name;
    private String squareBanner;
    private Integer total;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("id", 1);
        hashMap.put("name", 2);
        hashMap.put("squareBanner", 3);
        hashMap.put("horizontalBanner", 4);
        hashMap.put("creationDate", 5);
        hashMap.put("total", 6);
        hashMap.put(PubnativeAsset.DESCRIPTION, 7);
        hashMap.put("category", 8);
        hashMap.put("clickLogUrl", 9);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static VideoSpecial getDefaultInstance() {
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
        if (obj == null || VideoSpecial.class != obj.getClass()) {
            return false;
        }
        VideoSpecial videoSpecial = (VideoSpecial) obj;
        if (a(this.id, videoSpecial.id) && a(this.name, videoSpecial.name) && a(this.squareBanner, videoSpecial.squareBanner) && a(this.horizontalBanner, videoSpecial.horizontalBanner) && a(this.creationDate, videoSpecial.creationDate) && a(this.total, videoSpecial.total) && a(this.description, videoSpecial.description) && a(this.category, videoSpecial.category) && a(this.clickLogUrl, videoSpecial.clickLogUrl)) {
            return true;
        }
        return false;
    }

    public SpecialCategory getCategory() {
        return this.category;
    }

    public String getClickLogUrl() {
        return this.clickLogUrl;
    }

    public String getCreationDate() {
        return this.creationDate;
    }

    public String getDescription() {
        return this.description;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "id";
            case 2:
                return "name";
            case 3:
                return "squareBanner";
            case 4:
                return "horizontalBanner";
            case 5:
                return "creationDate";
            case 6:
                return "total";
            case 7:
                return PubnativeAsset.DESCRIPTION;
            case 8:
                return "category";
            case 9:
                return "clickLogUrl";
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

    public String getHorizontalBanner() {
        return this.horizontalBanner;
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getSquareBanner() {
        return this.squareBanner;
    }

    public Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.name, this.squareBanner, this.horizontalBanner, this.creationDate, this.total, this.description, this.category, this.clickLogUrl});
    }

    @Override // o.vu6
    public boolean isInitialized(VideoSpecial videoSpecial) {
        return true;
    }

    public String messageFullName() {
        return VideoSpecial.class.getName();
    }

    public String messageName() {
        return VideoSpecial.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setCategory(SpecialCategory specialCategory) {
        this.category = specialCategory;
    }

    public void setClickLogUrl(String str) {
        this.clickLogUrl = str;
    }

    public void setCreationDate(String str) {
        this.creationDate = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setHorizontalBanner(String str) {
        this.horizontalBanner = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSquareBanner(String str) {
        this.squareBanner = str;
    }

    public void setTotal(Integer num) {
        this.total = num;
    }

    public String toString() {
        return "VideoSpecial{id=" + this.id + ", name=" + this.name + ", squareBanner=" + this.squareBanner + ", horizontalBanner=" + this.horizontalBanner + ", creationDate=" + this.creationDate + ", total=" + this.total + ", description=" + this.description + ", category=" + this.category + ", clickLogUrl=" + this.clickLogUrl + '}';
    }

    public Class<VideoSpecial> typeClass() {
        return VideoSpecial.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, VideoSpecial videoSpecial) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    videoSpecial.id = Long.valueOf(pm3Var.readInt64());
                    break;
                case 2:
                    videoSpecial.name = pm3Var.readString();
                    break;
                case 3:
                    videoSpecial.squareBanner = pm3Var.readString();
                    break;
                case 4:
                    videoSpecial.horizontalBanner = pm3Var.readString();
                    break;
                case 5:
                    videoSpecial.creationDate = pm3Var.readString();
                    break;
                case 6:
                    videoSpecial.total = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 7:
                    videoSpecial.description = pm3Var.readString();
                    break;
                case 8:
                    videoSpecial.category = (SpecialCategory) pm3Var.c(videoSpecial.category, SpecialCategory.getSchema());
                    break;
                case 9:
                    videoSpecial.clickLogUrl = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public VideoSpecial newMessage() {
        return new VideoSpecial();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, VideoSpecial videoSpecial) throws IOException {
        Long l = videoSpecial.id;
        if (l != null) {
            xj5Var.b(1, l.longValue(), false);
        }
        String str = videoSpecial.name;
        if (str != null) {
            xj5Var.h(2, str, false);
        }
        String str2 = videoSpecial.squareBanner;
        if (str2 != null) {
            xj5Var.h(3, str2, false);
        }
        String str3 = videoSpecial.horizontalBanner;
        if (str3 != null) {
            xj5Var.h(4, str3, false);
        }
        String str4 = videoSpecial.creationDate;
        if (str4 != null) {
            xj5Var.h(5, str4, false);
        }
        Integer num = videoSpecial.total;
        if (num != null) {
            xj5Var.f(6, num.intValue(), false);
        }
        String str5 = videoSpecial.description;
        if (str5 != null) {
            xj5Var.h(7, str5, false);
        }
        SpecialCategory specialCategory = videoSpecial.category;
        if (specialCategory != null) {
            xj5Var.d(8, specialCategory, SpecialCategory.getSchema(), false);
        }
        String str6 = videoSpecial.clickLogUrl;
        if (str6 != null) {
            xj5Var.h(9, str6, false);
        }
    }
}
