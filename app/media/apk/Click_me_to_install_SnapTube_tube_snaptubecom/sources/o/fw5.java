package o;

import com.snaptube.media.model.IMediaFile;
import java.util.Date;
/* loaded from: classes3.dex */
public class fw5 implements qe3 {
    public long a;
    public long b;
    public long c;
    public Date d;
    public IMediaFile e;

    @Override // o.qe3
    public Date A() {
        return this.d;
    }

    @Override // o.qe3
    public void B(Date date) {
        this.d = date;
    }

    @Override // o.qe3
    public boolean a() {
        return true;
    }

    @Override // o.qe3
    public void b(long j) {
        this.a = j;
    }

    @Override // o.qe3
    public void c(long j) {
        this.c = j;
    }

    @Override // o.qe3
    public void d(long j) {
        this.b = j;
    }

    @Override // o.qe3
    public void e(IMediaFile iMediaFile) {
        this.e = iMediaFile;
    }

    @Override // o.qe3
    public IMediaFile f() {
        return this.e;
    }

    @Override // o.qe3
    public long g() {
        return this.c;
    }

    @Override // o.qe3
    public String getId() {
        return String.valueOf(this.a);
    }

    @Override // o.qe3
    public long getPlaylistId() {
        return this.b;
    }

    public String toString() {
        return "PlaylistItemSql{id=" + this.a + ", playlistId=" + this.b + ", lastPlayingPos=" + this.c + ", dateAdded=" + this.d + ", mediaFile=" + this.e + '}';
    }
}
