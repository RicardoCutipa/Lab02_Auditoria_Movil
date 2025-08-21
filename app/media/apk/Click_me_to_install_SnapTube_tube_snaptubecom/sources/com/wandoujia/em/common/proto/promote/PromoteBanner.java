package com.wandoujia.em.common.proto.promote;

import io.intercom.android.sdk.models.carousel.AppearanceType;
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
public final class PromoteBanner implements Externalizable, dr4, vu6 {
    static final PromoteBanner DEFAULT_INSTANCE = new PromoteBanner();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer height;
    private String id;
    private String image;
    private String imageTall;
    private String intent;
    private Integer tallHeight;
    private Integer tallWidth;
    private String title;
    private Integer width;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("id", 1);
        hashMap.put("title", 2);
        hashMap.put(AppearanceType.IMAGE, 3);
        hashMap.put("intent", 4);
        hashMap.put("width", 5);
        hashMap.put("height", 6);
        hashMap.put("imageTall", 7);
        hashMap.put("tallWidth", 8);
        hashMap.put("tallHeight", 9);
    }

    public PromoteBanner() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static PromoteBanner getDefaultInstance() {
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
        if (obj == null || PromoteBanner.class != obj.getClass()) {
            return false;
        }
        PromoteBanner promoteBanner = (PromoteBanner) obj;
        if (a(this.id, promoteBanner.id) && a(this.title, promoteBanner.title) && a(this.image, promoteBanner.image) && a(this.intent, promoteBanner.intent) && a(this.width, promoteBanner.width) && a(this.height, promoteBanner.height) && a(this.imageTall, promoteBanner.imageTall) && a(this.tallWidth, promoteBanner.tallWidth) && a(this.tallHeight, promoteBanner.tallHeight)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "id";
            case 2:
                return "title";
            case 3:
                return AppearanceType.IMAGE;
            case 4:
                return "intent";
            case 5:
                return "width";
            case 6:
                return "height";
            case 7:
                return "imageTall";
            case 8:
                return "tallWidth";
            case 9:
                return "tallHeight";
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

    public Integer getHeight() {
        return this.height;
    }

    public String getId() {
        return this.id;
    }

    public String getImage() {
        return this.image;
    }

    public String getImageTall() {
        return this.imageTall;
    }

    public String getIntent() {
        return this.intent;
    }

    public Integer getTallHeight() {
        return this.tallHeight;
    }

    public Integer getTallWidth() {
        return this.tallWidth;
    }

    public String getTitle() {
        return this.title;
    }

    public Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.title, this.image, this.intent, this.width, this.height, this.imageTall, this.tallWidth, this.tallHeight});
    }

    public String messageFullName() {
        return PromoteBanner.class.getName();
    }

    public String messageName() {
        return PromoteBanner.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setHeight(Integer num) {
        this.height = num;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setImageTall(String str) {
        this.imageTall = str;
    }

    public void setIntent(String str) {
        this.intent = str;
    }

    public void setTallHeight(Integer num) {
        this.tallHeight = num;
    }

    public void setTallWidth(Integer num) {
        this.tallWidth = num;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setWidth(Integer num) {
        this.width = num;
    }

    public String toString() {
        return "PromoteBanner{id=" + this.id + ", title=" + this.title + ", image=" + this.image + ", intent=" + this.intent + ", width=" + this.width + ", height=" + this.height + ", imageTall=" + this.imageTall + ", tallWidth=" + this.tallWidth + ", tallHeight=" + this.tallHeight + '}';
    }

    public Class<PromoteBanner> typeClass() {
        return PromoteBanner.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public PromoteBanner(String str, String str2, String str3) {
        this.id = str;
        this.title = str2;
        this.image = str3;
    }

    @Override // o.vu6
    public boolean isInitialized(PromoteBanner promoteBanner) {
        return (promoteBanner.id == null || promoteBanner.title == null || promoteBanner.image == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, PromoteBanner promoteBanner) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    promoteBanner.id = pm3Var.readString();
                    break;
                case 2:
                    promoteBanner.title = pm3Var.readString();
                    break;
                case 3:
                    promoteBanner.image = pm3Var.readString();
                    break;
                case 4:
                    promoteBanner.intent = pm3Var.readString();
                    break;
                case 5:
                    promoteBanner.width = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 6:
                    promoteBanner.height = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 7:
                    promoteBanner.imageTall = pm3Var.readString();
                    break;
                case 8:
                    promoteBanner.tallWidth = Integer.valueOf(pm3Var.readInt32());
                    break;
                case 9:
                    promoteBanner.tallHeight = Integer.valueOf(pm3Var.readInt32());
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public PromoteBanner newMessage() {
        return new PromoteBanner();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, PromoteBanner promoteBanner) throws IOException {
        String str = promoteBanner.id;
        if (str != null) {
            xj5Var.h(1, str, false);
            String str2 = promoteBanner.title;
            if (str2 != null) {
                xj5Var.h(2, str2, false);
                String str3 = promoteBanner.image;
                if (str3 != null) {
                    xj5Var.h(3, str3, false);
                    String str4 = promoteBanner.intent;
                    if (str4 != null) {
                        xj5Var.h(4, str4, false);
                    }
                    Integer num = promoteBanner.width;
                    if (num != null) {
                        xj5Var.f(5, num.intValue(), false);
                    }
                    Integer num2 = promoteBanner.height;
                    if (num2 != null) {
                        xj5Var.f(6, num2.intValue(), false);
                    }
                    String str5 = promoteBanner.imageTall;
                    if (str5 != null) {
                        xj5Var.h(7, str5, false);
                    }
                    Integer num3 = promoteBanner.tallWidth;
                    if (num3 != null) {
                        xj5Var.f(8, num3.intValue(), false);
                    }
                    Integer num4 = promoteBanner.tallHeight;
                    if (num4 != null) {
                        xj5Var.f(9, num4.intValue(), false);
                        return;
                    }
                    return;
                }
                throw new UninitializedMessageException(promoteBanner);
            }
            throw new UninitializedMessageException(promoteBanner);
        }
        throw new UninitializedMessageException(promoteBanner);
    }
}
