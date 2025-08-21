package o;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public abstract class wp5 {
    public static final boolean a(PhotoInfo photoInfo, boolean z) {
        cr3.f(photoInfo, "<this>");
        if (photoInfo.getPhotoType() == GarbageType.TYPE_PHOTO) {
            return true;
        }
        if (!TextUtils.isEmpty(photoInfo.getPhotoPath())) {
            String photoPath = photoInfo.getPhotoPath();
            cr3.c(photoPath);
            return new File(photoPath).exists();
        } else if (!z && Build.VERSION.SDK_INT >= 30) {
            return true;
        } else {
            wo1 b = wo1.b(GlobalConfig.getAppContext(), Uri.parse(photoInfo.getUri()));
            if (b != null) {
                return b.a();
            }
            return false;
        }
    }
}
