package com.snaptube.exoplayer.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.snaptube.account.entity.UserInfo;
import com.snaptube.exoplayer.entity.ExternalActivityLink;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.Caption;
import com.snaptube.util.ProductionEnv;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import o.e08;
/* loaded from: classes3.dex */
public class VideoDetailInfo implements Parcelable {
    public long A;
    public Boolean A0;
    public long B;
    public long B0;
    public long C;
    public List C0;
    public long D;
    public String D0;
    public boolean E;
    public String E0;
    public boolean F;
    public boolean F0;
    public boolean G;
    public boolean G0;
    public VideoCreator H;
    public UserInfo I;
    public String J;
    public boolean K;
    public boolean L;
    public long M;
    public long N;
    public String O;
    public String P;
    public String Q;
    public String R;
    public String S;
    public String T;
    public String U;
    public String V;
    public String W;
    public ThirdPartyVideo X;
    public List Y;
    public Map Z;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public Boolean f0;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public String f375o;
    public String p;
    public String q;
    public String r;
    public String s;
    public String t;
    public String u;
    public List v;
    public boolean v0;
    public int w;
    public LinkedList w0;
    public int x;
    public boolean x0;
    public long y;
    public boolean y0;
    public long z;
    public List z0;
    public static final VideoDetailInfo H0 = new VideoDetailInfo();
    public static final Parcelable.Creator<VideoDetailInfo> CREATOR = new a();

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public VideoDetailInfo createFromParcel(Parcel parcel) {
            return new VideoDetailInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public VideoDetailInfo[] newArray(int i) {
            return new VideoDetailInfo[i];
        }
    }

    public VideoDetailInfo() {
        this.G = true;
        this.B0 = 0L;
        this.F0 = false;
        this.G0 = false;
        this.w = 1920;
        this.x = 1080;
    }

    public long a() {
        long z = e08.z(this.p);
        if (z < 0) {
            return 0L;
        }
        return z;
    }

    public Map b() {
        return this.Z;
    }

    public void c(String str, Object obj) {
        if (this.Z == null) {
            this.Z = new HashMap();
        }
        this.Z.put(str, obj);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "VideoDetailInfo{key='" + this.a + "', videoId='" + this.b + "', snaplistId='" + this.c + "', specialId='" + this.d + "', feedSourceId='" + this.e + "', creatorId='" + this.f + "', pos='" + this.g + "', serverTag='" + this.h + "', category='" + this.i + "', uniCategory='" + this.j + "', author='" + this.k + "', title='" + this.l + "', videoUrl='" + this.n + "', titleHotTag='" + this.f375o + "', duration='" + this.p + "', cover='" + this.q + "', meta='" + this.r + "', fromTag='" + this.s + "', factoryMark='" + this.t + "', firstFrameCover='" + this.u + "', tags=" + this.v + ", ratioWidth=" + this.w + ", ratioHeight=" + this.x + ", viewCount=" + this.y + ", loveCount=" + this.z + ", commentCount=" + this.A + ", shareCount=" + this.B + ", downloadCount=" + this.C + ", createDate=" + this.D + ", isFavorited=" + this.E + ", isRatioMocked=" + this.F + ", isContentVideo=" + this.G + ", creator=" + this.H + ", user=" + this.I + ", userId='" + this.J + "', isUGC=" + this.K + ", isCreator=" + this.L + ", startPosition=" + this.M + ", endPosition=" + this.N + ", referUrl='" + this.O + "', query='" + this.P + "', queryFrom='" + this.Q + "', listUrl='" + this.R + "', listTitle='" + this.S + "', cardPosition='" + this.T + "', fileUrl='" + this.U + "', scene='" + this.V + "', referVideoId='" + this.W + "', thirdPartyVideo=" + this.X + ", formats=" + this.Y + ", reportData=" + this.Z + ", canDelete=" + this.f0 + ", isSelectedVideo=" + this.v0 + ", externalActivityLinks=" + this.w0 + ", isPinned=" + this.x0 + ", isOriginal=" + this.y0 + ", captions=" + this.z0 + ", canShow=" + this.A0 + ", isReportMergeStartElapsed=" + this.F0 + ", isReportPlayVideoElapsed=" + this.G0 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.f375o);
        parcel.writeString(this.p);
        parcel.writeString(this.q);
        parcel.writeString(this.r);
        parcel.writeString(this.s);
        parcel.writeString(this.t);
        parcel.writeString(this.u);
        parcel.writeTypedList(this.v);
        parcel.writeInt(this.w);
        parcel.writeInt(this.x);
        parcel.writeLong(this.y);
        parcel.writeLong(this.z);
        parcel.writeLong(this.A);
        parcel.writeLong(this.B);
        parcel.writeLong(this.C);
        parcel.writeLong(this.D);
        parcel.writeByte(this.E ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.G ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.H, i);
        parcel.writeParcelable(this.I, i);
        parcel.writeString(this.J);
        parcel.writeByte(this.K ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.L ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.M);
        parcel.writeLong(this.N);
        parcel.writeString(this.O);
        parcel.writeString(this.P);
        parcel.writeString(this.Q);
        parcel.writeString(this.R);
        parcel.writeString(this.S);
        parcel.writeString(this.T);
        parcel.writeString(this.U);
        parcel.writeString(this.V);
        parcel.writeString(this.W);
        parcel.writeParcelable(this.X, i);
        parcel.writeTypedList(this.Y);
        Boolean bool = this.f0;
        int i3 = 2;
        if (bool == null) {
            i2 = 0;
        } else if (bool.booleanValue()) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        parcel.writeByte((byte) i2);
        parcel.writeByte(this.v0 ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.w0);
        parcel.writeByte(this.x0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.y0 ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.z0);
        Boolean bool2 = this.A0;
        if (bool2 == null) {
            i3 = 0;
        } else if (bool2.booleanValue()) {
            i3 = 1;
        }
        parcel.writeByte((byte) i3);
        parcel.writeLong(this.B0);
        parcel.writeStringList(this.C0);
        parcel.writeString(this.D0);
        parcel.writeByte(this.F0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.G0 ? (byte) 1 : (byte) 0);
        try {
            parcel.writeMap(this.Z);
        } catch (Throwable th) {
            if (!ProductionEnv.isLoggable()) {
                parcel.writeMap(Collections.emptyMap());
                return;
            }
            throw th;
        }
    }

    public VideoDetailInfo(Parcel parcel) {
        Boolean valueOf;
        this.G = true;
        this.B0 = 0L;
        this.F0 = false;
        this.G0 = false;
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.m = parcel.readString();
        this.n = parcel.readString();
        this.f375o = parcel.readString();
        this.p = parcel.readString();
        this.q = parcel.readString();
        this.r = parcel.readString();
        this.s = parcel.readString();
        this.t = parcel.readString();
        this.u = parcel.readString();
        this.v = parcel.createTypedArrayList(Tag.CREATOR);
        this.w = parcel.readInt();
        this.x = parcel.readInt();
        this.y = parcel.readLong();
        this.z = parcel.readLong();
        this.A = parcel.readLong();
        this.B = parcel.readLong();
        this.C = parcel.readLong();
        this.D = parcel.readLong();
        this.E = parcel.readByte() != 0;
        this.F = parcel.readByte() != 0;
        this.G = parcel.readByte() != 0;
        this.H = (VideoCreator) parcel.readParcelable(VideoCreator.class.getClassLoader());
        this.I = (UserInfo) parcel.readParcelable(UserInfo.class.getClassLoader());
        this.J = parcel.readString();
        this.K = parcel.readByte() != 0;
        this.L = parcel.readByte() != 0;
        this.M = parcel.readLong();
        this.N = parcel.readLong();
        this.O = parcel.readString();
        this.P = parcel.readString();
        this.Q = parcel.readString();
        this.R = parcel.readString();
        this.S = parcel.readString();
        this.T = parcel.readString();
        this.U = parcel.readString();
        this.V = parcel.readString();
        this.W = parcel.readString();
        this.X = (ThirdPartyVideo) parcel.readParcelable(ThirdPartyVideo.class.getClassLoader());
        this.Y = parcel.createTypedArrayList(Format.CREATOR);
        byte readByte = parcel.readByte();
        Boolean bool = null;
        if (readByte == 0) {
            valueOf = null;
        } else {
            valueOf = Boolean.valueOf(readByte == 1);
        }
        this.f0 = valueOf;
        this.v0 = parcel.readByte() != 0;
        LinkedList linkedList = new LinkedList();
        this.w0 = linkedList;
        parcel.readTypedList(linkedList, ExternalActivityLink.CREATOR);
        this.x0 = parcel.readByte() != 0;
        this.y0 = parcel.readByte() != 0;
        this.z0 = parcel.createTypedArrayList(Caption.CREATOR);
        byte readByte2 = parcel.readByte();
        if (readByte2 != 0) {
            bool = Boolean.valueOf(readByte2 == 1);
        }
        this.A0 = bool;
        this.B0 = parcel.readLong();
        this.C0 = parcel.createStringArrayList();
        this.D0 = parcel.readString();
        this.Z = new HashMap();
        this.F0 = parcel.readByte() != 0;
        this.G0 = parcel.readByte() != 0;
        parcel.readMap(this.Z, getClass().getClassLoader());
    }
}
