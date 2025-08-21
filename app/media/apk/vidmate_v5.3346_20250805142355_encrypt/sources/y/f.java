package y;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import x.n;
import x.o;
/* compiled from: WorkContinuationImpl.java */
/* loaded from: classes.dex */
public final class f extends n {

    /* renamed from: j  reason: collision with root package name */
    public static final String f4699j = x.h.b("WorkContinuationImpl");

    /* renamed from: a  reason: collision with root package name */
    public final j f4700a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4701b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4702c;

    /* renamed from: d  reason: collision with root package name */
    public final List<? extends o> f4703d;
    public final ArrayList e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f4704f;

    /* renamed from: g  reason: collision with root package name */
    public final List<f> f4705g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f4706h;

    /* renamed from: i  reason: collision with root package name */
    public b f4707i;

    public f() {
        throw null;
    }

    public f(j jVar, String str, int i6, List list) {
        this.f4700a = jVar;
        this.f4701b = str;
        this.f4702c = i6;
        this.f4703d = list;
        this.f4705g = null;
        this.e = new ArrayList(list.size());
        this.f4704f = new ArrayList();
        for (int i7 = 0; i7 < list.size(); i7++) {
            String uuid = ((o) list.get(i7)).f4626a.toString();
            this.e.add(uuid);
            this.f4704f.add(uuid);
        }
    }

    public static boolean b(f fVar, HashSet hashSet) {
        hashSet.addAll(fVar.e);
        HashSet c6 = c(fVar);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (c6.contains((String) it.next())) {
                return true;
            }
        }
        List<f> list = fVar.f4705g;
        if (list != null && !list.isEmpty()) {
            for (f fVar2 : list) {
                if (b(fVar2, hashSet)) {
                    return true;
                }
            }
        }
        hashSet.removeAll(fVar.e);
        return false;
    }

    public static HashSet c(f fVar) {
        HashSet hashSet = new HashSet();
        List<f> list = fVar.f4705g;
        if (list != null && !list.isEmpty()) {
            for (f fVar2 : list) {
                hashSet.addAll(fVar2.e);
            }
        }
        return hashSet;
    }

    public final x.k a() {
        if (!this.f4706h) {
            h0.d dVar = new h0.d(this);
            ((j0.b) this.f4700a.f4717d).a(dVar);
            this.f4707i = dVar.f1785b;
        } else {
            x.h.a().c(f4699j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.e)), new Throwable[0]);
        }
        return this.f4707i;
    }
}
