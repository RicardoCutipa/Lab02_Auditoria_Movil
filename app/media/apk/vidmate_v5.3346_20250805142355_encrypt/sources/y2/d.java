package y2;

import android.content.Intent;
import android.os.IBinder;
import com.nemo.vidmate.shadow.service.core;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.dynamic.host.PluginProcessService;
import java.lang.reflect.Method;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements z3.e, z3.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4776a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4777b;

    public /* synthetic */ d(int i6, Object obj) {
        this.f4776a = i6;
        this.f4777b = obj;
    }

    @Override // z3.c
    public final void accept(Object obj) {
        String str;
        Method[] methods;
        switch (this.f4776a) {
            case 1:
                boolean z5 = f3.c.f1314a;
                g3.c a6 = g3.c.a();
                a6.c("pluginInit", "what", "inited", "initVer", f3.c.b((PluginConfig) this.f4777b), "uuid", (String) obj);
                a6.d();
                return;
            case 2:
                IBinder iBinder = (IBinder) this.f4777b;
                IBinder iBinder2 = (IBinder) obj;
                int i6 = f3.f.f1318b;
                for (Method method : iBinder2.getClass().getMethods()) {
                    if ("registerCallbackIBinder".equals(method.getName())) {
                        method.invoke(iBinder2, iBinder);
                        return;
                    }
                }
                return;
            case 3:
                Long l6 = (Long) obj;
                core.f1050d.e((Intent) this.f4777b);
                return;
            default:
                core coreVar = (core) this.f4777b;
                Intent intent = (Intent) obj;
                o4.a<Intent> aVar = core.f1050d;
                if (intent != null) {
                    coreVar.getClass();
                    str = intent.getStringExtra("uuid");
                } else {
                    str = null;
                }
                f3.c.a(str, coreVar.partKey(), coreVar.getPPSOpt());
                PluginProcessService.sPluginLoaderSubject.g(new f3.a(1, coreVar, intent));
                return;
        }
    }

    @Override // z3.e
    public final boolean test(Object obj) {
        return ((String) this.f4777b).contains((String) obj);
    }
}
