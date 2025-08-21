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
public final class Thumbnail implements Externalizable, dr4, vu6 {
    static final Thumbnail DEFAULT_INSTANCE = new Thumbnail();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer height;
    private String url;
    private Integer width;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("url", 1);
        hashMap.put("width", 2);
        hashMap.put("height", 3);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Thumbnail getDefaultInstance() {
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
        if (obj == null || Thumbnail.class != obj.getClass()) {
            return false;
        }
        Thumbnail thumbnail = (Thumbnail) obj;
        if (a(this.url, thumbnail.url) && a(this.width, thumbnail.width) && a(this.height, thumbnail.height)) {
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
                return "height";
            }
            return "width";
        }
        return "url";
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

    public String getUrl() {
        return this.url;
    }

    public Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.url, this.width, this.height});
    }

    @Override // o.vu6
    public boolean isInitialized(Thumbnail thumbnail) {
        return true;
    }

    public String messageFullName() {
        return Thumbnail.class.getName();
    }

    public String messageName() {
        return Thumbnail.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setHeight(Integer num) {
        this.height = num;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setWidth(Integer num) {
        this.width = num;
    }

    public String toString() {
        return "Thumbnail{url=" + this.url + ", width=" + this.width + ", height=" + this.height + '}';
    }

    public Class<Thumbnail> typeClass() {
        return Thumbnail.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Thumbnail thumbnail) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                thumbnail.url = pm3Var.readString();
            } else if (b == 2) {
                thumbnail.width = Integer.valueOf(pm3Var.readInt32());
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                thumbnail.height = Integer.valueOf(pm3Var.readInt32());
            }
        }
    }

    @Override // o.vu6
    public Thumbnail newMessage() {
        return new Thumbnail();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Thumbnail thumbnail) throws IOException {
        String str = thumbnail.url;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        Integer num = thumbnail.width;
        if (num != null) {
            xj5Var.f(2, num.intValue(), false);
        }
        Integer num2 = thumbnail.height;
        if (num2 != null) {
            xj5Var.f(3, num2.intValue(), false);
        }
    }
}
