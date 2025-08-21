package com.tencent.shadow.dynamic.host;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import c.b;
/* loaded from: classes.dex */
public class FailedException extends Exception implements Parcelable {
    public static final Parcelable.Creator<FailedException> CREATOR = new Parcelable.Creator<FailedException>() { // from class: com.tencent.shadow.dynamic.host.FailedException.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FailedException createFromParcel(Parcel parcel) {
            return new FailedException(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FailedException[] newArray(int i6) {
            return new FailedException[i6];
        }
    };
    public static final int ERROR_CODE_FILE_NOT_FOUND_EXCEPTION = 3;
    public static final int ERROR_CODE_RELOAD_LOADER_EXCEPTION = 8;
    public static final int ERROR_CODE_RELOAD_RUNTIME_EXCEPTION = 7;
    public static final int ERROR_CODE_REMOTE_EXCEPTION = 1;
    public static final int ERROR_CODE_RESET_UUID_EXCEPTION = 6;
    public static final int ERROR_CODE_RUNTIME_EXCEPTION = 2;
    public static final int ERROR_CODE_UUID_MANAGER_DEAD_EXCEPTION = 5;
    public static final int ERROR_CODE_UUID_MANAGER_NULL_EXCEPTION = 4;
    public final int errorCode;
    public final String errorMessage;

    public FailedException(RemoteException remoteException) {
        this.errorCode = 1;
        this.errorMessage = remoteException.getClass().getSimpleName() + ":" + remoteException.getMessage();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder c6 = b.c("FailedException{errorCode=");
        c6.append(this.errorCode);
        c6.append(", errorMessage='");
        c6.append(this.errorMessage);
        c6.append('\'');
        c6.append('}');
        return c6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.errorCode);
        parcel.writeString(this.errorMessage);
    }

    public FailedException(RuntimeException runtimeException) {
        this.errorCode = 2;
        this.errorMessage = runtimeException.getClass().getSimpleName() + ":" + runtimeException.getMessage();
    }

    public FailedException(int i6, String str) {
        this.errorCode = i6;
        this.errorMessage = str;
    }

    public FailedException(Parcel parcel) {
        this.errorCode = parcel.readInt();
        this.errorMessage = parcel.readString();
    }
}
