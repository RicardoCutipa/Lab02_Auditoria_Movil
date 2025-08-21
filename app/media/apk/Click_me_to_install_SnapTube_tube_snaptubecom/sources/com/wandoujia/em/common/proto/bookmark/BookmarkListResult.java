package com.wandoujia.em.common.proto.bookmark;

import com.wandoujia.em.common.proto.common.ResultStatus;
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
public final class BookmarkListResult implements Externalizable, dr4, vu6 {
    static final BookmarkListResult DEFAULT_INSTANCE = new BookmarkListResult();
    private static final HashMap<String, Integer> __fieldMap;
    private List<BookmarkCategory> bookmarks;
    private ResultStatus status;
    private String version;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("status", 1);
        hashMap.put("bookmarks", 2);
        hashMap.put("version", 3);
    }

    public BookmarkListResult() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static BookmarkListResult getDefaultInstance() {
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
        if (obj == null || BookmarkListResult.class != obj.getClass()) {
            return false;
        }
        BookmarkListResult bookmarkListResult = (BookmarkListResult) obj;
        if (a(this.status, bookmarkListResult.status) && a(this.bookmarks, bookmarkListResult.bookmarks) && a(this.version, bookmarkListResult.version)) {
            return true;
        }
        return false;
    }

    public List<BookmarkCategory> getBookmarksList() {
        return this.bookmarks;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return "version";
            }
            return "bookmarks";
        }
        return "status";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public ResultStatus getStatus() {
        return this.status;
    }

    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.status, this.bookmarks, this.version});
    }

    public String messageFullName() {
        return BookmarkListResult.class.getName();
    }

    public String messageName() {
        return BookmarkListResult.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setBookmarksList(List<BookmarkCategory> list) {
        this.bookmarks = list;
    }

    public void setStatus(ResultStatus resultStatus) {
        this.status = resultStatus;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "BookmarkListResult{status=" + this.status + ", bookmarks=" + this.bookmarks + ", version=" + this.version + '}';
    }

    public Class<BookmarkListResult> typeClass() {
        return BookmarkListResult.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public BookmarkListResult(ResultStatus resultStatus, String str) {
        this.status = resultStatus;
        this.version = str;
    }

    @Override // o.vu6
    public boolean isInitialized(BookmarkListResult bookmarkListResult) {
        return (bookmarkListResult.status == null || bookmarkListResult.version == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, BookmarkListResult bookmarkListResult) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                bookmarkListResult.status = (ResultStatus) pm3Var.c(bookmarkListResult.status, ResultStatus.getSchema());
            } else if (b == 2) {
                if (bookmarkListResult.bookmarks == null) {
                    bookmarkListResult.bookmarks = new ArrayList();
                }
                bookmarkListResult.bookmarks.add(pm3Var.c(null, BookmarkCategory.getSchema()));
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                bookmarkListResult.version = pm3Var.readString();
            }
        }
    }

    @Override // o.vu6
    public BookmarkListResult newMessage() {
        return new BookmarkListResult();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, BookmarkListResult bookmarkListResult) throws IOException {
        ResultStatus resultStatus = bookmarkListResult.status;
        if (resultStatus != null) {
            xj5Var.d(1, resultStatus, ResultStatus.getSchema(), false);
            List<BookmarkCategory> list = bookmarkListResult.bookmarks;
            if (list != null) {
                for (BookmarkCategory bookmarkCategory : list) {
                    if (bookmarkCategory != null) {
                        xj5Var.d(2, bookmarkCategory, BookmarkCategory.getSchema(), true);
                    }
                }
            }
            String str = bookmarkListResult.version;
            if (str != null) {
                xj5Var.h(3, str, false);
                return;
            }
            throw new UninitializedMessageException(bookmarkListResult);
        }
        throw new UninitializedMessageException(bookmarkListResult);
    }
}
