package d3;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PluginUpdateInfo.java */
/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public String f1137a;

    /* renamed from: b  reason: collision with root package name */
    public String f1138b;

    /* renamed from: c  reason: collision with root package name */
    public String f1139c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1140d;
    public String e;

    /* renamed from: f  reason: collision with root package name */
    public String f1141f;

    /* renamed from: g  reason: collision with root package name */
    public long f1142g;

    /* renamed from: h  reason: collision with root package name */
    public long f1143h;

    /* renamed from: i  reason: collision with root package name */
    public String f1144i;

    /* renamed from: j  reason: collision with root package name */
    public String f1145j;

    /* renamed from: k  reason: collision with root package name */
    public int f1146k;

    /* renamed from: l  reason: collision with root package name */
    public String f1147l;

    /* compiled from: PluginUpdateInfo.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public final b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b[] newArray(int i6) {
            return new b[i6];
        }
    }

    public b() {
        this.f1146k = 0;
        this.f1147l = "";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("PluginUpdateInfo{name=");
        c6.append(this.f1144i);
        c6.append(", version='");
        c6.append(this.f1137a);
        c6.append('\'');
        c6.append(", title='");
        c6.append(this.f1138b);
        c6.append('\'');
        c6.append(", content='");
        c6.append(this.f1139c);
        c6.append('\'');
        c6.append(", forceUpdate=");
        c6.append(this.f1140d);
        c6.append(", url='");
        c6.append(this.e);
        c6.append('\'');
        c6.append(", md5='");
        c6.append(this.f1141f);
        c6.append('\'');
        c6.append(", offset=");
        c6.append(this.f1142g);
        c6.append(", len=");
        c6.append(this.f1143h);
        c6.append(", path=");
        c6.append(this.f1145j);
        c6.append('}');
        return c6.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f1137a);
        parcel.writeString(this.f1138b);
        parcel.writeString(this.f1139c);
        parcel.writeByte(this.f1140d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.e);
        parcel.writeString(this.f1141f);
        parcel.writeLong(this.f1142g);
        parcel.writeLong(this.f1143h);
        parcel.writeString(this.f1144i);
        parcel.writeString(this.f1145j);
        parcel.writeInt(this.f1146k);
    }

    public b(Parcel parcel) {
        this.f1146k = 0;
        this.f1147l = "";
        this.f1137a = parcel.readString();
        this.f1138b = parcel.readString();
        this.f1139c = parcel.readString();
        this.f1140d = parcel.readByte() != 0;
        this.e = parcel.readString();
        this.f1141f = parcel.readString();
        this.f1142g = parcel.readLong();
        this.f1143h = parcel.readLong();
        this.f1144i = parcel.readString();
        this.f1145j = parcel.readString();
        this.f1146k = parcel.readInt();
    }
}
