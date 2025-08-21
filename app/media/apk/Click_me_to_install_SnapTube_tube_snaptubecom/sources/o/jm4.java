package o;

import com.snaptube.imageloader.media.MediaFirstFrameModel;
import o.cv4;
/* loaded from: classes3.dex */
public class jm4 implements cv4 {
    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(MediaFirstFrameModel mediaFirstFrameModel, int i, int i2, pj5 pj5Var) {
        if (mediaFirstFrameModel.e()) {
            return new cv4.a(mediaFirstFrameModel, new lv(mediaFirstFrameModel));
        }
        return new cv4.a(mediaFirstFrameModel, new mn8(mediaFirstFrameModel));
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(MediaFirstFrameModel mediaFirstFrameModel) {
        return true;
    }
}
