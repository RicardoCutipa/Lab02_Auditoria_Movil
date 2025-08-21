package o;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.View;
/* loaded from: classes3.dex */
public final class di0 implements n8 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(vu2 vu2Var, Bitmap bitmap, Activity activity, Handler handler, int i) {
        cr3.f(vu2Var, "$callback");
        cr3.f(bitmap, "$bitmap");
        cr3.f(activity, "$activity");
        cr3.f(handler, "$callbackHandler");
        if (i == 0) {
            vu2Var.invoke(bitmap);
        } else {
            new if1().a(activity, handler, vu2Var);
        }
    }

    @Override // o.n8
    public void a(final Activity activity, final Handler handler, final vu2 vu2Var) {
        cr3.f(activity, "activity");
        cr3.f(handler, "callbackHandler");
        cr3.f(vu2Var, "callback");
        View decorView = activity.getWindow().getDecorView();
        cr3.e(decorView, "activity.window.decorView");
        final Bitmap createBitmap = Bitmap.createBitmap(decorView.getWidth(), decorView.getHeight(), Bitmap.Config.RGB_565);
        cr3.e(createBitmap, "createBitmap(decorView.w…t, Bitmap.Config.RGB_565)");
        PixelCopy.request(activity.getWindow(), createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: o.ci0
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                di0.c(vu2.this, createBitmap, activity, handler, i);
            }
        }, handler);
    }
}
