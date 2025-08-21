package d3;

import android.os.Parcel;
import android.os.Parcelable;
import y4.f;
/* compiled from: PluginParams.kt */
/* loaded from: classes.dex */
public class a implements Parcelable {
    public static final C0017a CREATOR = new C0017a();

    /* renamed from: a  reason: collision with root package name */
    public String f1127a = "";

    /* renamed from: b  reason: collision with root package name */
    public String f1128b = "";

    /* renamed from: c  reason: collision with root package name */
    public String f1129c = "";

    /* renamed from: d  reason: collision with root package name */
    public String f1130d = "";
    public String e = "1.0000";

    /* renamed from: f  reason: collision with root package name */
    public String f1131f = "";

    /* renamed from: g  reason: collision with root package name */
    public String f1132g = "";

    /* renamed from: h  reason: collision with root package name */
    public String f1133h = "";

    /* renamed from: i  reason: collision with root package name */
    public String f1134i = "";

    /* renamed from: j  reason: collision with root package name */
    public String f1135j = "";

    /* renamed from: k  reason: collision with root package name */
    public String f1136k = "";

    /* compiled from: PluginParams.kt */
    /* renamed from: d3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0017a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            f.f(parcel, "parcel");
            a aVar = new a();
            String readString = parcel.readString();
            String str = "";
            if (readString == null) {
                readString = "";
            }
            aVar.f1127a = readString;
            String readString2 = parcel.readString();
            if (readString2 == null) {
                readString2 = "";
            }
            aVar.f1128b = readString2;
            String readString3 = parcel.readString();
            if (readString3 == null) {
                readString3 = "";
            }
            aVar.f1129c = readString3;
            String readString4 = parcel.readString();
            if (readString4 == null) {
                readString4 = "";
            }
            aVar.f1130d = readString4;
            String readString5 = parcel.readString();
            if (readString5 == null) {
                readString5 = "";
            }
            aVar.e = readString5;
            String readString6 = parcel.readString();
            if (readString6 == null) {
                readString6 = "";
            }
            aVar.f1131f = readString6;
            String readString7 = parcel.readString();
            if (readString7 == null) {
                readString7 = "";
            }
            aVar.f1132g = readString7;
            String readString8 = parcel.readString();
            if (readString8 == null) {
                readString8 = "";
            }
            aVar.f1133h = readString8;
            String readString9 = parcel.readString();
            if (readString9 == null) {
                readString9 = "";
            }
            aVar.f1135j = readString9;
            String readString10 = parcel.readString();
            if (readString10 == null) {
                readString10 = "";
            }
            aVar.f1136k = readString10;
            String readString11 = parcel.readString();
            if (readString11 != null) {
                str = readString11;
            }
            aVar.f1134i = str;
            return aVar;
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i6) {
            return new a[i6];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        f.f(parcel, "parcel");
        parcel.writeString(this.f1127a);
        parcel.writeString(this.f1128b);
        parcel.writeString(this.f1129c);
        parcel.writeString(this.f1130d);
        parcel.writeString(this.e);
        parcel.writeString(this.f1131f);
        parcel.writeString(this.f1132g);
        parcel.writeString(this.f1133h);
        parcel.writeString(this.f1135j);
        parcel.writeString(this.f1136k);
        parcel.writeString(this.f1134i);
    }
}
