package com.phoenix.slog.record.log;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.base.config.GlobalConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.c76;
import o.no6;
import o.z35;
/* loaded from: classes3.dex */
public interface ILog extends Parcelable {
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;

    /* loaded from: classes3.dex */
    public static class CommonInfo implements Parcelable {
        public static final Parcelable.Creator<CommonInfo> CREATOR = new a();
        public String a;
        public String b;
        public String c;
        public String d;
        public long e;
        public long f;
        public String g;
        public String h;
        public int i;
        public String j;
        public String k;
        public String l;

        /* loaded from: classes3.dex */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public CommonInfo createFromParcel(Parcel parcel) {
                return new CommonInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public CommonInfo[] newArray(int i) {
                return new CommonInfo[i];
            }
        }

        /* loaded from: classes3.dex */
        public static final class b {
            public String a;
            public String b;
            public String c;
            public String d;
            public long e;
            public long f;
            public String g;
            public String h;
            public int i;
            public String j;
            public String k;
            public String l;

            public b m(int i) {
                this.i = i;
                return this;
            }

            public b n(long j) {
                this.e = j;
                return this;
            }

            public b o(String str) {
                this.h = str;
                return this;
            }

            public CommonInfo p() {
                return new CommonInfo(this);
            }

            public b q(String str) {
                this.b = str;
                return this;
            }

            public b r(String str) {
                this.c = str;
                return this;
            }

            public b s(String str) {
                this.j = str;
                return this;
            }

            public b t(String str) {
                this.k = str;
                return this;
            }

            public b u(String str) {
                this.l = str;
                return this;
            }

            public b v(String str) {
                this.d = str;
                return this;
            }

            public b w(long j) {
                this.f = j;
                return this;
            }

            public b x(String str) {
                this.a = str;
                return this;
            }

            public b y(String str) {
                this.g = str;
                return this;
            }

            public b() {
            }
        }

        public static b a() {
            return new b();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "CommonInfo{uuid='" + this.a + "', cpu='" + this.b + "', device='" + this.c + "', region='" + this.d + "', availableExternalStorage=" + this.e + ", totalExternalStorage=" + this.f + ", version='" + this.g + "', brand='" + this.h + "', site_extractor='" + PluginId.SITE_EXTRACTOR.getCurrentVersion() + "', video_search_engine='" + PluginId.VIDEO_SEARCH_ENGINE.getCurrentVersion() + "', youtube-data-adapter='" + PluginId.YOUTUBE_DATA_ADAPTER.getCurrentVersion() + "', api=" + this.i + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            parcel.writeString(this.c);
            parcel.writeString(this.d);
            parcel.writeLong(this.e);
            parcel.writeLong(this.f);
            parcel.writeString(this.g);
            parcel.writeString(this.h);
            parcel.writeInt(this.i);
        }

        public CommonInfo(b bVar) {
            this.a = bVar.a;
            this.b = bVar.b;
            this.c = bVar.c;
            this.d = bVar.d;
            this.e = bVar.e;
            this.f = bVar.f;
            this.g = bVar.g;
            this.h = bVar.h;
            this.i = bVar.i;
            this.j = bVar.j;
            this.k = bVar.k;
            this.l = bVar.l;
        }

        public CommonInfo(Parcel parcel) {
            this.a = parcel.readString();
            this.b = parcel.readString();
            this.c = parcel.readString();
            this.d = parcel.readString();
            this.e = parcel.readLong();
            this.f = parcel.readLong();
            this.g = parcel.readString();
            this.h = parcel.readString();
            this.i = parcel.readInt();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes3.dex */
    public @interface LogType {
    }

    /* loaded from: classes3.dex */
    public static class SnapNetworkInfo implements Parcelable {
        public static final Parcelable.Creator<SnapNetworkInfo> CREATOR = new a();
        public NetworkInfo a;
        public String b;
        public boolean c;
        public String d;
        public int e;
        public boolean f;

        /* loaded from: classes3.dex */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SnapNetworkInfo createFromParcel(Parcel parcel) {
                return new SnapNetworkInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public SnapNetworkInfo[] newArray(int i) {
                return new SnapNetworkInfo[i];
            }
        }

        private SnapNetworkInfo() {
        }

        public static SnapNetworkInfo b(boolean z) {
            NetworkInfo networkInfo;
            SnapNetworkInfo snapNetworkInfo = new SnapNetworkInfo();
            snapNetworkInfo.f = z;
            if (GlobalConfig.getAppContext() == null) {
                return snapNetworkInfo;
            }
            try {
                networkInfo = ((ConnectivityManager) GlobalConfig.getAppContext().getSystemService("connectivity")).getActiveNetworkInfo();
            } catch (Exception unused) {
                networkInfo = null;
            }
            snapNetworkInfo.a = networkInfo;
            if (networkInfo != null) {
                snapNetworkInfo.b = z35.m(GlobalConfig.getAppContext());
                snapNetworkInfo.d = c76.c(GlobalConfig.getAppContext());
                snapNetworkInfo.e = c76.d(GlobalConfig.getAppContext());
                snapNetworkInfo.c = z35.j(GlobalConfig.getAppContext());
            }
            return snapNetworkInfo;
        }

        public final String a() {
            String str;
            if (TextUtils.isEmpty(this.d)) {
                return "none";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.d);
            if (this.e == -1) {
                str = "";
            } else {
                str = ":" + this.e;
            }
            sb.append(str);
            return sb.toString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder("SnapNetworkInfo{");
            sb.append("networkInfo=");
            sb.append(this.a);
            sb.append(", ip='");
            if (TextUtils.isEmpty(this.b)) {
                str = "none";
            } else {
                str = this.b;
            }
            sb.append(str);
            sb.append('\'');
            sb.append(", isHotSpot=");
            sb.append(this.c);
            sb.append(", proxy='");
            sb.append(a());
            sb.append('\'');
            sb.append(", netCheck='");
            sb.append(this.f);
            sb.append('}');
            return sb.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.a, i);
            parcel.writeString(this.b);
            parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
            parcel.writeString(this.d);
            parcel.writeInt(this.e);
            parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        }

        public SnapNetworkInfo(Parcel parcel) {
            this.a = (NetworkInfo) parcel.readParcelable(NetworkInfo.class.getClassLoader());
            this.b = parcel.readString();
            this.c = parcel.readByte() != 0;
            this.d = parcel.readString();
            this.e = parcel.readInt();
            this.f = parcel.readByte() != 0;
        }
    }

    static {
        String str = no6.h(PhoenixApplication.y()) + "/snaptube/.slog/";
        a0 = str;
        String str2 = str + "extract/";
        b0 = str2;
        String str3 = str + "logcat/";
        c0 = str3;
        String str4 = str + "youtubeDataAdapter/";
        d0 = str4;
        String str5 = str + "search/";
        e0 = str5;
        String str6 = str + "feedback/";
        g0 = str6;
        String str7 = str6 + "fb_extract/";
        h0 = str7;
        String str8 = str6 + "fb_download/";
        i0 = str8;
        String str9 = str6 + "fb_play/";
        j0 = str9;
        k0 = str7 + "upload/";
        l0 = str8 + "upload/";
        m0 = str9 + "upload/";
        n0 = str2 + "upload/";
        o0 = str3 + "upload/";
        p0 = str4 + "upload/";
        q0 = str5 + "upload/";
    }
}
