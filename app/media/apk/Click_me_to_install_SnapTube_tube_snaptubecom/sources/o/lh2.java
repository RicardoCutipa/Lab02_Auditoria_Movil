package o;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
/* loaded from: classes.dex */
public class lh2 extends mu {
    public lh2(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // o.qc1
    public Class a() {
        return AssetFileDescriptor.class;
    }

    @Override // o.mu
    /* renamed from: g */
    public void c(AssetFileDescriptor assetFileDescriptor) {
        assetFileDescriptor.close();
    }

    @Override // o.mu
    /* renamed from: h */
    public AssetFileDescriptor f(AssetManager assetManager, String str) {
        return assetManager.openFd(str);
    }
}
