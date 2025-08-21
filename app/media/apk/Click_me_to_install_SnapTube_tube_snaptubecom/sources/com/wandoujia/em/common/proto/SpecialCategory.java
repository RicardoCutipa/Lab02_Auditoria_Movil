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
public final class SpecialCategory implements Externalizable, dr4, vu6 {
    static final SpecialCategory DEFAULT_INSTANCE = new SpecialCategory();
    private static final HashMap<String, Integer> __fieldMap;
    private String grayIcon;
    private String icon;
    private Long id;
    private String name;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("id", 1);
        hashMap.put("name", 2);
        hashMap.put("icon", 3);
        hashMap.put("grayIcon", 4);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SpecialCategory getDefaultInstance() {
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
        if (obj == null || SpecialCategory.class != obj.getClass()) {
            return false;
        }
        SpecialCategory specialCategory = (SpecialCategory) obj;
        if (a(this.id, specialCategory.id) && a(this.name, specialCategory.name) && a(this.icon, specialCategory.icon) && a(this.grayIcon, specialCategory.grayIcon)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "grayIcon";
                }
                return "icon";
            }
            return "name";
        }
        return "id";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getGrayIcon() {
        return this.grayIcon;
    }

    public String getIcon() {
        return this.icon;
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.name, this.icon, this.grayIcon});
    }

    @Override // o.vu6
    public boolean isInitialized(SpecialCategory specialCategory) {
        return true;
    }

    public String messageFullName() {
        return SpecialCategory.class.getName();
    }

    public String messageName() {
        return SpecialCategory.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setGrayIcon(String str) {
        this.grayIcon = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return "SpecialCategory{id=" + this.id + ", name=" + this.name + ", icon=" + this.icon + ", grayIcon=" + this.grayIcon + '}';
    }

    public Class<SpecialCategory> typeClass() {
        return SpecialCategory.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SpecialCategory specialCategory) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                specialCategory.id = Long.valueOf(pm3Var.readInt64());
            } else if (b == 2) {
                specialCategory.name = pm3Var.readString();
            } else if (b == 3) {
                specialCategory.icon = pm3Var.readString();
            } else if (b != 4) {
                pm3Var.a(b, this);
            } else {
                specialCategory.grayIcon = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public SpecialCategory newMessage() {
        return new SpecialCategory();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SpecialCategory specialCategory) throws IOException {
        Long l = specialCategory.id;
        if (l != null) {
            xj5Var.b(1, l.longValue(), false);
        }
        String str = specialCategory.name;
        if (str != null) {
            xj5Var.h(2, str, false);
        }
        String str2 = specialCategory.icon;
        if (str2 != null) {
            xj5Var.h(3, str2, false);
        }
        String str3 = specialCategory.grayIcon;
        if (str3 != null) {
            xj5Var.h(4, str3, false);
        }
    }
}
