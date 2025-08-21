package com.wandoujia.em.common.proto.bookmark;

import io.protostuff.UninitializedMessageException;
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
public final class BookmarkCategory implements Externalizable, dr4, vu6 {
    static final BookmarkCategory DEFAULT_INSTANCE = new BookmarkCategory();
    private static final HashMap<String, Integer> __fieldMap;
    private List<Site> items;
    private String title;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("title", 1);
        hashMap.put("items", 2);
    }

    public BookmarkCategory() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static BookmarkCategory getDefaultInstance() {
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
        if (obj == null || BookmarkCategory.class != obj.getClass()) {
            return false;
        }
        BookmarkCategory bookmarkCategory = (BookmarkCategory) obj;
        if (a(this.title, bookmarkCategory.title) && a(this.items, bookmarkCategory.items)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "items";
        }
        return "title";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<Site> getItemsList() {
        return this.items;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.title, this.items});
    }

    public String messageFullName() {
        return BookmarkCategory.class.getName();
    }

    public String messageName() {
        return BookmarkCategory.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setItemsList(List<Site> list) {
        this.items = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "BookmarkCategory{title=" + this.title + ", items=" + this.items + '}';
    }

    public Class<BookmarkCategory> typeClass() {
        return BookmarkCategory.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public BookmarkCategory(String str) {
        this.title = str;
    }

    @Override // o.vu6
    public boolean isInitialized(BookmarkCategory bookmarkCategory) {
        return bookmarkCategory.title != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, BookmarkCategory bookmarkCategory) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                bookmarkCategory.title = pm3Var.readString();
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                if (bookmarkCategory.items == null) {
                    bookmarkCategory.items = new ArrayList();
                }
                bookmarkCategory.items.add(pm3Var.c(null, Site.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public BookmarkCategory newMessage() {
        return new BookmarkCategory();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, BookmarkCategory bookmarkCategory) throws IOException {
        String str = bookmarkCategory.title;
        if (str != null) {
            xj5Var.h(1, str, false);
            List<Site> list = bookmarkCategory.items;
            if (list != null) {
                for (Site site : list) {
                    if (site != null) {
                        xj5Var.d(2, site, Site.getSchema(), true);
                    }
                }
                return;
            }
            return;
        }
        throw new UninitializedMessageException(bookmarkCategory);
    }
}
