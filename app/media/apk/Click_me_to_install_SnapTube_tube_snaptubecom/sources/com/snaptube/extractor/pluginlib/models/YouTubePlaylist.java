package com.snaptube.extractor.pluginlib.models;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class YouTubePlaylist {
    public List a;
    public String b;
    public String c;
    public String d;

    public static YouTubePlaylist b(JSONObject jSONObject) {
        YouTubePlaylist youTubePlaylist = new YouTubePlaylist();
        youTubePlaylist.i(jSONObject.optString("title"));
        youTubePlaylist.j(jSONObject.optString("url"));
        youTubePlaylist.h(jSONObject.optString(IntentUtil.POS));
        JSONArray optJSONArray = jSONObject.optJSONArray("playlistItems");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(PlaylistItem.b(optJSONArray.getJSONObject(i)));
            }
            youTubePlaylist.g(arrayList);
        }
        return youTubePlaylist;
    }

    /* renamed from: a */
    public YouTubePlaylist clone() {
        YouTubePlaylist youTubePlaylist = (YouTubePlaylist) super.clone();
        if (this.a != null) {
            ArrayList arrayList = new ArrayList();
            for (PlaylistItem playlistItem : this.a) {
                arrayList.add(playlistItem.clone());
            }
            youTubePlaylist.g(arrayList);
        }
        return youTubePlaylist;
    }

    public List c() {
        return this.a;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.b;
    }

    public String f() {
        return this.c;
    }

    public void g(List list) {
        this.a = list;
    }

    public void h(String str) {
        this.d = str;
    }

    public void i(String str) {
        this.b = str;
    }

    public void j(String str) {
        this.c = str;
    }
}
