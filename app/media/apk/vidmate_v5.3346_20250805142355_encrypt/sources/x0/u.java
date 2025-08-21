package x0;

import a1.a0;
import a1.b0;
import a1.z;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import javax.annotation.Nullable;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class u extends b1.a {
    public static final Parcelable.Creator<u> CREATOR = new x();

    /* renamed from: a  reason: collision with root package name */
    public final String f4668a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final o f4669b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4670c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f4671d;

    public u(String str, @Nullable IBinder iBinder, boolean z5, boolean z6) {
        a0 b0Var;
        this.f4668a = str;
        r rVar = null;
        if (iBinder != null) {
            try {
                int i6 = z.f94a;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                if (queryLocalInterface instanceof a0) {
                    b0Var = (a0) queryLocalInterface;
                } else {
                    b0Var = new b0(iBinder);
                }
                h1.a b6 = b0Var.b();
                byte[] bArr = b6 == null ? null : (byte[]) h1.b.G(b6);
                if (bArr != null) {
                    rVar = new r(bArr);
                }
            } catch (RemoteException unused) {
            }
        }
        this.f4669b = rVar;
        this.f4670c = z5;
        this.f4671d = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        u1.a.B(parcel, 1, this.f4668a);
        o oVar = this.f4669b;
        if (oVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            oVar = null;
        }
        u1.a.z(parcel, 2, oVar);
        boolean z5 = this.f4670c;
        u1.a.Q(parcel, 3, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.f4671d;
        u1.a.Q(parcel, 4, 4);
        parcel.writeInt(z6 ? 1 : 0);
        u1.a.P(parcel, D);
    }

    public u(String str, @Nullable o oVar, boolean z5, boolean z6) {
        this.f4668a = str;
        this.f4669b = oVar;
        this.f4670c = z5;
        this.f4671d = z6;
    }
}
