package o;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
/* loaded from: classes.dex */
public class ql8 extends pl8 {
    public final SparseIntArray d;
    public final Parcel e;
    public final int f;
    public final int g;
    public final String h;
    public int i;
    public int j;
    public int k;

    public ql8(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new mt(), new mt(), new mt());
    }

    @Override // o.pl8
    public void A(byte[] bArr) {
        if (bArr != null) {
            this.e.writeInt(bArr.length);
            this.e.writeByteArray(bArr);
            return;
        }
        this.e.writeInt(-1);
    }

    @Override // o.pl8
    public void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.e, 0);
    }

    @Override // o.pl8
    public void E(int i) {
        this.e.writeInt(i);
    }

    @Override // o.pl8
    public void G(Parcelable parcelable) {
        this.e.writeParcelable(parcelable, 0);
    }

    @Override // o.pl8
    public void I(String str) {
        this.e.writeString(str);
    }

    @Override // o.pl8
    public void a() {
        int i = this.i;
        if (i >= 0) {
            int i2 = this.d.get(i);
            int dataPosition = this.e.dataPosition();
            this.e.setDataPosition(i2);
            this.e.writeInt(dataPosition - i2);
            this.e.setDataPosition(dataPosition);
        }
    }

    @Override // o.pl8
    public pl8 b() {
        Parcel parcel = this.e;
        int dataPosition = parcel.dataPosition();
        int i = this.j;
        if (i == this.f) {
            i = this.g;
        }
        int i2 = i;
        return new ql8(parcel, dataPosition, i2, this.h + "  ", this.a, this.b, this.c);
    }

    @Override // o.pl8
    public boolean g() {
        if (this.e.readInt() != 0) {
            return true;
        }
        return false;
    }

    @Override // o.pl8
    public byte[] i() {
        int readInt = this.e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.e.readByteArray(bArr);
        return bArr;
    }

    @Override // o.pl8
    public CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.e);
    }

    @Override // o.pl8
    public boolean m(int i) {
        while (this.j < this.g) {
            int i2 = this.k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.e.setDataPosition(this.j);
            int readInt = this.e.readInt();
            this.k = this.e.readInt();
            this.j += readInt;
        }
        if (this.k != i) {
            return false;
        }
        return true;
    }

    @Override // o.pl8
    public int o() {
        return this.e.readInt();
    }

    @Override // o.pl8
    public Parcelable q() {
        return this.e.readParcelable(getClass().getClassLoader());
    }

    @Override // o.pl8
    public String s() {
        return this.e.readString();
    }

    @Override // o.pl8
    public void w(int i) {
        a();
        this.i = i;
        this.d.put(i, this.e.dataPosition());
        E(0);
        E(i);
    }

    @Override // o.pl8
    public void y(boolean z) {
        this.e.writeInt(z ? 1 : 0);
    }

    public ql8(Parcel parcel, int i, int i2, String str, mt mtVar, mt mtVar2, mt mtVar3) {
        super(mtVar, mtVar2, mtVar3);
        this.d = new SparseIntArray();
        this.i = -1;
        this.k = -1;
        this.e = parcel;
        this.f = i;
        this.g = i2;
        this.j = i;
        this.h = str;
    }
}
