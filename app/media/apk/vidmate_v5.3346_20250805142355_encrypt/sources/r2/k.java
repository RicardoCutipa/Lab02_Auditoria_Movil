package r2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.StringWriter;
import r2.a;
/* compiled from: com.google.firebase:firebase-messaging@@20.1.6 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final g2.d f4286a;

    static {
        g2.e eVar = new g2.e();
        eVar.a(a.C0052a.class, new a.c());
        eVar.a(a.class, new a.b());
        f4286a = new g2.d(eVar);
    }

    public static void a(Intent intent, l0.f<String> fVar) {
        b("_nr", intent);
        if (fVar != null) {
            a.C0052a c0052a = new a.C0052a(new a(intent));
            try {
                g2.d dVar = f4286a;
                dVar.getClass();
                StringWriter stringWriter = new StringWriter();
                try {
                    dVar.a(c0052a, stringWriter);
                } catch (IOException unused) {
                }
                fVar.a(new l0.a(stringWriter.toString(), l0.d.VERY_LOW));
            } catch (e2.b unused2) {
            }
        }
    }

    public static void b(String str, Intent intent) {
        String str2;
        Bundle bundle = new Bundle();
        String stringExtra = intent.getStringExtra("google.c.a.c_id");
        if (stringExtra != null) {
            bundle.putString("_nmid", stringExtra);
        }
        String stringExtra2 = intent.getStringExtra("google.c.a.c_l");
        if (stringExtra2 != null) {
            bundle.putString("_nmn", stringExtra2);
        }
        String stringExtra3 = intent.getStringExtra("google.c.a.m_l");
        if (!TextUtils.isEmpty(stringExtra3)) {
            bundle.putString("label", stringExtra3);
        }
        String stringExtra4 = intent.getStringExtra("google.c.a.m_c");
        if (!TextUtils.isEmpty(stringExtra4)) {
            bundle.putString("message_channel", stringExtra4);
        }
        String stringExtra5 = intent.getStringExtra("from");
        String str3 = null;
        if (stringExtra5 == null || !stringExtra5.startsWith("/topics/")) {
            stringExtra5 = null;
        }
        if (stringExtra5 != null) {
            bundle.putString("_nt", stringExtra5);
        }
        String stringExtra6 = intent.getStringExtra("google.c.a.ts");
        if (stringExtra6 != null) {
            try {
                bundle.putInt("_nmt", Integer.parseInt(stringExtra6));
            } catch (NumberFormatException e) {
                Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
            }
        }
        if (intent.hasExtra("google.c.a.udt")) {
            str3 = intent.getStringExtra("google.c.a.udt");
        }
        if (str3 != null) {
            try {
                bundle.putInt("_ndt", Integer.parseInt(str3));
            } catch (NumberFormatException e6) {
                Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e6);
            }
        }
        if (intent.getExtras() != null && s0.h.g(intent.getExtras())) {
            str2 = "display";
        } else {
            str2 = "data";
        }
        if ("_nr".equals(str) || "_nf".equals(str)) {
            bundle.putString("_nmc", str2);
        }
        Log.isLoggable("FirebaseMessaging", 3);
        y1.a aVar = (y1.a) u1.c.c().b(y1.a.class);
        if (aVar != null) {
            aVar.g("fcm", str, bundle);
        } else {
            Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
        }
    }

    public static boolean c(Intent intent) {
        if (intent != null && !"com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) {
            return "1".equals(intent.getStringExtra("google.c.a.e"));
        }
        return false;
    }
}
