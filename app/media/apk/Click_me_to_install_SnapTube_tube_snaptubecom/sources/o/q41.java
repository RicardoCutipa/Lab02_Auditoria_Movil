package o;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import coil.decode.DataSource;
import coil.size.Size;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.FileInputStream;
import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public final class q41 implements vg2 {
    public final Context a;

    public q41(Context context) {
        cr3.f(context, "context");
        this.a = context;
    }

    @Override // o.vg2
    /* renamed from: d */
    public Object b(ma0 ma0Var, Uri uri, Size size, rj5 rj5Var, Continuation continuation) {
        FileInputStream openInputStream;
        if (f(uri)) {
            AssetFileDescriptor openAssetFileDescriptor = this.a.getContentResolver().openAssetFileDescriptor(uri, CampaignEx.JSON_KEY_AD_R);
            if (openAssetFileDescriptor == null) {
                openInputStream = null;
            } else {
                openInputStream = openAssetFileDescriptor.createInputStream();
            }
            if (openInputStream == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + uri + "'.").toString());
            }
        } else {
            openInputStream = this.a.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                throw new IllegalStateException(("Unable to open '" + uri + "'.").toString());
            }
        }
        return new ci7(se5.d(se5.l(openInputStream)), this.a.getContentResolver().getType(uri), DataSource.DISK);
    }

    @Override // o.vg2
    /* renamed from: e */
    public boolean a(Uri uri) {
        cr3.f(uri, "data");
        return cr3.a(uri.getScheme(), "content");
    }

    public final boolean f(Uri uri) {
        cr3.f(uri, "data");
        if (cr3.a(uri.getAuthority(), "com.android.contacts") && cr3.a(uri.getLastPathSegment(), "display_photo")) {
            return true;
        }
        return false;
    }

    @Override // o.vg2
    /* renamed from: g */
    public String c(Uri uri) {
        cr3.f(uri, "data");
        String uri2 = uri.toString();
        cr3.e(uri2, "data.toString()");
        return uri2;
    }
}
