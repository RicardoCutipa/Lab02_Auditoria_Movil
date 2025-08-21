package com.mbridge.msdk.e.a;

import com.mbridge.msdk.e.a.b;
import com.mbridge.msdk.e.a.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ab implements p.a {
    private final t b;
    private final c d;
    private final BlockingQueue<p<?>> e;
    private final Map<String, List<p<?>>> a = new HashMap();
    private final q c = null;

    public ab(c cVar, BlockingQueue<p<?>> blockingQueue, t tVar) {
        this.b = tVar;
        this.d = cVar;
        this.e = blockingQueue;
    }

    @Override // com.mbridge.msdk.e.a.p.a
    public final void a(p<?> pVar, r<?> rVar) {
        List<p<?>> remove;
        b.a aVar = rVar.b;
        if (aVar != null && !aVar.a(System.currentTimeMillis())) {
            String j = pVar.j();
            synchronized (this) {
                remove = this.a.remove(j);
            }
            if (remove != null) {
                for (p<?> pVar2 : remove) {
                    this.b.a(pVar2, rVar);
                }
                return;
            }
            return;
        }
        a(pVar);
    }

    public final synchronized boolean b(p<?> pVar) {
        try {
            String j = pVar.j();
            if (this.a.containsKey(j)) {
                List<p<?>> list = this.a.get(j);
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(pVar);
                this.a.put(j, list);
                return true;
            }
            this.a.put(j, null);
            pVar.a((p.a) this);
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.mbridge.msdk.e.a.p.a
    public final synchronized void a(p<?> pVar) {
        BlockingQueue<p<?>> blockingQueue;
        try {
            String j = pVar.j();
            List<p<?>> remove = this.a.remove(j);
            if (remove != null && !remove.isEmpty()) {
                p<?> remove2 = remove.remove(0);
                this.a.put(j, remove);
                remove2.a((p.a) this);
                q qVar = this.c;
                if (qVar != null) {
                    qVar.c(remove2);
                } else if (this.d != null && (blockingQueue = this.e) != null) {
                    try {
                        blockingQueue.put(remove2);
                    } catch (InterruptedException e) {
                        aa.c("Couldn't add request to queue. %s", e.toString());
                        Thread.currentThread().interrupt();
                        this.d.a();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
