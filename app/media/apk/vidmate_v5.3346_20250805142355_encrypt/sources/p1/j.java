package p1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class j extends b1.a implements Iterable<String> {
    public static final Parcelable.Creator<j> CREATOR = new l();

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f3637a;

    public j(Bundle bundle) {
        this.f3637a = bundle;
    }

    public final Bundle h() {
        return new Bundle(this.f3637a);
    }

    public final Double i() {
        return Double.valueOf(this.f3637a.getDouble("value"));
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new n1.s5(this);
    }

    public final String toString() {
        return this.f3637a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        u1.a.y(parcel, 2, h());
        u1.a.P(parcel, D);
    }
}
