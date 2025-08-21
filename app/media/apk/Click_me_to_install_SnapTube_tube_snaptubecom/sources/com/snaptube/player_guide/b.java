package com.snaptube.player_guide;

import android.content.Context;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import o.cr3;
import o.dd8;
import o.di2;
import o.h08;
import o.rz3;
import o.xh4;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class b {
    public static Map d;
    public static Map e;
    public static final b a = new b();
    public static final Pair[] b = {new Pair(IPlayerGuideConfig.Key.IMAGE_URL.getName(), "image_url_list"), new Pair(IPlayerGuideConfig.Key.VIDEO_URL.getName(), "video_url_list")};
    public static final String[] c = {"ads_pos_to_ads_guide_map", "ads_guide_collection", "ads_guide_resource_map"};
    public static final Map f = new ConcurrentHashMap();
    public static final Map g = new ConcurrentHashMap();

    public final IPlayerGuideConfig.b a(PlayerGuideAdPos playerGuideAdPos, String str, JSONObject jSONObject, String str2, String str3) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(str2, str3);
        return new IPlayerGuideConfig.b(playerGuideAdPos, str, jSONObject, new JSONObject(), jSONObject2);
    }

    public final PlayerGuideAdPos b(String str, String str2) {
        return new PlayerGuideAdPos(str + "_" + str2, EnumSet.of(IPlayerGuide.MediaType.MEDIA_AUDIO, IPlayerGuide.MediaType.MEDIA_VIDEO));
    }

    public final JSONObject c() {
        JSONObject jSONObject;
        Map map = d;
        if (map == null || (jSONObject = (JSONObject) map.get("ads_pos_to_ads_guide_map")) == null) {
            Map map2 = e;
            if (map2 != null) {
                return (JSONObject) map2.get("ads_pos_to_ads_guide_map");
            }
            return null;
        }
        return jSONObject;
    }

    public final String d(String str, Map map) {
        String str2;
        JSONObject jSONObject = (JSONObject) map.get("ads_pos_to_ads_guide_map");
        String str3 = null;
        if (jSONObject != null) {
            str2 = jSONObject.optString(str);
        } else {
            str2 = null;
        }
        if (h08.b(str2)) {
            String adPosToParent = AdsPos.adPosToParent(str);
            JSONObject jSONObject2 = (JSONObject) map.get("ads_pos_to_ads_guide_map");
            if (jSONObject2 != null) {
                str3 = jSONObject2.optString(adPosToParent);
            }
            return str3;
        }
        return str2;
    }

    public final List e(String str, JSONObject jSONObject) {
        JSONArray optJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray(str)) != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                String optString = optJSONArray.optString(i);
                cr3.e(optString, "guideAdPosName");
                if (optString.length() > 0) {
                    arrayList.add(optString);
                }
            }
        }
        return arrayList;
    }

    public final List f(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, AdFbPostKey.AD_POS);
        if (d == null) {
            Map<String, ?> all = context.getSharedPreferences("pref.player_guide", 0).getAll();
            cr3.d(all, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
            m(all);
        }
        Map map = f;
        Map map2 = d;
        cr3.c(map2);
        List g2 = g(str, map, map2);
        if (g2.isEmpty()) {
            l(context);
            Map map3 = g;
            Map map4 = e;
            cr3.c(map4);
            return g(str, map3, map4);
        }
        return g2;
    }

    public final List g(String str, Map map, Map map2) {
        String str2;
        String str3 = "AdsGuideConfig" + str;
        String str4 = "本地配置";
        if (!cr3.a(map2, d)) {
            str2 = "本地配置";
        } else {
            str2 = "在线配置";
        }
        ProductionEnv.d(str3, "从" + str2 + "获取资源开始");
        String d2 = d(str, map2);
        if (d2 == null) {
            List emptyList = Collections.emptyList();
            cr3.e(emptyList, "emptyList()");
            return emptyList;
        }
        List list = (List) map.get(d2);
        if (list == null || list.isEmpty()) {
            list = h(str, d2, map2);
            if (!list.isEmpty()) {
                xh4.a(map, d2, list);
            }
        }
        String str5 = "AdsGuideConfig" + str;
        if (cr3.a(map2, d)) {
            str4 = "在线配置";
        }
        ProductionEnv.d(str5, "从" + str4 + "获取资源结束，资源为 " + list);
        return list;
    }

    public final List h(String str, String str2, Map map) {
        Iterator it2;
        int i;
        String str3;
        String str4;
        String str5;
        JSONArray jSONArray;
        int i2;
        Map map2 = map;
        List e2 = e(str2, (JSONObject) map2.get("ads_guide_collection"));
        if (e2.isEmpty()) {
            List emptyList = Collections.emptyList();
            cr3.e(emptyList, "emptyList()");
            return emptyList;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it3 = e2.iterator();
        while (it3.hasNext()) {
            String str6 = (String) it3.next();
            JSONObject jSONObject = (JSONObject) map2.get(str6);
            if (jSONObject != null) {
                String string = jSONObject.getString(IPlayerGuideConfig.Key.PACKAGE_NAME.getName());
                PlayerGuideAdPos b2 = a.b(str, str6);
                Pair[] pairArr = b;
                int length = pairArr.length;
                int i3 = 0;
                while (i3 < length) {
                    Pair pair = pairArr[i3];
                    JSONArray optJSONArray = jSONObject.optJSONArray((String) pair.getSecond());
                    String str7 = "resourcePair.first";
                    String str8 = "packageName";
                    if (optJSONArray != null) {
                        String a2 = rz3.a();
                        int length2 = optJSONArray.length();
                        it2 = it3;
                        int i4 = 0;
                        while (i4 < length2) {
                            String optString = optJSONArray.optString(i4);
                            int i5 = length2;
                            cr3.e(optString, "resourceKey");
                            if (optString.length() > 0) {
                                b bVar = a;
                                jSONArray = optJSONArray;
                                cr3.e(a2, "language");
                                String j = bVar.j(optString, a2, map2);
                                if (!h08.b(j)) {
                                    cr3.e(string, str8);
                                    Object first = pair.getFirst();
                                    cr3.e(first, str7);
                                    cr3.c(j);
                                    str3 = a2;
                                    str4 = str8;
                                    str5 = str7;
                                    i2 = i3;
                                    arrayList.add(bVar.a(b2, string, jSONObject, (String) first, j));
                                    i4++;
                                    str8 = str4;
                                    str7 = str5;
                                    length2 = i5;
                                    optJSONArray = jSONArray;
                                    a2 = str3;
                                    i3 = i2;
                                    map2 = map;
                                } else {
                                    str3 = a2;
                                    str4 = str8;
                                    str5 = str7;
                                }
                            } else {
                                str3 = a2;
                                str4 = str8;
                                str5 = str7;
                                jSONArray = optJSONArray;
                            }
                            i2 = i3;
                            i4++;
                            str8 = str4;
                            str7 = str5;
                            length2 = i5;
                            optJSONArray = jSONArray;
                            a2 = str3;
                            i3 = i2;
                            map2 = map;
                        }
                        i = i3;
                    } else {
                        it2 = it3;
                        i = i3;
                        String optString2 = jSONObject.optString((String) pair.getFirst());
                        if (!h08.b(optString2)) {
                            b bVar2 = a;
                            cr3.e(string, "packageName");
                            Object first2 = pair.getFirst();
                            cr3.e(first2, "resourcePair.first");
                            cr3.e(optString2, "resourceValue");
                            arrayList.add(bVar2.a(b2, string, jSONObject, (String) first2, optString2));
                        }
                    }
                    i3 = i + 1;
                    it3 = it2;
                    map2 = map;
                }
                Iterator it4 = it3;
                if (arrayList.isEmpty()) {
                    arrayList.add(new IPlayerGuideConfig.a(b2, string, jSONObject, new JSONObject()));
                }
                it3 = it4;
            }
            map2 = map;
        }
        return arrayList;
    }

    public final IPlayerGuideConfig.a i(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, AdFbPostKey.AD_POS);
        List f2 = f(context, str);
        if (!f2.isEmpty()) {
            return (IPlayerGuideConfig.a) f2.get((int) (System.currentTimeMillis() % f2.size()));
        }
        return null;
    }

    public final String j(String str, String str2, Map map) {
        JSONObject optJSONObject;
        JSONObject jSONObject = (JSONObject) map.get("ads_guide_resource_map");
        if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject(str)) != null) {
            String optString = optJSONObject.optString(str2);
            cr3.e(optString, "value");
            if (optString.length() > 0) {
                return optString;
            }
            return optJSONObject.optString(Locale.ENGLISH.getLanguage());
        }
        return null;
    }

    public final Map k(Map map) {
        String[] strArr;
        String str;
        ProductionEnv.d("AdsGuideConfig", "加载在线配置开始");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            for (String str2 : c) {
                Object obj = map.get(str2);
                if (obj instanceof String) {
                    linkedHashMap.put(str2, new JSONObject((String) obj));
                }
            }
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
            JSONObject jSONObject = (JSONObject) linkedHashMap.get("ads_guide_collection");
            if (jSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                cr3.e(keys, "map.keys()");
                while (keys.hasNext()) {
                    JSONArray optJSONArray = jSONObject.optJSONArray(keys.next());
                    if (optJSONArray != null) {
                        cr3.e(optJSONArray, "optJSONArray(key)");
                        int length = optJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String optString = optJSONArray.optString(i);
                            cr3.e(optString, "guideAdPosName");
                            if (optString.length() > 0) {
                                linkedHashSet.add(optString);
                            }
                        }
                    }
                }
            }
            for (String str3 : linkedHashSet) {
                Object obj2 = map.get(str3);
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                if (str != null) {
                    try {
                        xh4.a(linkedHashMap, str3, new JSONObject(str));
                    } catch (JSONException unused) {
                    }
                }
            }
            ProductionEnv.d("AdsGuideConfig", "加载在线配置结束，配置：" + linkedHashMap);
            return linkedHashMap;
        } catch (Throwable unused2) {
            linkedHashMap.clear();
            return linkedHashMap;
        }
    }

    public final void l(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String N = di2.N(context, "ads_guide.json");
        if (N != null) {
            try {
                JSONArray optJSONArray = new JSONObject(N).optJSONArray("data");
                if (optJSONArray != null) {
                    cr3.e(optJSONArray, "optJSONArray(\"data\")");
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                        if (optJSONObject != null) {
                            cr3.e(optJSONObject, "optJSONObject(i)");
                            String optString = optJSONObject.optString("name");
                            JSONObject optJSONObject2 = optJSONObject.optJSONObject("value");
                            cr3.e(optString, "name");
                            if (optString.length() > 0 && optJSONObject2 != null) {
                                xh4.a(linkedHashMap, optString, optJSONObject2);
                            }
                        }
                    }
                    dd8 dd8Var = dd8.a;
                }
            } catch (JSONException unused) {
                ProductionEnv.d("AdsGuideConfig", "parse local config failed!");
                dd8 dd8Var2 = dd8.a;
            }
        }
        e = linkedHashMap;
        g.clear();
    }

    public final void m(Map map) {
        cr3.f(map, "configMap");
        d = k(map);
        f.clear();
    }
}
