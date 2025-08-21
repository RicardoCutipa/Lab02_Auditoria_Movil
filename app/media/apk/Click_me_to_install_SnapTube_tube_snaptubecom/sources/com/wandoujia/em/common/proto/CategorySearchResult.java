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
public final class CategorySearchResult implements Externalizable, dr4, vu6 {
    static final CategorySearchResult DEFAULT_INSTANCE = new CategorySearchResult();
    private static final HashMap<String, Integer> __fieldMap;
    private Category category;
    private Integer nextOffset;
    private List<Video> videos;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("category", 1);
        hashMap.put("videos", 2);
        hashMap.put("nextOffset", 3);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static CategorySearchResult getDefaultInstance() {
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
        if (obj == null || CategorySearchResult.class != obj.getClass()) {
            return false;
        }
        CategorySearchResult categorySearchResult = (CategorySearchResult) obj;
        if (a(this.category, categorySearchResult.category) && a(this.videos, categorySearchResult.videos) && a(this.nextOffset, categorySearchResult.nextOffset)) {
            return true;
        }
        return false;
    }

    public Category getCategory() {
        return this.category;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return "nextOffset";
            }
            return "videos";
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

    public Integer getNextOffset() {
        return this.nextOffset;
    }

    public List<Video> getVideosList() {
        return this.videos;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.category, this.videos, this.nextOffset});
    }

    @Override // o.vu6
    public boolean isInitialized(CategorySearchResult categorySearchResult) {
        return true;
    }

    public String messageFullName() {
        return CategorySearchResult.class.getName();
    }

    public String messageName() {
        return CategorySearchResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setNextOffset(Integer num) {
        this.nextOffset = num;
    }

    public void setVideosList(List<Video> list) {
        this.videos = list;
    }

    public String toString() {
        return "CategorySearchResult{category=" + this.category + ", videos=" + this.videos + ", nextOffset=" + this.nextOffset + '}';
    }

    public Class<CategorySearchResult> typeClass() {
        return CategorySearchResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, CategorySearchResult categorySearchResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                categorySearchResult.category = (Category) pm3Var.c(categorySearchResult.category, Category.getSchema());
            } else if (b == 2) {
                if (categorySearchResult.videos == null) {
                    categorySearchResult.videos = new ArrayList();
                }
                categorySearchResult.videos.add(pm3Var.c(null, Video.getSchema()));
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                categorySearchResult.nextOffset = Integer.valueOf(pm3Var.readInt32());
            }
        }
    }

    @Override // o.vu6
    public CategorySearchResult newMessage() {
        return new CategorySearchResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, CategorySearchResult categorySearchResult) throws IOException {
        Category category = categorySearchResult.category;
        if (category != null) {
            xj5Var.d(1, category, Category.getSchema(), false);
        }
        List<Video> list = categorySearchResult.videos;
        if (list != null) {
            for (Video video : list) {
                if (video != null) {
                    xj5Var.d(2, video, Video.getSchema(), true);
                }
            }
        }
        Integer num = categorySearchResult.nextOffset;
        if (num != null) {
            xj5Var.f(3, num.intValue(), false);
        }
    }
}
