package o;

import android.text.TextUtils;
import com.snaptube.media.model.IMediaFile;
import java.util.Date;
/* loaded from: classes3.dex */
public class hm4 implements IMediaFile {
    public String A;
    public boolean B;
    public String C;
    public long a;
    public long b;
    public String c;
    public long d;
    public Date e;
    public Date f;
    public String g;
    public int h;
    public int i;
    public int j;
    public String k;
    public String l;
    public long m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public String f573o;
    public long p;
    public String q;
    public String r;
    public String s;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public boolean y;
    public boolean z;

    @Override // com.snaptube.media.model.IMediaFile
    public Date A() {
        return this.e;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void B(Date date) {
        this.e = date;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void C(long j) {
        this.a = j;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public boolean D() {
        return this.z;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void E(String str) {
        this.n = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void F(String str) {
        this.r = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void G(boolean z) {
        this.y = z;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String H() {
        return this.t;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void I(String str) {
        this.u = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void J(String str) {
        this.x = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void K(long j) {
        this.b = j;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String L() {
        return this.w;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String M() {
        String z;
        if (!TextUtils.isEmpty(z())) {
            if (t0()) {
                z = p0();
            } else {
                z = z();
            }
            return rh2.b(z);
        } else if (TextUtils.isEmpty(getTitle())) {
            return "";
        } else {
            return getTitle();
        }
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void N(String str) {
        this.w = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void O(boolean z) {
        this.B = z;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String P() {
        return this.n;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public long Q() {
        return this.b;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void R(String str) {
        this.f573o = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String S() {
        return this.s;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void T(String str) {
        this.q = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String U() {
        return this.r;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void V(String str) {
        this.v = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String W() {
        return this.g;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String X() {
        return this.v;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void Y(String str) {
        this.c = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void Z(String str) {
        this.t = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void a0(Date date) {
        this.f = date;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void b0(long j) {
        this.p = j;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String c0() {
        return this.q;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void d0(String str) {
        this.l = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String e0() {
        return this.f573o;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String f0() {
        return this.k;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public long g0() {
        return this.p;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public long getDuration() {
        return this.m;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public int getHeight() {
        return this.j;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public long getId() {
        return this.a;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public int getMediaType() {
        return this.h;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String getTitle() {
        return this.l;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public int getWidth() {
        return this.i;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String h0() {
        return this.C;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void i0(String str) {
        this.A = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void j0(String str) {
        this.k = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void k0(int i) {
        this.j = i;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void l0(boolean z) {
        this.z = z;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void m0(int i) {
        this.h = i;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void n0(String str) {
        this.s = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void o0(String str) {
        this.C = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String p0() {
        return this.A;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void q0(int i) {
        this.i = i;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void r0(String str) {
        this.g = str;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void s0(long j) {
        this.d = j;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public void setDuration(long j) {
        this.m = j;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public boolean t0() {
        return this.y;
    }

    public String toString() {
        return "MediaFileSql{id=" + this.a + ", lock=" + this.y + ", path='" + this.c + "', originPath='" + this.A + "', title='" + this.l + "', taskId=" + this.b + ", fileSize=" + this.d + ", dateAdded=" + this.e + ", dateModified=" + this.f + ", mimeType='" + this.g + "', mediaType=" + this.h + ", width=" + this.i + ", height=" + this.j + ", referrerUrl='" + this.k + "', duration=" + this.m + ", album='" + this.n + "', artist='" + this.f573o + "', year=" + this.p + ", genre='" + this.q + "', artworkUrl='" + this.r + "', metaProviderId='" + this.s + "', metaProviderName='" + this.t + "', metaProviderUrl='" + this.u + "', metaAudioId='" + this.v + "', thumbnailUrl='" + this.w + "', formatTag='" + this.x + "', isSystemFile=" + this.z + "', unRead=" + this.B + "', mediaStoreUri=" + this.C + '}';
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String u0() {
        return this.u;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public long v0() {
        return this.d;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public Date w0() {
        return this.f;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public boolean x0() {
        return this.B;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String y0() {
        return this.x;
    }

    @Override // com.snaptube.media.model.IMediaFile
    public String z() {
        return this.c;
    }
}
