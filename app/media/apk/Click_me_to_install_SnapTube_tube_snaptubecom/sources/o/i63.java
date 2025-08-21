package o;

import org.mozilla.javascript.Token;
/* loaded from: classes4.dex */
public abstract class i63 {
    public static final char[] a = "&#".toCharArray();
    public static final char[] b = "&#x".toCharArray();
    public static char[] c = "0123456789ABCDEF".toCharArray();
    public static char[] d = "0123456789abcdef".toCharArray();

    public static int a(String str, int i, int i2, int i3) {
        int i4 = 0;
        while (i < i2) {
            char charAt = str.charAt(i);
            int i5 = 0;
            while (true) {
                char[] cArr = c;
                if (i5 < cArr.length) {
                    if (charAt == cArr[i5] || charAt == d[i5]) {
                        break;
                    }
                    i5++;
                } else {
                    i5 = -1;
                    break;
                }
            }
            int i6 = i4 * i3;
            if (i6 < 0 || (i4 = i6 + i5) < 0) {
                return 65533;
            }
            i++;
        }
        return i4;
    }

    public static int b(int i) {
        if (i == 0) {
            return 65533;
        }
        if (i != 128) {
            if (i != 142) {
                if (i != 158) {
                    if (i != 159) {
                        switch (i) {
                            case 130:
                                return 8218;
                            case 131:
                                return 402;
                            case 132:
                                return 8222;
                            case 133:
                                return 8230;
                            case 134:
                                return 8224;
                            case 135:
                                return 8225;
                            case 136:
                                return 710;
                            case 137:
                                return 8240;
                            case 138:
                                return 352;
                            case Token.USE_STACK /* 139 */:
                                return 8249;
                            case 140:
                                return 338;
                            default:
                                switch (i) {
                                    case Token.COLONCOLON /* 145 */:
                                        return 8216;
                                    case Token.XML /* 146 */:
                                        return 8217;
                                    case Token.DOTQUERY /* 147 */:
                                        return 8220;
                                    case Token.XMLATTR /* 148 */:
                                        return 8221;
                                    case Token.XMLEND /* 149 */:
                                        return 8226;
                                    case 150:
                                        return 8211;
                                    case Token.TO_DOUBLE /* 151 */:
                                        return 8212;
                                    case Token.GET /* 152 */:
                                        return 732;
                                    case Token.SET /* 153 */:
                                        return 8482;
                                    case Token.LET /* 154 */:
                                        return 353;
                                    case Token.CONST /* 155 */:
                                        return 8250;
                                    case Token.SETCONST /* 156 */:
                                        return 339;
                                    default:
                                        if ((i >= 55296 && i <= 57343) || i > 1114111) {
                                            return 65533;
                                        }
                                        return i;
                                }
                        }
                    }
                    return 376;
                }
                return 382;
            }
            return 381;
        }
        return 8364;
    }

    public static String c(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        StringBuilder sb = null;
        if (str == null) {
            return null;
        }
        h63 h63Var = h63.h;
        int length = str.length();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < length) {
            char charAt = str.charAt(i5);
            if (charAt == '&' && (i = i5 + 1) < length) {
                if (charAt == '&') {
                    char charAt2 = str.charAt(i);
                    if (charAt2 != ' ' && charAt2 != '\n' && charAt2 != '\t' && charAt2 != '\f' && charAt2 != '<' && charAt2 != '&') {
                        if (charAt2 == '#') {
                            int i8 = i5 + 2;
                            if (i8 < length) {
                                char charAt3 = str.charAt(i8);
                                if ((charAt3 == 'x' || charAt3 == 'X') && (i4 = i5 + 3) < length) {
                                    i3 = i4;
                                    while (i3 < length) {
                                        char charAt4 = str.charAt(i3);
                                        if ((charAt4 < '0' || charAt4 > '9') && ((charAt4 < 'A' || charAt4 > 'F') && (charAt4 < 'a' || charAt4 > 'f'))) {
                                            break;
                                        }
                                        i3++;
                                    }
                                    if (i3 - i4 > 0) {
                                        int a2 = a(str, i4, i3, 16);
                                        int i9 = i3 - 1;
                                        if (i3 >= length || str.charAt(i3) != ';') {
                                            i3 = i9;
                                        }
                                        i2 = b(a2);
                                        i7 = i3;
                                    }
                                } else if (charAt3 >= '0' && charAt3 <= '9') {
                                    int i10 = i8;
                                    while (i10 < length) {
                                        char charAt5 = str.charAt(i10);
                                        if (charAt5 < '0' || charAt5 > '9') {
                                            break;
                                        }
                                        i10++;
                                    }
                                    if (i10 - i8 > 0) {
                                        int a3 = a(str, i8, i10, 10);
                                        int i11 = i10 - 1;
                                        if (i10 >= length || str.charAt(i10) != ';') {
                                            i10 = i11;
                                        }
                                        i2 = b(a3);
                                        i7 = i10;
                                    }
                                }
                            }
                        } else {
                            int i12 = i;
                            while (i12 < length) {
                                char charAt6 = str.charAt(i12);
                                if ((charAt6 < 'a' || charAt6 > 'z') && ((charAt6 < 'A' || charAt6 > 'Z') && (charAt6 < '0' || charAt6 > '9'))) {
                                    break;
                                }
                                i12++;
                            }
                            if (i12 - i > 0) {
                                if (i12 < length && str.charAt(i12) == ';') {
                                    i12++;
                                }
                                int b2 = h63.b(h63Var.d, str, i5, i12);
                                if (b2 >= 0) {
                                    i2 = h63Var.e[b2];
                                } else if (b2 != Integer.MIN_VALUE) {
                                    if (b2 < -10) {
                                        int i13 = (b2 + 10) * (-1);
                                        char[] cArr = h63Var.d[i13];
                                        i2 = h63Var.e[i13];
                                        i12 -= (i12 - i5) - cArr.length;
                                    } else {
                                        throw new RuntimeException("Invalid unescape codepoint after search: " + b2);
                                    }
                                }
                                i3 = i12 - 1;
                                i7 = i3;
                            }
                        }
                    }
                } else {
                    i2 = 0;
                }
                if (sb == null) {
                    sb = new StringBuilder(length + 5);
                }
                if (i5 - i6 > 0) {
                    sb.append((CharSequence) str, i6, i5);
                }
                i6 = i7 + 1;
                if (i2 > 65535) {
                    sb.append(Character.toChars(i2));
                } else if (i2 < 0) {
                    int[] iArr = h63Var.f[(i2 * (-1)) - 1];
                    int i14 = iArr[0];
                    if (i14 > 65535) {
                        sb.append(Character.toChars(i14));
                    } else {
                        sb.append((char) i14);
                    }
                    int i15 = iArr[1];
                    if (i15 > 65535) {
                        sb.append(Character.toChars(i15));
                    } else {
                        sb.append((char) i15);
                    }
                } else {
                    sb.append((char) i2);
                }
                i5 = i7;
                i5++;
            }
            i5++;
        }
        if (sb == null) {
            return str;
        }
        if (length - i6 > 0) {
            sb.append((CharSequence) str, i6, length);
        }
        return sb.toString();
    }
}
