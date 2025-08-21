package p1;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class a4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3427a;

    /* renamed from: b  reason: collision with root package name */
    public final Bundle f3428b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3429c;

    /* renamed from: d  reason: collision with root package name */
    public Bundle f3430d;
    public final /* synthetic */ w3 e;

    public a4(w3 w3Var) {
        this.e = w3Var;
        a1.n.d("default_event_parameters");
        this.f3427a = "default_event_parameters";
        this.f3428b = new Bundle();
    }

    public final Bundle a() {
        if (!this.f3429c) {
            this.f3429c = true;
            String string = this.e.A().getString(this.f3427a, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i6);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            char c6 = 65535;
                            int hashCode = string3.hashCode();
                            if (hashCode != 100) {
                                if (hashCode != 108) {
                                    if (hashCode == 115 && string3.equals("s")) {
                                        c6 = 0;
                                    }
                                } else if (string3.equals("l")) {
                                    c6 = 2;
                                }
                            } else if (string3.equals("d")) {
                                c6 = 1;
                            }
                            if (c6 != 0) {
                                if (c6 != 1) {
                                    if (c6 != 2) {
                                        this.e.k().f3767g.a(string3, "Unrecognized persisted bundle type. Type");
                                    } else {
                                        bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                                    }
                                } else {
                                    bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                                }
                            } else {
                                bundle.putString(string2, jSONObject.getString("v"));
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            this.e.k().f3767g.b("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f3430d = bundle;
                } catch (JSONException unused2) {
                    this.e.k().f3767g.b("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f3430d == null) {
                this.f3430d = this.f3428b;
            }
        }
        return this.f3430d;
    }

    public final void b(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        SharedPreferences.Editor edit = this.e.A().edit();
        if (bundle.size() == 0) {
            edit.remove(this.f3427a);
        } else {
            String str = this.f3427a;
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        jSONObject.put("v", String.valueOf(obj));
                        if (obj instanceof String) {
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("t", "l");
                        } else if (obj instanceof Double) {
                            jSONObject.put("t", "d");
                        } else {
                            this.e.k().f3767g.a(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        this.e.k().f3767g.a(e, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            edit.putString(str, jSONArray.toString());
        }
        edit.apply();
        this.f3430d = bundle;
    }
}
