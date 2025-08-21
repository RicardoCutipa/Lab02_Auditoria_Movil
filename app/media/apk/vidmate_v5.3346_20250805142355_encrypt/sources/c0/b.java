package c0;

import com.google.firebase.crashlytics.internal.proto.CodedOutputStream;
/* compiled from: NetworkState.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public boolean f346a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f347b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f348c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f349d;

    public b(boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f346a = z5;
        this.f347b = z6;
        this.f348c = z7;
        this.f349d = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f346a == bVar.f346a && this.f347b == bVar.f347b && this.f348c == bVar.f348c && this.f349d == bVar.f349d) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final int hashCode() {
        ?? r02 = this.f346a;
        int i6 = r02;
        if (this.f347b) {
            i6 = r02 + 16;
        }
        int i7 = i6;
        if (this.f348c) {
            i7 = i6 + 256;
        }
        if (this.f349d) {
            return i7 + CodedOutputStream.DEFAULT_BUFFER_SIZE;
        }
        return i7;
    }

    public final String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f346a), Boolean.valueOf(this.f347b), Boolean.valueOf(this.f348c), Boolean.valueOf(this.f349d));
    }
}
