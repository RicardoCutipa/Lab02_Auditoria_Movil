package com.snaptube.extractor.pluginlib.youtube.subtitle;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import o.ps7;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class Subtitle implements Parcelable {
    public static final Parcelable.Creator<Subtitle> CREATOR = new a();
    public String a;
    public String b;
    public String c;
    public Boolean d;
    public String e;
    public int f;

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public Subtitle createFromParcel(Parcel parcel) {
            return new Subtitle(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public Subtitle[] newArray(int i) {
            return new Subtitle[i];
        }
    }

    public Subtitle() {
    }

    public static JSONObject D(Subtitle subtitle) {
        if (subtitle == null) {
            return null;
        }
        try {
            return ps7.b(subtitle);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static Subtitle a(JSONObject jSONObject) {
        return ps7.a(jSONObject);
    }

    public static String b(String str, String str2) {
        if (str.startsWith("//")) {
            str = "https:" + str;
        } else if (str.startsWith("/")) {
            str = "https://www.youtube.com" + str;
        }
        String str3 = "";
        String replaceAll = str.replaceAll("&fmt=[^&]*", "").replaceAll("&tlang=[^&]*", "");
        StringBuilder sb = new StringBuilder();
        sb.append(replaceAll);
        sb.append("&fmt=");
        sb.append("ttml");
        if (str2 != null) {
            str3 = "&tlang=" + str2;
        }
        sb.append(str3);
        return sb.toString();
    }

    public static String f(JSONObject jSONObject) {
        if (jSONObject.has("simpleText")) {
            return jSONObject.getString("simpleText");
        }
        if (jSONObject.has("runs")) {
            return jSONObject.getJSONArray("runs").getJSONObject(0).getString("text");
        }
        return "";
    }

    public static Subtitle n(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Subtitle subtitle = new Subtitle();
        subtitle.a = b(jSONObject.getString("baseUrl"), null);
        subtitle.b = f(jSONObject.getJSONObject("name"));
        subtitle.c = jSONObject.getString(RemoteConfigConstants$RequestFieldKey.LANGUAGE_CODE);
        subtitle.d = Boolean.valueOf(jSONObject.getString("vssId").startsWith("a."));
        subtitle.e = jSONObject.optString("kind");
        subtitle.f = 0;
        return subtitle;
    }

    public static Subtitle p(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        Subtitle subtitle = new Subtitle();
        String string = jSONObject.getString(RemoteConfigConstants$RequestFieldKey.LANGUAGE_CODE);
        subtitle.c = string;
        subtitle.a = b(str, string);
        subtitle.b = f(jSONObject.getJSONObject("languageName"));
        subtitle.f = 1;
        return subtitle;
    }

    public void A(String str) {
        this.c = str;
    }

    public void B(int i) {
        this.f = i;
    }

    public void C(String str) {
        this.a = str;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.c;
    }

    public int h() {
        return this.f;
    }

    public String i() {
        return this.a;
    }

    public Boolean j() {
        return this.d;
    }

    public void q(Boolean bool) {
        this.d = bool;
    }

    public void s(String str) {
        this.e = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        Boolean bool = this.d;
        if (bool == null) {
            i2 = 0;
        } else if (bool.booleanValue()) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        parcel.writeByte((byte) i2);
        parcel.writeString(this.e);
        parcel.writeInt(this.f);
    }

    public void z(String str) {
        this.b = str;
    }

    public Subtitle(Parcel parcel) {
        Boolean valueOf;
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        byte readByte = parcel.readByte();
        if (readByte == 0) {
            valueOf = null;
        } else {
            valueOf = Boolean.valueOf(readByte == 1);
        }
        this.d = valueOf;
        this.e = parcel.readString();
        this.f = parcel.readInt();
    }
}
