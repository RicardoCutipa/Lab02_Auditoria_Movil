package j2;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Properties;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import p1.j6;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    public final u1.c f2015a;

    /* renamed from: b  reason: collision with root package name */
    public final k f2016b;

    /* renamed from: c  reason: collision with root package name */
    public final n f2017c;

    /* renamed from: d  reason: collision with root package name */
    public final Executor f2018d;
    public final s2.g e;

    /* renamed from: f  reason: collision with root package name */
    public final i2.c f2019f;

    /* renamed from: g  reason: collision with root package name */
    public final m2.c f2020g;

    public f0(u1.c cVar, k kVar, ThreadPoolExecutor threadPoolExecutor, s2.g gVar, i2.c cVar2, m2.c cVar3) {
        cVar.a();
        n nVar = new n(cVar.f4488a, kVar);
        this.f2015a = cVar;
        this.f2016b = kVar;
        this.f2017c = nVar;
        this.f2018d = threadPoolExecutor;
        this.e = gVar;
        this.f2019f = cVar2;
        this.f2020g = cVar3;
    }

    public final s1.u a(String str, String str2, String str3, Bundle bundle) {
        s1.i iVar = new s1.i();
        this.f2018d.execute(new j6(this, str, str2, str3, bundle, iVar));
        return iVar.f4360a;
    }

    public final s1.h b(s1.u uVar) {
        return uVar.f(this.f2018d, new a2.b(13, this));
    }

    public final void c(String str, String str2, String str3, Bundle bundle) {
        int i6;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        PackageInfo a6;
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        u1.c cVar = this.f2015a;
        cVar.a();
        bundle.putString("gmp_app_id", cVar.f4490c.f4500b);
        k kVar = this.f2016b;
        synchronized (kVar) {
            if (kVar.f2037d == 0 && (a6 = kVar.a("com.google.android.gms")) != null) {
                kVar.f2037d = a6.versionCode;
            }
            i6 = kVar.f2037d;
        }
        bundle.putString("gmsv", Integer.toString(i6));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        k kVar2 = this.f2016b;
        synchronized (kVar2) {
            if (kVar2.f2035b == null) {
                kVar2.d();
            }
            str4 = kVar2.f2035b;
        }
        bundle.putString("app_ver", str4);
        k kVar3 = this.f2016b;
        synchronized (kVar3) {
            if (kVar3.f2036c == null) {
                kVar3.d();
            }
            str5 = kVar3.f2036c;
        }
        bundle.putString("app_ver_name", str5);
        u1.c cVar2 = this.f2015a;
        cVar2.a();
        try {
            str6 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(cVar2.f4489b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str6 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str6);
        try {
            String a7 = ((m2.g) s1.k.a(this.f2020g.a())).a();
            if (!TextUtils.isEmpty(a7)) {
                bundle.putString("Goog-Firebase-Installations-Auth", a7);
            } else {
                Log.w("FirebaseInstanceId", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException unused2) {
        }
        a1.l lVar = a1.l.f65c;
        lVar.getClass();
        a1.n.e("Please provide a valid libraryName", "firebase-iid");
        if (lVar.f66a.containsKey("firebase-iid")) {
            str7 = lVar.f66a.get("firebase-iid");
        } else {
            Properties properties = new Properties();
            String str9 = null;
            try {
                InputStream resourceAsStream = a1.l.class.getResourceAsStream(String.format("/%s.properties", "firebase-iid"));
                if (resourceAsStream != null) {
                    properties.load(resourceAsStream);
                    str9 = properties.getProperty("version", null);
                    a1.g gVar = a1.l.f64b;
                    new StringBuilder(24 + String.valueOf(str9).length());
                    Log.isLoggable(gVar.f60a, 2);
                } else {
                    a1.g gVar2 = a1.l.f64b;
                    String concat = "Failed to get app version for libraryName: ".concat("firebase-iid");
                    if (Log.isLoggable(gVar2.f60a, 5)) {
                        String str10 = gVar2.f61b;
                        if (str10 != null) {
                            concat = str10.concat(concat);
                        }
                        Log.w("LibraryVersion", concat);
                    }
                }
            } catch (IOException unused3) {
                a1.g gVar3 = a1.l.f64b;
                "Failed to get app version for libraryName: ".concat("firebase-iid");
                Log.isLoggable(gVar3.f60a, 6);
            }
            if (str9 == null) {
                Log.isLoggable(a1.l.f64b.f60a, 3);
                str7 = "UNKNOWN";
            } else {
                str7 = str9;
            }
            lVar.f66a.put("firebase-iid", str7);
        }
        if ("UNKNOWN".equals(str7)) {
            int i7 = x0.f.f4648a;
            StringBuilder sb = new StringBuilder(19);
            sb.append("unknown_");
            sb.append(i7);
            str7 = sb.toString();
        }
        String valueOf = String.valueOf(str7);
        if (valueOf.length() != 0) {
            str8 = "fiid-".concat(valueOf);
        } else {
            str8 = new String("fiid-");
        }
        bundle.putString("cliv", str8);
        int a8 = this.f2019f.a("fire-iid");
        if (a8 != 1) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(p.i.b(a8)));
            bundle.putString("Firebase-Client", this.e.a());
        }
    }

    public final s1.h<Void> d(String str, String str2, String str3) {
        String str4;
        String str5;
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf(str3);
        if (valueOf.length() != 0) {
            str4 = "/topics/".concat(valueOf);
        } else {
            str4 = new String("/topics/");
        }
        bundle.putString("gcm.topic", str4);
        String valueOf2 = String.valueOf(str3);
        if (valueOf2.length() != 0) {
            str5 = "/topics/".concat(valueOf2);
        } else {
            str5 = new String("/topics/");
        }
        return b(a(str, str2, str5, bundle)).f(z.f2076a, g0.f2022a);
    }

    public final s1.h<Void> e(String str, String str2, String str3) {
        String str4;
        String str5;
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf(str3);
        if (valueOf.length() != 0) {
            str4 = "/topics/".concat(valueOf);
        } else {
            str4 = new String("/topics/");
        }
        bundle.putString("gcm.topic", str4);
        bundle.putString("delete", "1");
        String valueOf2 = String.valueOf(str3);
        if (valueOf2.length() != 0) {
            str5 = "/topics/".concat(valueOf2);
        } else {
            str5 = new String("/topics/");
        }
        return b(a(str, str2, str5, bundle)).f(z.f2076a, g0.f2022a);
    }
}
