package r2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.firebase:firebase-messaging@@20.1.6 */
/* loaded from: classes.dex */
public final class b extends b1.a {
    public static final Parcelable.Creator<b> CREATOR = new l();

    /* renamed from: a  reason: collision with root package name */
    public Bundle f4269a;

    /* renamed from: b  reason: collision with root package name */
    public d.b f4270b;

    public b(Bundle bundle) {
        this.f4269a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        u1.a.y(parcel, 2, this.f4269a);
        u1.a.P(parcel, D);
    }
}
