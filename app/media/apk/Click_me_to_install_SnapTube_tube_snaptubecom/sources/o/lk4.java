package o;

import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.LocalVideoEpisodeInfo;
import com.snaptube.premium.model.NetVideoInfo;
import com.snaptube.premium.model.VideoCover;
import com.snaptube.premium.model.VideoType;
import java.io.File;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public final class lk4 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final long e;
    public final String f;
    public final int g;
    public final String h;
    public final long i;

    public lk4(String str, String str2, long j, String str3, long j2, String str4, int i, String str5, long j3) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = j2;
        this.f = str4;
        this.g = i;
        this.h = str5;
        this.i = j3;
    }

    public final lk4 a(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        return new lk4(str, this.b, this.c, rh2.b(str), this.e, this.f, this.g, this.h, this.i);
    }

    public final long b() {
        return this.i;
    }

    public final long c() {
        return this.c;
    }

    public final long d() {
        return this.e;
    }

    public final String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lk4)) {
            return false;
        }
        lk4 lk4Var = (lk4) obj;
        if (cr3.a(this.a, lk4Var.a) && cr3.a(this.b, lk4Var.b) && this.c == lk4Var.c && cr3.a(this.d, lk4Var.d) && this.e == lk4Var.e && cr3.a(this.f, lk4Var.f) && this.g == lk4Var.g && cr3.a(this.h, lk4Var.h) && this.i == lk4Var.i) {
            return true;
        }
        return false;
    }

    public final int f() {
        return this.g;
    }

    public final String g() {
        return this.a;
    }

    public final String h() {
        return this.f;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = this.a.hashCode() * 31;
        String str = this.b;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int a = (((hashCode4 + hashCode) * 31) + gq5.a(this.c)) * 31;
        String str2 = this.d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int a2 = (((a + hashCode2) * 31) + gq5.a(this.e)) * 31;
        String str3 = this.f;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i2 = (((a2 + hashCode3) * 31) + this.g) * 31;
        String str4 = this.h;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return ((i2 + i) * 31) + gq5.a(this.i);
    }

    public final String i() {
        return this.h;
    }

    public final String j() {
        return this.d;
    }

    public final LocalVideoAlbumInfo k() {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        arrayList.add(new LocalVideoEpisodeInfo(this.d, this.a, false));
        LocalVideoAlbumInfo localVideoAlbumInfo = new LocalVideoAlbumInfo(this.a.hashCode(), this.a, arrayList, "");
        localVideoAlbumInfo.setLock(false);
        File parentFile = new File(this.a).getParentFile();
        if (parentFile != null) {
            z = parentFile.canWrite();
        }
        localVideoAlbumInfo.setSystemFile(z);
        localVideoAlbumInfo.setCreateTime(this.i);
        localVideoAlbumInfo.setNetVideoInfo(l());
        return localVideoAlbumInfo;
    }

    public final NetVideoInfo l() {
        NetVideoInfo netVideoInfo = new NetVideoInfo();
        netVideoInfo.setTitle(this.d);
        netVideoInfo.setId(this.a.hashCode());
        netVideoInfo.setSource(this.f);
        netVideoInfo.setFormat(this.b);
        netVideoInfo.setDownloadIdentify("");
        netVideoInfo.setDuration(this.c);
        netVideoInfo.setCtime(this.i);
        netVideoInfo.setHasMediaMeta(true);
        VideoCover videoCover = new VideoCover();
        videoCover.setS(this.h);
        videoCover.setL(this.h);
        netVideoInfo.setCover(videoCover);
        netVideoInfo.setType(VideoType.MOVIE.getType());
        netVideoInfo.setTotalEpisodesNum(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(og8.j(this.f));
        netVideoInfo.setProviderNames(arrayList);
        return netVideoInfo;
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        long j = this.c;
        String str3 = this.d;
        long j2 = this.e;
        String str4 = this.f;
        int i = this.g;
        String str5 = this.h;
        long j3 = this.i;
        return "MediaBak(path=" + str + ", formatTag=" + str2 + ", duration=" + j + ", title=" + str3 + ", fileSize=" + j2 + ", source=" + str4 + ", mediaType=" + i + ", thumbnail=" + str5 + ", createTime=" + j3 + ")";
    }
}
