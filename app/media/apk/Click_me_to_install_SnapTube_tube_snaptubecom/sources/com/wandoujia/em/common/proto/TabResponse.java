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
public final class TabResponse implements Externalizable, dr4, vu6 {
    static final TabResponse DEFAULT_INSTANCE = new TabResponse();
    private static final HashMap<String, Integer> __fieldMap;
    private Integer nextOffset;
    private ListPageResponse page;
    private List<Tab> tab;
    private Long totalItems;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("tab", 1);
        hashMap.put("page", 2);
        hashMap.put("totalItems", 3);
        hashMap.put("nextOffset", 4);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static TabResponse getDefaultInstance() {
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
        if (obj == null || TabResponse.class != obj.getClass()) {
            return false;
        }
        TabResponse tabResponse = (TabResponse) obj;
        if (a(this.tab, tabResponse.tab) && a(this.page, tabResponse.page) && a(this.totalItems, tabResponse.totalItems) && a(this.nextOffset, tabResponse.nextOffset)) {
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
                    return "nextOffset";
                }
                return "totalItems";
            }
            return "page";
        }
        return "tab";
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

    public ListPageResponse getPage() {
        return this.page;
    }

    public List<Tab> getTabList() {
        return this.tab;
    }

    public Long getTotalItems() {
        return this.totalItems;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.tab, this.page, this.totalItems, this.nextOffset});
    }

    @Override // o.vu6
    public boolean isInitialized(TabResponse tabResponse) {
        return true;
    }

    public String messageFullName() {
        return TabResponse.class.getName();
    }

    public String messageName() {
        return TabResponse.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setNextOffset(Integer num) {
        this.nextOffset = num;
    }

    public void setPage(ListPageResponse listPageResponse) {
        this.page = listPageResponse;
    }

    public void setTabList(List<Tab> list) {
        this.tab = list;
    }

    public void setTotalItems(Long l) {
        this.totalItems = l;
    }

    public String toString() {
        return "TabResponse{tab=" + this.tab + ", page=" + this.page + ", totalItems=" + this.totalItems + ", nextOffset=" + this.nextOffset + '}';
    }

    public Class<TabResponse> typeClass() {
        return TabResponse.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, TabResponse tabResponse) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                if (tabResponse.tab == null) {
                    tabResponse.tab = new ArrayList();
                }
                tabResponse.tab.add(pm3Var.c(null, Tab.getSchema()));
            } else if (b == 2) {
                tabResponse.page = (ListPageResponse) pm3Var.c(tabResponse.page, ListPageResponse.getSchema());
            } else if (b == 3) {
                tabResponse.totalItems = Long.valueOf(pm3Var.readInt64());
            } else if (b != 4) {
                pm3Var.a(b, this);
            } else {
                tabResponse.nextOffset = Integer.valueOf(pm3Var.readInt32());
            }
        }
    }

    @Override // o.vu6
    public TabResponse newMessage() {
        return new TabResponse();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, TabResponse tabResponse) throws IOException {
        List<Tab> list = tabResponse.tab;
        if (list != null) {
            for (Tab tab : list) {
                if (tab != null) {
                    xj5Var.d(1, tab, Tab.getSchema(), true);
                }
            }
        }
        ListPageResponse listPageResponse = tabResponse.page;
        if (listPageResponse != null) {
            xj5Var.d(2, listPageResponse, ListPageResponse.getSchema(), false);
        }
        Long l = tabResponse.totalItems;
        if (l != null) {
            xj5Var.b(3, l.longValue(), false);
        }
        Integer num = tabResponse.nextOffset;
        if (num != null) {
            xj5Var.f(4, num.intValue(), false);
        }
    }
}
