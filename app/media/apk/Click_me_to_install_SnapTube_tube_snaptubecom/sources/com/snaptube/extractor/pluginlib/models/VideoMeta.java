package com.snaptube.extractor.pluginlib.models;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class VideoMeta {
    public final String a;
    public final String b;

    public VideoMeta(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static VideoMeta a(JSONObject jSONObject) {
        try {
            return new VideoMeta(jSONObject.getString("title"), jSONObject.getString("author_name"));
        } catch (JSONException unused) {
            return null;
        }
    }
}
