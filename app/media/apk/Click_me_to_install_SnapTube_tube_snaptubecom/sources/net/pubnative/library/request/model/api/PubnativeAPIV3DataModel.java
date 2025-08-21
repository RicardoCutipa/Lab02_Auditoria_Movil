package net.pubnative.library.request.model.api;

import io.intercom.android.sdk.views.holder.AttributeType;
import java.io.Serializable;
import java.util.Map;
/* loaded from: classes5.dex */
public class PubnativeAPIV3DataModel implements Serializable {
    public Map data;
    public String type;

    public Object getDataField(String str) {
        Map map = this.data;
        if (map != null && map.containsKey(str)) {
            return this.data.get(str);
        }
        return null;
    }

    public Double getNumber() {
        return getNumberField(AttributeType.NUMBER);
    }

    public Double getNumberField(String str) {
        return (Double) getDataField(str);
    }

    public String getStringField(String str) {
        return (String) getDataField(str);
    }

    public String getText() {
        return getStringField("text");
    }

    public String getTracking() {
        return getStringField("tracking");
    }

    public String getURL() {
        return getStringField("url");
    }
}
