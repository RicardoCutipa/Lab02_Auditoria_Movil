package com.snaptube.mixed_list.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.m73;
import o.p51;
/* loaded from: classes3.dex */
public class a {
    public final SharedPreferences b;
    public boolean c = false;
    public final HashMap a = new HashMap();

    public a(Context context) {
        this.b = context.getSharedPreferences("CookiePrefsFile", 0);
    }

    public void a(List list) {
        h();
        if (list != null && list.size() > 0) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                b((p51) it2.next());
            }
        }
    }

    public final void b(p51 p51Var) {
        if (!this.a.containsKey(p51Var.e())) {
            this.a.put(p51Var.e(), new ConcurrentHashMap());
        }
        if (p51Var.f() > System.currentTimeMillis()) {
            ((ConcurrentHashMap) this.a.get(p51Var.e())).put(p51Var.i(), p51Var);
        } else if (this.a.containsKey(p51Var.e())) {
            ((ConcurrentHashMap) this.a.get(p51Var.e())).remove(p51Var.i());
        }
        SharedPreferences.Editor edit = this.b.edit();
        edit.putString(p51Var.e(), TextUtils.join(RequestTimeModel.DELIMITER, ((ConcurrentHashMap) this.a.get(p51Var.e())).keySet()));
        edit.putString("cookie_" + p51Var.i(), e(new SerializableHttpCookie(p51Var)));
        edit.apply();
    }

    public String c(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString().toUpperCase(Locale.US);
    }

    public p51 d(String str) {
        try {
            return ((SerializableHttpCookie) new ObjectInputStream(new ByteArrayInputStream(g(str))).readObject()).getCookie();
        } catch (IOException e) {
            ProductionEnv.d("PersistentCookieStore", "IOException in decodeCookie", e);
            return null;
        } catch (ClassNotFoundException e2) {
            ProductionEnv.d("PersistentCookieStore", "ClassNotFoundException in decodeCookie", e2);
            return null;
        }
    }

    public String e(SerializableHttpCookie serializableHttpCookie) {
        if (serializableHttpCookie == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream).writeObject(serializableHttpCookie);
            return c(byteArrayOutputStream.toByteArray());
        } catch (IOException e) {
            ProductionEnv.d("PersistentCookieStore", "IOException in encodeCookie", e);
            return null;
        }
    }

    public List f(m73 m73Var) {
        h();
        ArrayList arrayList = new ArrayList();
        for (String str : this.a.keySet()) {
            if (m73Var.i().contains(str)) {
                arrayList.addAll(((ConcurrentHashMap) this.a.get(str)).values());
            }
        }
        return arrayList;
    }

    public byte[] g(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public synchronized void h() {
        String[] split;
        p51 d;
        try {
            if (this.c) {
                return;
            }
            this.c = true;
            for (Map.Entry<String, ?> entry : this.b.getAll().entrySet()) {
                if (entry.getValue() == null) {
                    return;
                }
                if (((String) entry.getValue()).startsWith("cookie_")) {
                    return;
                }
                for (String str : TextUtils.split((String) entry.getValue(), RequestTimeModel.DELIMITER)) {
                    String string = this.b.getString("cookie_" + str, null);
                    if (string != null && (d = d(string)) != null) {
                        if (!this.a.containsKey(entry.getKey())) {
                            this.a.put(entry.getKey(), new ConcurrentHashMap());
                        }
                        ((ConcurrentHashMap) this.a.get(entry.getKey())).put(str, d);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
