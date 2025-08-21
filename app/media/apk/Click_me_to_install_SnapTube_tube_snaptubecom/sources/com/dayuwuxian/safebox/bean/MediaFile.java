package com.dayuwuxian.safebox.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import kotlin.Metadata;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0016R$\u0010#\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\u0016R\"\u0010*\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b\u001c\u0010'\"\u0004\b(\u0010)R\"\u0010-\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b\u0018\u0010'\"\u0004\b,\u0010)R$\u00101\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0013\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010\u0016R\"\u00106\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u00102\u001a\u0004\b3\u0010\u000e\"\u0004\b4\u00105R$\u00108\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0013\u001a\u0004\b7\u0010\u0011\"\u0004\b&\u0010\u0016R$\u0010:\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0013\u001a\u0004\b\u0012\u0010\u0011\"\u0004\b9\u0010\u0016R$\u0010=\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0013\u001a\u0004\b \u0010\u0011\"\u0004\b<\u0010\u0016R$\u0010@\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0013\u001a\u0004\b+\u0010\u0011\"\u0004\b?\u0010\u0016R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010J\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010&\u001a\u0004\b%\u0010'\"\u0004\bI\u0010)R\"\u0010M\u001a\u00020A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010C\u001a\u0004\bL\u0010E\"\u0004\b2\u0010GR\u0014\u0010O\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\u000e¨\u0006Q"}, d2 = {"Lcom/dayuwuxian/safebox/bean/MediaFile;", "Landroid/os/Parcelable;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "Lo/dd8;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", h.a, "F", "(Ljava/lang/String;)V", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "b", "getCover", "setCover", "cover", c.a, TtmlNode.TAG_P, "K", "title", "d", "i", "G", MediationEventBus.PARAM_PROVIDER, "", "e", "J", "()J", "B", "(J)V", Format.Fields.FILE_SIZE, f.c, "A", IntentUtil.DURATION, "g", "j", "H", "referrerUrl", "I", "q", "L", "(I)V", "type", "n", "thumbnailUrl", "setArtworkUrl", "artworkUrl", CampaignEx.JSON_KEY_AD_K, "C", SnaptubeAdModel.KEY_FORMAT, "l", "E", "originPath", "", "m", "Z", "s", "()Z", "M", "(Z)V", "unRead", "D", "id", o.a, "z", "isSystemFile", "getItemType", "itemType", "CREATOR", "safebox_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class MediaFile implements Parcelable, MultiItemEntity {
    @NotNull
    public static final a CREATOR = new a(null);
    public String a;
    public String b;
    public String c;
    public String d;
    public long e;
    public long f;
    public String g;
    public int h;
    public String i;
    public String j;
    public String k;
    public String l;
    public boolean m;
    public long n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f112o;

    /* loaded from: classes2.dex */
    public static final class a implements Parcelable.Creator {
        public a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public MediaFile createFromParcel(Parcel parcel) {
            cr3.f(parcel, "parcel");
            return new MediaFile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public MediaFile[] newArray(int i) {
            return new MediaFile[i];
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public MediaFile() {
    }

    public final void A(long j) {
        this.f = j;
    }

    public final void B(long j) {
        this.e = j;
    }

    public final void C(String str) {
        this.k = str;
    }

    public final void D(long j) {
        this.n = j;
    }

    public final void E(String str) {
        this.l = str;
    }

    public final void F(String str) {
        this.a = str;
    }

    public final void G(String str) {
        this.d = str;
    }

    public final void H(String str) {
        this.g = str;
    }

    public final void I(boolean z) {
        this.f112o = z;
    }

    public final void J(String str) {
        this.i = str;
    }

    public final void K(String str) {
        this.c = str;
    }

    public final void L(int i) {
        this.h = i;
    }

    public final void M(boolean z) {
        this.m = z;
    }

    public final String a() {
        return this.j;
    }

    public final long b() {
        return this.f;
    }

    public final long c() {
        return this.e;
    }

    public final String d() {
        return this.k;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final long e() {
        return this.n;
    }

    public final String f() {
        return this.l;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.h;
    }

    public final String h() {
        return this.a;
    }

    public final String i() {
        return this.d;
    }

    public final String j() {
        return this.g;
    }

    public final String n() {
        return this.i;
    }

    public final String p() {
        return this.c;
    }

    public final int q() {
        return this.h;
    }

    public final boolean s() {
        return this.m;
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        long j = this.e;
        long j2 = this.f;
        String str5 = this.g;
        int i = this.h;
        String str6 = this.i;
        String str7 = this.j;
        String str8 = this.k;
        String str9 = this.l;
        boolean z = this.m;
        long j3 = this.n;
        boolean z2 = this.f112o;
        return "MediaFile(path=" + str + ", cover=" + str2 + ", title=" + str3 + ", provider=" + str4 + ", fileSize=" + j + ", duration=" + j2 + ", referrerUrl=" + str5 + ", type=" + i + ", thumbnailUrl=" + str6 + ", artworkUrl=" + str7 + ", format=" + str8 + ", originPath=" + str9 + ", unRead=" + z + ", id=" + j3 + ", isSystemFile=" + z2 + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        cr3.f(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeLong(this.e);
        parcel.writeLong(this.f);
        parcel.writeString(this.g);
        parcel.writeInt(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeInt(this.m ? 1 : 0);
        parcel.writeLong(this.n);
        parcel.writeInt(this.f112o ? 1 : 0);
    }

    public final boolean z() {
        return this.f112o;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaFile(Parcel parcel) {
        this();
        cr3.f(parcel, "parcel");
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readLong();
        this.f = parcel.readLong();
        this.g = parcel.readString();
        this.h = parcel.readInt();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.m = parcel.readInt() == 1;
        this.n = parcel.readLong();
        this.f112o = parcel.readInt() == 1;
    }
}
