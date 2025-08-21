package com.snaptube.dataadapter.model;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
/* loaded from: classes3.dex */
public class PagedList<T> {
    @Nullable
    private Continuation continuation;
    private List<T> items;

    public PagedList() {
    }

    public static <T> PagedList<T> create(List<T> list, Continuation continuation) {
        return new PagedList<>(list, continuation);
    }

    public static <T> PagedList<T> empty() {
        return new PagedList<>(Collections.emptyList(), null);
    }

    public boolean canEqual(Object obj) {
        return obj instanceof PagedList;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PagedList)) {
            return false;
        }
        PagedList pagedList = (PagedList) obj;
        if (!pagedList.canEqual(this)) {
            return false;
        }
        List<T> items = getItems();
        List<T> items2 = pagedList.getItems();
        if (items != null ? !items.equals(items2) : items2 != null) {
            return false;
        }
        Continuation continuation = getContinuation();
        Continuation continuation2 = pagedList.getContinuation();
        if (continuation != null ? continuation.equals(continuation2) : continuation2 == null) {
            return true;
        }
        return false;
    }

    @Nullable
    public Continuation getContinuation() {
        return this.continuation;
    }

    public List<T> getItems() {
        return this.items;
    }

    public int hashCode() {
        int hashCode;
        List<T> items = getItems();
        int i = 43;
        if (items == null) {
            hashCode = 43;
        } else {
            hashCode = items.hashCode();
        }
        Continuation continuation = getContinuation();
        int i2 = (hashCode + 59) * 59;
        if (continuation != null) {
            i = continuation.hashCode();
        }
        return i2 + i;
    }

    public boolean isNotEmpty() {
        List<T> list = this.items;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public void setContinuation(@Nullable Continuation continuation) {
        this.continuation = continuation;
    }

    public void setItems(List<T> list) {
        this.items = list;
    }

    public String toString() {
        List<T> items = getItems();
        Continuation continuation = getContinuation();
        return "PagedList(items=" + items + ", continuation=" + continuation + ")";
    }

    public PagedList(List<T> list, @Nullable Continuation continuation) {
        this.items = list;
        this.continuation = continuation;
    }
}
