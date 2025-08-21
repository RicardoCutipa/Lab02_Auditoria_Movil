package f3;

import android.content.Intent;
import android.view.View;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.shadow.service.fcmForPlugin;
import com.tencent.shadow.dynamic.host.EnterCallback;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1322a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1323b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1324c;

    public /* synthetic */ h(int i6, Object obj, Object obj2) {
        this.f1322a = i6;
        this.f1323b = obj;
        this.f1324c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1322a) {
            case 0:
                fcmForPlugin fcmforplugin = (fcmForPlugin) this.f1323b;
                int i6 = fcmForPlugin.f1052g;
                fcmforplugin.getClass();
                MyApplication.a().getBinder(fcmforplugin, (Intent) this.f1324c, fcmForPlugin.i());
                return;
            default:
                EnterCallback enterCallback = (EnterCallback) this.f1323b;
                View view = (View) this.f1324c;
                if (enterCallback != null) {
                    enterCallback.onShowLoadingView(view);
                    return;
                }
                return;
        }
    }
}
