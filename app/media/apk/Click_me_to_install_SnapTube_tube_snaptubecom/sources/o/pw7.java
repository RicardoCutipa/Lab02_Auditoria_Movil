package o;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
/* loaded from: classes4.dex */
public abstract class pw7 {
    public static final int a = PhoenixApplication.y().getResources().getDimensionPixelOffset(R.dimen.web_tab_width);
    public static final int b = PhoenixApplication.y().getResources().getDimensionPixelOffset(R.dimen.web_tab_height);

    public static final Bitmap a(View view) {
        cr3.f(view, "<this>");
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            int i = a;
            return b(view, i, (i / view.getWidth()) * view.getHeight(), Bitmap.Config.RGB_565);
        }
        return null;
    }

    public static final Bitmap b(View view, float f, float f2, Bitmap.Config config) {
        cr3.f(view, "<this>");
        cr3.f(config, "config");
        if (!view.isDrawingCacheEnabled()) {
            view.setDrawingCacheEnabled(true);
        }
        view.setLayerType(2, null);
        Bitmap createBitmap = Bitmap.createBitmap((int) f, (int) f2, config);
        cr3.e(createBitmap, "createBitmap(targetWidth…etHeight.toInt(), config)");
        createBitmap.eraseColor(-1);
        Canvas canvas = new Canvas(createBitmap);
        int left = view.getLeft();
        int top = view.getTop();
        int save = canvas.save();
        canvas.translate(-left, -top);
        if (view.getWidth() != 0 && view.getHeight() != 0) {
            canvas.scale(f / view.getWidth(), f2 / view.getHeight(), left, top);
            view.draw(canvas);
            canvas.restoreToCount(save);
            Paint paint = new Paint();
            paint.setColor(0);
            canvas.drawRect(0.0f, 0.0f, 1.0f, f2, paint);
            canvas.drawRect(f - 1.0f, 0.0f, f, f2, paint);
            canvas.drawRect(0.0f, 0.0f, f, 1.0f, paint);
            canvas.drawRect(0.0f, f2 - 1.0f, f, f2, paint);
            canvas.setBitmap(null);
        }
        return createBitmap;
    }
}
