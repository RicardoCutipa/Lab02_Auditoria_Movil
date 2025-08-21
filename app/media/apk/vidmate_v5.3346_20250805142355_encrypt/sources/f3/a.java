package f3;

import android.content.Intent;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.nemo.vidmate.common.update.core.CheckParams;
import com.nemo.vidmate.shadow.service.core;
import com.tencent.shadow.core.host.EventHandler;
import com.tencent.shadow.core.host.HostBridgeHub;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.dynamic.host.PluginLoaderImpl;
import f4.e;
import k3.f;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements z3.c, v3.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1307a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1308b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1309c;

    public /* synthetic */ a(int i6, Object obj, Object obj2) {
        this.f1307a = i6;
        this.f1309c = obj;
        this.f1308b = obj2;
    }

    public final void a(e.a aVar) {
        Object obj;
        switch (this.f1307a) {
            case 2:
                k3.f fVar = (k3.f) this.f1309c;
                PluginConfig pluginConfig = (PluginConfig) this.f1308b;
                y4.f.f(fVar, "this$0");
                y4.f.f(pluginConfig, "$runningConfig");
                boolean z5 = j3.c.f2079a;
                if (!j3.c.b(fVar.f2151a, 200)) {
                    aVar.a(new RuntimeException("DiskNotEnough"));
                    return;
                }
                k3.h hVar = new k3.h();
                hVar.f1129c = "vidmate";
                hVar.f1130d = "com.video.fun.app";
                hVar.f1133h = "47000";
                HostBridgeHub hostBridgeHub = HostBridgeHub.INSTANCE;
                EventHandler hostHandler = hostBridgeHub.getHostHandler();
                if (hostHandler == null || (obj = hostHandler.onCall("isSupport64bit", null)) == null) {
                    obj = Boolean.FALSE;
                }
                if (((Boolean) obj).booleanValue()) {
                    EventHandler hostHandler2 = hostBridgeHub.getHostHandler();
                    hVar.f1134i = (String) ((hostHandler2 == null || (r1 = hostHandler2.onCall("getAbi", null)) == null) ? "" : "");
                } else {
                    hVar.f1134i = "";
                }
                long a6 = j3.d.a(pluginConfig);
                long f6 = j3.c.f(e3.d.f1204g.getString("KEY_CANNOT_UPDATE_VERSION", ""));
                String str = "5.3346";
                if (a6 > f6) {
                    String valueOf = String.valueOf(a6);
                    if (valueOf != null) {
                        str = j3.c.g(valueOf);
                    }
                    y4.f.f(str, "<set-?>");
                    hVar.f1132g = str;
                    hVar.f1136k = str;
                } else {
                    String valueOf2 = String.valueOf(f6);
                    if (valueOf2 != null) {
                        str = j3.c.g(valueOf2);
                    }
                    y4.f.f(str, "<set-?>");
                    hVar.f1132g = str;
                    hVar.f1136k = str;
                }
                j3.c.f2080b.c("pluginUpdate", "what", CheckParams.TRIGGER_START, "cannotUpdateVer", Long.valueOf(f6), "checkVersion", hVar.f1132g, "abi", hVar.f1134i);
                l3.b bVar = new l3.b();
                c1.a aVar2 = c1.a.f359h;
                f.a aVar3 = new f.a(hVar, aVar);
                if (!bVar.f2253a) {
                    bVar.f2253a = true;
                    String str2 = hVar.f1132g;
                    o3.c l6 = u1.a.l(hVar.f1128b);
                    l6.f3211g.put("Accept-Encoding", "gzip");
                    l6.c("pver", str2);
                    l6.c("hver", hVar.f1133h);
                    l6.c("appver", hVar.f1136k);
                    l6.c("abi", hVar.f1134i);
                    l6.c("apkver", "53346");
                    l6.c("pkg", hVar.f1130d);
                    l6.c("pf", AbstractSpiCall.ANDROID_CLIENT_TYPE);
                    if (e5.i.A(hVar.f1135j, "host")) {
                        l6.c("ishost", "1");
                        l6.c("ver", hVar.f1132g);
                    } else {
                        l6.c("isplugin", "1");
                    }
                    l6.c("pkg_sub_type", "shadow");
                    l6.c("anm", hVar.f1131f);
                    l6.f3212h = 0;
                    l6.f3208c = new l3.a(bVar, aVar3, hVar);
                    o3.g gVar = (o3.g) l6.a();
                    bVar.f2253a = false;
                    try {
                        d3.b p2 = aVar2.p(gVar);
                        p2.f1144i = hVar.f1129c;
                        aVar3.b(hVar, p2);
                        return;
                    } catch (Exception e) {
                        aVar3.a(hVar, e);
                        return;
                    }
                }
                return;
            default:
                d3.b bVar2 = (d3.b) this.f1309c;
                k3.f fVar2 = (k3.f) this.f1308b;
                y4.f.f(bVar2, "$newPluginInfo");
                y4.f.f(fVar2, "this$0");
                m3.b bVar3 = new m3.b(bVar2, e3.d.f1199a.getAbsolutePath());
                bVar3.f2515p = new k3.g(bVar2, fVar2, aVar);
                bVar3.c();
                return;
        }
    }

    @Override // z3.c
    public final void accept(Object obj) {
        switch (this.f1307a) {
            case 0:
                c cVar = (c) this.f1309c;
                Intent intent = (Intent) this.f1308b;
                PluginLoaderImpl pluginLoaderImpl = (PluginLoaderImpl) obj;
                String c6 = cVar.c();
                if (!c6.isEmpty()) {
                    intent.setClassName(cVar, c6);
                    pluginLoaderImpl.startPluginService(intent);
                    return;
                }
                return;
            default:
                core coreVar = (core) this.f1309c;
                Intent intent2 = (Intent) this.f1308b;
                o4.a<Intent> aVar = core.f1050d;
                coreVar.getClass();
                intent2.setClassName(coreVar, "com.nemo.vidmate.pushmsg.VidmateService");
                ((PluginLoaderImpl) obj).startPluginService(intent2);
                return;
        }
    }
}
