package androidx.work;

import android.net.Uri;
import h0.o;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import x.e;
import x.p;
import x.q;
/* loaded from: classes.dex */
public final class WorkerParameters {

    /* renamed from: a  reason: collision with root package name */
    public UUID f209a;

    /* renamed from: b  reason: collision with root package name */
    public b f210b;

    /* renamed from: c  reason: collision with root package name */
    public Executor f211c;

    /* renamed from: d  reason: collision with root package name */
    public q f212d;
    public e e;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public List<String> f213a = Collections.emptyList();

        /* renamed from: b  reason: collision with root package name */
        public List<Uri> f214b = Collections.emptyList();
    }

    public WorkerParameters(UUID uuid, b bVar, List list, ExecutorService executorService, p pVar, o oVar) {
        this.f209a = uuid;
        this.f210b = bVar;
        new HashSet(list);
        this.f211c = executorService;
        this.f212d = pVar;
        this.e = oVar;
    }
}
