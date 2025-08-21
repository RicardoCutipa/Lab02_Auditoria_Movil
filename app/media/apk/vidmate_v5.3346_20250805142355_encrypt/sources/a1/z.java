package a1;

import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public abstract class z extends l1.a implements a0 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f94a = 0;

    public z() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    @Override // l1.a
    public final boolean E(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            int i7 = ((x0.o) this).f4660b;
            parcel2.writeNoException();
            parcel2.writeInt(i7);
        } else {
            h1.a b6 = ((x0.o) this).b();
            parcel2.writeNoException();
            int i8 = l1.c.f2247a;
            parcel2.writeStrongBinder((h1.b) b6);
        }
        return true;
    }
}
