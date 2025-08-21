package b3;

import android.view.View;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.host.MainActivity;
import com.tencent.shadow.dynamic.host.EnterCallback;
import y2.e;
/* compiled from: MainActivity.java */
/* loaded from: classes.dex */
public final class a implements EnterCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity f326a;

    public a(MainActivity mainActivity) {
        this.f326a = mainActivity;
    }

    @Override // com.tencent.shadow.dynamic.host.EnterCallback
    public final void onBeforeEnter() {
    }

    @Override // com.tencent.shadow.dynamic.host.EnterCallback
    public final void onCloseLoadingView() {
    }

    @Override // com.tencent.shadow.dynamic.host.EnterCallback
    public final void onEnterComplete() {
        e eVar = this.f326a.f1048a;
        if (eVar != null) {
            eVar.a(80, false);
        }
    }

    @Override // com.tencent.shadow.dynamic.host.EnterCallback
    public final void onShowLoadingView(View view) {
        e eVar = this.f326a.f1048a;
        if (eVar != null) {
            eVar.a(MyApplication.f1031g.getSharedPreferences("shadow", 0).getInt("loadProgress", 0), true);
        }
    }
}
