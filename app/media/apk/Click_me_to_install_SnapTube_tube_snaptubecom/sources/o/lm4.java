package o;

import android.content.Context;
import com.bumptech.glide.Registry;
import com.snaptube.imageloader.media.MediaFirstFrameModel;
import java.io.InputStream;
/* loaded from: classes3.dex */
public class lm4 extends v14 {
    @Override // o.v14
    public void a(Context context, com.bumptech.glide.a aVar, Registry registry) {
        registry.a(MediaFirstFrameModel.class, InputStream.class, new im4());
    }
}
