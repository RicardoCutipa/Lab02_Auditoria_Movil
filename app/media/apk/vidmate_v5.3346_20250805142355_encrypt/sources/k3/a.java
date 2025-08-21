package k3;
/* compiled from: PluginApkUpdater.kt */
/* loaded from: classes.dex */
public final class a extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str) {
        super(str);
        y4.f.f(str, "msg");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, Exception exc) {
        super(exc != null ? exc.getMessage() : null);
        y4.f.f(str, "errorCode");
    }
}
