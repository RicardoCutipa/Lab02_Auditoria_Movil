package com.google.ads.interactivemedia.v3.internal;

import java.util.HashSet;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class al {
    private JSONObject a;
    private final ak b;

    public al(ak akVar) {
        this.b = akVar;
    }

    public JSONObject a() {
        return this.a;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, double d) {
        this.b.a(new an(this, hashSet, jSONObject, d));
    }

    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public void b() {
        this.b.a(new am(this));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, double d) {
        this.b.a(new ao(this, hashSet, jSONObject, d));
    }
}
