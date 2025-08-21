package o;

import com.dayuwuxian.clean.bean.PhotoResultModel$PhotoItem;
import com.dayuwuxian.clean.bean.PhotoResultType;
import java.util.List;
import kotlin.Pair;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public abstract class fq5 {

    /* loaded from: classes2.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GarbageType.values().length];
            try {
                iArr[GarbageType.TYPE_DUPLICATE_PHOTO_JUNK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GarbageType.TYPE_SCREENSHOTS_JUNK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GarbageType.TYPE_SIMILAR_PHOTO_JUNK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final PhotoResultModel$PhotoItem a(List list, int i, GarbageType garbageType, Pair pair) {
        cr3.f(list, "<this>");
        cr3.f(garbageType, "type");
        cr3.f(pair, "contentInfo");
        int i2 = a.a[garbageType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    return new PhotoResultModel$PhotoItem(list, PhotoResultType.SimilarPhoto, i, pair);
                }
                throw new IllegalArgumentException("GarbageType is incorrect， please check");
            }
            return new PhotoResultModel$PhotoItem(list, PhotoResultType.ScreenShot, i, pair);
        }
        return new PhotoResultModel$PhotoItem(list, PhotoResultType.SamePhoto, i, pair);
    }
}
