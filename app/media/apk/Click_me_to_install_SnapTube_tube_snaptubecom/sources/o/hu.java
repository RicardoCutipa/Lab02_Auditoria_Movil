package o;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class hu {
    public static final Pattern a = Pattern.compile("ytInitialData\\s=\\s*(\\{.+?\\})\\s*;");
    public static final Pattern b = Pattern.compile("yt\\.setConfig\\((\\{[\\s\\S]+?\\})\\)");
    public static final Pattern c = Pattern.compile("ytInitialData ?= ?'(\\\\x7b\\\\x22responseContext\\\\x22:.*?\\\\x7d)'");
    public static String[] d = {"الفنّان", "Interpret", "Artista", "هنرمند", "Artiste", "कलाकार", "Artis", "Artist", "Исполнитель", "கலைஞர்", "ศิลปิน", "Sanatçı", "Nghệ sĩ", "歌手"};

    public static String a(JSONArray jSONArray) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                if (jSONArray.getJSONObject(i).has("metadataRowRenderer")) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i).getJSONObject("metadataRowRenderer");
                    if (Arrays.asList(d).contains(jSONObject.getJSONObject("title").optString("simpleText"))) {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("contents");
                        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                            if (!jSONObject2.optString("simpleText").isEmpty()) {
                                sb.append(jSONObject2.optString("simpleText"));
                                sb.append(" ");
                            } else {
                                JSONArray jSONArray3 = jSONObject2.getJSONArray("runs");
                                for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                                    if (jSONArray3.getJSONObject(i3).has("text")) {
                                        sb.append(jSONArray3.getJSONObject(i3).optString("text"));
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return sb.toString();
    }

    public static String b(String str, boolean z) {
        if (z) {
            return i(str);
        }
        String j = j(str);
        if (TextUtils.isEmpty(j)) {
            return h(str);
        }
        return j;
    }

    public static String c(JSONObject jSONObject) {
        String g;
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("rows");
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    g = g(jSONArray.getJSONObject(i).getJSONObject("metadataRowRenderer"));
                } catch (JSONException unused) {
                }
                if (!TextUtils.isEmpty(g)) {
                    return g;
                }
            }
        } catch (JSONException unused2) {
        }
        return "";
    }

    public static JSONObject d(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                try {
                    return jSONArray.getJSONObject(i).getJSONObject("engagementPanelSectionListRenderer");
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
            }
        }
        return null;
    }

    public static JSONObject e(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONObject("content").getJSONObject("structuredDescriptionContentRenderer").getJSONArray("items");
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    return jSONArray.getJSONObject(i).getJSONObject("metadataRowContainerRenderer");
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException unused2) {
        }
        return null;
    }

    public static JSONArray f(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                try {
                    return jSONArray.getJSONObject(i).getJSONObject("videoSecondaryInfoRenderer").getJSONObject("metadataRowContainer").getJSONObject("metadataRowContainerRenderer").getJSONArray("rows");
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
        r1 = java.lang.Boolean.TRUE;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String g(org.json.JSONObject r9) {
        /*
            java.lang.String r0 = "runs"
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "title"
            org.json.JSONObject r3 = r9.getJSONObject(r3)     // Catch: org.json.JSONException -> L7a
            org.json.JSONArray r3 = r3.getJSONArray(r0)     // Catch: org.json.JSONException -> L7a
            r4 = 0
            r5 = 0
        L15:
            int r6 = r3.length()     // Catch: org.json.JSONException -> L7a
            java.lang.String r7 = "text"
            if (r5 >= r6) goto L37
            org.json.JSONObject r6 = r3.getJSONObject(r5)     // Catch: org.json.JSONException -> L7a
            java.lang.String[] r8 = o.hu.d     // Catch: org.json.JSONException -> L7a
            java.util.List r8 = java.util.Arrays.asList(r8)     // Catch: org.json.JSONException -> L7a
            java.lang.String r6 = r6.optString(r7)     // Catch: org.json.JSONException -> L7a
            boolean r6 = r8.contains(r6)     // Catch: org.json.JSONException -> L7a
            if (r6 == 0) goto L34
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: org.json.JSONException -> L7a
            goto L37
        L34:
            int r5 = r5 + 1
            goto L15
        L37:
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L75
            java.lang.String r1 = "contents"
            org.json.JSONArray r9 = r9.getJSONArray(r1)     // Catch: org.json.JSONException -> L44
            goto L49
        L44:
            r9 = move-exception
            r9.printStackTrace()
            r9 = 0
        L49:
            r1 = 0
        L4a:
            int r3 = r9.length()
            if (r1 >= r3) goto L75
            org.json.JSONObject r3 = r9.getJSONObject(r1)     // Catch: org.json.JSONException -> L72
            org.json.JSONArray r3 = r3.getJSONArray(r0)     // Catch: org.json.JSONException -> L72
            r5 = 0
        L59:
            int r6 = r3.length()     // Catch: org.json.JSONException -> L72
            if (r5 >= r6) goto L72
            org.json.JSONObject r6 = r3.getJSONObject(r5)     // Catch: org.json.JSONException -> L72
            java.lang.String r6 = r6.optString(r7)     // Catch: org.json.JSONException -> L72
            r2.append(r6)     // Catch: org.json.JSONException -> L72
            java.lang.String r6 = " "
            r2.append(r6)     // Catch: org.json.JSONException -> L72
            int r5 = r5 + 1
            goto L59
        L72:
            int r1 = r1 + 1
            goto L4a
        L75:
            java.lang.String r9 = r2.toString()
            return r9
        L7a:
            java.lang.String r9 = ""
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: o.hu.g(org.json.JSONObject):java.lang.String");
    }

    public static String h(String str) {
        Matcher matcher = b.matcher(str);
        if (matcher.find()) {
            try {
                JSONArray jSONArray = new JSONObject(new JSONObject(matcher.group(1)).getJSONObject("RELATED_PLAYER_ARGS").getString("watch_next_response")).getJSONObject("contents").getJSONObject("twoColumnWatchNextResults").getJSONObject("results").getJSONObject("results").getJSONArray("contents").getJSONObject(1).getJSONObject("itemSectionRenderer").getJSONArray("contents").getJSONObject(0).getJSONObject("videoDescriptionRenderer").getJSONObject("metadataRowContainer").getJSONObject("metadataRowContainerRenderer").getJSONArray("rows");
                JSONObject jSONObject = jSONArray.getJSONObject(jSONArray.length() - 2).getJSONObject("metadataRowRenderer").getJSONArray("contents").getJSONObject(0);
                String optString = jSONObject.optString("simpleText");
                if (TextUtils.isEmpty(optString)) {
                    return jSONObject.optJSONArray("runs").getJSONObject(0).getString("text");
                }
                return optString;
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
        return "";
    }

    public static String i(String str) {
        JSONObject e;
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return "";
        }
        String group = matcher.group(1);
        if (!TextUtils.isEmpty(group)) {
            group = group.replaceAll("\\\\x7b", "{").replaceAll("\\\\x22", "\"").replaceAll("\\\\x5b", "[").replaceAll("\\\\x7d", "}").replaceAll("\\\\x5d", "]").replaceAll("\\\\x27", "'").replaceAll("\\\\x3d", "=");
        }
        try {
            JSONObject d2 = d(new JSONObject(group).getJSONArray("engagementPanels"));
            if (d2 == null || (e = e(d2)) == null) {
                return "";
            }
            return c(e);
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String j(String str) {
        Matcher matcher = a.matcher(str);
        if (!matcher.find()) {
            return "";
        }
        try {
            JSONArray f = f(new JSONObject(matcher.group(1)).getJSONObject("contents").getJSONObject("twoColumnWatchNextResults").getJSONObject("results").getJSONObject("results").getJSONArray("contents"));
            if (f != null) {
                return a(f);
            }
        } catch (JSONException unused) {
        }
        return "";
    }
}
