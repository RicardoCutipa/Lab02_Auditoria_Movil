package o;

import android.os.Build;
import android.os.ParcelFileDescriptor;
/* loaded from: classes.dex */
public final class zl5 implements oj6 {
    public final com.bumptech.glide.load.resource.bitmap.a a;

    public zl5(com.bumptech.glide.load.resource.bitmap.a aVar) {
        this.a = aVar;
    }

    @Override // o.oj6
    /* renamed from: c */
    public jj6 a(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, pj5 pj5Var) {
        return this.a.d(parcelFileDescriptor, i, i2, pj5Var);
    }

    @Override // o.oj6
    /* renamed from: d */
    public boolean b(ParcelFileDescriptor parcelFileDescriptor, pj5 pj5Var) {
        if (e(parcelFileDescriptor) && this.a.o(parcelFileDescriptor)) {
            return true;
        }
        return false;
    }

    public final boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        if ((!"HUAWEI".equalsIgnoreCase(str) && !"HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) {
            return true;
        }
        return false;
    }
}
