package a1;

import a1.b;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f50a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static w f51b;

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public static final class a {
        public static final Uri e = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

        /* renamed from: a  reason: collision with root package name */
        public final String f52a;

        /* renamed from: b  reason: collision with root package name */
        public final String f53b;

        /* renamed from: c  reason: collision with root package name */
        public final int f54c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f55d;

        public a(int i6, String str, String str2, boolean z5) {
            n.d(str);
            this.f52a = str;
            n.d(str2);
            this.f53b = str2;
            this.f54c = i6;
            this.f55d = z5;
        }

        public final Intent a(Context context) {
            Bundle bundle;
            String str;
            Intent intent = null;
            if (this.f52a != null) {
                if (this.f55d) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("serviceActionBundleKey", this.f52a);
                    try {
                        bundle = context.getContentResolver().call(e, "serviceIntentCall", (String) null, bundle2);
                    } catch (IllegalArgumentException e6) {
                        String valueOf = String.valueOf(e6);
                        StringBuilder sb = new StringBuilder(valueOf.length() + 34);
                        sb.append("Dynamic intent resolution failed: ");
                        sb.append(valueOf);
                        Log.w("ConnectionStatusConfig", sb.toString());
                        bundle = null;
                    }
                    if (bundle != null) {
                        intent = (Intent) bundle.getParcelable("serviceResponseIntentKey");
                    }
                    if (intent == null) {
                        String valueOf2 = String.valueOf(this.f52a);
                        if (valueOf2.length() != 0) {
                            str = "Dynamic lookup for intent failed for action: ".concat(valueOf2);
                        } else {
                            str = new String("Dynamic lookup for intent failed for action: ");
                        }
                        Log.w("ConnectionStatusConfig", str);
                    }
                }
                if (intent == null) {
                    return new Intent(this.f52a).setPackage(this.f53b);
                }
                return intent;
            }
            return new Intent().setComponent(null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (m.a(this.f52a, aVar.f52a) && m.a(this.f53b, aVar.f53b) && m.a(null, null) && this.f54c == aVar.f54c && this.f55d == aVar.f55d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f52a, this.f53b, null, Integer.valueOf(this.f54c), Boolean.valueOf(this.f55d)});
        }

        public final String toString() {
            String str = this.f52a;
            if (str != null) {
                return str;
            }
            n.g(null);
            throw null;
        }
    }

    public abstract boolean a(a aVar, b.h hVar, String str);

    public abstract void b(a aVar, b.h hVar);
}
