package y2;

import android.content.Intent;
import com.nemo.vidmate.shadow.service.remote;
import com.tencent.shadow.dynamic.host.PluginLoaderImpl;
import com.tencent.shadow.dynamic.host.PluginProcessService;
import f3.k;
import java.lang.Thread;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements z3.a, z3.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f4773a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4774b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f4775c;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3) {
        this.f4773a = obj;
        this.f4774b = obj2;
        this.f4775c = obj3;
    }

    @Override // z3.c
    public final void accept(Object obj) {
        remote remoteVar = (remote) this.f4773a;
        PluginLoaderImpl pluginLoaderImpl = (PluginLoaderImpl) obj;
        int i6 = remote.f1055d;
        remoteVar.getClass();
        PluginProcessService.sPluginLoader.bindPluginServiceInPluginProcess((Intent) this.f4774b, new k(remoteVar, (o4.a) this.f4775c), 1);
    }

    @Override // z3.a
    public final void run() {
        ((Thread.UncaughtExceptionHandler) this.f4773a).uncaughtException((Thread) this.f4774b, (Throwable) this.f4775c);
    }
}
