package rx.subjects;

import java.util.ArrayList;
import o.b62;
import o.fr7;
import o.w3;
import rx.c;
import rx.internal.operators.NotificationLite;
import rx.subjects.SubjectSubscriptionManager;
/* loaded from: classes5.dex */
public final class a extends fr7 {
    public static final Object[] c = new Object[0];
    public final SubjectSubscriptionManager b;

    /* renamed from: rx.subjects.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0601a implements w3 {
        public final /* synthetic */ SubjectSubscriptionManager a;

        public C0601a(SubjectSubscriptionManager subjectSubscriptionManager) {
            this.a = subjectSubscriptionManager;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(SubjectSubscriptionManager.c cVar) {
            cVar.b(this.a.getLatest());
        }
    }

    public a(c.a aVar, SubjectSubscriptionManager subjectSubscriptionManager) {
        super(aVar);
        this.b = subjectSubscriptionManager;
    }

    public static a W0() {
        return X0(null, false);
    }

    public static a X0(Object obj, boolean z) {
        SubjectSubscriptionManager subjectSubscriptionManager = new SubjectSubscriptionManager();
        if (z) {
            subjectSubscriptionManager.setLatest(NotificationLite.h(obj));
        }
        C0601a c0601a = new C0601a(subjectSubscriptionManager);
        subjectSubscriptionManager.onAdded = c0601a;
        subjectSubscriptionManager.onTerminated = c0601a;
        return new a(subjectSubscriptionManager, subjectSubscriptionManager);
    }

    @Override // o.qd5
    public void onCompleted() {
        if (this.b.getLatest() == null || this.b.active) {
            Object b = NotificationLite.b();
            for (SubjectSubscriptionManager.c cVar : this.b.terminate(b)) {
                cVar.d(b);
            }
        }
    }

    @Override // o.qd5
    public void onError(Throwable th) {
        if (this.b.getLatest() == null || this.b.active) {
            Object c2 = NotificationLite.c(th);
            ArrayList arrayList = null;
            for (SubjectSubscriptionManager.c cVar : this.b.terminate(c2)) {
                try {
                    cVar.d(c2);
                } catch (Throwable th2) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
            b62.d(arrayList);
        }
    }

    @Override // o.qd5
    public void onNext(Object obj) {
        if (this.b.getLatest() == null || this.b.active) {
            Object h = NotificationLite.h(obj);
            for (SubjectSubscriptionManager.c cVar : this.b.next(h)) {
                cVar.d(h);
            }
        }
    }
}
