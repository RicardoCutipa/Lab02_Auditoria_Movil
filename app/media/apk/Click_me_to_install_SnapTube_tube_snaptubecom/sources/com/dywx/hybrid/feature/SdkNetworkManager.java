package com.dywx.hybrid.feature;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class SdkNetworkManager extends BroadcastReceiver {
    public static String[] e = {"cmwap", "3gwap", "uniwap", "ctwap"};
    public static Integer[] f = {1, 4, 2, 7, 11};
    public static Integer[] g = {6, 3, 5, 8, 9, 10, 12, 14, 15};
    public static SdkNetworkManager h;
    public ConnectivityManager a;
    public int b = 0;
    public String c = null;
    public List d = new ArrayList();

    /* loaded from: classes2.dex */
    public interface a {
        void onChange(int i, String str, String str2);
    }

    public SdkNetworkManager(Context context) {
        this.a = null;
        this.a = (ConnectivityManager) context.getSystemService("connectivity");
        q();
        context.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public static boolean b(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (obj2 == obj || obj2.hashCode() == obj.hashCode()) {
                return true;
            }
        }
        return false;
    }

    public static SdkNetworkManager c(Context context) {
        if (h == null) {
            synchronized (SdkNetworkManager.class) {
                try {
                    if (h == null) {
                        h = new SdkNetworkManager(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return h;
    }

    public void a(a aVar) {
        if (aVar != null && !this.d.contains(aVar)) {
            this.d.add(aVar);
        }
    }

    public String d() {
        return this.c;
    }

    public String e() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return "unknown";
                        }
                        return "4g";
                    }
                    return "3g";
                }
                return "2g";
            }
            return "wifi";
        }
        return "none";
    }

    public int f() {
        return this.b;
    }

    public String g() {
        String str = this.c;
        if (str == null) {
            return null;
        }
        if (b(e, str)) {
            return "wap";
        }
        return "net";
    }

    public final boolean h(NetworkInfo networkInfo) {
        if (networkInfo != null && networkInfo.isAvailable()) {
            return true;
        }
        return false;
    }

    public final boolean i(NetworkInfo networkInfo) {
        return b(f, Integer.valueOf(networkInfo.getSubtype()));
    }

    public final boolean j(NetworkInfo networkInfo) {
        return b(g, Integer.valueOf(networkInfo.getSubtype()));
    }

    public final boolean k(NetworkInfo networkInfo) {
        if (networkInfo.getSubtype() == 13) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if (this.b > 1) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if (this.b > 0) {
            return true;
        }
        return false;
    }

    public final boolean n(NetworkInfo networkInfo) {
        if (networkInfo.getType() == 1) {
            return true;
        }
        return false;
    }

    public boolean o() {
        if (this.b == 1) {
            return true;
        }
        return false;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && q()) {
            for (a aVar : this.d) {
                aVar.onChange(this.b, e(), this.c);
            }
        }
    }

    public void p(a aVar) {
        if (aVar != null && this.d.contains(aVar)) {
            this.d.remove(aVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
        if (o.yw0.a(r1, r7.c) == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean q() {
        /*
            r7 = this;
            monitor-enter(r7)
            int r0 = r7.b     // Catch: java.lang.Throwable -> L1f
            java.lang.String r1 = r7.c     // Catch: java.lang.Throwable -> L1f
            android.net.ConnectivityManager r2 = r7.a     // Catch: java.lang.Throwable -> L1f
            android.net.NetworkInfo r2 = r2.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L1f
            boolean r3 = r7.h(r2)     // Catch: java.lang.Throwable -> L1f
            r4 = 0
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L5c
            boolean r3 = r7.n(r2)     // Catch: java.lang.Throwable -> L1f
            if (r3 == 0) goto L21
            r7.c = r6     // Catch: java.lang.Throwable -> L1f
            r7.b = r5     // Catch: java.lang.Throwable -> L1f
            goto L60
        L1f:
            r0 = move-exception
            goto L6f
        L21:
            boolean r3 = r7.i(r2)     // Catch: java.lang.Throwable -> L1f
            if (r3 == 0) goto L31
            java.lang.String r2 = r2.getExtraInfo()     // Catch: java.lang.Throwable -> L1f
            r7.c = r2     // Catch: java.lang.Throwable -> L1f
            r2 = 2
            r7.b = r2     // Catch: java.lang.Throwable -> L1f
            goto L60
        L31:
            boolean r3 = r7.j(r2)     // Catch: java.lang.Throwable -> L1f
            if (r3 == 0) goto L41
            java.lang.String r2 = r2.getExtraInfo()     // Catch: java.lang.Throwable -> L1f
            r7.c = r2     // Catch: java.lang.Throwable -> L1f
            r2 = 3
            r7.b = r2     // Catch: java.lang.Throwable -> L1f
            goto L60
        L41:
            boolean r3 = r7.k(r2)     // Catch: java.lang.Throwable -> L1f
            if (r3 == 0) goto L51
            java.lang.String r2 = r2.getExtraInfo()     // Catch: java.lang.Throwable -> L1f
            r7.c = r2     // Catch: java.lang.Throwable -> L1f
            r2 = 4
            r7.b = r2     // Catch: java.lang.Throwable -> L1f
            goto L60
        L51:
            java.lang.String r2 = r2.getExtraInfo()     // Catch: java.lang.Throwable -> L1f
            r7.c = r2     // Catch: java.lang.Throwable -> L1f
            r2 = 100
            r7.b = r2     // Catch: java.lang.Throwable -> L1f
            goto L60
        L5c:
            r7.c = r6     // Catch: java.lang.Throwable -> L1f
            r7.b = r4     // Catch: java.lang.Throwable -> L1f
        L60:
            int r2 = r7.b     // Catch: java.lang.Throwable -> L1f
            if (r0 != r2) goto L6c
            java.lang.String r0 = r7.c     // Catch: java.lang.Throwable -> L1f
            boolean r0 = o.yw0.a(r1, r0)     // Catch: java.lang.Throwable -> L1f
            if (r0 != 0) goto L6d
        L6c:
            r4 = 1
        L6d:
            monitor-exit(r7)
            return r4
        L6f:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L1f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dywx.hybrid.feature.SdkNetworkManager.q():boolean");
    }
}
