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
public final class GetAllCategoriesResp implements Externalizable, dr4, vu6 {
    static final GetAllCategoriesResp DEFAULT_INSTANCE = new GetAllCategoriesResp();
    private static final HashMap<String, Integer> __fieldMap;
    private List<Category> category;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("category", 1);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static GetAllCategoriesResp getDefaultInstance() {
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
        if (obj != null && GetAllCategoriesResp.class == obj.getClass()) {
            return a(this.category, ((GetAllCategoriesResp) obj).category);
        }
        return false;
    }

    public List<Category> getCategoryList() {
        return this.category;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            return null;
        }
        return "category";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.category});
    }

    @Override // o.vu6
    public boolean isInitialized(GetAllCategoriesResp getAllCategoriesResp) {
        return true;
    }

    public String messageFullName() {
        return GetAllCategoriesResp.class.getName();
    }

    public String messageName() {
        return GetAllCategoriesResp.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setCategoryList(List<Category> list) {
        this.category = list;
    }

    public String toString() {
        return "GetAllCategoriesResp{category=" + this.category + '}';
    }

    public Class<GetAllCategoriesResp> typeClass() {
        return GetAllCategoriesResp.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, GetAllCategoriesResp getAllCategoriesResp) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b != 1) {
                pm3Var.a(b, this);
            } else {
                if (getAllCategoriesResp.category == null) {
                    getAllCategoriesResp.category = new ArrayList();
                }
                getAllCategoriesResp.category.add(pm3Var.c(null, Category.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public GetAllCategoriesResp newMessage() {
        return new GetAllCategoriesResp();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, GetAllCategoriesResp getAllCategoriesResp) throws IOException {
        List<Category> list = getAllCategoriesResp.category;
        if (list != null) {
            for (Category category : list) {
                if (category != null) {
                    xj5Var.d(1, category, Category.getSchema(), true);
                }
            }
        }
    }
}
