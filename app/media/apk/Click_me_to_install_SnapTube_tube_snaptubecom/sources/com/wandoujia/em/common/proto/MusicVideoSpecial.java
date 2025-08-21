package com.wandoujia.em.common.proto;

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
public final class MusicVideoSpecial implements Externalizable, dr4, vu6 {
    static final MusicVideoSpecial DEFAULT_INSTANCE = new MusicVideoSpecial();
    private static final HashMap<String, Integer> __fieldMap;
    private String banner;
    private String creationDate;
    private Integer downloadCount;
    private Long id;
    private String name;
    private String startPageBanner;
    private Integer subscribeCount;
    private Integer total;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("id", 1);
        hashMap.put("name", 2);
        hashMap.put("banner", 3);
        hashMap.put("startPageBanner", 4);
        hashMap.put("creationDate", 5);
        hashMap.put("total", 6);
        hashMap.put("subscribeCount", 7);
        hashMap.put("downloadCount", 8);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static MusicVideoSpecial getDefaultInstance() {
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
        if (obj == null || MusicVideoSpecial.class != obj.getClass()) {
            return false;
        }
        MusicVideoSpecial musicVideoSpecial = (MusicVideoSpecial) obj;
        if (a(this.id, musicVideoSpecial.id) && a(this.name, musicVideoSpecial.name) && a(this.banner, musicVideoSpecial.banner) && a(this.startPageBanner, musicVideoSpecial.startPageBanner) && a(this.creationDate, musicVideoSpecial.creationDate) && a(this.total, musicVideoSpecial.total) && a(this.subscribeCount, musicVideoSpecial.subscribeCount) && a(this.downloadCount, musicVideoSpecial.downloadCount)) {
            return true;
        }
        return false;
    }

    public String getBanner() {
        return this.banner;
    }

    public String getCreationDate() {
        return this.creationDate;
    }

    public Integer getDownloadCount() {
        return this.downloadCount;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "id";
            case 2:
                return "name";
            case 3:
                return "banner";
            case 4:
                return "startPageBanner";
            case 5:
                return "creationDate";
            case 6:
                return "total";
            case 7:
                return "subscribeCount";
            case 8:
                return "downloadCount";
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

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getStartPageBanner() {
        return this.startPageBanner;
    }

    public Integer getSubscribeCount() {
        return this.subscribeCount;
    }

    public Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.name, this.banner, this.startPageBanner, this.creationDate, this.total, this.subscribeCount, this.downloadCount});
    }

    @Override // o.vu6
    public boolean isInitialized(MusicVideoSpecial musicVideoSpecial) {
        return true;
    }

    public String messageFullName() {
        return MusicVideoSpecial.class.getName();
    }

    public String messageName() {
        return MusicVideoSpecial.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setBanner(String str) {
        this.banner = str;
    }

    public void setCreationDate(String str) {
        this.creationDate = str;
    }

    public void setDownloadCount(Integer num) {
        this.downloadCount = num;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setStartPageBanner(String str) {
        this.startPageBanner = str;
    }

    public void setSubscribeCount(Integer num) {
        this.subscribeCount = num;
    }

    public void setTotal(Integer num) {
        this.total = num;
    }

    public String toString() {
        return "MusicVideoSpecial{id=" + this.id + ", name=" + this.name + ", banner=" + this.banner + ", startPageBanner=" + this.startPageBanner + ", creationDate=" + this.creationDate + ", total=" + this.total + ", subscribeCount=" + this.subscribeCount + ", downloadCount=" + this.downloadCount + '}';
    }

    public Class<MusicVideoSpecial> typeClass() {
        return MusicVideoSpecial.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, MusicVideoSpecial musicVideoSpecial) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    musicVideoSpecial.id = Long.valueOf(pm3Var.readInt64());
                    break;
                case 2:
                    musicVideoSpecial.name = pm3Var.readString();
                    break;
                case 3:
                    musicVideoSpecial.banner = pm3Var.readString();
                    break;
                case 4:
                    musicVideoSpecial.startPageBanner = pm3Var.readString();
                    break;
                case 5:
                    musicVideoSpecial.creationDate = pm3Var.readString();
                    break;
                case 6:
                    musicVideoSpecial.total = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 7:
                    musicVideoSpecial.subscribeCount = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 8:
                    musicVideoSpecial.downloadCount = Integer.valueOf(pm3Var.readInt32());
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public MusicVideoSpecial newMessage() {
        return new MusicVideoSpecial();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, MusicVideoSpecial musicVideoSpecial) throws IOException {
        Long l = musicVideoSpecial.id;
        if (l != null) {
            xj5Var.b(1, l.longValue(), false);
        }
        String str = musicVideoSpecial.name;
        if (str != null) {
            xj5Var.h(2, str, false);
        }
        String str2 = musicVideoSpecial.banner;
        if (str2 != null) {
            xj5Var.h(3, str2, false);
        }
        String str3 = musicVideoSpecial.startPageBanner;
        if (str3 != null) {
            xj5Var.h(4, str3, false);
        }
        String str4 = musicVideoSpecial.creationDate;
        if (str4 != null) {
            xj5Var.h(5, str4, false);
        }
        Integer num = musicVideoSpecial.total;
        if (num != null) {
            xj5Var.f(6, num.intValue(), false);
        }
        Integer num2 = musicVideoSpecial.subscribeCount;
        if (num2 != null) {
            xj5Var.f(7, num2.intValue(), false);
        }
        Integer num3 = musicVideoSpecial.downloadCount;
        if (num3 != null) {
            xj5Var.f(8, num3.intValue(), false);
        }
    }
}
