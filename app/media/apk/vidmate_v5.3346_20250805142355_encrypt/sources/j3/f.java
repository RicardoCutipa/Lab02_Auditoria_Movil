package j3;

import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.dynamic.host.EnterCallback;
import com.tencent.shadow.dynamic.impl.MyPluginManager;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2086a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2087b;

    public /* synthetic */ f(int i6, Object obj) {
        this.f2086a = i6;
        this.f2087b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2086a) {
            case 0:
                com.nemo.vidmate.update.b bVar = (com.nemo.vidmate.update.b) this.f2087b;
                y4.f.f(bVar, "this$0");
                if (bVar.f2078c != null) {
                    k3.f fVar = bVar.f1063f;
                    PluginConfig pluginConfig = bVar.f2078c;
                    y4.f.c(pluginConfig);
                    fVar.a(pluginConfig);
                    return;
                }
                return;
            default:
                MyPluginManager.lambda$enter$0((EnterCallback) this.f2087b);
                return;
        }
    }
}
