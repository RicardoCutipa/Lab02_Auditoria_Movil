package x0;

import java.lang.ref.WeakReference;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public abstract class q extends o {

    /* renamed from: d  reason: collision with root package name */
    public static final WeakReference<byte[]> f4664d = new WeakReference<>(null);

    /* renamed from: c  reason: collision with root package name */
    public WeakReference<byte[]> f4665c;

    public q(byte[] bArr) {
        super(bArr);
        this.f4665c = f4664d;
    }

    @Override // x0.o
    public final byte[] F() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.f4665c.get();
            if (bArr == null) {
                bArr = H();
                this.f4665c = new WeakReference<>(bArr);
            }
        }
        return bArr;
    }

    public abstract byte[] H();
}
