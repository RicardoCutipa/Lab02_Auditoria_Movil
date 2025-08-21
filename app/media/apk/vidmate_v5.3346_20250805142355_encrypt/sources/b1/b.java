package b1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import k3.e;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class b {

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public static class a extends RuntimeException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(java.lang.String r4, android.os.Parcel r5) {
            /*
                r3 = this;
                int r0 = r5.dataPosition()
                int r5 = r5.dataSize()
                r1 = 41
                int r1 = k3.e.c(r4, r1)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r1)
                r2.append(r4)
                java.lang.String r4 = " Parcel: pos="
                r2.append(r4)
                r2.append(r0)
                java.lang.String r4 = " size="
                r2.append(r4)
                r2.append(r5)
                java.lang.String r4 = r2.toString()
                r3.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: b1.b.a.<init>(java.lang.String, android.os.Parcel):void");
        }
    }

    public static Bundle a(Parcel parcel, int i6) {
        int j6 = j(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (j6 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + j6);
        return readBundle;
    }

    public static <T extends Parcelable> T b(Parcel parcel, int i6, Parcelable.Creator<T> creator) {
        int j6 = j(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (j6 == 0) {
            return null;
        }
        T createFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + j6);
        return createFromParcel;
    }

    public static String c(Parcel parcel, int i6) {
        int j6 = j(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (j6 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + j6);
        return readString;
    }

    public static <T> T[] d(Parcel parcel, int i6, Parcelable.Creator<T> creator) {
        int j6 = j(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (j6 == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + j6);
        return tArr;
    }

    public static void e(Parcel parcel, int i6) {
        if (parcel.dataPosition() == i6) {
            return;
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(i6);
        throw new a(sb.toString(), parcel);
    }

    public static boolean f(Parcel parcel, int i6) {
        m(parcel, i6, 4);
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }

    public static IBinder g(Parcel parcel, int i6) {
        int j6 = j(parcel, i6);
        int dataPosition = parcel.dataPosition();
        if (j6 == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + j6);
        return readStrongBinder;
    }

    public static int h(Parcel parcel, int i6) {
        m(parcel, i6, 4);
        return parcel.readInt();
    }

    public static long i(Parcel parcel, int i6) {
        m(parcel, i6, 8);
        return parcel.readLong();
    }

    public static int j(Parcel parcel, int i6) {
        if ((i6 & (-65536)) != -65536) {
            return (i6 >> 16) & 65535;
        }
        return parcel.readInt();
    }

    public static void k(Parcel parcel, int i6) {
        parcel.setDataPosition(parcel.dataPosition() + j(parcel, i6));
    }

    public static int l(Parcel parcel) {
        String str;
        int readInt = parcel.readInt();
        int j6 = j(parcel, readInt);
        int dataPosition = parcel.dataPosition();
        if ((65535 & readInt) != 20293) {
            String valueOf = String.valueOf(Integer.toHexString(readInt));
            if (valueOf.length() != 0) {
                str = "Expected object header. Got 0x".concat(valueOf);
            } else {
                str = new String("Expected object header. Got 0x");
            }
            throw new a(str, parcel);
        }
        int i6 = j6 + dataPosition;
        if (i6 >= dataPosition && i6 <= parcel.dataSize()) {
            return i6;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("Size read is invalid start=");
        sb.append(dataPosition);
        sb.append(" end=");
        sb.append(i6);
        throw new a(sb.toString(), parcel);
    }

    public static void m(Parcel parcel, int i6, int i7) {
        int j6 = j(parcel, i6);
        if (j6 == i7) {
            return;
        }
        String hexString = Integer.toHexString(j6);
        StringBuilder sb = new StringBuilder(e.c(hexString, 46));
        sb.append("Expected size ");
        sb.append(i7);
        sb.append(" got ");
        sb.append(j6);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new a(sb.toString(), parcel);
    }

    public static void n(Parcel parcel, int i6, int i7) {
        if (i6 == i7) {
            return;
        }
        String hexString = Integer.toHexString(i6);
        StringBuilder sb = new StringBuilder(e.c(hexString, 46));
        sb.append("Expected size ");
        sb.append(i7);
        sb.append(" got ");
        sb.append(i6);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new a(sb.toString(), parcel);
    }
}
