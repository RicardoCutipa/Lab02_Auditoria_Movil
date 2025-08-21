package com.wandoujia.em.common.proto.promote;

import com.snaptube.extractor.pluginlib.models.Format;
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
public final class PromoteAppBean implements Externalizable, dr4, vu6 {
    static final PromoteAppBean DEFAULT_INSTANCE = new PromoteAppBean();
    private static final HashMap<String, Integer> __fieldMap;
    private String description;
    private String id;
    private String md5;
    private Float rating;
    private String refer;
    private String subTitle;
    private String thumbnail;
    private String title;
    private String type;
    private String url;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("id", 1);
        hashMap.put("refer", 2);
        hashMap.put(Format.Fields.THUMBNAIL, 3);
        hashMap.put("title", 4);
        hashMap.put("subTitle", 5);
        hashMap.put(PubnativeAsset.DESCRIPTION, 6);
        hashMap.put("rating", 7);
        hashMap.put("type", 8);
        hashMap.put("url", 9);
        hashMap.put("md5", 10);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static PromoteAppBean getDefaultInstance() {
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
        if (obj == null || PromoteAppBean.class != obj.getClass()) {
            return false;
        }
        PromoteAppBean promoteAppBean = (PromoteAppBean) obj;
        if (a(this.id, promoteAppBean.id) && a(this.refer, promoteAppBean.refer) && a(this.thumbnail, promoteAppBean.thumbnail) && a(this.title, promoteAppBean.title) && a(this.subTitle, promoteAppBean.subTitle) && a(this.description, promoteAppBean.description) && a(this.rating, promoteAppBean.rating) && a(this.type, promoteAppBean.type) && a(this.url, promoteAppBean.url) && a(this.md5, promoteAppBean.md5)) {
            return true;
        }
        return false;
    }

    public String getDescription() {
        return this.description;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "id";
            case 2:
                return "refer";
            case 3:
                return Format.Fields.THUMBNAIL;
            case 4:
                return "title";
            case 5:
                return "subTitle";
            case 6:
                return PubnativeAsset.DESCRIPTION;
            case 7:
                return "rating";
            case 8:
                return "type";
            case 9:
                return "url";
            case 10:
                return "md5";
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

    public String getId() {
        return this.id;
    }

    public String getMd5() {
        return this.md5;
    }

    public Float getRating() {
        return this.rating;
    }

    public String getRefer() {
        return this.refer;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.refer, this.thumbnail, this.title, this.subTitle, this.description, this.rating, this.type, this.url, this.md5});
    }

    @Override // o.vu6
    public boolean isInitialized(PromoteAppBean promoteAppBean) {
        return true;
    }

    public String messageFullName() {
        return PromoteAppBean.class.getName();
    }

    public String messageName() {
        return PromoteAppBean.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setRating(Float f) {
        this.rating = f;
    }

    public void setRefer(String str) {
        this.refer = str;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "PromoteAppBean{id=" + this.id + ", refer=" + this.refer + ", thumbnail=" + this.thumbnail + ", title=" + this.title + ", subTitle=" + this.subTitle + ", description=" + this.description + ", rating=" + this.rating + ", type=" + this.type + ", url=" + this.url + ", md5=" + this.md5 + '}';
    }

    public Class<PromoteAppBean> typeClass() {
        return PromoteAppBean.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, PromoteAppBean promoteAppBean) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    promoteAppBean.id = pm3Var.readString();
                    break;
                case 2:
                    promoteAppBean.refer = pm3Var.readString();
                    break;
                case 3:
                    promoteAppBean.thumbnail = pm3Var.readString();
                    break;
                case 4:
                    promoteAppBean.title = pm3Var.readString();
                    break;
                case 5:
                    promoteAppBean.subTitle = pm3Var.readString();
                    break;
                case 6:
                    promoteAppBean.description = pm3Var.readString();
                    break;
                case 7:
                    promoteAppBean.rating = Float.valueOf(pm3Var.readFloat());
                    break;
                case 8:
                    promoteAppBean.type = pm3Var.readString();
                    break;
                case 9:
                    promoteAppBean.url = pm3Var.readString();
                    break;
                case 10:
                    promoteAppBean.md5 = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public PromoteAppBean newMessage() {
        return new PromoteAppBean();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, PromoteAppBean promoteAppBean) throws IOException {
        String str = promoteAppBean.id;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = promoteAppBean.refer;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        String str3 = promoteAppBean.thumbnail;
        if (str3 != null) {
            xj5Var.h(3, str3, false);
        }
        String str4 = promoteAppBean.title;
        if (str4 != null) {
            xj5Var.h(4, str4, false);
        }
        String str5 = promoteAppBean.subTitle;
        if (str5 != null) {
            xj5Var.h(5, str5, false);
        }
        String str6 = promoteAppBean.description;
        if (str6 != null) {
            xj5Var.h(6, str6, false);
        }
        Float f = promoteAppBean.rating;
        if (f != null) {
            xj5Var.a(7, f.floatValue(), false);
        }
        String str7 = promoteAppBean.type;
        if (str7 != null) {
            xj5Var.h(8, str7, false);
        }
        String str8 = promoteAppBean.url;
        if (str8 != null) {
            xj5Var.h(9, str8, false);
        }
        String str9 = promoteAppBean.md5;
        if (str9 != null) {
            xj5Var.h(10, str9, false);
        }
    }
}
