package o;

import com.snaptube.video.videoextractor.model.PageContext;
/* loaded from: classes4.dex */
public abstract class ec2 extends cc2 {
    public final String c;

    public ec2(String str) {
        this.c = String.format("https://www.facebook.com/plugins/%s.php", str) + "?href=%s";
    }

    @Override // o.cc2
    public String a(PageContext pageContext) {
        return String.format(this.c, zb8.o(pageContext.i()));
    }
}
