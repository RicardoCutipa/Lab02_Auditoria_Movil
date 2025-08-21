package o;

import com.snaptube.media.model.IPlaylist;
import java.util.Date;
import java.util.List;
/* loaded from: classes3.dex */
public class lw5 implements IPlaylist {
    public long a;
    public String b;
    public int c;
    public int d;
    public Date e;
    public List f;
    public ud1 g;

    @Override // com.snaptube.media.model.IPlaylist
    public Date A() {
        return this.e;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public void B(Date date) {
        this.e = date;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public void C(long j) {
        this.a = j;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public boolean a() {
        return true;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public int b() {
        return this.d;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public void c(List list) {
        this.f = list;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public void d(int i) {
        this.d = i;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public void e(int i) {
        this.c = i;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public List f() {
        return this.f;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public ud1 g() {
        return this.g;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public long getId() {
        return this.a;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public String getName() {
        return this.b;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public int getType() {
        return this.c;
    }

    @Override // com.snaptube.media.model.IPlaylist
    public void h(String str) {
        this.b = str;
    }
}
