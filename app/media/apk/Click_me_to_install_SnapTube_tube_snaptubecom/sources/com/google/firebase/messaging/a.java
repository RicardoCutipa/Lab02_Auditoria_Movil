package com.google.firebase.messaging;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;
import o.mt;
/* loaded from: classes2.dex */
public abstract class a {
    public static final long a = TimeUnit.MINUTES.toMillis(3);

    /* renamed from: com.google.firebase.messaging.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0271a {
        public static mt a(Bundle bundle) {
            mt mtVar = new mt();
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        mtVar.put(str, str2);
                    }
                }
            }
            return mtVar;
        }
    }
}
