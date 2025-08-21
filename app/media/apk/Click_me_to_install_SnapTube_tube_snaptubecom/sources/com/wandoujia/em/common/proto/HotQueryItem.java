package com.wandoujia.em.common.proto;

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
public final class HotQueryItem implements Externalizable, dr4, vu6 {
    static final HotQueryItem DEFAULT_INSTANCE = new HotQueryItem();
    static final Integer DEFAULT_WEIGHT = new Integer(1);
    private static final HashMap<String, Integer> __fieldMap;
    private String iconType;
    private String iconUrl;
    private String intentUrl;
    private Boolean isHighlight;
    private Boolean isTextBold;
    private String query;
    private String type;
    private Integer weight;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("query", 1);
        hashMap.put("type", 2);
        hashMap.put("weight", 3);
        hashMap.put("isTextBold", 4);
        hashMap.put("isHighlight", 5);
        hashMap.put("intentUrl", 6);
        hashMap.put("iconType", 7);
        hashMap.put("iconUrl", 8);
    }

    public HotQueryItem() {
        this.weight = DEFAULT_WEIGHT;
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static HotQueryItem getDefaultInstance() {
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
        if (obj == null || HotQueryItem.class != obj.getClass()) {
            return false;
        }
        HotQueryItem hotQueryItem = (HotQueryItem) obj;
        if (a(this.query, hotQueryItem.query) && a(this.type, hotQueryItem.type) && a(this.weight, hotQueryItem.weight) && a(this.isTextBold, hotQueryItem.isTextBold) && a(this.isHighlight, hotQueryItem.isHighlight) && a(this.intentUrl, hotQueryItem.intentUrl) && a(this.iconType, hotQueryItem.iconType) && a(this.iconUrl, hotQueryItem.iconUrl)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "query";
            case 2:
                return "type";
            case 3:
                return "weight";
            case 4:
                return "isTextBold";
            case 5:
                return "isHighlight";
            case 6:
                return "intentUrl";
            case 7:
                return "iconType";
            case 8:
                return "iconUrl";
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

    public String getIconType() {
        return this.iconType;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getIntentUrl() {
        return this.intentUrl;
    }

    public Boolean getIsHighlight() {
        return this.isHighlight;
    }

    public Boolean getIsTextBold() {
        return this.isTextBold;
    }

    public String getQuery() {
        return this.query;
    }

    public String getType() {
        return this.type;
    }

    public Integer getWeight() {
        return this.weight;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.query, this.type, this.weight, this.isTextBold, this.isHighlight, this.intentUrl, this.iconType, this.iconUrl});
    }

    public String messageFullName() {
        return HotQueryItem.class.getName();
    }

    public String messageName() {
        return HotQueryItem.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setIconType(String str) {
        this.iconType = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setIntentUrl(String str) {
        this.intentUrl = str;
    }

    public void setIsHighlight(Boolean bool) {
        this.isHighlight = bool;
    }

    public void setIsTextBold(Boolean bool) {
        this.isTextBold = bool;
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setWeight(Integer num) {
        this.weight = num;
    }

    public String toString() {
        return "HotQueryItem{query=" + this.query + ", type=" + this.type + ", weight=" + this.weight + ", isTextBold=" + this.isTextBold + ", isHighlight=" + this.isHighlight + ", intentUrl=" + this.intentUrl + ", iconType=" + this.iconType + ", iconUrl=" + this.iconUrl + '}';
    }

    public Class<HotQueryItem> typeClass() {
        return HotQueryItem.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public boolean isInitialized(HotQueryItem hotQueryItem) {
        return (hotQueryItem.query == null || hotQueryItem.type == null || hotQueryItem.weight == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, HotQueryItem hotQueryItem) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    hotQueryItem.query = pm3Var.readString();
                    break;
                case 2:
                    hotQueryItem.type = pm3Var.readString();
                    break;
                case 3:
                    hotQueryItem.weight = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 4:
                    hotQueryItem.isTextBold = Boolean.valueOf(pm3Var.readBool());
                    break;
                case 5:
                    hotQueryItem.isHighlight = Boolean.valueOf(pm3Var.readBool());
                    break;
                case 6:
                    hotQueryItem.intentUrl = pm3Var.readString();
                    break;
                case 7:
                    hotQueryItem.iconType = pm3Var.readString();
                    break;
                case 8:
                    hotQueryItem.iconUrl = pm3Var.readString();
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public HotQueryItem newMessage() {
        return new HotQueryItem();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, HotQueryItem hotQueryItem) throws IOException {
        String str = hotQueryItem.query;
        if (str != null) {
            xj5Var.h(1, str, false);
            String str2 = hotQueryItem.type;
            if (str2 != null) {
                xj5Var.h(2, str2, false);
                Integer num = hotQueryItem.weight;
                if (num != null) {
                    xj5Var.f(3, num.intValue(), false);
                    Boolean bool = hotQueryItem.isTextBold;
                    if (bool != null) {
                        xj5Var.e(4, bool.booleanValue(), false);
                    }
                    Boolean bool2 = hotQueryItem.isHighlight;
                    if (bool2 != null) {
                        xj5Var.e(5, bool2.booleanValue(), false);
                    }
                    String str3 = hotQueryItem.intentUrl;
                    if (str3 != null) {
                        xj5Var.h(6, str3, false);
                    }
                    String str4 = hotQueryItem.iconType;
                    if (str4 != null) {
                        xj5Var.h(7, str4, false);
                    }
                    String str5 = hotQueryItem.iconUrl;
                    if (str5 != null) {
                        xj5Var.h(8, str5, false);
                        return;
                    }
                    return;
                }
                throw new UninitializedMessageException(hotQueryItem);
            }
            throw new UninitializedMessageException(hotQueryItem);
        }
        throw new UninitializedMessageException(hotQueryItem);
    }

    public HotQueryItem(String str, String str2, Integer num) {
        this.query = str;
        this.type = str2;
        this.weight = num;
    }
}
