package u;

import android.content.Context;
import android.os.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import y.j;
/* compiled from: AppInitializer.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d  reason: collision with root package name */
    public static volatile a f4460d;
    public static final Object e = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final Context f4463c;

    /* renamed from: b  reason: collision with root package name */
    public final HashSet f4462b = new HashSet();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f4461a = new HashMap();

    public a(Context context) {
        this.f4463c = context.getApplicationContext();
    }

    public final void a(Class cls, HashSet hashSet) {
        synchronized (e) {
            if (v.a.a()) {
                Trace.beginSection(cls.getSimpleName());
            }
            if (!hashSet.contains(cls)) {
                if (!this.f4461a.containsKey(cls)) {
                    hashSet.add(cls);
                    try {
                        b bVar = (b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        List<Class<? extends b<?>>> a6 = bVar.a();
                        if (!a6.isEmpty()) {
                            for (Class<? extends b<?>> cls2 : a6) {
                                if (!this.f4461a.containsKey(cls2)) {
                                    a(cls2, hashSet);
                                }
                            }
                        }
                        j b6 = bVar.b(this.f4463c);
                        hashSet.remove(cls);
                        this.f4461a.put(cls, b6);
                    } catch (Throwable th) {
                        throw new c(th);
                    }
                } else {
                    this.f4461a.get(cls);
                }
                Trace.endSection();
            } else {
                throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
            }
        }
    }
}
