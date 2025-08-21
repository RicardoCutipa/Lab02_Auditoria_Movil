package com.snaptube.extractor.pluginlib.models;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class PlaylistItem implements Cloneable {
    public String a;
    public String b;
    public long c;
    public String d;

    public static PlaylistItem b(JSONObject jSONObject) {
        PlaylistItem playlistItem = new PlaylistItem();
        playlistItem.l(jSONObject.optString("title"));
        playlistItem.k(jSONObject.optString("thumbnailUrl"));
        playlistItem.i(jSONObject.optInt("durationInSecond"));
        playlistItem.j(jSONObject.optString("source"));
        return playlistItem;
    }

    /* renamed from: a */
    public PlaylistItem clone() {
        return (PlaylistItem) super.clone();
    }

    public long c() {
        return this.c;
    }

    public String e() {
        return this.a;
    }

    public String f() {
        return this.d;
    }

    public String g() {
        return this.b;
    }

    public boolean h() {
        if (!TextUtils.isEmpty(this.a) && !TextUtils.isEmpty(this.d) && !TextUtils.isEmpty(this.b) && this.c != 0) {
            return true;
        }
        return false;
    }

    public void i(long j) {
        this.c = j;
    }

    public void j(String str) {
        this.d = str;
    }

    public void k(String str) {
        this.b = str;
    }

    public void l(String str) {
        this.a = str;
    }

    public JSONObject m() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("title", e());
            jSONObject.put("thumbnailUrl", g());
            jSONObject.put("durationInSecond", c());
            jSONObject.put("source", f());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
