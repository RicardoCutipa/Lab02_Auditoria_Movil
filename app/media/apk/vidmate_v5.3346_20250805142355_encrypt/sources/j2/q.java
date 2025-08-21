package j2;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.boost_multidex.Constants;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: d  reason: collision with root package name */
    public static final long f2055d = TimeUnit.DAYS.toMillis(7);

    /* renamed from: a  reason: collision with root package name */
    public final String f2056a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2057b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2058c;

    public q(String str, String str2, long j6) {
        this.f2056a = str;
        this.f2057b = str2;
        this.f2058c = j6;
    }

    public static q a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new q(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong(Constants.KEY_TIME_STAMP));
            } catch (JSONException e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(valueOf.length() + 23);
                sb.append("Failed to parse token: ");
                sb.append(valueOf);
                Log.w("FirebaseInstanceId", sb.toString());
                return null;
            }
        }
        return new q(str, null, 0L);
    }

    public static String b(String str, String str2, long j6) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put(Constants.KEY_TIME_STAMP, j6);
            return jSONObject.toString();
        } catch (JSONException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(valueOf.length() + 24);
            sb.append("Failed to encode token: ");
            sb.append(valueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }
}
