package a1;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class u implements Parcelable.Creator<e> {
    @Override // android.os.Parcelable.Creator
    public final e createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        String str = null;
        IBinder iBinder = null;
        Scope[] scopeArr = null;
        Bundle bundle = null;
        Account account = null;
        x0.d[] dVarArr = null;
        x0.d[] dVarArr2 = null;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        boolean z5 = false;
        int i9 = 0;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    i6 = b1.b.h(parcel, readInt);
                    break;
                case 2:
                    i7 = b1.b.h(parcel, readInt);
                    break;
                case 3:
                    i8 = b1.b.h(parcel, readInt);
                    break;
                case 4:
                    str = b1.b.c(parcel, readInt);
                    break;
                case 5:
                    iBinder = b1.b.g(parcel, readInt);
                    break;
                case 6:
                    scopeArr = (Scope[]) b1.b.d(parcel, readInt, Scope.CREATOR);
                    break;
                case 7:
                    bundle = b1.b.a(parcel, readInt);
                    break;
                case 8:
                    account = (Account) b1.b.b(parcel, readInt, Account.CREATOR);
                    break;
                case 9:
                default:
                    b1.b.k(parcel, readInt);
                    break;
                case 10:
                    dVarArr = (x0.d[]) b1.b.d(parcel, readInt, x0.d.CREATOR);
                    break;
                case 11:
                    dVarArr2 = (x0.d[]) b1.b.d(parcel, readInt, x0.d.CREATOR);
                    break;
                case 12:
                    z5 = b1.b.f(parcel, readInt);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 13 */:
                    i9 = b1.b.h(parcel, readInt);
                    break;
            }
        }
        b1.b.e(parcel, l6);
        return new e(i6, i7, i8, str, iBinder, scopeArr, bundle, account, dVarArr, dVarArr2, z5, i9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ e[] newArray(int i6) {
        return new e[i6];
    }
}
