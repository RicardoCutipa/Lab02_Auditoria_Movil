package o;

import androidx.core.app.NotificationCompat;
import com.snaptube.premium.log.ReportPropertyBuilder;
import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class qa4 extends s40 {
    public final j4 d;

    public qa4() {
        j4 j4Var = new j4() { // from class: o.pa4
            @Override // o.j4
            public final void a(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
                qa4.g(str, jSONObject, str2, nb3Var);
            }
        };
        this.d = j4Var;
        d("trackEvent", j4Var);
    }

    public static final void g(String str, JSONObject jSONObject, String str2, nb3 nb3Var) {
        try {
            nf3 e = ReportPropertyBuilder.e();
            e.setEventName(jSONObject.optString(NotificationCompat.CATEGORY_EVENT));
            String optString = jSONObject.optString("action");
            e.setAction(optString);
            Iterator<String> keys = jSONObject.keys();
            cr3.e(keys, "parameters.keys()");
            while (keys.hasNext()) {
                String next = keys.next();
                if (!next.equals(NotificationCompat.CATEGORY_EVENT) && !next.equals("action")) {
                    e.setProperty(next, jSONObject.get(next));
                }
            }
            if (cr3.a("new_fb_visit_website", optString)) {
                e.setProperty("browser_inside_site_login_status", Boolean.valueOf(rb4.a(jSONObject.optString("event_url"))));
            }
            e.reportEvent();
        } catch (Throwable unused) {
        }
    }
}
