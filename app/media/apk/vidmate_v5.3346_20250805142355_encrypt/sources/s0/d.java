package s0;

import com.google.auto.value.AutoValue;
/* compiled from: EventStoreConfig.java */
@AutoValue
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final a f4339a;

    static {
        String str;
        Long l6 = 10485760L;
        Integer num = 200;
        Integer num2 = 10000;
        Long l7 = 604800000L;
        Integer num3 = 81920;
        if (l6 == null) {
            str = " maxStorageSizeInBytes";
        } else {
            str = "";
        }
        if (num == null) {
            str = k3.e.e(str, " loadBatchSize");
        }
        if (num2 == null) {
            str = k3.e.e(str, " criticalSectionEnterTimeoutMs");
        }
        if (l7 == null) {
            str = k3.e.e(str, " eventCleanUpAge");
        }
        if (num3 == null) {
            str = k3.e.e(str, " maxBlobByteSizePerRow");
        }
        if (str.isEmpty()) {
            f4339a = new a(l6.longValue(), num.intValue(), num2.intValue(), l7.longValue(), num3.intValue());
            return;
        }
        throw new IllegalStateException(k3.e.e("Missing required properties:", str));
    }

    public abstract int a();

    public abstract long b();

    public abstract int c();

    public abstract int d();

    public abstract long e();
}
