package o;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.view.View;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes3.dex */
public abstract class j78 {
    public static Context a;

    public static final Context a() {
        Context context = a;
        if (context != null) {
            return context;
        }
        cr3.w("appContext");
        return null;
    }

    public static final boolean b(View view, float f) {
        cr3.f(view, "<this>");
        try {
            if (!view.isShown()) {
                return false;
            }
            Rect rect = new Rect();
            if (!view.getGlobalVisibleRect(rect)) {
                return false;
            }
            if ((rect.right - rect.left) * (rect.bottom - rect.top) <= view.getWidth() * view.getHeight() * f) {
                return false;
            }
            return true;
        } catch (Exception e) {
            ProductionEnv.w("ImpressionTrackerRandy isVisibleOnScreen: ", e);
            return false;
        }
    }

    public static /* synthetic */ boolean c(View view, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        return b(view, f);
    }

    public static final void d(Context context) {
        cr3.f(context, "<set-?>");
        a = context;
    }

    public static final Message e(Message message, int i, Object obj) {
        cr3.f(message, "<this>");
        message.what = i;
        message.obj = obj;
        return message;
    }
}
