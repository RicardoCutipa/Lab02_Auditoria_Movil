package com.mopub.mraid;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class ImpressionData implements Serializable {
    public static final String ADGROUP_ID = "adgroup_id";
    public static final String ADGROUP_NAME = "adgroup_name";
    public static final String ADGROUP_PRIORITY = "adgroup_priority";
    public static final String ADGROUP_TYPE = "adgroup_type";
    public static final String ADUNIT_FORMAT = "adunit_format";
    public static final String ADUNIT_ID = "adunit_id";
    public static final String ADUNIT_NAME = "adunit_name";
    public static final String COUNTRY = "country";
    public static final String CURRENCY = "currency";
    public static final String IMPRESSION_ID = "id";
    public static final String NETWORK_NAME = "network_name";
    public static final String NETWORK_PLACEMENT_ID = "network_placement_id";
    public static final String PRECISION = "precision";
    public static final String PUBLISHER_REVENUE = "publisher_revenue";
    private static final long serialVersionUID = 1;
    @NonNull
    private SerializableJson mJson;

    /* loaded from: classes3.dex */
    public static class SerializableJson extends JSONObject implements Serializable {
        public SerializableJson(@NonNull JSONObject jSONObject) throws JSONException {
            super(jSONObject.toString());
        }

        public SerializableJson(@NonNull String str) throws JSONException {
            super(str);
        }
    }

    public ImpressionData(JSONObject jSONObject) {
        this.mJson = new SerializableJson(jSONObject);
    }

    @Nullable
    public static ImpressionData create(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new ImpressionData(jSONObject);
        } catch (Exception unused) {
            return null;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException, JSONException {
        objectInputStream.defaultReadObject();
        this.mJson = new SerializableJson(objectInputStream.readUTF());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeUTF(this.mJson.toString());
    }

    @Nullable
    public String getAdGroupId() {
        return this.mJson.optString(ADGROUP_ID, null);
    }

    @Nullable
    public String getAdGroupName() {
        return this.mJson.optString(ADGROUP_NAME, null);
    }

    @Nullable
    public Integer getAdGroupPriority() {
        try {
            return Integer.valueOf(this.mJson.getInt(ADGROUP_PRIORITY));
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public String getAdGroupType() {
        return this.mJson.optString(ADGROUP_TYPE, null);
    }

    @Nullable
    public String getAdUnitFormat() {
        return this.mJson.optString(ADUNIT_FORMAT, null);
    }

    @Nullable
    public String getAdUnitId() {
        return this.mJson.optString(ADUNIT_ID, null);
    }

    @Nullable
    public String getAdUnitName() {
        return this.mJson.optString(ADUNIT_NAME, null);
    }

    @Nullable
    public String getCountry() {
        return this.mJson.optString(COUNTRY, null);
    }

    @Nullable
    public String getCurrency() {
        return this.mJson.optString(CURRENCY, null);
    }

    @Nullable
    public String getImpressionId() {
        return this.mJson.optString("id", null);
    }

    @NonNull
    public JSONObject getJsonRepresentation() {
        return this.mJson;
    }

    @Nullable
    public String getNetworkName() {
        return this.mJson.optString(NETWORK_NAME, null);
    }

    @Nullable
    public String getNetworkPlacementId() {
        return this.mJson.optString(NETWORK_PLACEMENT_ID, null);
    }

    @Nullable
    public String getPrecision() {
        return this.mJson.optString(PRECISION, null);
    }

    @Nullable
    public Double getPublisherRevenue() {
        try {
            return Double.valueOf(this.mJson.getDouble(PUBLISHER_REVENUE));
        } catch (Exception unused) {
            return null;
        }
    }
}
