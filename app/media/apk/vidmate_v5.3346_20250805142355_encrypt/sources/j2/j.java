package j2;

import android.os.Bundle;
import android.util.Log;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public abstract class j<T> {

    /* renamed from: a  reason: collision with root package name */
    public final int f2030a;

    /* renamed from: b  reason: collision with root package name */
    public final s1.i<T> f2031b = new s1.i<>();

    /* renamed from: c  reason: collision with root package name */
    public final int f2032c;

    /* renamed from: d  reason: collision with root package name */
    public final Bundle f2033d;

    public j(int i6, int i7, Bundle bundle) {
        this.f2030a = i6;
        this.f2032c = i7;
        this.f2033d = bundle;
    }

    public abstract void a(Bundle bundle);

    public final void b(i iVar) {
        Log.isLoggable("MessengerIpcClient", 3);
        this.f2031b.f4360a.r(iVar);
    }

    public abstract boolean c();

    public final String toString() {
        int i6 = this.f2032c;
        int i7 = this.f2030a;
        boolean c6 = c();
        StringBuilder sb = new StringBuilder(55);
        sb.append("Request { what=");
        sb.append(i6);
        sb.append(" id=");
        sb.append(i7);
        sb.append(" oneWay=");
        sb.append(c6);
        sb.append("}");
        return sb.toString();
    }
}
