package com.wandoujia.em.common.proto;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class PlayInfo implements Externalizable, dr4, vu6 {
    static final PlayInfo DEFAULT_INSTANCE = new PlayInfo();
    private static final HashMap<String, Integer> __fieldMap;
    private String provider;
    private List<String> urls;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put(MediationEventBus.PARAM_PROVIDER, 1);
        hashMap.put("urls", 2);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static PlayInfo getDefaultInstance() {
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
        if (obj == null || PlayInfo.class != obj.getClass()) {
            return false;
        }
        PlayInfo playInfo = (PlayInfo) obj;
        if (a(this.provider, playInfo.provider) && a(this.urls, playInfo.urls)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return "urls";
        }
        return MediationEventBus.PARAM_PROVIDER;
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getProvider() {
        return this.provider;
    }

    public List<String> getUrlsList() {
        return this.urls;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.provider, this.urls});
    }

    @Override // o.vu6
    public boolean isInitialized(PlayInfo playInfo) {
        return true;
    }

    public String messageFullName() {
        return PlayInfo.class.getName();
    }

    public String messageName() {
        return PlayInfo.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setProvider(String str) {
        this.provider = str;
    }

    public void setUrlsList(List<String> list) {
        this.urls = list;
    }

    public String toString() {
        return "PlayInfo{provider=" + this.provider + ", urls=" + this.urls + '}';
    }

    public Class<PlayInfo> typeClass() {
        return PlayInfo.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, PlayInfo playInfo) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                playInfo.provider = pm3Var.readString();
            } else if (b != 2) {
                pm3Var.a(b, this);
            } else {
                if (playInfo.urls == null) {
                    playInfo.urls = new ArrayList();
                }
                playInfo.urls.add(pm3Var.readString());
            }
        }
    }

    @Override // o.vu6
    public PlayInfo newMessage() {
        return new PlayInfo();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, PlayInfo playInfo) throws IOException {
        String str = playInfo.provider;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        List<String> list = playInfo.urls;
        if (list != null) {
            for (String str2 : list) {
                if (str2 != null) {
                    xj5Var.h(2, str2, true);
                }
            }
        }
    }
}
