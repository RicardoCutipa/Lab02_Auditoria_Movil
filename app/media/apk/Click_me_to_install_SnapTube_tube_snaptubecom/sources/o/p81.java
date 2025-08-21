package o;

import android.text.TextUtils;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.app.PhoenixApplication;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class p81 {
    public static l81 a(IPlayerGuideConfig.a aVar, PlayerGuideAdPos playerGuideAdPos) {
        if (aVar == null) {
            return null;
        }
        String f = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.PACKAGE_NAME.getName());
        if (TextUtils.isEmpty(f)) {
            return null;
        }
        l81 b = b(aVar.c, f, playerGuideAdPos);
        if (b == null) {
            b = b(aVar.d, f, playerGuideAdPos);
        }
        if (b != null) {
            b.j(com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.DEEPLINK.getName()));
        }
        if (b instanceof n81) {
            n81 n81Var = (n81) b;
            n81Var.u(com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.APP_ICON_URL.getName()));
            n81Var.v(com.snaptube.player_guide.h.e(aVar, IPlayerGuideConfig.Key.APP_VERSION_CODE.getName()));
        }
        return b;
    }

    public static l81 b(JSONObject jSONObject, String str, PlayerGuideAdPos playerGuideAdPos) {
        l81 n81Var;
        if (jSONObject == null) {
            return null;
        }
        String f = f(jSONObject, IPlayerGuideConfig.Key.DOWNLOAD_URL.getName());
        String f2 = f(jSONObject, IPlayerGuideConfig.Key.APP_NAME.getName());
        String f3 = f(jSONObject, IPlayerGuideConfig.Key.INSTALLER.getName());
        boolean e = e(jSONObject, IPlayerGuideConfig.Key.SILENCE_TASK.getName());
        String f4 = f(jSONObject, IPlayerGuideConfig.Key.GP_REFERRER.getName());
        if (e(jSONObject, IPlayerGuideConfig.Key.CHECK_DOWNLOADED_APK.getName())) {
            m81 m81Var = new m81(str, f2, f, f3, playerGuideAdPos);
            if (m81Var.g()) {
                return m81Var;
            }
        }
        if (e) {
            n81Var = new r81(str, f2, f, f3, playerGuideAdPos, f4);
        } else {
            n81Var = new n81(str, f2, f, f3, playerGuideAdPos);
        }
        if (n81Var.g()) {
            return n81Var;
        }
        q81 q81Var = new q81(str, f4, playerGuideAdPos);
        if (q81Var.g()) {
            return q81Var;
        }
        s81 s81Var = new s81(str, f(jSONObject, IPlayerGuideConfig.Key.WEB_URL.getName()), playerGuideAdPos, e(jSONObject, IPlayerGuideConfig.Key.WEB_URL_OPEN_INSIDE.getName()));
        if (!s81Var.g()) {
            return null;
        }
        return s81Var;
    }

    public static l81 c(String str, String str2) {
        q81 q81Var = new q81(str, str2);
        if (!q81Var.g()) {
            return null;
        }
        return q81Var;
    }

    public static r81 d(IPlayerGuideConfig.a aVar, PlayerGuideAdPos playerGuideAdPos) {
        if (aVar == null) {
            return null;
        }
        String f = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.PACKAGE_NAME.getName());
        if (TextUtils.isEmpty(f)) {
            return null;
        }
        JSONObject jSONObject = aVar.c;
        if (jSONObject == null) {
            jSONObject = aVar.d;
        }
        if (!e(jSONObject, IPlayerGuideConfig.Key.ENABLED.getName())) {
            return null;
        }
        String f2 = f(jSONObject, IPlayerGuideConfig.Key.DOWNLOAD_URL.getName());
        String f3 = f(jSONObject, IPlayerGuideConfig.Key.APP_NAME.getName());
        String f4 = f(jSONObject, IPlayerGuideConfig.Key.INSTALLER.getName());
        if (f2 == null || f3 == null || f4 == null || ho3.k(PhoenixApplication.y(), f)) {
            return null;
        }
        String f5 = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.APP_ICON_URL.getName());
        Long e = com.snaptube.player_guide.h.e(aVar, IPlayerGuideConfig.Key.APP_VERSION_CODE.getName());
        r81 r81Var = new r81(f, f3, f2, f4, playerGuideAdPos);
        r81Var.u(f5);
        r81Var.v(e);
        return r81Var;
    }

    public static boolean e(JSONObject jSONObject, String str) {
        try {
            return jSONObject.getBoolean(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String f(JSONObject jSONObject, String str) {
        try {
            return jSONObject.getString(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
