package o;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.FileNotFoundException;
/* loaded from: classes.dex */
public final class lu extends b74 {
    public lu(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // o.qc1
    public Class a() {
        return AssetFileDescriptor.class;
    }

    @Override // o.b74
    /* renamed from: g */
    public void c(AssetFileDescriptor assetFileDescriptor) {
        assetFileDescriptor.close();
    }

    @Override // o.b74
    /* renamed from: h */
    public AssetFileDescriptor f(Uri uri, ContentResolver contentResolver) {
        AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, CampaignEx.JSON_KEY_AD_R);
        if (openAssetFileDescriptor != null) {
            return openAssetFileDescriptor;
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }
}
