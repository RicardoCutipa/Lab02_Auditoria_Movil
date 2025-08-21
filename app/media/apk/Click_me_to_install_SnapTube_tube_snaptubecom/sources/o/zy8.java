package o;

import okio.ByteString;
/* loaded from: classes5.dex */
public abstract class zy8 {
    public void onClosed(xy8 xy8Var, int i, String str) {
        cr3.f(xy8Var, "webSocket");
        cr3.f(str, "reason");
    }

    public void onClosing(xy8 xy8Var, int i, String str) {
        cr3.f(xy8Var, "webSocket");
        cr3.f(str, "reason");
    }

    public void onFailure(xy8 xy8Var, Throwable th, gk6 gk6Var) {
        cr3.f(xy8Var, "webSocket");
        cr3.f(th, "t");
    }

    public void onMessage(xy8 xy8Var, String str) {
        cr3.f(xy8Var, "webSocket");
        cr3.f(str, "text");
    }

    public void onOpen(xy8 xy8Var, gk6 gk6Var) {
        cr3.f(xy8Var, "webSocket");
        cr3.f(gk6Var, "response");
    }

    public void onMessage(xy8 xy8Var, ByteString byteString) {
        cr3.f(xy8Var, "webSocket");
        cr3.f(byteString, "bytes");
    }
}
