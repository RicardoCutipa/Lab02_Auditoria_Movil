package retrofit2;

import java.io.IOException;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import o.b23;
import o.di6;
import o.fi6;
import o.fp4;
import o.jy4;
import o.m73;
import o.qd0;
import o.qp2;
import o.td0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class RequestBuilder {
    private static final String PATH_SEGMENT_ALWAYS_ENCODE_SET = " \"<>^`{}|\\?#";
    private final m73 baseUrl;
    @Nullable
    private fi6 body;
    @Nullable
    private fp4 contentType;
    @Nullable
    private qp2.a formBuilder;
    private final boolean hasBody;
    private final b23.a headersBuilder;
    private final String method;
    @Nullable
    private jy4.a multipartBuilder;
    @Nullable
    private String relativeUrl;
    private final di6.a requestBuilder = new di6.a();
    @Nullable
    private m73.a urlBuilder;
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final Pattern PATH_TRAVERSAL = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* loaded from: classes5.dex */
    public static class ContentTypeOverridingRequestBody extends fi6 {
        private final fp4 contentType;
        private final fi6 delegate;

        public ContentTypeOverridingRequestBody(fi6 fi6Var, fp4 fp4Var) {
            this.delegate = fi6Var;
            this.contentType = fp4Var;
        }

        @Override // o.fi6
        public long contentLength() throws IOException {
            return this.delegate.contentLength();
        }

        @Override // o.fi6
        public fp4 contentType() {
            return this.contentType;
        }

        @Override // o.fi6
        public void writeTo(td0 td0Var) throws IOException {
            this.delegate.writeTo(td0Var);
        }
    }

    public RequestBuilder(String str, m73 m73Var, @Nullable String str2, @Nullable b23 b23Var, @Nullable fp4 fp4Var, boolean z, boolean z2, boolean z3) {
        this.method = str;
        this.baseUrl = m73Var;
        this.relativeUrl = str2;
        this.contentType = fp4Var;
        this.hasBody = z;
        if (b23Var != null) {
            this.headersBuilder = b23Var.d();
        } else {
            this.headersBuilder = new b23.a();
        }
        if (z2) {
            this.formBuilder = new qp2.a();
        } else if (z3) {
            jy4.a aVar = new jy4.a();
            this.multipartBuilder = aVar;
            aVar.f(jy4.k);
        }
    }

    private static String canonicalizeForPath(String str, boolean z) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt >= 32 && codePointAt < 127 && PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(codePointAt) == -1 && (z || (codePointAt != 47 && codePointAt != 37))) {
                i += Character.charCount(codePointAt);
            } else {
                qd0 qd0Var = new qd0();
                qd0Var.writeUtf8(str, 0, i);
                canonicalizeForPath(qd0Var, str, i, length, z);
                return qd0Var.readUtf8();
            }
        }
        return str;
    }

    public void addFormField(String str, String str2, boolean z) {
        if (z) {
            this.formBuilder.b(str, str2);
        } else {
            this.formBuilder.a(str, str2);
        }
    }

    public void addHeader(String str, String str2, boolean z) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.contentType = fp4.f(str2);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Malformed content type: " + str2, e);
            }
        } else if (z) {
            this.headersBuilder.e(str, str2);
        } else {
            this.headersBuilder.a(str, str2);
        }
    }

    public void addHeaders(b23 b23Var) {
        this.headersBuilder.b(b23Var);
    }

    public void addPart(b23 b23Var, fi6 fi6Var) {
        this.multipartBuilder.c(b23Var, fi6Var);
    }

    public void addPathParam(String str, String str2, boolean z) {
        if (this.relativeUrl != null) {
            String canonicalizeForPath = canonicalizeForPath(str2, z);
            String str3 = this.relativeUrl;
            String replace = str3.replace("{" + str + "}", canonicalizeForPath);
            if (!PATH_TRAVERSAL.matcher(replace).matches()) {
                this.relativeUrl = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    public void addQueryParam(String str, @Nullable String str2, boolean z) {
        String str3 = this.relativeUrl;
        if (str3 != null) {
            m73.a l = this.baseUrl.l(str3);
            this.urlBuilder = l;
            if (l != null) {
                this.relativeUrl = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
            }
        }
        if (z) {
            this.urlBuilder.a(str, str2);
        } else {
            this.urlBuilder.e(str, str2);
        }
    }

    public <T> void addTag(Class<T> cls, @Nullable T t) {
        this.requestBuilder.r(cls, t);
    }

    public di6.a get() {
        m73 v;
        m73.a aVar = this.urlBuilder;
        if (aVar != null) {
            v = aVar.f();
        } else {
            v = this.baseUrl.v(this.relativeUrl);
            if (v == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
            }
        }
        ContentTypeOverridingRequestBody contentTypeOverridingRequestBody = this.body;
        if (contentTypeOverridingRequestBody == null) {
            qp2.a aVar2 = this.formBuilder;
            if (aVar2 != null) {
                contentTypeOverridingRequestBody = aVar2.c();
            } else {
                jy4.a aVar3 = this.multipartBuilder;
                if (aVar3 != null) {
                    contentTypeOverridingRequestBody = aVar3.e();
                } else if (this.hasBody) {
                    contentTypeOverridingRequestBody = fi6.create((fp4) null, new byte[0]);
                }
            }
        }
        fp4 fp4Var = this.contentType;
        if (fp4Var != null) {
            if (contentTypeOverridingRequestBody != null) {
                contentTypeOverridingRequestBody = new ContentTypeOverridingRequestBody(contentTypeOverridingRequestBody, fp4Var);
            } else {
                this.headersBuilder.a("Content-Type", fp4Var.toString());
            }
        }
        return this.requestBuilder.t(v).i(this.headersBuilder.f()).j(this.method, contentTypeOverridingRequestBody);
    }

    public void setBody(fi6 fi6Var) {
        this.body = fi6Var;
    }

    public void setRelativeUrl(Object obj) {
        this.relativeUrl = obj.toString();
    }

    public void addPart(jy4.c cVar) {
        this.multipartBuilder.d(cVar);
    }

    private static void canonicalizeForPath(qd0 qd0Var, String str, int i, int i2, boolean z) {
        qd0 qd0Var2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt >= 32 && codePointAt < 127 && PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(codePointAt) == -1 && (z || (codePointAt != 47 && codePointAt != 37))) {
                    qd0Var.C0(codePointAt);
                } else {
                    if (qd0Var2 == null) {
                        qd0Var2 = new qd0();
                    }
                    qd0Var2.C0(codePointAt);
                    while (!qd0Var2.exhausted()) {
                        byte readByte = qd0Var2.readByte();
                        qd0Var.writeByte(37);
                        char[] cArr = HEX_DIGITS;
                        qd0Var.writeByte(cArr[((readByte & 255) >> 4) & 15]);
                        qd0Var.writeByte(cArr[readByte & 15]);
                    }
                }
            }
            i += Character.charCount(codePointAt);
        }
    }
}
