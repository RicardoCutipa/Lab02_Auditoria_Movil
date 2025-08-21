package s0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import g5.e0;
import j2.h0;
import j2.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import s0.i;
/* compiled from: SQLiteEventStore.java */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements i.a, s1.a, s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4345a;

    /* renamed from: b  reason: collision with root package name */
    public Object f4346b;

    public /* synthetic */ h(int i6, Object obj) {
        this.f4345a = i6;
        this.f4346b = obj;
    }

    public static void d(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                d(file2);
            }
        }
        file.delete();
    }

    public static boolean g(Bundle bundle) {
        if (!"1".equals(bundle.getString("gcm.n.e")) && !"1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")))) {
            return false;
        }
        return true;
    }

    public static String l(String str) {
        if (str.startsWith("gcm.n.")) {
            return str.substring(6);
        }
        return str;
    }

    @Override // j2.s
    public final s1.h a(Intent intent) {
        switch (this.f4345a) {
            case 8:
                return s1.k.c((ExecutorService) this.f4346b, new h0(0, intent));
            default:
                return ((r2.h) this.f4346b).d(intent);
        }
    }

    @Override // s0.i.a
    public final Object apply(Object obj) {
        switch (this.f4345a) {
            case 0:
                Map map = (Map) this.f4346b;
                Cursor cursor = (Cursor) obj;
                l0.b bVar = i.e;
                while (cursor.moveToNext()) {
                    long j6 = cursor.getLong(0);
                    Set set = (Set) map.get(Long.valueOf(j6));
                    if (set == null) {
                        set = new HashSet();
                        map.put(Long.valueOf(j6), set);
                    }
                    set.add(new i.b(cursor.getString(1), cursor.getString(2)));
                }
                return null;
            default:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                l0.b bVar2 = i.e;
                sQLiteDatabase.compileStatement((String) this.f4346b).execute();
                sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                return null;
        }
    }

    public final synchronized void b(e0 e0Var) {
        ((Set) this.f4346b).remove(e0Var);
    }

    public final File c(String str) {
        File file = new File((File) this.f4346b, str);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        return file;
    }

    public final String e(Resources resources, String str, String str2) {
        String[] strArr;
        String f6 = f(str2);
        if (!TextUtils.isEmpty(f6)) {
            return f6;
        }
        String f7 = f(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(f7)) {
            return null;
        }
        int identifier = resources.getIdentifier(f7, "string", str);
        if (identifier == 0) {
            String l6 = l(str2.concat("_loc_key"));
            StringBuilder sb = new StringBuilder(str2.length() + k3.e.c(l6, 49));
            sb.append(l6);
            sb.append(" resource not found: ");
            sb.append(str2);
            sb.append(" Default value will be used.");
            Log.w("NotificationParams", sb.toString());
            return null;
        }
        JSONArray k6 = k(str2.concat("_loc_args"));
        if (k6 == null) {
            strArr = null;
        } else {
            int length = k6.length();
            strArr = new String[length];
            for (int i6 = 0; i6 < length; i6++) {
                strArr[i6] = k6.optString(i6);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException e) {
            String l7 = l(str2);
            String arrays = Arrays.toString(strArr);
            StringBuilder sb2 = new StringBuilder(k3.e.c(arrays, k3.e.c(l7, 58)));
            sb2.append("Missing format argument for ");
            sb2.append(l7);
            sb2.append(": ");
            sb2.append(arrays);
            sb2.append(" Default value will be used.");
            Log.w("NotificationParams", sb2.toString(), e);
            return null;
        }
    }

    public final String f(String str) {
        String replace;
        Bundle bundle = (Bundle) this.f4346b;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            if (!str.startsWith("gcm.n.")) {
                replace = str;
            } else {
                replace = str.replace("gcm.n.", "gcm.notification.");
            }
            if (((Bundle) this.f4346b).containsKey(replace)) {
                str = replace;
            }
        }
        return bundle.getString(str);
    }

    public final boolean h(String str) {
        String f6 = f(str);
        if (!"1".equals(f6) && !Boolean.parseBoolean(f6)) {
            return false;
        }
        return true;
    }

    public final Integer i(String str) {
        String f6 = f(str);
        if (!TextUtils.isEmpty(f6)) {
            try {
                return Integer.valueOf(Integer.parseInt(f6));
            } catch (NumberFormatException unused) {
                String l6 = l(str);
                StringBuilder sb = new StringBuilder(k3.e.c(f6, k3.e.c(l6, 38)));
                sb.append("Couldn't parse value of ");
                sb.append(l6);
                sb.append("(");
                sb.append(f6);
                sb.append(") into an int");
                Log.w("NotificationParams", sb.toString());
                return null;
            }
        }
        return null;
    }

    public final Bundle j() {
        boolean z5;
        Bundle bundle = new Bundle((Bundle) this.f4346b);
        for (String str : ((Bundle) this.f4346b).keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z5) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    public final JSONArray k(String str) {
        String f6 = f(str);
        if (!TextUtils.isEmpty(f6)) {
            try {
                return new JSONArray(f6);
            } catch (JSONException unused) {
                String l6 = l(str);
                StringBuilder sb = new StringBuilder(k3.e.c(f6, k3.e.c(l6, 50)));
                sb.append("Malformed JSON for key ");
                sb.append(l6);
                sb.append(": ");
                sb.append(f6);
                sb.append(", falling back to default");
                Log.w("NotificationParams", sb.toString());
                return null;
            }
        }
        return null;
    }

    @Override // s1.a
    public final /* synthetic */ Object then(s1.h hVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((Collection) this.f4346b);
        return s1.k.e(arrayList);
    }

    public h(Context context) {
        Context context2;
        this.f4345a = 3;
        try {
            boolean z5 = x0.i.f4650a;
            try {
                context2 = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                context2 = null;
            }
            this.f4346b = context2 == null ? null : context2.getSharedPreferences("google_ads_flags", 0);
        } catch (Throwable th) {
            Log.w("GmscoreFlag", "Error while getting SharedPreferences ", th);
            this.f4346b = null;
        }
    }

    public h(Bundle bundle) {
        this.f4345a = 10;
        this.f4346b = new Bundle(bundle);
    }

    public h() {
        this.f4345a = 11;
        this.f4346b = new LinkedHashSet();
    }
}
