package com.snaptube.extractor.pluginlib;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o.cm8;
import o.ed2;
import o.jh3;
import o.kb9;
import o.xe7;
import o.yn3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class VideoAudioMuxImpl implements jh3 {
    private List<cm8> videoAudioMuxAdapterList;

    public VideoAudioMuxImpl() {
        ArrayList arrayList = new ArrayList();
        this.videoAudioMuxAdapterList = arrayList;
        arrayList.add(new kb9());
        this.videoAudioMuxAdapterList.add(new ed2());
        this.videoAudioMuxAdapterList.add(new yn3());
        this.videoAudioMuxAdapterList.add(new xe7());
    }

    private static List<Format> toList(String str) throws Throwable {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray(str);
        for (int i = 0; i < jSONArray.length(); i++) {
            Format fromJson = Format.fromJson(jSONArray.getJSONObject(i));
            if (fromJson != null) {
                arrayList.add(fromJson);
            }
        }
        return arrayList;
    }

    public String getMuxAudioFormat(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            try {
                Format fromJson = Format.fromJson(new JSONObject(str));
                List<Format> list = toList(str2);
                Iterator<cm8> it2 = this.videoAudioMuxAdapterList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    cm8 next = it2.next();
                    if (next.a(fromJson)) {
                        Format muxAudioFormat = next.getMuxAudioFormat(fromJson, list);
                        if (muxAudioFormat != null) {
                            return muxAudioFormat.toJson().toString();
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    public Boolean isFormatNeedMux(String str) {
        if (TextUtils.isEmpty(str)) {
            return Boolean.FALSE;
        }
        try {
            Format fromJson = Format.fromJson(new JSONObject(str));
            for (cm8 cm8Var : this.videoAudioMuxAdapterList) {
                if (cm8Var.a(fromJson)) {
                    return Boolean.valueOf(cm8Var.isFormatNeedMux(fromJson));
                }
            }
            return Boolean.FALSE;
        } catch (JSONException e) {
            e.printStackTrace();
            return Boolean.FALSE;
        }
    }
}
