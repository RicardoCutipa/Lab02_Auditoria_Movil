package y;

import android.content.Context;
import android.text.TextUtils;
import s.c;
/* compiled from: WorkDatabase.java */
/* loaded from: classes.dex */
public final class g implements c.InterfaceC0055c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f4708a;

    public g(Context context) {
        this.f4708a = context;
    }

    @Override // s.c.InterfaceC0055c
    public final s.c a(c.b bVar) {
        Context context = this.f4708a;
        String str = bVar.f4329b;
        c.a aVar = bVar.f4330c;
        if (aVar != null) {
            if (context != null) {
                if (!TextUtils.isEmpty(str)) {
                    return new t.b(context, str, aVar, true);
                }
                throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
            }
            throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
        }
        throw new IllegalArgumentException("Must set a callback to create the configuration.");
    }
}
