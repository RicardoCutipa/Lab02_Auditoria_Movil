package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import o.mt;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class b {
    public final SharedPreferences a;
    public final Context b;
    public final Map c = new mt();

    /* loaded from: classes2.dex */
    public static class a {
        public static final long d = TimeUnit.DAYS.toMillis(7);
        public final String a;
        public final String b;
        public final long c;

        public a(String str, String str2, long j) {
            this.a = str;
            this.b = str2;
            this.c = j;
        }

        public static String a(String str, String str2, long j) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(BidResponsed.KEY_TOKEN, str);
                jSONObject.put(RemoteConfigConstants$RequestFieldKey.APP_VERSION, str2);
                jSONObject.put(CampaignEx.JSON_KEY_TIMESTAMP, j);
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

        public static String b(a aVar) {
            if (aVar == null) {
                return null;
            }
            return aVar.a;
        }

        public static a d(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (str.startsWith("{")) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    return new a(jSONObject.getString(BidResponsed.KEY_TOKEN), jSONObject.getString(RemoteConfigConstants$RequestFieldKey.APP_VERSION), jSONObject.getLong(CampaignEx.JSON_KEY_TIMESTAMP));
                } catch (JSONException e) {
                    String valueOf = String.valueOf(e);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 23);
                    sb.append("Failed to parse token: ");
                    sb.append(valueOf);
                    Log.w("FirebaseInstanceId", sb.toString());
                    return null;
                }
            }
            return new a(str, null, 0L);
        }

        public boolean c(String str) {
            if (System.currentTimeMillis() <= this.c + d && str.equals(this.b)) {
                return false;
            }
            return true;
        }
    }

    public b(Context context) {
        this.b = context;
        this.a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        a("com.google.android.gms.appid-no-backup");
    }

    public static String b(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 6);
        sb.append(str);
        sb.append("|S|cre");
        return sb.toString();
    }

    public final void a(String str) {
        String str2;
        File file = new File(ContextCompat.getNoBackupFilesDir(this.b), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile() && !g()) {
                Log.i("FirebaseInstanceId", "App restored, clearing state");
                d();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String valueOf = String.valueOf(e.getMessage());
                if (valueOf.length() != 0) {
                    str2 = "Error creating file in no backup dir: ".concat(valueOf);
                } else {
                    str2 = new String("Error creating file in no backup dir: ");
                }
                Log.d("FirebaseInstanceId", str2);
            }
        }
    }

    public final String c(String str, String str2, String str3) {
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 4 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append("|T|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    public synchronized void d() {
        this.c.clear();
        this.a.edit().clear().commit();
    }

    public final long e(String str) {
        String string = this.a.getString(b(str, "cre"), null);
        if (string != null) {
            try {
                return Long.parseLong(string);
            } catch (NumberFormatException unused) {
                return 0L;
            }
        }
        return 0L;
    }

    public synchronized a f(String str, String str2, String str3) {
        return a.d(this.a.getString(c(str, str2, str3), null));
    }

    public synchronized boolean g() {
        return this.a.getAll().isEmpty();
    }

    public synchronized void h(String str, String str2, String str3, String str4, String str5) {
        String a2 = a.a(str4, str5, System.currentTimeMillis());
        if (a2 == null) {
            return;
        }
        SharedPreferences.Editor edit = this.a.edit();
        edit.putString(c(str, str2, str3), a2);
        edit.commit();
    }

    public synchronized long i(String str) {
        long j;
        j = j(str);
        this.c.put(str, Long.valueOf(j));
        return j;
    }

    public final long j(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!this.a.contains(b(str, "cre"))) {
            SharedPreferences.Editor edit = this.a.edit();
            edit.putString(b(str, "cre"), String.valueOf(currentTimeMillis));
            edit.commit();
            return currentTimeMillis;
        }
        return e(str);
    }
}
