package o;

import androidx.core.app.NotificationCompat;
import com.snaptube.premium.log.network.CommonOkHttpEventListener;
import com.snaptube.premium.log.network.OkHttpEventCategory;
import kotlin.NoWhenBranchMatchedException;
import o.a52;
/* loaded from: classes4.dex */
public final class he5 implements a52.c {
    public final OkHttpEventCategory a;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OkHttpEventCategory.values().length];
            try {
                iArr[OkHttpEventCategory.COMMON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OkHttpEventCategory.DNS_DETECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public he5() {
        this(null, 1, null);
    }

    @Override // o.a52.c
    public a52 a(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        int i = a.a[this.a.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new com.snaptube.premium.log.network.a();
            }
            throw new NoWhenBranchMatchedException();
        }
        return new CommonOkHttpEventListener();
    }

    public he5(OkHttpEventCategory okHttpEventCategory) {
        cr3.f(okHttpEventCategory, "category");
        this.a = okHttpEventCategory;
    }

    public /* synthetic */ he5(OkHttpEventCategory okHttpEventCategory, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? OkHttpEventCategory.COMMON : okHttpEventCategory);
    }
}
