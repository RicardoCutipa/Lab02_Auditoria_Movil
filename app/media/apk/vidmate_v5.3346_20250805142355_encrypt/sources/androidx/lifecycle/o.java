package androidx.lifecycle;

import java.util.HashMap;
/* compiled from: ViewModelStore.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, n> f194a = new HashMap<>();

    public final void a() {
        for (n nVar : this.f194a.values()) {
            nVar.a();
        }
        this.f194a.clear();
    }
}
