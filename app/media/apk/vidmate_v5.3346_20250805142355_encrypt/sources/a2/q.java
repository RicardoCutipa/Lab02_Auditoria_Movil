package a2;

import j2.d0;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import u1.c;
/* compiled from: EventBus.java */
/* loaded from: classes.dex */
public final class q implements h2.d, h2.c {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f127a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public ArrayDeque f128b = new ArrayDeque();

    /* renamed from: c  reason: collision with root package name */
    public final Executor f129c;

    public q(c.ExecutorC0059c executorC0059c) {
        this.f129c = executorC0059c;
    }

    @Override // h2.d
    public final synchronized void a(Executor executor, h2.b bVar) {
        executor.getClass();
        if (!this.f127a.containsKey(u1.a.class)) {
            this.f127a.put(u1.a.class, new ConcurrentHashMap());
        }
        ((ConcurrentHashMap) this.f127a.get(u1.a.class)).put(bVar, executor);
    }

    @Override // h2.d
    public final synchronized void b(h2.b bVar) {
        bVar.getClass();
        if (!this.f127a.containsKey(u1.a.class)) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f127a.get(u1.a.class);
        concurrentHashMap.remove(bVar);
        if (concurrentHashMap.isEmpty()) {
            this.f127a.remove(u1.a.class);
        }
    }

    @Override // h2.d
    public final void c(d0 d0Var) {
        a(this.f129c, d0Var);
    }
}
