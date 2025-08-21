package o;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.View;
import android.view.ViewParent;
/* loaded from: classes3.dex */
public final class ai0 implements n8 {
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
        Object b;
        cr3.f(activity, "activity");
        cr3.f(handler, "callbackHandler");
        cr3.f(vu2Var, "callback");
        View decorView = activity.getWindow().getDecorView();
        cr3.e(decorView, "activity.window.decorView");
        final Bitmap createBitmap = Bitmap.createBitmap(decorView.getWidth(), decorView.getHeight(), Bitmap.Config.RGB_565);
        cr3.e(createBitmap, "createBitmap(decorView.w…t, Bitmap.Config.RGB_565)");
        ViewParent parent = decorView.getParent();
        cr3.e(parent, "decorView.parent");
        b = p8.b(parent, "mSurface");
        if (b instanceof Surface) {
            Surface surface = (Surface) b;
            if (surface.isValid()) {
                PixelCopy.request(surface, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: o.zh0
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i) {
                        ai0.c(vu2.this, createBitmap, activity, handler, i);
                    }
                }, handler);
                return;
            }
        }
        new if1().a(activity, handler, vu2Var);
    }
}
