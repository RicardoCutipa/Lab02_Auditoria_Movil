package com.google.firebase.crashlytics.internal.model;

import c.b;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.Arrays;
import k3.e;
/* loaded from: classes.dex */
final class AutoValue_CrashlyticsReport_FilesPayload_File extends CrashlyticsReport.FilesPayload.File {

    /* renamed from: a  reason: collision with root package name */
    public final String f745a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f746b;

    /* loaded from: classes.dex */
    public static final class Builder extends CrashlyticsReport.FilesPayload.File.Builder {

        /* renamed from: a  reason: collision with root package name */
        public String f747a;

        /* renamed from: b  reason: collision with root package name */
        public byte[] f748b;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        public CrashlyticsReport.FilesPayload.File build() {
            String str;
            if (this.f747a == null) {
                str = " filename";
            } else {
                str = "";
            }
            if (this.f748b == null) {
                str = e.e(str, " contents");
            }
            if (str.isEmpty()) {
                return new AutoValue_CrashlyticsReport_FilesPayload_File(this.f747a, this.f748b);
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        public CrashlyticsReport.FilesPayload.File.Builder setContents(byte[] bArr) {
            if (bArr != null) {
                this.f748b = bArr;
                return this;
            }
            throw new NullPointerException("Null contents");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        public CrashlyticsReport.FilesPayload.File.Builder setFilename(String str) {
            if (str != null) {
                this.f747a = str;
                return this;
            }
            throw new NullPointerException("Null filename");
        }
    }

    public AutoValue_CrashlyticsReport_FilesPayload_File(String str, byte[] bArr) {
        this.f745a = str;
        this.f746b = bArr;
    }

    public boolean equals(Object obj) {
        byte[] contents;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.FilesPayload.File)) {
            return false;
        }
        CrashlyticsReport.FilesPayload.File file = (CrashlyticsReport.FilesPayload.File) obj;
        if (this.f745a.equals(file.getFilename())) {
            byte[] bArr = this.f746b;
            if (file instanceof AutoValue_CrashlyticsReport_FilesPayload_File) {
                contents = ((AutoValue_CrashlyticsReport_FilesPayload_File) file).f746b;
            } else {
                contents = file.getContents();
            }
            if (Arrays.equals(bArr, contents)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File
    public byte[] getContents() {
        return this.f746b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File
    public String getFilename() {
        return this.f745a;
    }

    public int hashCode() {
        return ((this.f745a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f746b);
    }

    public String toString() {
        StringBuilder c6 = b.c("File{filename=");
        c6.append(this.f745a);
        c6.append(", contents=");
        c6.append(Arrays.toString(this.f746b));
        c6.append("}");
        return c6.toString();
    }
}
