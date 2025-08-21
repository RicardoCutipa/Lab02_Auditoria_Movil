package o;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.mobiuspace.youtube.ump.UmpException;
import com.mobiuspace.youtube.ump.proto.MediaHeader;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$LongRef;
import net.pubnative.mediation.adapter.model.FallbackNativeAdModel;
import o.qc8;
/* loaded from: classes4.dex */
public final class f89 extends v20 implements HttpDataSource {
    public final HttpDataSource e;
    public volatile boolean f;
    public qc8 g;
    public int h;
    public long i;
    public long j;

    /* loaded from: classes4.dex */
    public static final class a implements HttpDataSource.b {
        public final HttpDataSource.b a;

        public a(HttpDataSource.b bVar) {
            cr3.f(bVar, FallbackNativeAdModel.NETWORK_NAME);
            this.a = bVar;
        }

        @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0227a
        public HttpDataSource createDataSource() {
            HttpDataSource createDataSource = this.a.createDataSource();
            cr3.e(createDataSource, "fallback.createDataSource()");
            return new f89(createDataSource);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements qc8.a {
        public final /* synthetic */ DataSpec b;
        public final /* synthetic */ Ref$LongRef c;

        public b(DataSpec dataSpec, Ref$LongRef ref$LongRef) {
            this.b = dataSpec;
            this.c = ref$LongRef;
        }

        @Override // o.qc8.a
        public void a(String str) {
            f89.this.e.close();
            Uri parse = Uri.parse(str);
            byte[] c = tc8.c();
            DataSpec dataSpec = this.b;
            f89.this.e.a(new DataSpec(parse, c, dataSpec.e, 0L, -1L, dataSpec.h, dataSpec.i));
        }

        @Override // o.qc8.a
        public void b(MediaHeader mediaHeader) {
            if (mediaHeader != null) {
                Ref$LongRef ref$LongRef = this.c;
                Long l = mediaHeader.content_length;
                cr3.e(l, "mediaHeader.content_length");
                ref$LongRef.element = l.longValue();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f89(HttpDataSource httpDataSource) {
        super(true);
        cr3.f(httpDataSource, FallbackNativeAdModel.NETWORK_NAME);
        this.e = httpDataSource;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(DataSpec dataSpec) {
        String str;
        cr3.f(dataSpec, "dataSpec");
        if (!tc8.d(dataSpec.a.toString())) {
            Uri uri = dataSpec.a;
            if (uri != null) {
                str = uri.getPath();
            } else {
                str = null;
            }
            if (TextUtils.equals(str, "/videoplayback") && tc8.f(dataSpec.a)) {
                this.j = 0L;
                DataSpec h = h(dataSpec);
                e(h);
                this.i = this.e.a(h);
                Ref$LongRef ref$LongRef = new Ref$LongRef();
                ref$LongRef.element = -1L;
                qc8 qc8Var = new qc8(new jp4(this.e));
                qc8Var.l(new b(dataSpec, ref$LongRef));
                qc8Var.e(new byte[0], 0, 0);
                this.g = qc8Var;
                long j = dataSpec.g;
                if (j != -1) {
                    this.i = j;
                } else {
                    long j2 = ref$LongRef.element;
                    if (j2 > 0) {
                        this.i = j2;
                    }
                }
                this.f = true;
                f(h);
                return this.i;
            }
            return this.e.a(dataSpec);
        }
        throw new UmpException(-1, "unSupport sabr url");
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
        qc8 qc8Var = this.g;
        if (qc8Var != null) {
            qc8Var.a();
        }
        this.e.close();
        if (this.f) {
            d();
            this.f = false;
        }
    }

    @Override // o.v20, com.google.android.exoplayer2.upstream.a
    public Map getResponseHeaders() {
        Map responseHeaders = this.e.getResponseHeaders();
        cr3.e(responseHeaders, "fallback.responseHeaders");
        return responseHeaders;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Uri getUri() {
        return this.e.getUri();
    }

    public final DataSpec h(DataSpec dataSpec) {
        Object valueOf;
        Uri.Builder appendQueryParameter = dataSpec.a.buildUpon().appendQueryParameter("rn", String.valueOf(this.h));
        long j = dataSpec.f;
        long j2 = dataSpec.g;
        if (((int) j2) == -1) {
            valueOf = "";
        } else {
            valueOf = Long.valueOf((j2 + j) - 1);
        }
        Uri build = appendQueryParameter.appendQueryParameter("range", j + "-" + valueOf).build();
        this.h = this.h + 1;
        return new DataSpec(build, new byte[]{120, 0}, dataSpec.e, 0L, -1L, dataSpec.h, dataSpec.i);
    }

    public final boolean i(Map map) {
        String str;
        if (map == null) {
            return false;
        }
        List list = (List) map.get("Content-Type");
        if (list != null) {
            str = (String) CollectionsKt___CollectionsKt.a0(list);
        } else {
            str = null;
        }
        return tc8.e(str);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public int read(byte[] bArr, int i, int i2) {
        int read;
        if (!i(this.e.getResponseHeaders())) {
            return this.e.read(bArr, i, i2);
        }
        long j = this.i;
        if (j != -1) {
            long j2 = j - this.j;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        qc8 qc8Var = this.g;
        if (qc8Var != null) {
            read = qc8Var.e(bArr, i, i2);
        } else {
            read = this.e.read(bArr, i, i2);
        }
        if (read == -1) {
            return -1;
        }
        this.j += read;
        c(read);
        return read;
    }
}
