package o;

import com.snaptube.extractor.pluginlib.common.AvailabilityChecker;
import com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.ObjToIntMap;
import com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token;
import io.intercom.android.sdk.models.carousel.ActionType;
import io.intercom.android.sdk.views.holder.AttributeType;
import net.pubnative.library.request.PubnativeRequest;
/* loaded from: classes3.dex */
public class t48 {
    public boolean a;
    public int d;
    public int g;
    public int k;
    public final String l;

    /* renamed from: o  reason: collision with root package name */
    public int f655o;
    public int p;
    public final int q;
    public String b = "";
    public char[] c = new char[128];
    public final ObjToIntMap e = new ObjToIntMap(50);
    public final int[] f = new int[3];
    public boolean h = false;
    public int i = 0;
    public int j = -1;
    public int m = 0;
    public int n = 0;

    public t48(String str, int i, int i2) {
        this.l = str;
        this.k = i;
        this.q = i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Token A(String str, boolean z) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1335458389:
                if (str.equals("delete")) {
                    c = 0;
                    break;
                }
                break;
            case -1305664359:
                if (str.equals("extends")) {
                    c = 1;
                    break;
                }
                break;
            case -1289153612:
                if (str.equals("export")) {
                    c = 2;
                    break;
                }
                break;
            case -1184795739:
                if (str.equals("import")) {
                    c = 3;
                    break;
                }
                break;
            case -977423767:
                if (str.equals("public")) {
                    c = 4;
                    break;
                }
                break;
            case -934396624:
                if (str.equals("return")) {
                    c = 5;
                    break;
                }
                break;
            case -915384400:
                if (str.equals("implements")) {
                    c = 6;
                    break;
                }
                break;
            case -892481938:
                if (str.equals("static")) {
                    c = 7;
                    break;
                }
                break;
            case -889473228:
                if (str.equals("switch")) {
                    c = '\b';
                    break;
                }
                break;
            case -858802543:
                if (str.equals("typeof")) {
                    c = '\t';
                    break;
                }
                break;
            case -853259901:
                if (str.equals("finally")) {
                    c = '\n';
                    break;
                }
                break;
            case -807062458:
                if (str.equals("package")) {
                    c = 11;
                    break;
                }
                break;
            case -608539730:
                if (str.equals("protected")) {
                    c = '\f';
                    break;
                }
                break;
            case -567202649:
                if (str.equals(ActionType.CONTINUE)) {
                    c = '\r';
                    break;
                }
                break;
            case -314497661:
                if (str.equals("private")) {
                    c = 14;
                    break;
                }
                break;
            case 3211:
                if (str.equals(com.mbridge.msdk.foundation.entity.b.JSON_KEY_DO)) {
                    c = 15;
                    break;
                }
                break;
            case 3357:
                if (str.equals("if")) {
                    c = 16;
                    break;
                }
                break;
            case 3365:
                if (str.equals("in")) {
                    c = 17;
                    break;
                }
                break;
            case 101577:
                if (str.equals("for")) {
                    c = 18;
                    break;
                }
                break;
            case 107035:
                if (str.equals("let")) {
                    c = 19;
                    break;
                }
                break;
            case 108960:
                if (str.equals("new")) {
                    c = 20;
                    break;
                }
                break;
            case 115131:
                if (str.equals("try")) {
                    c = 21;
                    break;
                }
                break;
            case 116519:
                if (str.equals("var")) {
                    c = 22;
                    break;
                }
                break;
            case 3046192:
                if (str.equals("case")) {
                    c = 23;
                    break;
                }
                break;
            case 3116345:
                if (str.equals("else")) {
                    c = 24;
                    break;
                }
                break;
            case 3118337:
                if (str.equals("enum")) {
                    c = 25;
                    break;
                }
                break;
            case 3392903:
                if (str.equals("null")) {
                    c = 26;
                    break;
                }
                break;
            case 3559070:
                if (str.equals("this")) {
                    c = 27;
                    break;
                }
                break;
            case 3569038:
                if (str.equals("true")) {
                    c = 28;
                    break;
                }
                break;
            case 3625364:
                if (str.equals("void")) {
                    c = 29;
                    break;
                }
                break;
            case 3649734:
                if (str.equals(AvailabilityChecker.METHOD_WITH)) {
                    c = 30;
                    break;
                }
                break;
            case 93223254:
                if (str.equals("await")) {
                    c = 31;
                    break;
                }
                break;
            case 94001407:
                if (str.equals("break")) {
                    c = ' ';
                    break;
                }
                break;
            case 94432955:
                if (str.equals("catch")) {
                    c = '!';
                    break;
                }
                break;
            case 94742904:
                if (str.equals("class")) {
                    c = '\"';
                    break;
                }
                break;
            case 94844771:
                if (str.equals("const")) {
                    c = '#';
                    break;
                }
                break;
            case 97196323:
                if (str.equals("false")) {
                    c = '$';
                    break;
                }
                break;
            case 109801339:
                if (str.equals("super")) {
                    c = '%';
                    break;
                }
                break;
            case 110339814:
                if (str.equals("throw")) {
                    c = '&';
                    break;
                }
                break;
            case 113101617:
                if (str.equals("while")) {
                    c = '\'';
                    break;
                }
                break;
            case 114974605:
                if (str.equals("yield")) {
                    c = '(';
                    break;
                }
                break;
            case 502623545:
                if (str.equals("interface")) {
                    c = ')';
                    break;
                }
                break;
            case 547812385:
                if (str.equals("debugger")) {
                    c = '*';
                    break;
                }
                break;
            case 902025516:
                if (str.equals("instanceof")) {
                    c = '+';
                    break;
                }
                break;
            case 1380938712:
                if (str.equals("function")) {
                    c = ',';
                    break;
                }
                break;
            case 1544803905:
                if (str.equals("default")) {
                    c = '-';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return Token.DELPROP;
            case 1:
            case 25:
            case 31:
            case '\"':
            case '%':
                return Token.RESERVED;
            case 2:
                return Token.EXPORT;
            case 3:
                return Token.IMPORT;
            case 4:
            case 6:
            case 7:
            case 11:
            case '\f':
            case 14:
            case ')':
                if (z) {
                    return Token.RESERVED;
                }
                break;
            case 5:
                return Token.RETURN;
            case '\b':
                return Token.SWITCH;
            case '\t':
                return Token.TYPEOF;
            case '\n':
                return Token.FINALLY;
            case '\r':
                return Token.CONTINUE;
            case 15:
                return Token.DO;
            case 16:
                return Token.IF;
            case 17:
                return Token.IN;
            case 18:
                return Token.FOR;
            case 19:
                return Token.LET;
            case 20:
                return Token.NEW;
            case 21:
                return Token.TRY;
            case 22:
                return Token.VAR;
            case 23:
                return Token.CASE;
            case 24:
                return Token.ELSE;
            case 26:
                return Token.NULL;
            case 27:
                return Token.THIS;
            case 28:
                return Token.TRUE;
            case 29:
                return Token.VOID;
            case 30:
                return Token.WITH;
            case ' ':
                return Token.BREAK;
            case '!':
                return Token.CATCH;
            case '#':
                return Token.CONST;
            case '$':
                return Token.FALSE;
            case '&':
                return Token.THROW;
            case '\'':
                return Token.WHILE;
            case '(':
                return Token.YIELD;
            case '*':
                return Token.DEBUGGER;
            case '+':
                return Token.INSTANCEOF;
            case ',':
                return Token.FUNCTION;
            case '-':
                return Token.DEFAULT;
        }
        return Token.EOF;
    }

    public static Token B(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1888027236:
                if (str.equals("volatile")) {
                    c = 0;
                    break;
                }
                break;
            case -1466596076:
                if (str.equals("synchronized")) {
                    c = 1;
                    break;
                }
                break;
            case -1335458389:
                if (str.equals("delete")) {
                    c = 2;
                    break;
                }
                break;
            case -1325958191:
                if (str.equals("double")) {
                    c = 3;
                    break;
                }
                break;
            case -1305664359:
                if (str.equals("extends")) {
                    c = 4;
                    break;
                }
                break;
            case -1289153612:
                if (str.equals("export")) {
                    c = 5;
                    break;
                }
                break;
            case -1184795739:
                if (str.equals("import")) {
                    c = 6;
                    break;
                }
                break;
            case -1052618729:
                if (str.equals("native")) {
                    c = 7;
                    break;
                }
                break;
            case -977423767:
                if (str.equals("public")) {
                    c = '\b';
                    break;
                }
                break;
            case -934396624:
                if (str.equals("return")) {
                    c = '\t';
                    break;
                }
                break;
            case -915384400:
                if (str.equals("implements")) {
                    c = '\n';
                    break;
                }
                break;
            case -892481938:
                if (str.equals("static")) {
                    c = 11;
                    break;
                }
                break;
            case -889473228:
                if (str.equals("switch")) {
                    c = '\f';
                    break;
                }
                break;
            case -874432947:
                if (str.equals("throws")) {
                    c = '\r';
                    break;
                }
                break;
            case -858802543:
                if (str.equals("typeof")) {
                    c = 14;
                    break;
                }
                break;
            case -853259901:
                if (str.equals("finally")) {
                    c = 15;
                    break;
                }
                break;
            case -807062458:
                if (str.equals("package")) {
                    c = 16;
                    break;
                }
                break;
            case -608539730:
                if (str.equals("protected")) {
                    c = 17;
                    break;
                }
                break;
            case -567202649:
                if (str.equals(ActionType.CONTINUE)) {
                    c = 18;
                    break;
                }
                break;
            case -314497661:
                if (str.equals("private")) {
                    c = 19;
                    break;
                }
                break;
            case 3211:
                if (str.equals(com.mbridge.msdk.foundation.entity.b.JSON_KEY_DO)) {
                    c = 20;
                    break;
                }
                break;
            case 3357:
                if (str.equals("if")) {
                    c = 21;
                    break;
                }
                break;
            case 3365:
                if (str.equals("in")) {
                    c = 22;
                    break;
                }
                break;
            case 101577:
                if (str.equals("for")) {
                    c = 23;
                    break;
                }
                break;
            case 104431:
                if (str.equals("int")) {
                    c = 24;
                    break;
                }
                break;
            case 107035:
                if (str.equals("let")) {
                    c = 25;
                    break;
                }
                break;
            case 108960:
                if (str.equals("new")) {
                    c = 26;
                    break;
                }
                break;
            case 115131:
                if (str.equals("try")) {
                    c = 27;
                    break;
                }
                break;
            case 116519:
                if (str.equals("var")) {
                    c = 28;
                    break;
                }
                break;
            case 3039496:
                if (str.equals("byte")) {
                    c = 29;
                    break;
                }
                break;
            case 3046192:
                if (str.equals("case")) {
                    c = 30;
                    break;
                }
                break;
            case 3052374:
                if (str.equals("char")) {
                    c = 31;
                    break;
                }
                break;
            case 3116345:
                if (str.equals("else")) {
                    c = ' ';
                    break;
                }
                break;
            case 3118337:
                if (str.equals("enum")) {
                    c = '!';
                    break;
                }
                break;
            case 3178851:
                if (str.equals("goto")) {
                    c = '\"';
                    break;
                }
                break;
            case 3327612:
                if (str.equals(PubnativeRequest.Parameters.LONG)) {
                    c = '#';
                    break;
                }
                break;
            case 3392903:
                if (str.equals("null")) {
                    c = '$';
                    break;
                }
                break;
            case 3559070:
                if (str.equals("this")) {
                    c = '%';
                    break;
                }
                break;
            case 3569038:
                if (str.equals("true")) {
                    c = '&';
                    break;
                }
                break;
            case 3625364:
                if (str.equals("void")) {
                    c = '\'';
                    break;
                }
                break;
            case 3649734:
                if (str.equals(AvailabilityChecker.METHOD_WITH)) {
                    c = '(';
                    break;
                }
                break;
            case 64711720:
                if (str.equals(AttributeType.BOOLEAN)) {
                    c = ')';
                    break;
                }
                break;
            case 94001407:
                if (str.equals("break")) {
                    c = '*';
                    break;
                }
                break;
            case 94432955:
                if (str.equals("catch")) {
                    c = '+';
                    break;
                }
                break;
            case 94742904:
                if (str.equals("class")) {
                    c = ',';
                    break;
                }
                break;
            case 94844771:
                if (str.equals("const")) {
                    c = '-';
                    break;
                }
                break;
            case 97196323:
                if (str.equals("false")) {
                    c = '.';
                    break;
                }
                break;
            case 97436022:
                if (str.equals("final")) {
                    c = '/';
                    break;
                }
                break;
            case 97526364:
                if (str.equals(AttributeType.FLOAT)) {
                    c = '0';
                    break;
                }
                break;
            case 109413500:
                if (str.equals("short")) {
                    c = '1';
                    break;
                }
                break;
            case 109801339:
                if (str.equals("super")) {
                    c = '2';
                    break;
                }
                break;
            case 110339814:
                if (str.equals("throw")) {
                    c = '3';
                    break;
                }
                break;
            case 113101617:
                if (str.equals("while")) {
                    c = '4';
                    break;
                }
                break;
            case 114974605:
                if (str.equals("yield")) {
                    c = '5';
                    break;
                }
                break;
            case 502623545:
                if (str.equals("interface")) {
                    c = '6';
                    break;
                }
                break;
            case 547812385:
                if (str.equals("debugger")) {
                    c = '7';
                    break;
                }
                break;
            case 902025516:
                if (str.equals("instanceof")) {
                    c = '8';
                    break;
                }
                break;
            case 1052746378:
                if (str.equals("transient")) {
                    c = '9';
                    break;
                }
                break;
            case 1380938712:
                if (str.equals("function")) {
                    c = ':';
                    break;
                }
                break;
            case 1544803905:
                if (str.equals("default")) {
                    c = ';';
                    break;
                }
                break;
            case 1732898850:
                if (str.equals("abstract")) {
                    c = '<';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 3:
            case 4:
            case 6:
            case 7:
            case '\b':
            case '\n':
            case 11:
            case '\r':
            case 16:
            case 17:
            case 19:
            case 24:
            case 29:
            case 31:
            case '!':
            case '\"':
            case '#':
            case ')':
            case ',':
            case '/':
            case '0':
            case '1':
            case '2':
            case '6':
            case '9':
            case '<':
                return Token.RESERVED;
            case 2:
                return Token.DELPROP;
            case 5:
                return Token.EXPORT;
            case '\t':
                return Token.RETURN;
            case '\f':
                return Token.SWITCH;
            case 14:
                return Token.TYPEOF;
            case 15:
                return Token.FINALLY;
            case 18:
                return Token.CONTINUE;
            case 20:
                return Token.DO;
            case 21:
                return Token.IF;
            case 22:
                return Token.IN;
            case 23:
                return Token.FOR;
            case 25:
                return Token.LET;
            case 26:
                return Token.NEW;
            case 27:
                return Token.TRY;
            case 28:
                return Token.VAR;
            case 30:
                return Token.CASE;
            case ' ':
                return Token.ELSE;
            case '$':
                return Token.NULL;
            case '%':
                return Token.THIS;
            case '&':
                return Token.TRUE;
            case '\'':
                return Token.VOID;
            case '(':
                return Token.WITH;
            case '*':
                return Token.BREAK;
            case '+':
                return Token.CATCH;
            case '-':
                return Token.CONST;
            case '.':
                return Token.FALSE;
            case '3':
                return Token.THROW;
            case '4':
                return Token.WHILE;
            case '5':
                return Token.YIELD;
            case '7':
                return Token.DEBUGGER;
            case '8':
                return Token.INSTANCEOF;
            case ':':
                return Token.FUNCTION;
            case ';':
                return Token.DEFAULT;
            default:
                return Token.EOF;
        }
    }

    public static String b(String str) {
        int length = str.length() - 1;
        StringBuilder sb = new StringBuilder(str.substring(0, length));
        sb.append("\\u");
        String hexString = Integer.toHexString(str.charAt(length));
        for (int i = 0; i < 4 - hexString.length(); i++) {
            sb.append('0');
        }
        sb.append(hexString);
        return sb.toString();
    }

    public static boolean j(int i) {
        if (i <= 90) {
            if (65 > i) {
                return false;
            }
            return true;
        } else if (97 > i || i > 122) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean k(int i) {
        if (48 <= i && i <= 57) {
            return true;
        }
        return false;
    }

    public static boolean l(int i, int i2) {
        if ((i == 10 && k(i2)) || ((i == 16 && n(i2)) || ((i == 8 && s(i2)) || (i == 2 && m(i2))))) {
            return true;
        }
        return false;
    }

    public static boolean m(int i) {
        if (48 != i && i != 49) {
            return false;
        }
        return true;
    }

    public static boolean n(int i) {
        if ((48 <= i && i <= 57) || ((97 <= i && i <= 102) || (65 <= i && i <= 70))) {
            return true;
        }
        return false;
    }

    public static boolean o(int i) {
        if (i > 127 && Character.getType((char) i) == 16) {
            return true;
        }
        return false;
    }

    public static boolean p(int i) {
        if ((57296 & i) != 0) {
            return false;
        }
        if (i != 10 && i != 13 && i != 8232 && i != 8233) {
            return false;
        }
        return true;
    }

    public static boolean q(int i) {
        if (i <= 127) {
            if (i == 32 || i == 9 || i == 12 || i == 11) {
                return true;
            }
            return false;
        } else if (i == 160 || i == 65279 || Character.getType((char) i) == 12) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean r(String str, int i, boolean z) {
        if (Token.EOF != z(str, i, z)) {
            return true;
        }
        return false;
    }

    public static boolean s(int i) {
        if (48 <= i && i <= 55) {
            return true;
        }
        return false;
    }

    public static Token z(String str, int i, boolean z) {
        if (i < 200) {
            return B(str);
        }
        return A(str, z);
    }

    public final void C(int i) {
        int i2 = this.g;
        if (i2 != 0 && this.f[i2 - 1] == 10) {
            ty3.a();
        }
        int[] iArr = this.f;
        int i3 = this.g;
        this.g = i3 + 1;
        iArr[i3] = i;
        this.n--;
    }

    public final void D(int i) {
        int[] iArr = this.f;
        int i2 = this.g;
        this.g = i2 + 1;
        iArr[i2] = i;
        this.n--;
    }

    public final void a(int i) {
        int i2 = this.d;
        char[] cArr = this.c;
        if (i2 == cArr.length) {
            char[] cArr2 = new char[cArr.length * 2];
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            this.c = cArr2;
        }
        this.c[i2] = (char) i;
        this.d = i2 + 1;
    }

    public final int c() {
        return e(true, false);
    }

    public final int d(boolean z) {
        return e(z, false);
    }

    public final int e(boolean z, boolean z2) {
        int i;
        int i2 = this.g;
        if (i2 != 0) {
            this.n++;
            int[] iArr = this.f;
            int i3 = i2 - 1;
            this.g = i3;
            return iArr[i3];
        }
        while (this.m != this.l.length()) {
            this.n++;
            String str = this.l;
            int i4 = this.m;
            this.m = i4 + 1;
            char charAt = str.charAt(i4);
            if (!z2 && (i = this.j) >= 0) {
                if (i == 13 && charAt == '\n') {
                    this.j = 10;
                } else {
                    this.j = -1;
                    this.i = this.m - 1;
                    this.k++;
                }
            }
            if (charAt <= 127) {
                if (charAt == '\n' || charAt == '\r') {
                    this.j = charAt;
                } else {
                    return charAt;
                }
            } else if (charAt == 65279) {
                return charAt;
            } else {
                if (!z || !o(charAt)) {
                    if (p(charAt)) {
                        this.j = charAt;
                    } else {
                        return charAt;
                    }
                }
            }
            return 10;
        }
        this.h = true;
        return -1;
    }

    public final int f() {
        return e(true, true);
    }

    public final int g(boolean z) {
        return e(z, true);
    }

    public final String h() {
        this.p = this.n;
        return new String(this.c, 0, this.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:197:0x0259, code lost:
        if (t(42) != false) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x025b, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x025d, code lost:
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x025e, code lost:
        r3 = c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0262, code lost:
        if (r3 == (-1)) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0264, code lost:
        if (r3 != 42) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0267, code lost:
        if (r3 != 47) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0269, code lost:
        if (r2 == false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x026b, code lost:
        r18.p = r18.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0271, code lost:
        return com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token.COMMENT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0272, code lost:
        r18.p = r18.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0277, code lost:
        r18.p = r18.n - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0283, code lost:
        throw new com.snaptube.extractor.pluginlib.sites.youtube.ParsingException("unterminated comment");
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0435 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0125  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:199:0x025d -> B:200:0x025e). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:202:0x0264 -> B:198:0x025b). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token i() {
        /*
            Method dump skipped, instructions count: 1450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.t48.i():com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token");
    }

    public final boolean t(int i) {
        int f = f();
        if (f == i) {
            this.p = this.n;
            return true;
        }
        D(f);
        return false;
    }

    public Token u() {
        Token i = i();
        while (true) {
            if (i != Token.EOL && i != Token.COMMENT) {
                return i;
            }
            i = i();
        }
    }

    public final int v() {
        int c = c();
        C(c);
        return c;
    }

    public final int w(int i, int i2) {
        if (l(i, i2)) {
            a(i2);
            i2 = c();
            if (i2 != -1) {
                while (true) {
                    if (i2 == 95) {
                        i2 = c();
                        if (i2 != 10 && i2 != -1) {
                            if (!l(i, i2)) {
                                C(i2);
                                return 95;
                            }
                            a(95);
                        } else {
                            return -2;
                        }
                    } else if (!l(i, i2)) {
                        break;
                    } else {
                        a(i2);
                        i2 = c();
                        if (i2 == -1) {
                            return -1;
                        }
                    }
                }
            } else {
                return -1;
            }
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0092, code lost:
        throw new com.snaptube.extractor.pluginlib.sites.youtube.ParsingException("msg.unterminated.re.lit");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void x(com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token r9) {
        /*
            r8 = this;
            int r0 = r8.f655o
            r1 = 0
            r8.d = r1
            com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token r2 = com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token.ASSIGN_DIV
            r3 = 1
            java.lang.String r4 = "msg.unterminated.re.lit"
            if (r9 != r2) goto L12
            r9 = 61
            r8.a(r9)
            goto L21
        L12:
            com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token r2 = com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token.DIV
            if (r9 == r2) goto L19
            o.ty3.a()
        L19:
            int r9 = r8.v()
            r2 = 42
            if (r9 == r2) goto L93
        L21:
            r9 = 0
        L22:
            int r2 = r8.c()
            r5 = 47
            r6 = -1
            if (r2 != r5) goto L62
            if (r9 == 0) goto L2e
            goto L62
        L2e:
            int r9 = r8.d
        L30:
            int r2 = r8.f()
            java.lang.String r3 = "gimysu"
            int r3 = r3.indexOf(r2)
            if (r3 == r6) goto L40
            r8.a(r2)
            goto L30
        L40:
            boolean r3 = j(r2)
            if (r3 != 0) goto L5a
            r8.D(r2)
            int r2 = r8.d
            int r0 = r0 + r2
            int r0 = r0 + 2
            r8.p = r0
            java.lang.String r0 = new java.lang.String
            char[] r2 = r8.c
            r0.<init>(r2, r1, r9)
            r8.b = r0
            return
        L5a:
            com.snaptube.extractor.pluginlib.sites.youtube.ParsingException r9 = new com.snaptube.extractor.pluginlib.sites.youtube.ParsingException
            java.lang.String r0 = "msg.invalid.re.flag"
            r9.<init>(r0)
            throw r9
        L62:
            r5 = 10
            if (r2 == r5) goto L8d
            if (r2 == r6) goto L8d
            r7 = 92
            if (r2 != r7) goto L7e
            r8.a(r2)
            int r2 = r8.c()
            if (r2 == r5) goto L78
            if (r2 == r6) goto L78
            goto L89
        L78:
            com.snaptube.extractor.pluginlib.sites.youtube.ParsingException r9 = new com.snaptube.extractor.pluginlib.sites.youtube.ParsingException
            r9.<init>(r4)
            throw r9
        L7e:
            r5 = 91
            if (r2 != r5) goto L84
            r9 = 1
            goto L89
        L84:
            r5 = 93
            if (r2 != r5) goto L89
            r9 = 0
        L89:
            r8.a(r2)
            goto L22
        L8d:
            com.snaptube.extractor.pluginlib.sites.youtube.ParsingException r9 = new com.snaptube.extractor.pluginlib.sites.youtube.ParsingException
            r9.<init>(r4)
            throw r9
        L93:
            int r9 = r8.n
            int r9 = r9 - r3
            r8.p = r9
            java.lang.String r9 = new java.lang.String
            char[] r0 = r8.c
            int r2 = r8.d
            r9.<init>(r0, r1, r2)
            r8.b = r9
            com.snaptube.extractor.pluginlib.sites.youtube.ParsingException r9 = new com.snaptube.extractor.pluginlib.sites.youtube.ParsingException
            r9.<init>(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: o.t48.x(com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token):void");
    }

    public final void y() {
        int c;
        do {
            c = c();
            if (c == -1) {
                break;
            }
        } while (c != 10);
        C(c);
        this.p = this.n;
    }
}
