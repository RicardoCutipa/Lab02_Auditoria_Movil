package o;

import com.dayuwuxian.safebox.bean.MediaFile;
import com.wandoujia.base.utils.MediaScanUtil;
/* loaded from: classes2.dex */
public abstract class am4 {
    public static final int a(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return 0;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    public static final MediaFile b(String str) {
        cr3.f(str, "<this>");
        MediaFile mediaFile = new MediaFile();
        mediaFile.F(str);
        mediaFile.K(rh2.b(str));
        mediaFile.B(di2.H(str));
        mediaFile.L(a(MediaScanUtil.d(str)));
        mediaFile.H(str);
        return mediaFile;
    }
}
