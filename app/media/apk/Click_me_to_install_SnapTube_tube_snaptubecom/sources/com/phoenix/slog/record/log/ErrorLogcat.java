package com.phoenix.slog.record.log;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.phoenix.slog.SnapTubeLoggerManager;
import java.text.SimpleDateFormat;
import java.util.Locale;
import o.pd1;
/* loaded from: classes3.dex */
public class ErrorLogcat extends Logcat {
    public static final Parcelable.Creator<ErrorLogcat> CREATOR = new a();

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ErrorLogcat createFromParcel(Parcel parcel) {
            return new ErrorLogcat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public ErrorLogcat[] newArray(int i) {
            return new ErrorLogcat[i];
        }
    }

    @Override // com.phoenix.slog.record.log.Logcat
    public String a() {
        String th;
        StringBuilder sb = new StringBuilder(pd1.j(this.b, new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS ", Locale.US)));
        sb.append("[ ");
        sb.append(this.b);
        sb.append(b());
        sb.append(" ] ");
        sb.append(this.d);
        sb.append("/");
        sb.append(b());
        sb.append(" ");
        sb.append("\r\n=====================\r\n");
        sb.append(SnapTubeLoggerManager.Instance.getCommonInfo().toString());
        sb.append("\r\n=====================\r\n");
        sb.append(this.f.toString());
        sb.append("\r\n=====================\r\n");
        if (!TextUtils.isEmpty(this.e)) {
            th = this.e;
        } else {
            Throwable th2 = this.c;
            if (th2 == null) {
                th = "null";
            } else {
                th = th2.toString();
            }
        }
        sb.append(th);
        sb.append("\r\n=====================\r\n");
        sb.append(Log.getStackTraceString(this.c));
        sb.append("\r\n=====================\r\n");
        return sb.toString();
    }

    @Override // com.phoenix.slog.record.log.Logcat
    public String b() {
        return "logcat_error";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeLong(this.b);
        parcel.writeSerializable(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeParcelable(this.f, i);
    }

    public ErrorLogcat(long j, String str, String str2, Throwable th) {
        super(j, str, str2, th, true);
        this.a = 6;
    }

    public ErrorLogcat(Parcel parcel) {
        super(parcel);
    }
}
