package o;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.net.URLDecoder;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes2.dex */
public final class rc1 extends v20 {
    public DataSpec e;
    public byte[] f;
    public int g;
    public int h;

    public rc1() {
        super(false);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(DataSpec dataSpec) {
        int length;
        e(dataSpec);
        this.e = dataSpec;
        this.h = (int) dataSpec.f;
        Uri uri = dataSpec.a;
        String scheme = uri.getScheme();
        if ("data".equals(scheme)) {
            String[] J0 = ni8.J0(uri.getSchemeSpecificPart(), RequestTimeModel.DELIMITER);
            if (J0.length == 2) {
                String str = J0[1];
                if (J0[0].contains(";base64")) {
                    try {
                        this.f = Base64.decode(str, 0);
                    } catch (IllegalArgumentException e) {
                        throw new ParserException("Error while parsing Base64 encoded string: " + str, e);
                    }
                } else {
                    this.f = ni8.f0(URLDecoder.decode(str, C.ASCII_NAME));
                }
                long j = dataSpec.g;
                if (j != -1) {
                    length = ((int) j) + this.h;
                } else {
                    length = this.f.length;
                }
                this.g = length;
                if (length <= this.f.length && this.h <= length) {
                    f(dataSpec);
                    return this.g - this.h;
                }
                this.f = null;
                throw new DataSourceException(0);
            }
            throw new ParserException("Unexpected URI format: " + uri);
        }
        throw new ParserException("Unsupported scheme: " + scheme);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
        if (this.f != null) {
            this.f = null;
            d();
        }
        this.e = null;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Uri getUri() {
        DataSpec dataSpec = this.e;
        if (dataSpec != null) {
            return dataSpec.a;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.g - this.h;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(ni8.j(this.f), this.h, bArr, i, min);
        this.h += min;
        c(min);
        return min;
    }
}
