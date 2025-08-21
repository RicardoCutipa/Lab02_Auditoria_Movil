package f3;

import android.content.Intent;
import com.nemo.vidmate.shadow.service.internel;
import com.nemo.vidmate.shadow.service.vidmate;
import com.tencent.shadow.dynamic.host.PluginLoaderImpl;
import com.tencent.shadow.dynamic.host.PluginProcessService;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements z3.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1325a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f1326b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ o4.a f1327c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f1328d;

    public /* synthetic */ i(c cVar, Intent intent, o4.a aVar, int i6) {
        this.f1325a = i6;
        this.f1328d = cVar;
        this.f1326b = intent;
        this.f1327c = aVar;
    }

    @Override // z3.c
    public final void accept(Object obj) {
        switch (this.f1325a) {
            case 0:
                Intent intent = this.f1326b;
                o4.a aVar = this.f1327c;
                PluginLoaderImpl pluginLoaderImpl = (PluginLoaderImpl) obj;
                int i6 = internel.f1053d;
                ((internel) this.f1328d).getClass();
                PluginProcessService.sPluginLoader.bindPluginServiceInPluginProcess(intent, new j(aVar), 1);
                return;
            default:
                Intent intent2 = this.f1326b;
                o4.a aVar2 = this.f1327c;
                PluginLoaderImpl pluginLoaderImpl2 = (PluginLoaderImpl) obj;
                int i7 = vidmate.f1057d;
                ((vidmate) this.f1328d).getClass();
                PluginProcessService.sPluginLoader.bindPluginServiceInPluginProcess(intent2, new l(aVar2), 1);
                return;
        }
    }
}
