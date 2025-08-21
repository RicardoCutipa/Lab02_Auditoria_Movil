package o;

import com.google.protobuf.ByteString;
/* loaded from: classes2.dex */
public final class oz7 {

    /* loaded from: classes2.dex */
    public class a implements c {
        final /* synthetic */ ByteString val$input;

        public a(ByteString byteString) {
            this.val$input = byteString;
        }

        @Override // o.oz7.c
        public byte byteAt(int i) {
            return this.val$input.byteAt(i);
        }

        @Override // o.oz7.c
        public int size() {
            return this.val$input.size();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements c {
        final /* synthetic */ byte[] val$input;

        public b(byte[] bArr) {
            this.val$input = bArr;
        }

        @Override // o.oz7.c
        public byte byteAt(int i) {
            return this.val$input[i];
        }

        @Override // o.oz7.c
        public int size() {
            return this.val$input.length;
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        byte byteAt(int i);

        int size();
    }

    private oz7() {
    }

    public static String escapeBytes(c cVar) {
        StringBuilder sb = new StringBuilder(cVar.size());
        for (int i = 0; i < cVar.size(); i++) {
            byte byteAt = cVar.byteAt(i);
            if (byteAt == 34) {
                sb.append("\\\"");
            } else if (byteAt == 39) {
                sb.append("\\'");
            } else if (byteAt != 92) {
                switch (byteAt) {
                    case 7:
                        sb.append("\\a");
                        continue;
                    case 8:
                        sb.append("\\b");
                        continue;
                    case 9:
                        sb.append("\\t");
                        continue;
                    case 10:
                        sb.append("\\n");
                        continue;
                    case 11:
                        sb.append("\\v");
                        continue;
                    case 12:
                        sb.append("\\f");
                        continue;
                    case 13:
                        sb.append("\\r");
                        continue;
                    default:
                        if (byteAt >= 32 && byteAt <= 126) {
                            sb.append((char) byteAt);
                            continue;
                        } else {
                            sb.append('\\');
                            sb.append((char) (((byteAt >>> 6) & 3) + 48));
                            sb.append((char) (((byteAt >>> 3) & 7) + 48));
                            sb.append((char) ((byteAt & 7) + 48));
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String escapeDoubleQuotesAndBackslashes(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    public static String escapeText(String str) {
        return escapeBytes(ByteString.copyFromUtf8(str));
    }

    public static String escapeBytes(ByteString byteString) {
        return escapeBytes(new a(byteString));
    }

    public static String escapeBytes(byte[] bArr) {
        return escapeBytes(new b(bArr));
    }
}
