package o;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes3.dex */
public final class kp7 {
    public static final kp7 a;
    public static final HashMap b;

    static {
        kp7 kp7Var = new kp7();
        a = kp7Var;
        b = new HashMap();
        kp7Var.a();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:4|5|6|(2:9|7)|10|11|12|(1:14)(1:250)|(1:16)(19:221|(1:223)(1:249)|(1:225)(3:226|(1:228)(1:248)|(2:230|(1:232)(3:233|234|235))(3:236|(1:238)(1:247)|(1:240)(3:241|(1:243)(1:246)|(1:245))))|18|19|(1:21)(1:220)|(1:23)(3:191|(1:193)(1:219)|(1:195)(3:196|(1:198)(1:218)|(2:200|(1:202)(3:203|204|205))(14:206|(1:208)(1:217)|(1:210)(3:211|(1:213)(1:216)|(1:215))|25|26|(1:28)(1:190)|(1:30)(9:161|(1:163)(1:189)|(1:165)(3:166|(1:168)(1:188)|(2:170|(1:172)(3:173|174|175))(3:176|(1:178)(1:187)|(1:180)(3:181|(1:183)(1:186)|(1:185))))|32|33|34|(1:36)(2:156|157)|(12:154|155|44|45|(1:47)(1:121)|(1:49)(4:91|(1:93)(1:120)|(1:95)(3:97|(1:99)(1:119)|(2:101|(1:103)(3:104|105|106))(3:107|(1:109)(1:118)|(1:111)(3:112|(1:114)(1:117)|(1:116))))|96)|50|51|(1:53)(1:90)|(1:55)(4:59|(1:61)(1:89)|(1:63)(3:65|(1:67)(1:88)|(2:69|(1:71)(3:72|73|74))(3:76|(1:78)(1:87)|(1:80)(3:81|(1:83)(1:86)|(1:85))))|64)|56|57)(14:38|(1:40)(1:153)|(1:42)(3:122|(1:124)(1:152)|(2:126|(1:128)(3:129|130|139))(3:140|(1:142)(1:151)|(1:144)(13:145|(1:147)(1:150)|(1:149)|44|45|(0)(0)|(0)(0)|50|51|(0)(0)|(0)(0)|56|57)))|43|44|45|(0)(0)|(0)(0)|50|51|(0)(0)|(0)(0)|56|57)|58)|31|32|33|34|(0)(0)|(0)(0)|58)))|24|25|26|(0)(0)|(0)(0)|31|32|33|34|(0)(0)|(0)(0)|58)|17|18|19|(0)(0)|(0)(0)|24|25|26|(0)(0)|(0)(0)|31|32|33|34|(0)(0)|(0)(0)|58|2) */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x036d, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x036e, code lost:
        r20 = r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x023a A[Catch: all -> 0x0237, TryCatch #6 {all -> 0x006b, blocks: (B:6:0x002f, B:7:0x0057, B:9:0x005d, B:12:0x0070, B:52:0x0154, B:92:0x020c, B:132:0x02c0, B:53:0x0160, B:58:0x0170, B:62:0x0184, B:67:0x0194, B:68:0x01a3, B:73:0x01b1, B:75:0x01bb, B:76:0x01be, B:77:0x01c5, B:78:0x01c6, B:83:0x01d6, B:84:0x01e3, B:89:0x01f3, B:87:0x01eb, B:81:0x01ce, B:71:0x01ab, B:65:0x018c, B:56:0x0168, B:93:0x0217, B:98:0x0226, B:102:0x023a, B:107:0x024a, B:108:0x0257, B:113:0x0265, B:115:0x026f, B:116:0x0272, B:117:0x0277, B:118:0x0278, B:123:0x0288, B:124:0x0297, B:129:0x02a7, B:127:0x029f, B:121:0x0280, B:111:0x025f, B:105:0x0242, B:96:0x021e, B:13:0x00a8, B:18:0x00ba, B:22:0x00ce, B:27:0x00de, B:28:0x00eb, B:33:0x00f9, B:35:0x0103, B:36:0x0106, B:37:0x010b, B:38:0x010c, B:43:0x011c, B:44:0x012b, B:49:0x013b, B:47:0x0133, B:41:0x0114, B:31:0x00f3, B:25:0x00d6, B:16:0x00b2), top: B:264:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ed A[Catch: all -> 0x02ea, TryCatch #7 {all -> 0x02ea, blocks: (B:139:0x02dc, B:142:0x02ed, B:147:0x02fd, B:149:0x030e, B:154:0x031c, B:156:0x0326, B:157:0x0329, B:158:0x032e, B:159:0x032f, B:164:0x033f, B:165:0x034e, B:170:0x035e, B:168:0x0356, B:162:0x0337, B:152:0x0316, B:145:0x02f5, B:137:0x02d4), top: B:262:0x02dc }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0389 A[Catch: all -> 0x039f, TryCatch #8 {all -> 0x04f7, blocks: (B:175:0x0379, B:215:0x042a, B:255:0x04df, B:174:0x0370, B:216:0x0432, B:221:0x0442, B:224:0x0453, B:229:0x0463, B:231:0x0474, B:236:0x0482, B:238:0x048c, B:239:0x048f, B:240:0x0494, B:241:0x0495, B:246:0x04a5, B:247:0x04b4, B:252:0x04c7, B:250:0x04bd, B:244:0x049d, B:234:0x047c, B:227:0x045b, B:219:0x043a, B:176:0x0381, B:181:0x0391, B:184:0x03a2, B:189:0x03b2, B:191:0x03c2, B:196:0x03d0, B:198:0x03da, B:199:0x03dd, B:200:0x03e2, B:201:0x03e3, B:206:0x03f3, B:207:0x0402, B:212:0x0412, B:210:0x040a, B:204:0x03eb, B:194:0x03ca, B:187:0x03aa, B:179:0x0389), top: B:261:0x0370 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0391 A[Catch: all -> 0x039f, TryCatch #8 {all -> 0x04f7, blocks: (B:175:0x0379, B:215:0x042a, B:255:0x04df, B:174:0x0370, B:216:0x0432, B:221:0x0442, B:224:0x0453, B:229:0x0463, B:231:0x0474, B:236:0x0482, B:238:0x048c, B:239:0x048f, B:240:0x0494, B:241:0x0495, B:246:0x04a5, B:247:0x04b4, B:252:0x04c7, B:250:0x04bd, B:244:0x049d, B:234:0x047c, B:227:0x045b, B:219:0x043a, B:176:0x0381, B:181:0x0391, B:184:0x03a2, B:189:0x03b2, B:191:0x03c2, B:196:0x03d0, B:198:0x03da, B:199:0x03dd, B:200:0x03e2, B:201:0x03e3, B:206:0x03f3, B:207:0x0402, B:212:0x0412, B:210:0x040a, B:204:0x03eb, B:194:0x03ca, B:187:0x03aa, B:179:0x0389), top: B:261:0x0370 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03a2 A[Catch: all -> 0x039f, TryCatch #8 {all -> 0x04f7, blocks: (B:175:0x0379, B:215:0x042a, B:255:0x04df, B:174:0x0370, B:216:0x0432, B:221:0x0442, B:224:0x0453, B:229:0x0463, B:231:0x0474, B:236:0x0482, B:238:0x048c, B:239:0x048f, B:240:0x0494, B:241:0x0495, B:246:0x04a5, B:247:0x04b4, B:252:0x04c7, B:250:0x04bd, B:244:0x049d, B:234:0x047c, B:227:0x045b, B:219:0x043a, B:176:0x0381, B:181:0x0391, B:184:0x03a2, B:189:0x03b2, B:191:0x03c2, B:196:0x03d0, B:198:0x03da, B:199:0x03dd, B:200:0x03e2, B:201:0x03e3, B:206:0x03f3, B:207:0x0402, B:212:0x0412, B:210:0x040a, B:204:0x03eb, B:194:0x03ca, B:187:0x03aa, B:179:0x0389), top: B:261:0x0370 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x043a A[Catch: all -> 0x0450, TryCatch #8 {all -> 0x04f7, blocks: (B:175:0x0379, B:215:0x042a, B:255:0x04df, B:174:0x0370, B:216:0x0432, B:221:0x0442, B:224:0x0453, B:229:0x0463, B:231:0x0474, B:236:0x0482, B:238:0x048c, B:239:0x048f, B:240:0x0494, B:241:0x0495, B:246:0x04a5, B:247:0x04b4, B:252:0x04c7, B:250:0x04bd, B:244:0x049d, B:234:0x047c, B:227:0x045b, B:219:0x043a, B:176:0x0381, B:181:0x0391, B:184:0x03a2, B:189:0x03b2, B:191:0x03c2, B:196:0x03d0, B:198:0x03da, B:199:0x03dd, B:200:0x03e2, B:201:0x03e3, B:206:0x03f3, B:207:0x0402, B:212:0x0412, B:210:0x040a, B:204:0x03eb, B:194:0x03ca, B:187:0x03aa, B:179:0x0389), top: B:261:0x0370 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0442 A[Catch: all -> 0x0450, TryCatch #8 {all -> 0x04f7, blocks: (B:175:0x0379, B:215:0x042a, B:255:0x04df, B:174:0x0370, B:216:0x0432, B:221:0x0442, B:224:0x0453, B:229:0x0463, B:231:0x0474, B:236:0x0482, B:238:0x048c, B:239:0x048f, B:240:0x0494, B:241:0x0495, B:246:0x04a5, B:247:0x04b4, B:252:0x04c7, B:250:0x04bd, B:244:0x049d, B:234:0x047c, B:227:0x045b, B:219:0x043a, B:176:0x0381, B:181:0x0391, B:184:0x03a2, B:189:0x03b2, B:191:0x03c2, B:196:0x03d0, B:198:0x03da, B:199:0x03dd, B:200:0x03e2, B:201:0x03e3, B:206:0x03f3, B:207:0x0402, B:212:0x0412, B:210:0x040a, B:204:0x03eb, B:194:0x03ca, B:187:0x03aa, B:179:0x0389), top: B:261:0x0370 }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0453 A[Catch: all -> 0x0450, TryCatch #8 {all -> 0x04f7, blocks: (B:175:0x0379, B:215:0x042a, B:255:0x04df, B:174:0x0370, B:216:0x0432, B:221:0x0442, B:224:0x0453, B:229:0x0463, B:231:0x0474, B:236:0x0482, B:238:0x048c, B:239:0x048f, B:240:0x0494, B:241:0x0495, B:246:0x04a5, B:247:0x04b4, B:252:0x04c7, B:250:0x04bd, B:244:0x049d, B:234:0x047c, B:227:0x045b, B:219:0x043a, B:176:0x0381, B:181:0x0391, B:184:0x03a2, B:189:0x03b2, B:191:0x03c2, B:196:0x03d0, B:198:0x03da, B:199:0x03dd, B:200:0x03e2, B:201:0x03e3, B:206:0x03f3, B:207:0x0402, B:212:0x0412, B:210:0x040a, B:204:0x03eb, B:194:0x03ca, B:187:0x03aa, B:179:0x0389), top: B:261:0x0370 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0168 A[Catch: all -> 0x0181, TryCatch #6 {all -> 0x006b, blocks: (B:6:0x002f, B:7:0x0057, B:9:0x005d, B:12:0x0070, B:52:0x0154, B:92:0x020c, B:132:0x02c0, B:53:0x0160, B:58:0x0170, B:62:0x0184, B:67:0x0194, B:68:0x01a3, B:73:0x01b1, B:75:0x01bb, B:76:0x01be, B:77:0x01c5, B:78:0x01c6, B:83:0x01d6, B:84:0x01e3, B:89:0x01f3, B:87:0x01eb, B:81:0x01ce, B:71:0x01ab, B:65:0x018c, B:56:0x0168, B:93:0x0217, B:98:0x0226, B:102:0x023a, B:107:0x024a, B:108:0x0257, B:113:0x0265, B:115:0x026f, B:116:0x0272, B:117:0x0277, B:118:0x0278, B:123:0x0288, B:124:0x0297, B:129:0x02a7, B:127:0x029f, B:121:0x0280, B:111:0x025f, B:105:0x0242, B:96:0x021e, B:13:0x00a8, B:18:0x00ba, B:22:0x00ce, B:27:0x00de, B:28:0x00eb, B:33:0x00f9, B:35:0x0103, B:36:0x0106, B:37:0x010b, B:38:0x010c, B:43:0x011c, B:44:0x012b, B:49:0x013b, B:47:0x0133, B:41:0x0114, B:31:0x00f3, B:25:0x00d6, B:16:0x00b2), top: B:264:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0170 A[Catch: all -> 0x0181, TryCatch #6 {all -> 0x006b, blocks: (B:6:0x002f, B:7:0x0057, B:9:0x005d, B:12:0x0070, B:52:0x0154, B:92:0x020c, B:132:0x02c0, B:53:0x0160, B:58:0x0170, B:62:0x0184, B:67:0x0194, B:68:0x01a3, B:73:0x01b1, B:75:0x01bb, B:76:0x01be, B:77:0x01c5, B:78:0x01c6, B:83:0x01d6, B:84:0x01e3, B:89:0x01f3, B:87:0x01eb, B:81:0x01ce, B:71:0x01ab, B:65:0x018c, B:56:0x0168, B:93:0x0217, B:98:0x0226, B:102:0x023a, B:107:0x024a, B:108:0x0257, B:113:0x0265, B:115:0x026f, B:116:0x0272, B:117:0x0277, B:118:0x0278, B:123:0x0288, B:124:0x0297, B:129:0x02a7, B:127:0x029f, B:121:0x0280, B:111:0x025f, B:105:0x0242, B:96:0x021e, B:13:0x00a8, B:18:0x00ba, B:22:0x00ce, B:27:0x00de, B:28:0x00eb, B:33:0x00f9, B:35:0x0103, B:36:0x0106, B:37:0x010b, B:38:0x010c, B:43:0x011c, B:44:0x012b, B:49:0x013b, B:47:0x0133, B:41:0x0114, B:31:0x00f3, B:25:0x00d6, B:16:0x00b2), top: B:264:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0184 A[Catch: all -> 0x0181, TryCatch #6 {all -> 0x006b, blocks: (B:6:0x002f, B:7:0x0057, B:9:0x005d, B:12:0x0070, B:52:0x0154, B:92:0x020c, B:132:0x02c0, B:53:0x0160, B:58:0x0170, B:62:0x0184, B:67:0x0194, B:68:0x01a3, B:73:0x01b1, B:75:0x01bb, B:76:0x01be, B:77:0x01c5, B:78:0x01c6, B:83:0x01d6, B:84:0x01e3, B:89:0x01f3, B:87:0x01eb, B:81:0x01ce, B:71:0x01ab, B:65:0x018c, B:56:0x0168, B:93:0x0217, B:98:0x0226, B:102:0x023a, B:107:0x024a, B:108:0x0257, B:113:0x0265, B:115:0x026f, B:116:0x0272, B:117:0x0277, B:118:0x0278, B:123:0x0288, B:124:0x0297, B:129:0x02a7, B:127:0x029f, B:121:0x0280, B:111:0x025f, B:105:0x0242, B:96:0x021e, B:13:0x00a8, B:18:0x00ba, B:22:0x00ce, B:27:0x00de, B:28:0x00eb, B:33:0x00f9, B:35:0x0103, B:36:0x0106, B:37:0x010b, B:38:0x010c, B:43:0x011c, B:44:0x012b, B:49:0x013b, B:47:0x0133, B:41:0x0114, B:31:0x00f3, B:25:0x00d6, B:16:0x00b2), top: B:264:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021e A[Catch: all -> 0x0237, TryCatch #6 {all -> 0x006b, blocks: (B:6:0x002f, B:7:0x0057, B:9:0x005d, B:12:0x0070, B:52:0x0154, B:92:0x020c, B:132:0x02c0, B:53:0x0160, B:58:0x0170, B:62:0x0184, B:67:0x0194, B:68:0x01a3, B:73:0x01b1, B:75:0x01bb, B:76:0x01be, B:77:0x01c5, B:78:0x01c6, B:83:0x01d6, B:84:0x01e3, B:89:0x01f3, B:87:0x01eb, B:81:0x01ce, B:71:0x01ab, B:65:0x018c, B:56:0x0168, B:93:0x0217, B:98:0x0226, B:102:0x023a, B:107:0x024a, B:108:0x0257, B:113:0x0265, B:115:0x026f, B:116:0x0272, B:117:0x0277, B:118:0x0278, B:123:0x0288, B:124:0x0297, B:129:0x02a7, B:127:0x029f, B:121:0x0280, B:111:0x025f, B:105:0x0242, B:96:0x021e, B:13:0x00a8, B:18:0x00ba, B:22:0x00ce, B:27:0x00de, B:28:0x00eb, B:33:0x00f9, B:35:0x0103, B:36:0x0106, B:37:0x010b, B:38:0x010c, B:43:0x011c, B:44:0x012b, B:49:0x013b, B:47:0x0133, B:41:0x0114, B:31:0x00f3, B:25:0x00d6, B:16:0x00b2), top: B:264:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0226 A[Catch: all -> 0x0237, TryCatch #6 {all -> 0x006b, blocks: (B:6:0x002f, B:7:0x0057, B:9:0x005d, B:12:0x0070, B:52:0x0154, B:92:0x020c, B:132:0x02c0, B:53:0x0160, B:58:0x0170, B:62:0x0184, B:67:0x0194, B:68:0x01a3, B:73:0x01b1, B:75:0x01bb, B:76:0x01be, B:77:0x01c5, B:78:0x01c6, B:83:0x01d6, B:84:0x01e3, B:89:0x01f3, B:87:0x01eb, B:81:0x01ce, B:71:0x01ab, B:65:0x018c, B:56:0x0168, B:93:0x0217, B:98:0x0226, B:102:0x023a, B:107:0x024a, B:108:0x0257, B:113:0x0265, B:115:0x026f, B:116:0x0272, B:117:0x0277, B:118:0x0278, B:123:0x0288, B:124:0x0297, B:129:0x02a7, B:127:0x029f, B:121:0x0280, B:111:0x025f, B:105:0x0242, B:96:0x021e, B:13:0x00a8, B:18:0x00ba, B:22:0x00ce, B:27:0x00de, B:28:0x00eb, B:33:0x00f9, B:35:0x0103, B:36:0x0106, B:37:0x010b, B:38:0x010c, B:43:0x011c, B:44:0x012b, B:49:0x013b, B:47:0x0133, B:41:0x0114, B:31:0x00f3, B:25:0x00d6, B:16:0x00b2), top: B:264:0x002f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 1286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.kp7.a():void");
    }

    public final Pair b(String str) {
        Object obj;
        cr3.f(str, "adUnit");
        Set entrySet = b.entrySet();
        cr3.e(entrySet, "reusedStrategy.entries");
        Iterator it2 = entrySet.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (ArraysKt___ArraysKt.s(((ar5) ((Map.Entry) obj).getKey()).a(), str)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return new Pair(entry.getKey(), entry.getValue());
        }
        return ca8.a(new ar5(new String[]{str}), new ub(null, 0, 0.0f, 0, false, false, false, 127, null));
    }
}
