package o;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public final class ci3 implements gs4 {
    public static final Pattern c = Pattern.compile("(.+?)='(.*?)';", 32);
    public final CharsetDecoder a = Charset.forName("UTF-8").newDecoder();
    public final CharsetDecoder b = Charset.forName("ISO-8859-1").newDecoder();

    @Override // o.gs4
    public Metadata a(is4 is4Var) {
        ByteBuffer byteBuffer = (ByteBuffer) ju.e(is4Var.c);
        String b = b(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (b == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = c.matcher(b);
        String str2 = null;
        for (int i = 0; matcher.find(i); i = matcher.end()) {
            String Q0 = ni8.Q0(matcher.group(1));
            String group = matcher.group(2);
            Q0.hashCode();
            if (!Q0.equals("streamurl")) {
                if (Q0.equals("streamtitle")) {
                    str = group;
                }
            } else {
                str2 = group;
            }
        }
        return new Metadata(new IcyInfo(bArr, str, str2));
    }

    public final String b(ByteBuffer byteBuffer) {
        try {
            return this.a.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String charBuffer = this.b.decode(byteBuffer).toString();
                this.b.reset();
                byteBuffer.rewind();
                return charBuffer;
            } catch (CharacterCodingException unused2) {
                this.b.reset();
                byteBuffer.rewind();
                return null;
            } catch (Throwable th) {
                this.b.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            this.a.reset();
            byteBuffer.rewind();
        }
    }
}
