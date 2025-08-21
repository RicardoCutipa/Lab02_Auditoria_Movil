package com.wandoujia.em.common.proto;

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
public final class SubscribeButton implements Externalizable, dr4, vu6 {
    static final SubscribeButton DEFAULT_INSTANCE = new SubscribeButton();
    private static final HashMap<String, Integer> __fieldMap;
    private String buttonText;
    private String channelId;
    private Boolean enabled;
    private ServiceEndpoint subscribeEndpoint;
    private Boolean subscribed;
    private ServiceEndpoint unsubscribeEndpoint;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put("buttonText", 1);
        hashMap.put("subscribed", 2);
        hashMap.put("enabled", 3);
        hashMap.put("channelId", 4);
        hashMap.put("subscribeEndpoint", 5);
        hashMap.put("unsubscribeEndpoint", 6);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static SubscribeButton getDefaultInstance() {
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
        if (obj == null || SubscribeButton.class != obj.getClass()) {
            return false;
        }
        SubscribeButton subscribeButton = (SubscribeButton) obj;
        if (a(this.buttonText, subscribeButton.buttonText) && a(this.subscribed, subscribeButton.subscribed) && a(this.enabled, subscribeButton.enabled) && a(this.channelId, subscribeButton.channelId) && a(this.subscribeEndpoint, subscribeButton.subscribeEndpoint) && a(this.unsubscribeEndpoint, subscribeButton.unsubscribeEndpoint)) {
            return true;
        }
        return false;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public String getFieldName(int i) {
        switch (i) {
            case 1:
                return "buttonText";
            case 2:
                return "subscribed";
            case 3:
                return "enabled";
            case 4:
                return "channelId";
            case 5:
                return "subscribeEndpoint";
            case 6:
                return "unsubscribeEndpoint";
            default:
                return null;
        }
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public ServiceEndpoint getSubscribeEndpoint() {
        return this.subscribeEndpoint;
    }

    public Boolean getSubscribed() {
        return this.subscribed;
    }

    public ServiceEndpoint getUnsubscribeEndpoint() {
        return this.unsubscribeEndpoint;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.buttonText, this.subscribed, this.enabled, this.channelId, this.subscribeEndpoint, this.unsubscribeEndpoint});
    }

    @Override // o.vu6
    public boolean isInitialized(SubscribeButton subscribeButton) {
        return true;
    }

    public String messageFullName() {
        return SubscribeButton.class.getName();
    }

    public String messageName() {
        return SubscribeButton.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public void setChannelId(String str) {
        this.channelId = str;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public void setSubscribeEndpoint(ServiceEndpoint serviceEndpoint) {
        this.subscribeEndpoint = serviceEndpoint;
    }

    public void setSubscribed(Boolean bool) {
        this.subscribed = bool;
    }

    public void setUnsubscribeEndpoint(ServiceEndpoint serviceEndpoint) {
        this.unsubscribeEndpoint = serviceEndpoint;
    }

    public String toString() {
        return "SubscribeButton{buttonText=" + this.buttonText + ", subscribed=" + this.subscribed + ", enabled=" + this.enabled + ", channelId=" + this.channelId + ", subscribeEndpoint=" + this.subscribeEndpoint + ", unsubscribeEndpoint=" + this.unsubscribeEndpoint + '}';
    }

    public Class<SubscribeButton> typeClass() {
        return SubscribeButton.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, SubscribeButton subscribeButton) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            switch (b) {
                case 0:
                    return;
                case 1:
                    subscribeButton.buttonText = pm3Var.readString();
                    break;
                case 2:
                    subscribeButton.subscribed = Boolean.valueOf(pm3Var.readBool());
                    break;
                case 3:
                    subscribeButton.enabled = Boolean.valueOf(pm3Var.readBool());
                    break;
                case 4:
                    subscribeButton.channelId = pm3Var.readString();
                    break;
                case 5:
                    subscribeButton.subscribeEndpoint = (ServiceEndpoint) pm3Var.c(subscribeButton.subscribeEndpoint, ServiceEndpoint.getSchema());
                    break;
                case 6:
                    subscribeButton.unsubscribeEndpoint = (ServiceEndpoint) pm3Var.c(subscribeButton.unsubscribeEndpoint, ServiceEndpoint.getSchema());
                    break;
                default:
                    pm3Var.a(b, this);
                    break;
            }
        }
    }

    @Override // o.vu6
    public SubscribeButton newMessage() {
        return new SubscribeButton();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, SubscribeButton subscribeButton) throws IOException {
        String str = subscribeButton.buttonText;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        Boolean bool = subscribeButton.subscribed;
        if (bool != null) {
            xj5Var.e(2, bool.booleanValue(), false);
        }
        Boolean bool2 = subscribeButton.enabled;
        if (bool2 != null) {
            xj5Var.e(3, bool2.booleanValue(), false);
        }
        String str2 = subscribeButton.channelId;
        if (str2 != null) {
            xj5Var.h(4, str2, false);
        }
        ServiceEndpoint serviceEndpoint = subscribeButton.subscribeEndpoint;
        if (serviceEndpoint != null) {
            xj5Var.d(5, serviceEndpoint, ServiceEndpoint.getSchema(), false);
        }
        ServiceEndpoint serviceEndpoint2 = subscribeButton.unsubscribeEndpoint;
        if (serviceEndpoint2 != null) {
            xj5Var.d(6, serviceEndpoint2, ServiceEndpoint.getSchema(), false);
        }
    }
}
