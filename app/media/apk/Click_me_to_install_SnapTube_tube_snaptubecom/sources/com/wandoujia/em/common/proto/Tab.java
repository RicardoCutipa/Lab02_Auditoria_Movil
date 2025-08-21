package com.wandoujia.em.common.proto;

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
public final class Tab implements Externalizable, dr4, vu6 {
    static final Tab DEFAULT_INSTANCE = new Tab();
    private static final HashMap<String, Integer> __fieldMap;
    private String action;
    private String name;
    private Boolean selected;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("name", 1);
        hashMap.put("action", 2);
        hashMap.put("selected", 3);
    }

    public Tab() {
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Tab getDefaultInstance() {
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
        if (obj == null || Tab.class != obj.getClass()) {
            return false;
        }
        Tab tab = (Tab) obj;
        if (a(this.name, tab.name) && a(this.action, tab.action) && a(this.selected, tab.selected)) {
            return true;
        }
        return false;
    }

    public String getAction() {
        return this.action;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                return "selected";
            }
            return "action";
        }
        return "name";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getName() {
        return this.name;
    }

    public Boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.action, this.selected});
    }

    public String messageFullName() {
        return Tab.class.getName();
    }

    public String messageName() {
        return Tab.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSelected(Boolean bool) {
        this.selected = bool;
    }

    public String toString() {
        return "Tab{name=" + this.name + ", action=" + this.action + ", selected=" + this.selected + '}';
    }

    public Class<Tab> typeClass() {
        return Tab.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    public Tab(String str, String str2) {
        this.name = str;
        this.action = str2;
    }

    @Override // o.vu6
    public boolean isInitialized(Tab tab) {
        return (tab.name == null || tab.action == null) ? false : true;
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Tab tab) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                tab.name = pm3Var.readString();
            } else if (b == 2) {
                tab.action = pm3Var.readString();
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                tab.selected = Boolean.valueOf(pm3Var.readBool());
            }
        }
    }

    @Override // o.vu6
    public Tab newMessage() {
        return new Tab();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Tab tab) throws IOException {
        String str = tab.name;
        if (str != null) {
            xj5Var.h(1, str, false);
            String str2 = tab.action;
            if (str2 != null) {
                xj5Var.h(2, str2, false);
                Boolean bool = tab.selected;
                if (bool != null) {
                    xj5Var.e(3, bool.booleanValue(), false);
                    return;
                }
                return;
            }
            throw new UninitializedMessageException(tab);
        }
        throw new UninitializedMessageException(tab);
    }
}
