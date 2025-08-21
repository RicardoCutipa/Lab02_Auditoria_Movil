package f3;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.update.a;
import com.tencent.shadow.core.common.BasePluginProcessService;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.dynamic.host.PluginProcessService;
import f4.r;
/* compiled from: AutoLoadPPS.java */
/* loaded from: classes.dex */
public abstract class c extends PluginProcessService {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1314a = false;

    /* renamed from: b  reason: collision with root package name */
    public static String f1315b;

    static {
        if (Build.VERSION.SDK_INT >= 27) {
            PluginProcessService.ppsOpt.slowDex = true;
        } else {
            PluginProcessService.ppsOpt.slowDex = false;
        }
    }

    @SuppressLint({"CheckResult"})
    public static synchronized void a(String str, final String str2, final BasePluginProcessService.PPSOpt pPSOpt) {
        synchronized (c.class) {
            if (f1314a) {
                return;
            }
            String str3 = f1315b;
            if (str3 != null) {
                str = str3;
            }
            if (TextUtils.isEmpty(str)) {
                str = e3.d.f1205h.getString("VidmateUUID", null);
            }
            final PluginConfig b6 = a.C0015a.f1061a.b(true);
            if (TextUtils.isEmpty(str) && b6 != null) {
                str = b6.UUID;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (f1315b == null) {
                f1315b = str;
            }
            f1314a = true;
            if (str != null) {
                f4.l lVar = new f4.l(new f4.k(str), new z3.d() { // from class: f3.b

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ boolean f1310a = false;

                    @Override // z3.d
                    public final Object apply(Object obj) {
                        boolean z5 = this.f1310a;
                        PluginConfig pluginConfig = PluginConfig.this;
                        String str4 = str2;
                        BasePluginProcessService.PPSOpt pPSOpt2 = pPSOpt;
                        String str5 = (String) obj;
                        if (z5 && BasePluginProcessService.getInstance() != null) {
                            ((c) BasePluginProcessService.getInstance()).e();
                        }
                        g3.c.a().c("pluginInit", "what", "begin", "initVer", c.b(pluginConfig), "uuid", str5);
                        PluginProcessService.loadPluginLoader(pluginConfig, str4, MyApplication.f1031g, pPSOpt2);
                        if (z5 && BasePluginProcessService.getInstance() != null) {
                            ((c) BasePluginProcessService.getInstance()).f();
                        }
                        g3.c.a().c("pluginInit", "what", "loaded", "initVer", c.b(pluginConfig), "uuid", str5);
                        PluginProcessService.callApplicationOnCreate(str4);
                        return str5;
                    }
                });
                v3.i iVar = n4.a.f3218b;
                if (iVar != null) {
                    r rVar = new r(lVar, iVar);
                    w3.b bVar = w3.a.f4582a;
                    if (bVar != null) {
                        new f4.l(rVar.f(bVar), new l.d(5)).d(new d4.f(new y2.d(1, b6), new l.d(6)));
                        return;
                    }
                    throw new NullPointerException("scheduler == null");
                }
                throw new NullPointerException("scheduler is null");
            }
            throw new NullPointerException("item is null");
        }
    }

    public static String b(PluginConfig pluginConfig) {
        PluginConfig.FileInfo fileInfo;
        if (pluginConfig != null && (fileInfo = pluginConfig.plugins.get("KEY_PLUGIN_PART_KEY")) != null) {
            return fileInfo.pluginVersion;
        }
        return "";
    }

    public abstract String c();

    public abstract void d();

    public void e() {
    }

    public void f() {
    }

    @Override // com.tencent.shadow.dynamic.host.PluginProcessService, android.app.Service
    public IBinder onBind(Intent intent) {
        String str;
        IBinder onBind = super.onBind(intent);
        if (intent != null) {
            str = intent.getStringExtra("uuid");
        } else {
            str = null;
        }
        a(str, partKey(), getPPSOpt());
        return onBind;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i6, int i7) {
        String str;
        if (intent != null) {
            str = intent.getStringExtra("uuid");
        } else {
            str = null;
        }
        a(str, partKey(), getPPSOpt());
        PluginProcessService.sPluginLoaderSubject.g(new a(0, this, intent));
        return super.onStartCommand(intent, i6, i7);
    }
}
