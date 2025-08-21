package r2;

import android.content.Context;
import android.content.SharedPreferences;
/* compiled from: com.google.firebase:firebase-messaging@@20.1.6 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f4296a;

    public n(Context context) {
        this.f4296a = context.getSharedPreferences("com.google.android.gms.appid", 0);
    }

    public final synchronized void a(String str) {
        String string;
        String str2;
        synchronized (this) {
            string = this.f4296a.getString("topic_operation_queue", "");
        }
        if (str.length() != 0) {
            str2 = ",".concat(str);
        } else {
            str2 = new String(",");
        }
        if (string.startsWith(str2)) {
            String substring = string.substring(str2.length());
            synchronized (this) {
                this.f4296a.edit().putString("topic_operation_queue", substring).apply();
            }
            return;
        }
        m.d();
    }
}
