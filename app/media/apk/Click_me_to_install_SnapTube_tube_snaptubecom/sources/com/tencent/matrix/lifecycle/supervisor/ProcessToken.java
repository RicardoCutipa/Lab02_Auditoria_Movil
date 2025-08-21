package com.tencent.matrix.lifecycle.supervisor;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import o.cr3;
import o.ij4;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 .2\u00020\u0001:\u0001&B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010%\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010\u000fR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b+\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010,\u001a\u0004\b(\u0010-¨\u0006/"}, d2 = {"Lcom/tencent/matrix/lifecycle/supervisor/ProcessToken;", "Landroid/os/Parcelable;", "", "pid", "", "processName", "statefulName", "", RemoteConfigConstants$ResponseFieldKey.STATE, "<init>", "(ILjava/lang/String;Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "src", "(Landroid/os/Parcel;)V", "describeContents", "()I", "dest", "flags", "Lo/dd8;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Landroid/os/IBinder$DeathRecipient;", "recipient", "e", "(Landroid/os/IBinder$DeathRecipient;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/IBinder;", "a", "Landroid/os/IBinder;", "getBinder", "()Landroid/os/IBinder;", "binder", "b", "I", c.a, "Ljava/lang/String;", "name", "d", "Z", "()Z", f.c, "lib_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes4.dex */
public final class ProcessToken implements Parcelable {
    public final IBinder a;
    public final int b;
    public final String c;
    public final String d;
    public final boolean e;
    public static final b f = new b(null);
    @JvmField
    @NotNull
    public static final Parcelable.Creator<ProcessToken> CREATOR = new a();

    /* loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ProcessToken createFromParcel(Parcel parcel) {
            cr3.f(parcel, "src");
            return new ProcessToken(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public ProcessToken[] newArray(int i) {
            return new ProcessToken[i];
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public b() {
        }

        public static /* synthetic */ ProcessToken b(b bVar, Context context, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return bVar.a(context, str, z);
        }

        public final ProcessToken a(Context context, String str, boolean z) {
            cr3.f(context, "context");
            cr3.f(str, "statefulName");
            int myPid = Process.myPid();
            String b = ij4.b(context);
            cr3.e(b, "MatrixUtil.getProcessName(context)");
            return new ProcessToken(myPid, b, str, z);
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    public ProcessToken(int i, String str, String str2, boolean z) {
        cr3.f(str, "processName");
        cr3.f(str2, "statefulName");
        this.a = new Binder();
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = z;
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final boolean c() {
        return this.e;
    }

    public final String d() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void e(IBinder.DeathRecipient deathRecipient) {
        cr3.f(deathRecipient, "recipient");
        this.a.linkToDeath(deathRecipient, 0);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ProcessToken)) {
            return false;
        }
        ProcessToken processToken = (ProcessToken) obj;
        if (!cr3.a(this.c, processToken.c) || this.b != processToken.b) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.b * 31) + this.c.hashCode();
    }

    public String toString() {
        return "ProcessToken(pid=" + this.b + ", name='" + this.c + "', statefulName = " + this.d + ", state = " + this.e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        cr3.f(parcel, "dest");
        parcel.writeStrongBinder(this.a);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeInt(this.e ? 1 : 0);
    }

    public ProcessToken(Parcel parcel) {
        cr3.f(parcel, "src");
        IBinder readStrongBinder = parcel.readStrongBinder();
        cr3.e(readStrongBinder, "src.readStrongBinder()");
        this.a = readStrongBinder;
        this.b = parcel.readInt();
        String readString = parcel.readString();
        this.c = readString == null ? "" : readString;
        String readString2 = parcel.readString();
        this.d = readString2 != null ? readString2 : "";
        this.e = parcel.readInt() != 0;
    }
}
