package g1;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: b  reason: collision with root package name */
    public static c f1485b = new c();

    /* renamed from: a  reason: collision with root package name */
    public b f1486a = null;

    public static b a(Context context) {
        b bVar;
        c cVar = f1485b;
        synchronized (cVar) {
            if (cVar.f1486a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                cVar.f1486a = new b(context);
            }
            bVar = cVar.f1486a;
        }
        return bVar;
    }
}
