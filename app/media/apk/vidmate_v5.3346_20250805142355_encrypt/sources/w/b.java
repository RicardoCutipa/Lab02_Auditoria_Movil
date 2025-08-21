package w;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
import k3.e;
/* compiled from: VersionedParcelParcel.java */
/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: d  reason: collision with root package name */
    public final SparseIntArray f4558d;
    public final Parcel e;

    /* renamed from: f  reason: collision with root package name */
    public final int f4559f;

    /* renamed from: g  reason: collision with root package name */
    public final int f4560g;

    /* renamed from: h  reason: collision with root package name */
    public final String f4561h;

    /* renamed from: i  reason: collision with root package name */
    public int f4562i;

    /* renamed from: j  reason: collision with root package name */
    public int f4563j;

    /* renamed from: k  reason: collision with root package name */
    public int f4564k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new d.b(), new d.b(), new d.b());
    }

    @Override // w.a
    public final b a() {
        Parcel parcel = this.e;
        int dataPosition = parcel.dataPosition();
        int i6 = this.f4563j;
        if (i6 == this.f4559f) {
            i6 = this.f4560g;
        }
        return new b(parcel, dataPosition, i6, e.f(new StringBuilder(), this.f4561h, "  "), this.f4555a, this.f4556b, this.f4557c);
    }

    @Override // w.a
    public final boolean e() {
        if (this.e.readInt() != 0) {
            return true;
        }
        return false;
    }

    @Override // w.a
    public final byte[] f() {
        int readInt = this.e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.e.readByteArray(bArr);
        return bArr;
    }

    @Override // w.a
    public final CharSequence g() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.e);
    }

    @Override // w.a
    public final boolean h(int i6) {
        while (this.f4563j < this.f4560g) {
            int i7 = this.f4564k;
            if (i7 == i6) {
                return true;
            }
            if (String.valueOf(i7).compareTo(String.valueOf(i6)) > 0) {
                return false;
            }
            this.e.setDataPosition(this.f4563j);
            int readInt = this.e.readInt();
            this.f4564k = this.e.readInt();
            this.f4563j += readInt;
        }
        if (this.f4564k == i6) {
            return true;
        }
        return false;
    }

    @Override // w.a
    public final int i() {
        return this.e.readInt();
    }

    @Override // w.a
    public final <T extends Parcelable> T j() {
        return (T) this.e.readParcelable(b.class.getClassLoader());
    }

    @Override // w.a
    public final String k() {
        return this.e.readString();
    }

    @Override // w.a
    public final void m(int i6) {
        u();
        this.f4562i = i6;
        this.f4558d.put(i6, this.e.dataPosition());
        q(0);
        q(i6);
    }

    @Override // w.a
    public final void n(boolean z5) {
        this.e.writeInt(z5 ? 1 : 0);
    }

    @Override // w.a
    public final void o(byte[] bArr) {
        if (bArr != null) {
            this.e.writeInt(bArr.length);
            this.e.writeByteArray(bArr);
            return;
        }
        this.e.writeInt(-1);
    }

    @Override // w.a
    public final void p(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.e, 0);
    }

    @Override // w.a
    public final void q(int i6) {
        this.e.writeInt(i6);
    }

    @Override // w.a
    public final void r(Parcelable parcelable) {
        this.e.writeParcelable(parcelable, 0);
    }

    @Override // w.a
    public final void s(String str) {
        this.e.writeString(str);
    }

    public final void u() {
        int i6 = this.f4562i;
        if (i6 >= 0) {
            int i7 = this.f4558d.get(i6);
            int dataPosition = this.e.dataPosition();
            this.e.setDataPosition(i7);
            this.e.writeInt(dataPosition - i7);
            this.e.setDataPosition(dataPosition);
        }
    }

    public b(Parcel parcel, int i6, int i7, String str, d.b<String, Method> bVar, d.b<String, Method> bVar2, d.b<String, Class> bVar3) {
        super(bVar, bVar2, bVar3);
        this.f4558d = new SparseIntArray();
        this.f4562i = -1;
        this.f4564k = -1;
        this.e = parcel;
        this.f4559f = i6;
        this.f4560g = i7;
        this.f4563j = i6;
        this.f4561h = str;
    }
}
