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
public final class SpecialCategoryList implements Externalizable, dr4, vu6 {
    static final SpecialCategoryList DEFAULT_INSTANCE = new SpecialCategoryList();
    private static final HashMap<String, Integer> __fieldMap;
    private List<SpecialCategory> specialCateogry;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("specialCateogry", 1);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SpecialCategoryList getDefaultInstance() {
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
        if (obj != null && SpecialCategoryList.class == obj.getClass()) {
            return a(this.specialCateogry, ((SpecialCategoryList) obj).specialCateogry);
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            return null;
        }
        return "specialCateogry";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<SpecialCategory> getSpecialCateogryList() {
        return this.specialCateogry;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.specialCateogry});
    }

    @Override // o.vu6
    public boolean isInitialized(SpecialCategoryList specialCategoryList) {
        return true;
    }

    public String messageFullName() {
        return SpecialCategoryList.class.getName();
    }

    public String messageName() {
        return SpecialCategoryList.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setSpecialCateogryList(List<SpecialCategory> list) {
        this.specialCateogry = list;
    }

    public String toString() {
        return "SpecialCategoryList{specialCateogry=" + this.specialCateogry + '}';
    }

    public Class<SpecialCategoryList> typeClass() {
        return SpecialCategoryList.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SpecialCategoryList specialCategoryList) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b != 1) {
                pm3Var.a(b, this);
            } else {
                if (specialCategoryList.specialCateogry == null) {
                    specialCategoryList.specialCateogry = new ArrayList();
                }
                specialCategoryList.specialCateogry.add(pm3Var.c(null, SpecialCategory.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public SpecialCategoryList newMessage() {
        return new SpecialCategoryList();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SpecialCategoryList specialCategoryList) throws IOException {
        List<SpecialCategory> list = specialCategoryList.specialCateogry;
        if (list != null) {
            for (SpecialCategory specialCategory : list) {
                if (specialCategory != null) {
                    xj5Var.d(1, specialCategory, SpecialCategory.getSchema(), true);
                }
            }
        }
    }
}
