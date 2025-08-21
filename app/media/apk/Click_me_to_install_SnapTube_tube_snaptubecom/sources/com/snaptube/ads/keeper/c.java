package com.snaptube.ads.keeper;

import android.content.Context;
import android.os.Build;
import o.ra1;
import o.sa1;
import o.ta1;
import o.ua1;
import o.va1;
/* loaded from: classes3.dex */
public interface c {

    /* loaded from: classes3.dex */
    public static class a {
        public static c a;

        public static c a() {
            c cVar = a;
            if (cVar != null) {
                return cVar;
            }
            switch (Build.VERSION.SDK_INT) {
                case 21:
                    if ("MX4 Pro".equalsIgnoreCase(Build.MODEL)) {
                        a = new ua1();
                        break;
                    } else {
                        a = new ra1();
                        break;
                    }
                case 22:
                    a = new sa1();
                    break;
                case 23:
                    a = new ta1();
                    break;
                default:
                    String str = Build.MODEL;
                    if (str != null && str.toLowerCase().startsWith("mi")) {
                        a = new va1();
                        break;
                    } else if (str != null && str.toLowerCase().startsWith("a31")) {
                        a = new ra1();
                        break;
                    } else {
                        a = new ua1();
                        break;
                    }
                    break;
            }
            return a;
        }
    }

    void a(Context context, DaemonConfigurations daemonConfigurations);

    boolean b(Context context);

    void c(Context context, DaemonConfigurations daemonConfigurations);

    void onDaemonDead();
}
