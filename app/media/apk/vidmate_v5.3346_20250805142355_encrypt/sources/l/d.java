package l;

import android.content.Intent;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.shadow.service.core;
import com.tencent.shadow.core.common.BasePluginProcessService;
import com.tencent.shadow.core.common.StatItem;
import com.tencent.shadow.dynamic.host.PluginProcessService;
import e3.a;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements z3.c, z3.a, z3.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2205a;

    public /* synthetic */ d(int i6) {
        this.f2205a = i6;
    }

    @Override // z3.c
    public final void accept(Object obj) {
        switch (this.f2205a) {
            case 1:
                Throwable th = (Throwable) obj;
                MyApplication myApplication = MyApplication.f1031g;
                return;
            case 6:
                Throwable th2 = (Throwable) obj;
                boolean z5 = f3.c.f1314a;
                g3.c a6 = g3.c.a();
                a6.c("pluginInit", "what", "failed", "throwable", th2, "at", th2.getStackTrace()[0]);
                a6.d();
                return;
            default:
                int i6 = f3.f.f1318b;
                ((Throwable) obj).printStackTrace();
                return;
        }
    }

    @Override // z3.d
    public final Object apply(Object obj) {
        String lambda$getLogData$2;
        switch (this.f2205a) {
            case 5:
                String str = (String) obj;
                boolean z5 = f3.c.f1314a;
                if (BasePluginProcessService.getInstance() != null) {
                    ((f3.c) BasePluginProcessService.getInstance()).d();
                }
                PluginProcessService.sPluginLoaderSubject.e(PluginProcessService.sPluginLoader);
                return str;
            case 6:
            case 7:
            default:
                lambda$getLogData$2 = StatItem.lambda$getLogData$2((StringBuilder) obj);
                return lambda$getLogData$2;
            case 8:
                Intent intent = (Intent) obj;
                o4.a<Intent> aVar = core.f1050d;
                return intent.getBooleanExtra("quick_search", true) + intent.getStringExtra("language");
            case 9:
                return ((Map) obj).entrySet();
        }
    }

    @Override // z3.a
    public final void run() {
        int i6 = a.C0018a.f1194b;
    }
}
