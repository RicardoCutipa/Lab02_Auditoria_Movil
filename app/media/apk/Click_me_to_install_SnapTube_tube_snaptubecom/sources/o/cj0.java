package o;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.snaptube.titan.TitanConsts;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import o.dy8;
import o.fg7;
/* loaded from: classes4.dex */
public class cj0 {
    public static cj0 g;
    public final Context a;
    public Map b;
    public final Handler c = new Handler(Looper.myLooper());
    public final dy8 d = new dy8();
    public final fg7 e;
    public final fg7.h f;

    /* loaded from: classes4.dex */
    public class a extends AsyncTask {
        public a() {
        }

        @Override // android.os.AsyncTask
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            cj0.this.i();
            return null;
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (cj0.this.d) {
                try {
                    dy8.c b = cj0.this.d.b();
                    while (true) {
                        d dVar = (d) b.next();
                        if (dVar != null) {
                            dVar.v();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements fg7.h {
        public c() {
        }

        @Override // o.fg7.h
        public void a(boolean z) {
            TitanConsts.Component[] values;
            List o2;
            Log.d("titan", "onLicenseChanged() isLicensed: " + z);
            HashMap hashMap = new HashMap();
            for (TitanConsts.Component component : TitanConsts.Component.values()) {
                if (component != TitanConsts.Component.PAID_LICENSE && (o2 = cj0.o(cj0.this.a, component)) != null) {
                    hashMap.put(component, o2);
                }
            }
            if (z) {
                hashMap.put(TitanConsts.Component.PAID_LICENSE, Collections.singletonList("com.snaptube.license"));
            }
            cj0.this.j(hashMap);
        }

        @Override // o.fg7.h
        public void b(int i, Throwable th) {
            Log.d("titan", "onLocalError() errorCode: " + i);
        }

        @Override // o.fg7.h
        public void c() {
            Log.d("titan", "onNeedRetry()");
        }

        @Override // o.fg7.h
        public void d(int i) {
            Log.d("titan", "onRemoteError() errorCode: " + i);
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void v();
    }

    public cj0(Context context) {
        c cVar = new c();
        this.f = cVar;
        this.a = context;
        fg7 fg7Var = new fg7(context, TitanConsts.a);
        this.e = fg7Var;
        fg7Var.y(cVar);
    }

    public static String g(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(String.format("%02x", Integer.valueOf(bArr[i] & 255)));
        }
        return sb.toString();
    }

    public static cj0 k(Context context) {
        if (g == null) {
            synchronized (cj0.class) {
                try {
                    if (g == null) {
                        g = new cj0(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public static String l(byte[] bArr) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA");
        messageDigest.update(bArr);
        return g(messageDigest.digest());
    }

    public static String m(PackageInfo packageInfo) {
        Signature[] signatureArr;
        if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length != 1) {
            return null;
        }
        return l(signatureArr[0].toByteArray());
    }

    public static List o(Context context, TitanConsts.Component component) {
        if (component == TitanConsts.Component.PAID_LICENSE && q(context)) {
            return Collections.singletonList("com.snaptube.license");
        }
        return p(context, component);
    }

    public static List p(Context context, TitanConsts.Component component) {
        ServiceInfo serviceInfo;
        ApplicationInfo applicationInfo;
        if (component == null) {
            return null;
        }
        Intent intent = new Intent();
        intent.setAction("com.snaptube.action.view");
        intent.setData(Uri.parse("snaptube://name/" + component.name()));
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(queryIntentServices.size());
        for (ResolveInfo resolveInfo : queryIntentServices) {
            if (resolveInfo != null && (serviceInfo = resolveInfo.serviceInfo) != null && (applicationInfo = serviceInfo.applicationInfo) != null) {
                arrayList.add(applicationInfo.packageName);
            }
        }
        return arrayList;
    }

    public static boolean q(Context context) {
        if (r(context) == 5) {
            return true;
        }
        return false;
    }

    public static int r(Context context) {
        int i;
        b24 a2 = b24.a(context);
        Log.d("titan", "resolveLicenseComponent() appInfo: " + a2);
        boolean z = true;
        if (a2 != null && a2.a != null) {
            if (!TextUtils.equals(a2.c, "7a51d76865591a0446b230b23feb8b02481e3398")) {
                i = 2;
            } else if (a2.b == null) {
                if (!TextUtils.equals(a2.d, "com.android.vending")) {
                    i = 3;
                }
                i = 5;
            } else {
                cj0 k = k(context);
                k.e.p();
                if (!k.e.s()) {
                    i = 4;
                }
                i = 5;
            }
        } else {
            i = 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("resolveLicenseComponent() isLicensed: ");
        if (i != 5) {
            z = false;
        }
        sb.append(z);
        Log.d("titan", sb.toString());
        return i;
    }

    public void f(d dVar) {
        synchronized (this.d) {
            this.d.c(dVar);
        }
    }

    public synchronized boolean h(TitanConsts.Component component) {
        try {
            if (this.b == null) {
                i();
            }
            Map map = this.b;
            boolean z = false;
            if (map == null) {
                return false;
            }
            List list = (List) map.get(component);
            if (list != null) {
                if (list.size() > 0) {
                    z = true;
                }
            }
            return z;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i() {
        TitanConsts.Component[] values;
        HashMap hashMap = new HashMap();
        for (TitanConsts.Component component : TitanConsts.Component.values()) {
            List o2 = o(this.a, component);
            if (o2 != null) {
                hashMap.put(component, o2);
            }
        }
        j(hashMap);
    }

    public final void j(Map map) {
        synchronized (this) {
            this.b = map;
        }
        this.c.post(new b());
    }

    public void n() {
        new a().execute(new Void[0]);
    }
}
