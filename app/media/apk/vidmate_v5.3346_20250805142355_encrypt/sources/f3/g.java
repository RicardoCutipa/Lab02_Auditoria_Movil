package f3;

import android.content.Intent;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.shadow.service.fcmForPlugin;
import com.tencent.shadow.core.common.InstalledApk;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.core.manager.installplugin.UnpackManager;
import com.tencent.shadow.core.manager.installplugin.encrypt.DecryptManager;
import com.tencent.shadow.dynamic.host.EnterCallback;
import java.io.File;
import java.io.IOException;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1319a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1320b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1321c;

    public /* synthetic */ g(int i6, Object obj, Object obj2) {
        this.f1319a = i6;
        this.f1320b = obj;
        this.f1321c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int length;
        switch (this.f1319a) {
            case 0:
                fcmForPlugin fcmforplugin = (fcmForPlugin) this.f1320b;
                int i6 = fcmForPlugin.f1052g;
                fcmforplugin.getClass();
                MyApplication.a().getBinder(fcmforplugin, (Intent) this.f1321c, fcmForPlugin.i());
                return;
            case 1:
                com.nemo.vidmate.update.b bVar = (com.nemo.vidmate.update.b) this.f1320b;
                x4.l lVar = (x4.l) this.f1321c;
                y4.f.f(bVar, "this$0");
                DecryptManager.INSTANCE.register("xor", new a3.a());
                boolean z5 = j3.c.f2079a;
                bVar.f2078c = j3.c.e(e3.d.f1200b);
                e3.d.f1205h.edit().putString("hostVersion", "47000").apply();
                g3.c cVar = j3.c.f2080b;
                cVar.c("pluginRun", "what", "beginPrepare", "version", j3.d.b(bVar.f2078c));
                if (bVar.f2078c != null) {
                    int i7 = e3.d.f1205h.getInt("KEY_LAST_HOST_VERSION", -1);
                    if (47000 != i7) {
                        cVar.c("pluginRun", "what", "pluginReset", "appVersionFrom", Integer.valueOf(i7));
                        try {
                            bVar.f();
                            if (e3.d.f1199a.exists()) {
                                e3.d.f1199a.delete();
                            }
                            if (e3.d.f1201c.exists()) {
                                e3.d.f1201c.delete();
                            }
                            PluginConfig e = j3.c.e(e3.d.f1202d);
                            if (e != null) {
                                e3.d.f1202d.delete();
                                bVar.f1062d.deletePlugin(e, "vidmate");
                            }
                        } catch (Exception e6) {
                            e6.printStackTrace();
                            g3.c cVar2 = j3.c.f2080b;
                            cVar2.c("pluginRun", "what", "hostUpdateDeleteRunningFailed", "versionFrom", Integer.valueOf(i7), "versionTo", 47000, "reason", e6.toString(), "at", e6.getStackTrace()[0]);
                            cVar2.d();
                        }
                        e3.d.f1205h.edit().putInt("KEY_LAST_HOST_VERSION", 47000).apply();
                    } else {
                        long a6 = j3.d.a(bVar.f2078c);
                        if (a6 < 47000 || a6 < 53346) {
                            try {
                                PluginConfig a7 = j3.c.a(bVar.f2077b);
                                if (a6 < j3.d.a(a7)) {
                                    cVar.c("pluginRun", "what", "hostUpdate", "versionFrom", Long.valueOf(a6), "versionTo", Long.valueOf(j3.d.a(a7)));
                                    bVar.f();
                                    cVar.c("pluginRun", "what", "hostUpdateDeleteSuccess", "versionFrom", Long.valueOf(a6));
                                }
                            } catch (Exception e7) {
                                e7.printStackTrace();
                                g3.c cVar3 = j3.c.f2080b;
                                cVar3.c("pluginRun", "what", "hostUpdateDeleteFailed", "versionFrom", Long.valueOf(a6), "reason", e7.toString(), "at", e7.getStackTrace()[0]);
                                cVar3.d();
                            }
                        }
                    }
                } else {
                    e3.d.f1205h.edit().putInt("KEY_LAST_HOST_VERSION", 47000).apply();
                }
                if (e3.d.f1200b.exists() && !e3.d.e.exists()) {
                    PluginConfig pluginConfig = bVar.f2078c;
                    if (pluginConfig != null) {
                        e3.d.f1204g.edit().putString("KEY_CANNOT_UPDATE_VERSION", j3.d.b(pluginConfig)).apply();
                    }
                    bVar.g("runningConfigFileButNotOk", true);
                } else {
                    try {
                        if (!e3.d.f1202d.exists()) {
                            e = new j3.b(e3.d.f1202d.getName() + " not exist");
                        } else {
                            PluginConfig e8 = j3.c.e(e3.d.f1202d);
                            long max = Math.max(Math.max(j3.d.a(bVar.f2078c), 47000L), 53346L);
                            long a8 = j3.d.a(e8);
                            if (a8 <= max) {
                                e3.d.f1202d.delete();
                                bVar.f1062d.deletePlugin(e8, "vidmate");
                                j3.c.f2080b.c("pluginRun", "discardDownloaded", "biggerVer", Long.valueOf(max), "discardVer", Long.valueOf(a8));
                                e = new j3.b("discard downloaded plugin, version=" + a8);
                            } else {
                                bVar.f1065h = e8;
                                bVar.f();
                                r5.c.g(e3.d.f1202d, e3.d.f1200b);
                                bVar.f1064g = bVar.f2078c;
                                bVar.f2078c = e8;
                                if (!e3.d.e.exists()) {
                                    try {
                                        e3.d.e.createNewFile();
                                    } catch (IOException e9) {
                                        e9.printStackTrace();
                                    }
                                }
                                e = null;
                                bVar.f1065h = null;
                                bVar.e = "newPlugin";
                                j3.c.f2080b.c("pluginRun", "what", "useNewPlugin", "versionTo", Long.valueOf(a8), "versionFrom", j3.d.b(bVar.f1064g));
                            }
                        }
                    } catch (Exception e10) {
                        e = e10;
                    }
                    if (e != null) {
                        if (!(e instanceof j3.b)) {
                            g3.c cVar4 = j3.c.f2080b;
                            Object[] objArr = new Object[8];
                            objArr[0] = "what";
                            objArr[1] = "useNewPluginFailed";
                            objArr[2] = "reason";
                            objArr[3] = e;
                            objArr[4] = "at";
                            StringBuilder sb = new StringBuilder();
                            if (e.getStackTrace().length >= 3) {
                                length = 3;
                            } else {
                                length = e.getStackTrace().length;
                            }
                            for (int i8 = 0; i8 < length; i8++) {
                                sb.append(e.getStackTrace()[i8].toString() + ' ');
                            }
                            String sb2 = sb.toString();
                            y4.f.e(sb2, "toString(...)");
                            objArr[5] = sb2;
                            objArr[6] = "versionNewPlugin";
                            objArr[7] = j3.d.b(bVar.f1065h);
                            cVar4.c("pluginRun", objArr);
                            j3.c.f2080b.d();
                        }
                        if (!e3.d.f1200b.exists()) {
                            bVar.g("normal", false);
                        } else {
                            bVar.e = "current";
                        }
                    }
                }
                PluginConfig pluginConfig2 = bVar.f2078c;
                if (!j3.c.f2079a && pluginConfig2 != null) {
                    InstalledApk installedApk = UnpackManager.getInstalledApk(bVar.f2077b, pluginConfig2, "vidmate");
                    y4.f.c(installedApk);
                    j3.c.f2079a = new File(installedApk.oDexPath, "odexDone").exists();
                }
                MyApplication.f1035k = !j3.c.f2079a;
                g3.c cVar5 = j3.c.f2080b;
                cVar5.c("pluginRun", "what", "finishPrepare", "runFrom", bVar.e, "versionLast", j3.d.b(bVar.f1064g));
                cVar5.d();
                if (lVar != null) {
                    if (e3.d.f1200b.exists() && pluginConfig2 != null) {
                        lVar.a(Boolean.TRUE);
                        return;
                    } else {
                        lVar.a(Boolean.FALSE);
                        return;
                    }
                }
                return;
            default:
                EnterCallback enterCallback = (EnterCallback) this.f1320b;
                com.nemo.vidmate.update.b bVar2 = (com.nemo.vidmate.update.b) this.f1321c;
                y4.f.f(bVar2, "this$0");
                if (enterCallback != null) {
                    enterCallback.onEnterComplete();
                }
                bVar2.f1066i.postDelayed(new j3.f(0, bVar2), 120000L);
                return;
        }
    }
}
