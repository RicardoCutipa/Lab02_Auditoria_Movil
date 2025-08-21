package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import o.t69;
/* loaded from: classes3.dex */
public class u69 {
    public static t69 a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("user_youtube_account.pref", 0);
        if (sharedPreferences.getInt("_version", -1) != 1) {
            return null;
        }
        String string = sharedPreferences.getString("user_name", null);
        String string2 = sharedPreferences.getString("nick_name", null);
        String string3 = sharedPreferences.getString("avatar", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new t69.a().d(string).c(string2).b(string3).a();
    }

    public static void b(Context context, t69 t69Var) {
        SharedPreferences.Editor edit = context.getSharedPreferences("user_youtube_account.pref", 0).edit();
        edit.putInt("_version", 1);
        if (t69Var == null) {
            edit.clear().apply();
            return;
        }
        edit.putString("user_name", t69Var.f());
        edit.putString("nick_name", t69Var.e());
        edit.putString("avatar", t69Var.d());
        edit.apply();
    }
}
