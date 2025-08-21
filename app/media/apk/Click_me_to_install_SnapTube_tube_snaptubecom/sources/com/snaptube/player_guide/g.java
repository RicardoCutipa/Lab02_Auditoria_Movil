package com.snaptube.player_guide;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.ThreadPool;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import o.ha7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class g implements IPlayerGuideConfig {
    public volatile Map a;
    public final Context g;
    public final SharedPreferences h;
    public volatile Map b = new HashMap();
    public final Map c = new HashMap();
    public final Map d = new ConcurrentHashMap();
    public final Map e = new HashMap();
    public final Set f = new ConcurrentSkipListSet();
    public final String i = "PlayerGuideConfig";
    public final SharedPreferences.OnSharedPreferenceChangeListener j = new a();

    /* loaded from: classes3.dex */
    public class a implements SharedPreferences.OnSharedPreferenceChangeListener {
        public a() {
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if ("content_update_time".equals(str)) {
                g gVar = g.this;
                gVar.w(gVar.g);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.o(this.a);
            g.this.x(this.a);
        }
    }

    public g(Context context) {
        this.g = context.getApplicationContext();
        this.h = context.getSharedPreferences("pref.player_guide", 0);
        e();
    }

    @Override // com.snaptube.player_guide.IPlayerGuideConfig
    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            for (String str2 : this.b.keySet()) {
                JSONObject jSONObject = (JSONObject) this.b.get(str2);
                if (jSONObject != null && jSONObject.has(CampaignEx.JSON_KEY_PACKAGE_NAME) && TextUtils.equals(jSONObject.getString(CampaignEx.JSON_KEY_PACKAGE_NAME), str)) {
                    return str2;
                }
            }
        } catch (JSONException e) {
            ProductionEnv.throwExceptForDebugging("Failed to getAppIdentifyByPackageName packageName: " + str, e);
        }
        return null;
    }

    @Override // com.snaptube.player_guide.IPlayerGuideConfig
    public String b(String str) {
        try {
            String string = this.h.getString(str, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has(CampaignEx.JSON_KEY_PACKAGE_NAME)) {
                    return jSONObject.getString(CampaignEx.JSON_KEY_PACKAGE_NAME);
                }
            }
        } catch (JSONException e) {
            ProductionEnv.throwExceptForDebugging("Failed getPackageByAppIdentify appIdentify: " + str, e);
        }
        return null;
    }

    @Override // com.snaptube.player_guide.IPlayerGuideConfig
    public void c(PlayerGuideAdPos playerGuideAdPos, IPlayerGuideConfig.a aVar) {
        this.d.put(playerGuideAdPos, aVar);
    }

    @Override // com.snaptube.player_guide.IPlayerGuideConfig
    public void d(PlayerGuideAdPos playerGuideAdPos, JSONObject jSONObject) {
        if (this.a == null) {
            this.a = new HashMap();
        }
        this.a.put(playerGuideAdPos.getName(), jSONObject);
    }

    @Override // com.snaptube.player_guide.IPlayerGuideConfig
    public void e() {
        u();
    }

    @Override // com.snaptube.player_guide.IPlayerGuideConfig
    public String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            for (String str2 : this.b.keySet()) {
                JSONObject jSONObject = (JSONObject) this.b.get(str2);
                if (jSONObject != null && jSONObject.has(CampaignEx.JSON_KEY_PACKAGE_NAME) && jSONObject.has("gp_referrer") && TextUtils.equals(jSONObject.getString(CampaignEx.JSON_KEY_PACKAGE_NAME), str)) {
                    return jSONObject.getString("gp_referrer");
                }
            }
        } catch (JSONException e) {
            ProductionEnv.throwExceptForDebugging("Failed to getGPReferrerByPackageName packageName: " + str, e);
        }
        return null;
    }

    @Override // com.snaptube.player_guide.IPlayerGuideConfig
    public IPlayerGuideConfig.a g(PlayerGuideAdPos playerGuideAdPos) {
        String str;
        JSONObject r;
        IPlayerGuideConfig.a aVar;
        JSONObject s = s(playerGuideAdPos);
        if (s == null) {
            str = p(playerGuideAdPos);
            r = r(playerGuideAdPos, str);
        } else {
            try {
                str = s.getString(IPlayerGuideConfig.Key.APP_IDENTITY.getName());
            } catch (JSONException unused) {
                ProductionEnv.errorLog("PlayerGuideConfig", "Failed to getAdPosConfig onlineConfig: " + playerGuideAdPos.getName());
                str = null;
            }
            r = r(playerGuideAdPos, str);
        }
        if (playerGuideAdPos != null && s == null && r == null && (aVar = (IPlayerGuideConfig.a) this.d.get(playerGuideAdPos)) != null) {
            return aVar;
        }
        return new IPlayerGuideConfig.a(playerGuideAdPos, str, s, r);
    }

    @Override // com.snaptube.player_guide.IPlayerGuideConfig
    public int h(String str) {
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        try {
            for (String str2 : this.b.keySet()) {
                JSONObject jSONObject = (JSONObject) this.b.get(str2);
                if (jSONObject != null && jSONObject.has(CampaignEx.JSON_KEY_PACKAGE_NAME) && jSONObject.has("successful_install_count") && TextUtils.equals(jSONObject.getString(CampaignEx.JSON_KEY_PACKAGE_NAME), str)) {
                    return jSONObject.getInt("successful_install_count");
                }
            }
        } catch (JSONException e) {
            ProductionEnv.throwExceptForDebugging("Failed to getSuccessfulInstallCount packageName: " + str, e);
        }
        return 1;
    }

    @Override // com.snaptube.player_guide.IPlayerGuideConfig
    public JSONObject i(String str) {
        if (TextUtils.isEmpty(str) || this.a == null) {
            return null;
        }
        return (JSONObject) this.a.get(str);
    }

    public final String n(PlayerGuideAdPos playerGuideAdPos, String str) {
        String name;
        StringBuilder sb = new StringBuilder();
        if (playerGuideAdPos == null) {
            name = "";
        } else {
            name = playerGuideAdPos.getName();
        }
        sb.append(name);
        sb.append("_");
        sb.append(str);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004d A[EDGE_INSN: B:33:0x004d->B:16:0x004d ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0023 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:3:0x0001, B:4:0x001c, B:6:0x0023, B:8:0x0037, B:11:0x003d, B:16:0x004d, B:23:0x008d, B:19:0x006d), top: B:29:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void o(android.content.Context r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.HashMap r7 = new java.util.HashMap     // Catch: java.lang.Throwable -> L3b
            java.util.List r0 = com.snaptube.player_guide.PlayerGuideAdPos.values()     // Catch: java.lang.Throwable -> L3b
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L3b
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L3b
            android.content.SharedPreferences r0 = r6.h     // Catch: java.lang.Throwable -> L3b
            java.util.Map r0 = r0.getAll()     // Catch: java.lang.Throwable -> L3b
            java.util.Set r1 = r0.entrySet()     // Catch: java.lang.Throwable -> L3b
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L3b
        L1c:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L3b
            r3 = 0
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L3b
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r4 = r2.getValue()     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r2 = r2.getKey()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L3b
            boolean r5 = r4 instanceof java.lang.String     // Catch: java.lang.Throwable -> L3b
            if (r5 == 0) goto L3d
            r3 = r4
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L3b
            goto L3d
        L3b:
            r7 = move-exception
            goto L96
        L3d:
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L44
            goto L1c
        L44:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L1c
            r7.put(r2, r4)     // Catch: java.lang.Throwable -> L1c
            goto L1c
        L4d:
            com.snaptube.player_guide.b r1 = com.snaptube.player_guide.b.a     // Catch: java.lang.Throwable -> L3b
            r1.m(r0)     // Catch: java.lang.Throwable -> L3b
            r6.t(r7)     // Catch: java.lang.Throwable -> L3b
            r6.a = r7     // Catch: java.lang.Throwable -> L3b
            java.lang.String r7 = "larkplayer"
            java.lang.String[] r7 = new java.lang.String[]{r7}     // Catch: java.lang.Throwable -> L3b
            r0 = 0
            r7 = r7[r0]     // Catch: java.lang.Throwable -> L3b
            android.content.SharedPreferences r0 = r6.h     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = r0.getString(r7, r3)     // Catch: java.lang.Throwable -> L3b
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L6d
            goto L8d
        L6d:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L78
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L78
            java.util.Map r2 = r6.b     // Catch: java.lang.Throwable -> L78
            r2.put(r7, r1)     // Catch: java.lang.Throwable -> L78
            goto L8d
        L78:
            r7 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3b
            r1.<init>()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = "Failed to load online config configJsonStr: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L3b
            r1.append(r0)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L3b
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r0, r7)     // Catch: java.lang.Throwable -> L3b
        L8d:
            com.snaptube.player_guide.IPlayerGuide r7 = o.m03.b0()     // Catch: java.lang.Throwable -> L3b
            r7.m()     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r6)
            return
        L96:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L3b
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.player_guide.g.o(android.content.Context):void");
    }

    public final String p(PlayerGuideAdPos playerGuideAdPos) {
        return (String) this.e.get(playerGuideAdPos);
    }

    public final PlayerGuideAdPos q(PlayerGuideAdPos playerGuideAdPos) {
        if (playerGuideAdPos == null) {
            return null;
        }
        TextUtils.isEmpty(playerGuideAdPos.getName());
        return null;
    }

    public final JSONObject r(PlayerGuideAdPos playerGuideAdPos, String str) {
        Map map = (Map) this.c.get(playerGuideAdPos);
        if (map == null) {
            map = (Map) this.c.get(q(playerGuideAdPos));
        }
        if (map == null) {
            return null;
        }
        return (JSONObject) map.get(str);
    }

    public JSONObject s(PlayerGuideAdPos playerGuideAdPos) {
        if (playerGuideAdPos == null || this.a == null) {
            return null;
        }
        return (JSONObject) this.a.get(playerGuideAdPos.getName());
    }

    public final void t(Map map) {
        String string = this.h.getString(PlayerGuideAdPos.ADPOS_MULTI_SILENCE_DOWNLOAD, null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            String name = IPlayerGuideConfig.Key.SUB_ADPOS.getName();
            if (jSONObject.has(name)) {
                JSONArray jSONArray = jSONObject.getJSONArray(name);
                ha7 c = ha7.c();
                c.e();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2.getBoolean(IPlayerGuideConfig.Key.ENABLED.getName())) {
                        String string2 = jSONObject2.getString(IPlayerGuideConfig.Key.SUB_ADPOS_NAME.getName());
                        PlayerGuideAdPos playerGuideAdPos = new PlayerGuideAdPos(string2, EnumSet.of(IPlayerGuide.MediaType.MEDIA_AUDIO, IPlayerGuide.MediaType.MEDIA_VIDEO));
                        map.put(string2, jSONObject2);
                        c.b(playerGuideAdPos);
                    }
                }
            }
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("Failed to handle silence download config : " + string, th);
        }
    }

    public void u() {
        c.b(this.g, this.c, this.e);
        this.g.getSharedPreferences("pref.player_guide", 0).registerOnSharedPreferenceChangeListener(this.j);
        Set<String> stringSet = this.h.getStringSet("KEY_USER_NOT_INTERESTED_GUIDE", null);
        if (stringSet != null) {
            this.f.addAll(stringSet);
        }
        w(this.g);
    }

    public boolean v(PlayerGuideAdPos playerGuideAdPos, String str) {
        return this.f.contains(n(playerGuideAdPos, str));
    }

    public final void w(Context context) {
        ThreadPool.b(new b(context), ThreadPool.Priority.LOW);
    }

    public final void x(Context context) {
        try {
            y(context);
        } catch (Throwable unused) {
        }
    }

    public final void y(Context context) {
    }
}
