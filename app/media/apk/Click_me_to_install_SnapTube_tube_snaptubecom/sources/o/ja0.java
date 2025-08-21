package o;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.snaptube.ads.mraid.SnapAdConstants;
/* loaded from: classes.dex */
public final class ja0 implements oj6 {
    public final la0 a = new na0();

    @Override // o.oj6
    public /* bridge */ /* synthetic */ jj6 a(Object obj, int i, int i2, pj5 pj5Var) {
        return c(ha0.a(obj), i, i2, pj5Var);
    }

    @Override // o.oj6
    public /* bridge */ /* synthetic */ boolean b(Object obj, pj5 pj5Var) {
        return d(ha0.a(obj), pj5Var);
    }

    public jj6 c(ImageDecoder.Source source, int i, int i2, pj5 pj5Var) {
        Bitmap decodeBitmap;
        decodeBitmap = ImageDecoder.decodeBitmap(source, new bh1(i, i2, pj5Var));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + decodeBitmap.getWidth() + SnapAdConstants.KEY_X + decodeBitmap.getHeight() + "] for [" + i + SnapAdConstants.KEY_X + i2 + "]");
        }
        return new qa0(decodeBitmap, this.a);
    }

    public boolean d(ImageDecoder.Source source, pj5 pj5Var) {
        return true;
    }
}
