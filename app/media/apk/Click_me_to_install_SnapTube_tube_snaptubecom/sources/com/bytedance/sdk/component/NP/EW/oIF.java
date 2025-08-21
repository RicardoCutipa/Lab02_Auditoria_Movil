package com.bytedance.sdk.component.NP.EW;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class oIF {
    private static final char[] Zd = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final String AJB;
    final String EW;
    final String NP;
    private final String bTk;
    private final List<String> dZO;
    final int lc;
    private final String oA;
    private final List<String> oIF;
    private final String seu;

    /* loaded from: classes.dex */
    public static final class EW {
        String EW;
        String Zd;
        final List<String> bTk;
        String dZO;
        List<String> oIF;
        String NP = "";
        String lc = "";
        int oA = -1;

        /* renamed from: com.bytedance.sdk.component.NP.EW.oIF$EW$EW  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public enum EnumC0102EW {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public EW() {
            ArrayList arrayList = new ArrayList();
            this.bTk = arrayList;
            arrayList.add("");
        }

        private boolean bTk(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private boolean oA(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        public EW EW(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase("http")) {
                    this.EW = "http";
                } else if (str.equalsIgnoreCase("https")) {
                    this.EW = "https";
                } else {
                    throw new IllegalArgumentException("unexpected scheme: ".concat(str));
                }
                return this;
            }
            throw new NullPointerException("scheme == null");
        }

        public EW NP(String str) {
            if (str != null) {
                String oA = oA(str, 0, str.length());
                if (oA != null) {
                    this.Zd = oA;
                    return this;
                }
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            throw new NullPointerException("host == null");
        }

        public EW Zd(String str) {
            this.oIF = str != null ? oIF.NP(oIF.EW(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public EW lc(String str) {
            if (str != null) {
                return EW(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.EW);
            sb.append("://");
            if (!this.NP.isEmpty() || !this.lc.isEmpty()) {
                sb.append(this.NP);
                if (!this.lc.isEmpty()) {
                    sb.append(':');
                    sb.append(this.lc);
                }
                sb.append('@');
            }
            if (this.Zd.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.Zd);
                sb.append(']');
            } else {
                sb.append(this.Zd);
            }
            int EW = EW();
            if (EW != oIF.EW(this.EW)) {
                sb.append(':');
                sb.append(EW);
            }
            oIF.EW(sb, this.bTk);
            if (this.oIF != null) {
                sb.append('?');
                oIF.NP(sb, this.oIF);
            }
            if (this.dZO != null) {
                sb.append('#');
                sb.append(this.dZO);
            }
            return sb.toString();
        }

        private static String oA(String str, int i, int i2) {
            return com.bytedance.sdk.component.NP.EW.NP.seu.EW(oIF.EW(str, i, i2, false));
        }

        private static int Zd(String str, int i, int i2) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt == ':') {
                    return i;
                }
                if (charAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private void lc() {
            List<String> list = this.bTk;
            if (list.remove(list.size() - 1).isEmpty() && !this.bTk.isEmpty()) {
                List<String> list2 = this.bTk;
                list2.set(list2.size() - 1, "");
                return;
            }
            this.bTk.add("");
        }

        private static int bTk(String str, int i, int i2) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(oIF.EW(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }

        public oIF NP() {
            if (this.EW != null) {
                if (this.Zd != null) {
                    return new oIF(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private static int lc(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        public int EW() {
            int i = this.oA;
            return i != -1 ? i : oIF.EW(this.EW);
        }

        private EW EW(String str, boolean z) {
            int i = 0;
            do {
                int EW = com.bytedance.sdk.component.NP.EW.NP.seu.EW(str, i, str.length(), "/\\");
                EW(str, i, EW, EW < str.length(), z);
                i = EW + 1;
            } while (i <= str.length());
            return this;
        }

        private static int NP(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char charAt = str.charAt(i);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char charAt2 = str.charAt(i);
                    if (charAt2 < 'a' || charAt2 > 'z') {
                        if (charAt2 < 'A' || charAt2 > 'Z') {
                            if (charAt2 < '0' || charAt2 > '9') {
                                if (charAt2 != '+' && charAt2 != '-' && charAt2 != '.') {
                                    if (charAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public EW EW(String str, String str2) {
            if (str != null) {
                if (this.oIF == null) {
                    this.oIF = new ArrayList();
                }
                this.oIF.add(oIF.EW(str, " \"'<>#&=", true, false, true, true));
                this.oIF.add(str2 != null ? oIF.EW(str2, " \"'<>#&=", true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public EnumC0102EW EW(oIF oif, String str) {
            int EW;
            int i;
            int EW2 = com.bytedance.sdk.component.NP.EW.NP.seu.EW(str, 0, str.length());
            int NP = com.bytedance.sdk.component.NP.EW.NP.seu.NP(str, EW2, str.length());
            if (NP(str, EW2, NP) != -1) {
                if (str.regionMatches(true, EW2, "https:", 0, 6)) {
                    this.EW = "https";
                    EW2 += 6;
                } else if (str.regionMatches(true, EW2, "http:", 0, 5)) {
                    this.EW = "http";
                    EW2 += 5;
                } else {
                    return EnumC0102EW.UNSUPPORTED_SCHEME;
                }
            } else if (oif != null) {
                this.EW = oif.EW;
            } else {
                return EnumC0102EW.MISSING_SCHEME;
            }
            int lc = lc(str, EW2, NP);
            char c = '?';
            char c2 = '#';
            if (lc < 2 && oif != null && oif.EW.equals(this.EW)) {
                this.NP = oif.NP();
                this.lc = oif.lc();
                this.Zd = oif.NP;
                this.oA = oif.lc;
                this.bTk.clear();
                this.bTk.addAll(oif.Zd());
                if (EW2 == NP || str.charAt(EW2) == '#') {
                    Zd(oif.oA());
                }
            } else {
                int i2 = EW2 + lc;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    EW = com.bytedance.sdk.component.NP.EW.NP.seu.EW(str, i2, NP, "@/\\?#");
                    char charAt = EW != NP ? str.charAt(EW) : (char) 65535;
                    if (charAt == 65535 || charAt == c2 || charAt == '/' || charAt == '\\' || charAt == c) {
                        break;
                    } else if (charAt == '@') {
                        if (!z) {
                            int EW3 = com.bytedance.sdk.component.NP.EW.NP.seu.EW(str, i2, EW, ':');
                            i = EW;
                            String EW4 = oIF.EW(str, i2, EW3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                EW4 = this.NP + "%40" + EW4;
                            }
                            this.NP = EW4;
                            if (EW3 != i) {
                                this.lc = oIF.EW(str, EW3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = EW;
                            this.lc += "%40" + oIF.EW(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                        c = '?';
                        c2 = '#';
                    }
                }
                int Zd = Zd(str, i2, EW);
                int i3 = Zd + 1;
                if (i3 < EW) {
                    this.Zd = oA(str, i2, Zd);
                    int bTk = bTk(str, i3, EW);
                    this.oA = bTk;
                    if (bTk == -1) {
                        return EnumC0102EW.INVALID_PORT;
                    }
                } else {
                    this.Zd = oA(str, i2, Zd);
                    this.oA = oIF.EW(this.EW);
                }
                if (this.Zd == null) {
                    return EnumC0102EW.INVALID_HOST;
                }
                EW2 = EW;
            }
            int EW5 = com.bytedance.sdk.component.NP.EW.NP.seu.EW(str, EW2, NP, "?#");
            EW(str, EW2, EW5);
            if (EW5 < NP && str.charAt(EW5) == '?') {
                int EW6 = com.bytedance.sdk.component.NP.EW.NP.seu.EW(str, EW5, NP, '#');
                this.oIF = oIF.NP(oIF.EW(str, EW5 + 1, EW6, " \"'<>#", true, false, true, true, null));
                EW5 = EW6;
            }
            if (EW5 < NP && str.charAt(EW5) == '#') {
                this.dZO = oIF.EW(str, 1 + EW5, NP, "", true, false, false, false, null);
            }
            return EnumC0102EW.SUCCESS;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0044 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0029 -> B:10:0x001d). Please submit an issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void EW(java.lang.String r11, int r12, int r13) {
            /*
                r10 = this;
                if (r12 != r13) goto L3
                return
            L3:
                char r0 = r11.charAt(r12)
                r1 = 47
                java.lang.String r2 = ""
                r3 = 1
                if (r0 == r1) goto L1f
                r1 = 92
                if (r0 != r1) goto L13
                goto L1f
            L13:
                java.util.List<java.lang.String> r0 = r10.bTk
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
            L1d:
                r6 = r12
                goto L2c
            L1f:
                java.util.List<java.lang.String> r0 = r10.bTk
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.bTk
                r0.add(r2)
            L29:
                int r12 = r12 + 1
                goto L1d
            L2c:
                if (r6 >= r13) goto L44
                java.lang.String r12 = "/\\"
                int r12 = com.bytedance.sdk.component.NP.EW.NP.seu.EW(r11, r6, r13, r12)
                if (r12 >= r13) goto L38
                r0 = 1
                goto L39
            L38:
                r0 = 0
            L39:
                r9 = 1
                r4 = r10
                r5 = r11
                r7 = r12
                r8 = r0
                r4.EW(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L1d
                goto L29
            L44:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.NP.EW.oIF.EW.EW(java.lang.String, int, int):void");
        }

        private void EW(String str, int i, int i2, boolean z, boolean z2) {
            String EW = oIF.EW(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (oA(EW)) {
                return;
            }
            if (bTk(EW)) {
                lc();
                return;
            }
            List<String> list = this.bTk;
            if (list.get(list.size() - 1).isEmpty()) {
                List<String> list2 = this.bTk;
                list2.set(list2.size() - 1, EW);
            } else {
                this.bTk.add(EW);
            }
            if (z) {
                this.bTk.add("");
            }
        }
    }

    public oIF(EW ew) {
        List<String> list;
        this.EW = ew.EW;
        this.oA = EW(ew.NP, false);
        this.bTk = EW(ew.lc, false);
        this.NP = ew.Zd;
        this.lc = ew.EW();
        this.oIF = EW(ew.bTk, false);
        List<String> list2 = ew.oIF;
        if (list2 != null) {
            list = EW(list2, true);
        } else {
            list = null;
        }
        this.dZO = list;
        String str = ew.dZO;
        this.seu = str != null ? EW(str, false) : null;
        this.AJB = ew.toString();
    }

    public URL EW() {
        try {
            return new URL(this.AJB);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String NP() {
        if (this.oA.isEmpty()) {
            return "";
        }
        int length = this.EW.length() + 3;
        String str = this.AJB;
        return this.AJB.substring(length, com.bytedance.sdk.component.NP.EW.NP.seu.EW(str, length, str.length(), ":@"));
    }

    public List<String> Zd() {
        int indexOf = this.AJB.indexOf(47, this.EW.length() + 3);
        String str = this.AJB;
        int EW2 = com.bytedance.sdk.component.NP.EW.NP.seu.EW(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < EW2) {
            int i = indexOf + 1;
            int EW3 = com.bytedance.sdk.component.NP.EW.NP.seu.EW(this.AJB, i, EW2, '/');
            arrayList.add(this.AJB.substring(i, EW3));
            indexOf = EW3;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof oIF) && ((oIF) obj).AJB.equals(this.AJB)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.AJB.hashCode();
    }

    public String lc() {
        if (this.bTk.isEmpty()) {
            return "";
        }
        int indexOf = this.AJB.indexOf(64);
        return this.AJB.substring(this.AJB.indexOf(58, this.EW.length() + 3) + 1, indexOf);
    }

    public String oA() {
        if (this.dZO == null) {
            return null;
        }
        int indexOf = this.AJB.indexOf(63) + 1;
        String str = this.AJB;
        return this.AJB.substring(indexOf, com.bytedance.sdk.component.NP.EW.NP.seu.EW(str, indexOf, str.length(), '#'));
    }

    public String toString() {
        return this.AJB;
    }

    public static int EW(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static void EW(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public static void NP(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static oIF lc(String str) {
        EW ew = new EW();
        if (ew.EW((oIF) null, str) == EW.EnumC0102EW.SUCCESS) {
            return ew.NP();
        }
        return null;
    }

    public static String EW(String str, boolean z) {
        return EW(str, 0, str.length(), z);
    }

    private List<String> EW(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? EW(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List<String> NP(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int indexOf = str.indexOf(38, i);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i);
            if (indexOf2 != -1 && indexOf2 <= indexOf) {
                arrayList.add(str.substring(i, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            } else {
                arrayList.add(str.substring(i, indexOf));
                arrayList.add(null);
            }
            i = indexOf + 1;
        }
        return arrayList;
    }

    public static String EW(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char charAt = str.charAt(i3);
            if (charAt == '%' || (charAt == '+' && z)) {
                com.bytedance.sdk.component.NP.EW.NP.EW ew = new com.bytedance.sdk.component.NP.EW.NP.EW();
                ew.EW(str, i, i3);
                EW(ew, str, i3, i2, z);
                return ew.lc();
            }
        }
        return str.substring(i, i2);
    }

    public static void EW(com.bytedance.sdk.component.NP.EW.NP.EW ew, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt == 37 && (i3 = i + 2) < i2) {
                int EW2 = com.bytedance.sdk.component.NP.EW.NP.seu.EW(str.charAt(i + 1));
                int EW3 = com.bytedance.sdk.component.NP.EW.NP.seu.EW(str.charAt(i3));
                if (EW2 != -1 && EW3 != -1) {
                    ew.NP((EW2 << 4) + EW3);
                    i = i3;
                }
                ew.EW(codePointAt);
            } else {
                if (codePointAt == 43 && z) {
                    ew.NP(32);
                }
                ew.EW(codePointAt);
            }
            i += Character.charCount(codePointAt);
        }
    }

    public static boolean EW(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && com.bytedance.sdk.component.NP.EW.NP.seu.EW(str.charAt(i + 1)) != -1 && com.bytedance.sdk.component.NP.EW.NP.seu.EW(str.charAt(i3)) != -1;
    }

    public static String EW(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int i3 = i;
        while (i3 < i2) {
            int codePointAt = str.codePointAt(i3);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || EW(str, i3, i2)))) && (codePointAt != 43 || !z3))) {
                    i3 += Character.charCount(codePointAt);
                }
            }
            com.bytedance.sdk.component.NP.EW.NP.EW ew = new com.bytedance.sdk.component.NP.EW.NP.EW();
            ew.EW(str, i, i3);
            EW(ew, str, i3, i2, str2, z, z2, z3, z4, charset);
            return ew.lc();
        }
        return str.substring(i, i2);
    }

    public static void EW(com.bytedance.sdk.component.NP.EW.NP.EW ew, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.bytedance.sdk.component.NP.EW.NP.EW ew2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt == 43 && z3) {
                    ew.EW(z ? "+" : "%2B");
                } else if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || !z4) && str2.indexOf(codePointAt) == -1 && (codePointAt != 37 || (z && (!z2 || EW(str, i, i2)))))) {
                    ew.EW(codePointAt);
                } else {
                    if (ew2 == null) {
                        ew2 = new com.bytedance.sdk.component.NP.EW.NP.EW();
                    }
                    if (charset != null && !charset.equals(com.bytedance.sdk.component.NP.EW.NP.seu.EW)) {
                        ew2.EW(str, i, Character.charCount(codePointAt) + i, charset);
                    } else {
                        ew2.EW(codePointAt);
                    }
                    while (!ew2.EW()) {
                        byte NP = ew2.NP();
                        ew.NP(37);
                        char[] cArr = Zd;
                        ew.NP((int) cArr[((NP & 255) >> 4) & 15]);
                        ew.NP((int) cArr[NP & 15]);
                    }
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    public static String EW(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return EW(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
