package u2;

import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import s1.u;
/* compiled from: ConfigGetParameterHandler.java */
/* loaded from: classes.dex */
public final class e {
    public static final /* synthetic */ int e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f4519a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    public final Executor f4520b;

    /* renamed from: c  reason: collision with root package name */
    public final c f4521c;

    /* renamed from: d  reason: collision with root package name */
    public final c f4522d;

    static {
        Charset.forName("UTF-8");
        Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public e(ExecutorService executorService, c cVar, c cVar2) {
        this.f4520b = executorService;
        this.f4521c = cVar;
        this.f4522d = cVar2;
    }

    public static d a(c cVar) {
        synchronized (cVar) {
            u uVar = cVar.f4512c;
            if (uVar != null && uVar.n()) {
                return (d) cVar.f4512c.j();
            }
            try {
                return (d) c.a(cVar.b(), TimeUnit.SECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                return null;
            }
        }
    }
}
