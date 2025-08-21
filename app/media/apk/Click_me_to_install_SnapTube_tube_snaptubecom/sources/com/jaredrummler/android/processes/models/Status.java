package com.jaredrummler.android.processes.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.util.Locale;
import o.lc5;
/* loaded from: classes2.dex */
public final class Status extends ProcFile {
    public static final Parcelable.Creator<Status> CREATOR = new a();

    /* loaded from: classes2.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public Status createFromParcel(Parcel parcel) {
            return new Status(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public Status[] newArray(int i) {
            return new Status[i];
        }
    }

    public static Status get(int i) throws IOException {
        return new Status(String.format(Locale.ENGLISH, "/proc/%d/status", Integer.valueOf(i)));
    }

    public int getGid() {
        return lc5.d(getValue("Gid").split("\\s+")[0], -1);
    }

    public int getUid() {
        return lc5.d(getValue("Uid").split("\\s+")[0], -1);
    }

    public String getValue(String str) {
        String[] split;
        for (String str2 : this.content.split("\n")) {
            if (str2.startsWith(str + ":")) {
                return str2.split(str + ":")[1].trim();
            }
        }
        return null;
    }

    public Status(String str) {
        super(str);
    }

    public Status(Parcel parcel) {
        super(parcel);
    }
}
