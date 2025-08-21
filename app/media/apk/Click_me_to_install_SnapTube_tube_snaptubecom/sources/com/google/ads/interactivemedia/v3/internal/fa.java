package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
/* loaded from: classes2.dex */
public final class fa implements Parcelable, Comparator<a> {
    public static final Parcelable.Creator<fa> CREATOR = new fb();
    public final String a;
    public final int b;
    private final a[] c;
    private int d;

    /* loaded from: classes2.dex */
    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new fc();
        public final byte[] a;
        public final boolean b;
        private int c;
        private final UUID d;
        private final String e;
        private final String f;

        public a(UUID uuid, String str, byte[] bArr) {
            this(uuid, str, bArr, false);
        }

        public final boolean a(UUID uuid) {
            return at.a.equals(this.d) || uuid.equals(this.d);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            a aVar = (a) obj;
            if (!vf.a((Object) this.e, (Object) aVar.e) || !vf.a((Object) this.f, (Object) aVar.f) || !vf.a(this.d, aVar.d) || !Arrays.equals(this.a, aVar.a)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            int hashCode;
            if (this.c == 0) {
                int hashCode2 = this.d.hashCode() * 31;
                String str = this.e;
                if (str == null) {
                    hashCode = 0;
                } else {
                    hashCode = str.hashCode();
                }
                this.c = ((((hashCode2 + hashCode) * 31) + this.f.hashCode()) * 31) + Arrays.hashCode(this.a);
            }
            return this.c;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.d.getMostSignificantBits());
            parcel.writeLong(this.d.getLeastSignificantBits());
            parcel.writeString(this.e);
            parcel.writeString(this.f);
            parcel.writeByteArray(this.a);
            parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        }

        private a(UUID uuid, String str, byte[] bArr, boolean z) {
            this(uuid, null, str, bArr, false);
        }

        public final boolean a(a aVar) {
            return a() && !aVar.a() && a(aVar.d);
        }

        public a(UUID uuid, String str, String str2, byte[] bArr, boolean z) {
            this.d = (UUID) qi.a(uuid);
            this.e = str;
            this.f = (String) qi.a(str2);
            this.a = bArr;
            this.b = z;
        }

        public final boolean a() {
            return this.a != null;
        }

        public final a a(byte[] bArr) {
            return new a(this.d, this.e, this.f, null, this.b);
        }

        public a(Parcel parcel) {
            this.d = new UUID(parcel.readLong(), parcel.readLong());
            this.e = parcel.readString();
            this.f = (String) vf.a(parcel.readString());
            this.a = parcel.createByteArray();
            this.b = parcel.readByte() != 0;
        }
    }

    public fa(List<a> list) {
        this(null, false, (a[]) list.toArray(new a[0]));
    }

    public static fa a(fa faVar, fa faVar2) {
        String str;
        a[] aVarArr;
        a[] aVarArr2;
        ArrayList arrayList = new ArrayList();
        if (faVar != null) {
            str = faVar.a;
            for (a aVar : faVar.c) {
                if (aVar.a()) {
                    arrayList.add(aVar);
                }
            }
        } else {
            str = null;
        }
        if (faVar2 != null) {
            if (str == null) {
                str = faVar2.a;
            }
            int size = arrayList.size();
            for (a aVar2 : faVar2.c) {
                if (aVar2.a()) {
                    UUID uuid = aVar2.d;
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            if (((a) arrayList.get(i)).d.equals(uuid)) {
                                break;
                            }
                            i++;
                        } else {
                            arrayList.add(aVar2);
                            break;
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new fa(str, arrayList);
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(a aVar, a aVar2) {
        a aVar3 = aVar;
        a aVar4 = aVar2;
        UUID uuid = at.a;
        if (uuid.equals(aVar3.d)) {
            if (uuid.equals(aVar4.d)) {
                return 0;
            }
            return 1;
        }
        return aVar3.d.compareTo(aVar4.d);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fa.class == obj.getClass()) {
            fa faVar = (fa) obj;
            if (vf.a((Object) this.a, (Object) faVar.a) && Arrays.equals(this.c, faVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        if (this.d == 0) {
            String str = this.a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            this.d = (hashCode * 31) + Arrays.hashCode(this.c);
        }
        return this.d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeTypedArray(this.c, 0);
    }

    public fa(String str, List<a> list) {
        this(str, false, (a[]) list.toArray(new a[0]));
    }

    public fa(a... aVarArr) {
        this((String) null, aVarArr);
    }

    public fa(String str, a... aVarArr) {
        this(str, true, aVarArr);
    }

    private fa(String str, boolean z, a... aVarArr) {
        this.a = str;
        aVarArr = z ? (a[]) aVarArr.clone() : aVarArr;
        this.c = aVarArr;
        this.b = aVarArr.length;
        Arrays.sort(aVarArr, this);
    }

    public fa(Parcel parcel) {
        this.a = parcel.readString();
        a[] aVarArr = (a[]) vf.a((a[]) parcel.createTypedArray(a.CREATOR));
        this.c = aVarArr;
        this.b = aVarArr.length;
    }

    public final a a(int i) {
        return this.c[i];
    }

    public final fa a(String str) {
        return vf.a((Object) this.a, (Object) str) ? this : new fa(str, false, this.c);
    }
}
