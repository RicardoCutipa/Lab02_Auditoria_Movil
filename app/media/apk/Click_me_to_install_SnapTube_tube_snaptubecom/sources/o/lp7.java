package o;

import android.content.res.AssetManager;
import java.io.InputStream;
/* loaded from: classes.dex */
public class lp7 extends mu {
    public lp7(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // o.qc1
    public Class a() {
        return InputStream.class;
    }

    @Override // o.mu
    /* renamed from: g */
    public void c(InputStream inputStream) {
        inputStream.close();
    }

    @Override // o.mu
    /* renamed from: h */
    public InputStream f(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
