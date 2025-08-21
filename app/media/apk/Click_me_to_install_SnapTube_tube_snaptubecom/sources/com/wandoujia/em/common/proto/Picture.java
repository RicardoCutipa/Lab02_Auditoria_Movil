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
public final class Picture implements Externalizable, dr4, vu6 {
    static final Picture DEFAULT_INSTANCE = new Picture();
    private static final HashMap<String, Integer> __fieldMap;
    private List<String> larges;
    private List<String> middles;
    private List<String> smalls;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("smalls", 1);
        hashMap.put("larges", 2);
        hashMap.put("middles", 3);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static Picture getDefaultInstance() {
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
        if (obj == null || Picture.class != obj.getClass()) {
            return false;
        }
        Picture picture = (Picture) obj;
        if (a(this.smalls, picture.smalls) && a(this.larges, picture.larges) && a(this.middles, picture.middles)) {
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
                return "middles";
            }
            return "larges";
        }
        return "smalls";
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public List<String> getLargesList() {
        return this.larges;
    }

    public List<String> getMiddlesList() {
        return this.middles;
    }

    public List<String> getSmallsList() {
        return this.smalls;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.smalls, this.larges, this.middles});
    }

    @Override // o.vu6
    public boolean isInitialized(Picture picture) {
        return true;
    }

    public String messageFullName() {
        return Picture.class.getName();
    }

    public String messageName() {
        return Picture.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setLargesList(List<String> list) {
        this.larges = list;
    }

    public void setMiddlesList(List<String> list) {
        this.middles = list;
    }

    public void setSmallsList(List<String> list) {
        this.smalls = list;
    }

    public String toString() {
        return "Picture{smalls=" + this.smalls + ", larges=" + this.larges + ", middles=" + this.middles + '}';
    }

    public Class<Picture> typeClass() {
        return Picture.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, Picture picture) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                if (picture.smalls == null) {
                    picture.smalls = new ArrayList();
                }
                picture.smalls.add(pm3Var.readString());
            } else if (b == 2) {
                if (picture.larges == null) {
                    picture.larges = new ArrayList();
                }
                picture.larges.add(pm3Var.readString());
            } else if (b != 3) {
                pm3Var.a(b, this);
            } else {
                if (picture.middles == null) {
                    picture.middles = new ArrayList();
                }
                picture.middles.add(pm3Var.readString());
            }
        }
    }

    @Override // o.vu6
    public Picture newMessage() {
        return new Picture();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, Picture picture) throws IOException {
        List<String> list = picture.smalls;
        if (list != null) {
            for (String str : list) {
                if (str != null) {
                    xj5Var.h(1, str, true);
                }
            }
        }
        List<String> list2 = picture.larges;
        if (list2 != null) {
            for (String str2 : list2) {
                if (str2 != null) {
                    xj5Var.h(2, str2, true);
                }
            }
        }
        List<String> list3 = picture.middles;
        if (list3 != null) {
            for (String str3 : list3) {
                if (str3 != null) {
                    xj5Var.h(3, str3, true);
                }
            }
        }
    }
}
