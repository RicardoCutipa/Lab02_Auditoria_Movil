package j2;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import g.a;
import java.io.File;
import java.io.IOException;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f2059a;

    /* renamed from: b  reason: collision with root package name */
    public final d.b f2060b;

    public r(Context context) {
        boolean isEmpty;
        d.b bVar = new d.b();
        this.f2060b = bVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f2059a = sharedPreferences;
        Object obj = g.a.f1429a;
        File file = new File(a.C0020a.c(context), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    synchronized (this) {
                        isEmpty = sharedPreferences.getAll().isEmpty();
                    }
                    if (!isEmpty) {
                        synchronized (this) {
                            bVar.clear();
                            sharedPreferences.edit().clear().commit();
                        }
                        r rVar = FirebaseInstanceId.f985j;
                        FirebaseInstanceId.getInstance(u1.c.c()).h();
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String valueOf = String.valueOf(e.getMessage());
                    if (valueOf.length() != 0) {
                        "Error creating file in no backup dir: ".concat(valueOf);
                    }
                }
            }
        }
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder("cre".length() + k3.e.c(str, 3));
        sb.append(str);
        sb.append("|S|");
        sb.append("cre");
        return sb.toString();
    }

    public static String c(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(k3.e.c(str3, k3.e.c(str2, k3.e.c(str, 4))));
        sb.append(str);
        sb.append("|T|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    public final synchronized void b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!this.f2059a.contains(a(str))) {
            SharedPreferences.Editor edit = this.f2059a.edit();
            edit.putString(a(str), String.valueOf(currentTimeMillis));
            edit.commit();
        } else {
            String string = this.f2059a.getString(a(str), null);
            if (string != null) {
                try {
                    currentTimeMillis = Long.parseLong(string);
                } catch (NumberFormatException unused) {
                }
            }
            currentTimeMillis = 0;
        }
        this.f2060b.put(str, Long.valueOf(currentTimeMillis));
    }
}
