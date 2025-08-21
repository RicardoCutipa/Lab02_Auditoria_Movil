package o;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
/* loaded from: classes.dex */
public class w90 implements yj6 {
    public final Bitmap.CompressFormat a;
    public final int b;

    public w90() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // o.yj6
    public jj6 a(jj6 jj6Var, pj5 pj5Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) jj6Var.get()).compress(this.a, this.b, byteArrayOutputStream);
        jj6Var.c();
        return new bf0(byteArrayOutputStream.toByteArray());
    }

    public w90(Bitmap.CompressFormat compressFormat, int i) {
        this.a = compressFormat;
        this.b = i;
    }
}
