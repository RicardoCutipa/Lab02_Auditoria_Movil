package y2;

import com.tencent.shadow.dynamic.host.EnterCallback;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4786a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4787b;

    public /* synthetic */ g(int i6, Object obj) {
        this.f4786a = i6;
        this.f4787b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4786a) {
            case 0:
                f.f4785a.safeCall("doWork", null);
                return;
            default:
                EnterCallback enterCallback = (EnterCallback) this.f4787b;
                if (enterCallback != null) {
                    enterCallback.onCloseLoadingView();
                    return;
                }
                return;
        }
    }
}
