package o;

import android.content.SharedPreferences;
import androidx.core.app.NotificationCompat;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import java.io.IOException;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class n03 {
    public static final n03 a = new n03();
    public static final String b;
    public static volatile long c;

    /* loaded from: classes4.dex */
    public static final class a implements kg0 {
        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
            cr3.f(iOException, "e");
            n03.d(iOException);
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            String str;
            cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
            cr3.f(gk6Var, "response");
            try {
                if (gk6Var.f() == 200) {
                    SharedPreferences.Editor edit = Config.c0().edit();
                    hk6 a = gk6Var.a();
                    if (a != null) {
                        str = a.string();
                    } else {
                        str = null;
                    }
                    edit.putString("key.guide_gp_link_extras", str).apply();
                }
            } catch (Exception e) {
                n03.d(e);
            }
        }
    }

    static {
        String y = e08.y(vu0.f("com.google.android.googlequicksearchbox", "com.google.android.youtube", "com.android.chrome", "com.whatsapp", "com.facebook.katana", "com.instagram.android", "com.twitter.android", "com.zhiliaoapp.musically", "com.spotify.music", "com.facebook.orca"), RequestTimeModel.DELIMITER);
        cr3.e(y, "join(arrayListOf(\n    \"c…cebook.orca\"), DELIMITER)");
        b = y;
    }

    public static final void b() {
        q73.a(PhoenixApplication.B().E().y().d(null).c(), Config.Y(), new a());
    }

    public static final String c(String str) {
        cr3.f(str, "pn");
        String string = Config.c0().getString("key.guide_gp_link_extras", null);
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject(string).getJSONObject(str);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis > jSONObject.getLong("startTimeMillis") && currentTimeMillis < jSONObject.getLong("endTimeMillis")) {
                    return v00.c(jSONObject.getString("linkExtra"), 0);
                }
            } catch (Exception e) {
                d(e);
            }
        }
        return null;
    }

    public static final synchronized void e() {
        synchronized (n03.class) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - c < Config.X()) {
                return;
            }
            c = currentTimeMillis;
            try {
                b();
            } catch (Exception e) {
                d(e);
            }
        }
    }

    public static final void d(Exception exc) {
    }
}
