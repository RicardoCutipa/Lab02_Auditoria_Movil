package u2;

import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: ConfigContainer.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f4514f = 0;

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f4515a;

    /* renamed from: b  reason: collision with root package name */
    public JSONObject f4516b;

    /* renamed from: c  reason: collision with root package name */
    public Date f4517c;

    /* renamed from: d  reason: collision with root package name */
    public JSONArray f4518d;
    public JSONObject e;

    static {
        new Date(0L);
    }

    public d(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        this.f4516b = jSONObject;
        this.f4517c = date;
        this.f4518d = jSONArray;
        this.e = jSONObject2;
        this.f4515a = jSONObject3;
    }

    public static d a(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        return new d(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), optJSONObject);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        return this.f4515a.toString().equals(((d) obj).toString());
    }

    public final int hashCode() {
        return this.f4515a.hashCode();
    }

    public final String toString() {
        return this.f4515a.toString();
    }
}
