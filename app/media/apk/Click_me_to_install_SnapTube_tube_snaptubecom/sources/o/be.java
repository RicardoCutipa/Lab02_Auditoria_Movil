package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class be {
    public static final Map a = Collections.synchronizedMap(new HashMap());

    /* loaded from: classes3.dex */
    public static class a {
        public List a;
        public boolean b;
        public int c;

        public a(List list, boolean z, int i) {
            this.a = list;
            this.b = z;
            this.c = i;
        }
    }

    public static synchronized PlayerGuideAdPos a(Context context, String str) {
        synchronized (be.class) {
            try {
                IPlayerGuide b = b(context);
                d(b.c(), str);
                a aVar = (a) a.get(str);
                PlayerGuideAdPos playerGuideAdPos = null;
                if (aVar == null) {
                    return null;
                }
                SharedPreferences j = com.snaptube.player_guide.h.j();
                String string = j.getString(c(str), null);
                Iterator it2 = aVar.a.iterator();
                boolean z = false;
                PlayerGuideAdPos playerGuideAdPos2 = null;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    PlayerGuideAdPos playerGuideAdPos3 = (PlayerGuideAdPos) it2.next();
                    boolean v = b.v(playerGuideAdPos3);
                    if (v && playerGuideAdPos2 == null) {
                        if (!aVar.b) {
                            playerGuideAdPos2 = playerGuideAdPos3;
                            break;
                        }
                        playerGuideAdPos2 = playerGuideAdPos3;
                    }
                    if (TextUtils.equals(playerGuideAdPos3.getName(), string)) {
                        z = true;
                    } else if (z && v) {
                        playerGuideAdPos = playerGuideAdPos3;
                        break;
                    }
                }
                if (playerGuideAdPos == null) {
                    playerGuideAdPos = playerGuideAdPos2;
                }
                if (playerGuideAdPos != null) {
                    j.edit().putString(c(str), playerGuideAdPos.getName()).apply();
                }
                return playerGuideAdPos;
            } finally {
            }
        }
    }

    public static IPlayerGuide b(Context context) {
        return ((j10) fb1.a(context.getApplicationContext())).M0();
    }

    public static String c(String str) {
        return "key_ads_guide_" + str;
    }

    public static synchronized void d(IPlayerGuideConfig iPlayerGuideConfig, String str) {
        ArrayList arrayList;
        JSONObject jSONObject;
        synchronized (be.class) {
            try {
                arrayList = new ArrayList();
                jSONObject = iPlayerGuideConfig.g(new PlayerGuideAdPos(str, str)).c;
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (jSONObject == null) {
                return;
            }
            a aVar = (a) a.get(str);
            int hashCode = jSONObject.hashCode();
            if (aVar != null && aVar.c == hashCode) {
                return;
            }
            String name = IPlayerGuideConfig.Key.SUB_ADPOS.getName();
            boolean z = false;
            if (jSONObject.has(name)) {
                boolean optBoolean = jSONObject.optBoolean(IPlayerGuideConfig.Key.SUB_ADPOS_ENABLED_SEQUENCE.getName(), false);
                JSONArray jSONArray = jSONObject.getJSONArray(name);
                ArrayList<yh7> arrayList2 = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    String string = jSONObject2.getString(IPlayerGuideConfig.Key.SUB_ADPOS_NAME.getName());
                    PlayerGuideAdPos playerGuideAdPos = new PlayerGuideAdPos(string, str);
                    iPlayerGuideConfig.d(new PlayerGuideAdPos(string, string), jSONObject2);
                    yh7 yh7Var = new yh7();
                    yh7Var.a = jSONObject2.getInt(IPlayerGuideConfig.Key.SUB_ADPOS_PRIORITY.getName());
                    yh7Var.b = playerGuideAdPos;
                    arrayList2.add(yh7Var);
                }
                Collections.sort(arrayList2);
                for (yh7 yh7Var2 : arrayList2) {
                    arrayList.add(yh7Var2.b);
                }
                z = optBoolean;
            }
            a.put(str, new a(arrayList, z, hashCode));
        }
    }
}
