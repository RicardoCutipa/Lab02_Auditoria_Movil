package x0;

import a1.m;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class d extends b1.a {
    public static final Parcelable.Creator<d> CREATOR = new m();

    /* renamed from: a  reason: collision with root package name */
    public final String f4641a;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public final int f4642b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4643c;

    public d(String str, int i6, long j6) {
        this.f4641a = str;
        this.f4642b = i6;
        this.f4643c = j6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f4641a;
            if (((str != null && str.equals(dVar.f4641a)) || (this.f4641a == null && dVar.f4641a == null)) && h() == dVar.h()) {
                return true;
            }
        }
        return false;
    }

    public final long h() {
        long j6 = this.f4643c;
        if (j6 == -1) {
            return this.f4642b;
        }
        return j6;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4641a, Long.valueOf(h())});
    }

    public final String toString() {
        m.a aVar = new m.a(this);
        aVar.a(this.f4641a, "name");
        aVar.a(Long.valueOf(h()), "version");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        u1.a.B(parcel, 1, this.f4641a);
        int i7 = this.f4642b;
        u1.a.Q(parcel, 2, 4);
        parcel.writeInt(i7);
        long h6 = h();
        u1.a.Q(parcel, 3, 8);
        parcel.writeLong(h6);
        u1.a.P(parcel, D);
    }
}
