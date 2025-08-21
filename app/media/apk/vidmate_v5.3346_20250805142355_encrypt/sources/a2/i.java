package a2;

import android.content.Context;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* compiled from: ComponentRuntime.java */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements l2.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f111a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f112b;

    public /* synthetic */ i(int i6, Object obj) {
        this.f111a = i6;
        this.f112b = obj;
    }

    @Override // l2.a
    public final Object get() {
        i2.d dVar;
        switch (this.f111a) {
            case 0:
                HashSet hashSet = new HashSet();
                for (r rVar : (Set) this.f112b) {
                    hashSet.add(rVar.get());
                }
                return Collections.unmodifiableSet(hashSet);
            default:
                Context context = (Context) this.f112b;
                synchronized (i2.d.class) {
                    if (i2.d.f1897b == null) {
                        i2.d.f1897b = new i2.d(context);
                    }
                    dVar = i2.d.f1897b;
                }
                return dVar;
        }
    }
}
