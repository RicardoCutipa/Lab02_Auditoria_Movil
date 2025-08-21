package com.google.ads.interactivemedia.v3.internal;

import android.util.Base64;
import com.google.ads.interactivemedia.v3.internal.fa;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public final class qs implements tv<qr> {
    private final qn G;
    private static final Pattern a = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    private static final Pattern b = Pattern.compile("AUDIO=\"(.+?)\"");
    private static final Pattern c = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    private static final Pattern d = Pattern.compile("CHANNELS=\"(.+?)\"");
    private static final Pattern e = Pattern.compile("CODECS=\"(.+?)\"");
    private static final Pattern f = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    private static final Pattern g = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    private static final Pattern h = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    private static final Pattern i = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    private static final Pattern j = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    private static final Pattern k = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    private static final Pattern l = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    private static final Pattern m = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    private static final Pattern n = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: o  reason: collision with root package name */
    private static final Pattern f171o = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    private static final Pattern p = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    private static final Pattern q = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    private static final Pattern r = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    private static final Pattern s = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    private static final Pattern t = Pattern.compile("URI=\"(.+?)\"");
    private static final Pattern u = Pattern.compile("IV=([^,.*]+)");
    private static final Pattern v = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    private static final Pattern w = Pattern.compile("LANGUAGE=\"(.+?)\"");
    private static final Pattern x = Pattern.compile("NAME=\"(.+?)\"");
    private static final Pattern y = Pattern.compile("GROUP-ID=\"(.+?)\"");
    private static final Pattern z = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    private static final Pattern A = a("AUTOSELECT");
    private static final Pattern B = a("DEFAULT");
    private static final Pattern C = a("FORCED");
    private static final Pattern D = Pattern.compile("VALUE=\"(.+?)\"");
    private static final Pattern E = Pattern.compile("IMPORT=\"(.+?)\"");
    private static final Pattern F = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    public qs() {
        this(qn.a);
    }

    private static int a(BufferedReader bufferedReader, boolean z2, int i2) throws IOException {
        while (i2 != -1 && Character.isWhitespace(i2) && (z2 || !vf.a(i2))) {
            i2 = bufferedReader.read();
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:2|3)|(5:5|(1:10)|11|12|(14:(2:14|(3:16|(7:22|23|24|(1:270)(5:26|27|28|29|(2:45|46)(7:267|266|265|264|263|262|261))|269|259|260)(3:18|19|20)|21)(3:403|404|405))|49|50|51|52|53|54|(7:57|(1:59)|60|61|(3:236|237|(3:245|246|247)(5:239|240|(1:242)|243|244))(5:63|64|(2:234|235)(4:66|(5:218|219|(3:221|(1:223)|224)(1:233)|(3:228|229|230)|232)(3:68|(2:216|217)(2:70|(2:214|215)(2:72|(2:211|212)(4:74|(4:203|204|(2:206|(1:208))(1:210)|209)(2:76|(2:78|79)(3:83|84|(3:86|87|(3:89|90|91)(5:92|93|(2:95|(4:100|101|102|103)(1:97))(5:104|(4:106|(2:111|112)|113|112)|114|(2:116|(1:118)(1:121))(1:122)|(1:120))|98|99))(5:123|124|(3:199|200|(1:202))(2:126|(3:128|129|130)(3:131|132|(2:197|198)(3:134|(3:190|191|(2:193|194)(2:195|196))(3:136|137|(3:139|140|141)(3:142|143|(3:145|146|147)(3:148|149|(3:151|152|153)(3:154|155|(8:(1:158)(1:(1:184)(1:185))|159|(1:161)(1:182)|(1:181)(2:165|(7:167|(2:170|168)|171|172|173|(1:175)|176)(1:179))|180|173|(0)|176)(1:186)))))|187)))|102|103)))|188|189)))|213)|80|81)|177|178)|82|55)|248|249|(1:251)(1:255)|252|253|254)(3:406|407|408))|411|(2:413|(3:416|417|11)(1:415))|418|419|12|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x026a, code lost:
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x026c, code lost:
        r2 = 65535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x026d, code lost:
        if (r2 == 0) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0270, code lost:
        if (r2 == 1) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0273, code lost:
        if (r2 == 2) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0279, code lost:
        r2 = a(r9, com.google.ads.interactivemedia.v3.internal.qs.z, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0285, code lost:
        if (r2.startsWith("CC") == false) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0287, code lost:
        r2 = java.lang.Integer.parseInt(r2.substring(2));
        r27 = com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_CEA608;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0296, code lost:
        r2 = java.lang.Integer.parseInt(r2.substring(7));
        r27 = com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_CEA708;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02a4, code lost:
        if (r3 != null) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02a6, code lost:
        r3 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02ab, code lost:
        r3.add(com.google.ads.interactivemedia.v3.internal.bs.a(r24, r12, (java.lang.String) null, r27, (java.lang.String) null, -1, r33 ? 1 : 0, 0, r35, r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02c5, code lost:
        r13.add(new com.google.ads.interactivemedia.v3.internal.qo(r10, com.google.ads.interactivemedia.v3.internal.bs.a(r24, r12, com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_M3U8, com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.TEXT_VTT, (java.lang.String) null, -1, r33 ? 1 : 0, r35), r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02e2, code lost:
        r28 = (java.lang.String) r4.get(r14);
        r7 = a(r9, com.google.ads.interactivemedia.v3.internal.qs.d, null, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02f3, code lost:
        if (r7 == null) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02f5, code lost:
        r30 = java.lang.Integer.parseInt(com.google.ads.interactivemedia.v3.internal.vf.b(r7, "/")[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0305, code lost:
        r30 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0307, code lost:
        if (r28 == null) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0309, code lost:
        r27 = com.google.ads.interactivemedia.v3.internal.un.f(r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0310, code lost:
        r27 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0312, code lost:
        r7 = com.google.ads.interactivemedia.v3.internal.bs.a(r24, r12, com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_M3U8, r27, r28, -1, r30, -1, (java.util.List<byte[]>) null, r33 ? 1 : 0, 0, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0322, code lost:
        if (r10 != null) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0324, code lost:
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0326, code lost:
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x032b, code lost:
        if (r9 >= r15.size()) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0339, code lost:
        if (r10.equals(((com.google.ads.interactivemedia.v3.internal.qo) r15.get(r9)).a) == false) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x033c, code lost:
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x033f, code lost:
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0340, code lost:
        if (r9 == false) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0342, code lost:
        r1 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0344, code lost:
        r6.add(new com.google.ads.interactivemedia.v3.internal.qo(r10, r7, r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x034c, code lost:
        r0 = r0 + 1;
        r7 = r81;
        r2 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0359, code lost:
        r36 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x035b, code lost:
        if (r20 == false) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x035d, code lost:
        r22 = java.util.Collections.emptyList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0364, code lost:
        r22 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0366, code lost:
        r0 = new com.google.ads.interactivemedia.v3.internal.qn(r16, r8, r15, r6, r13, r1, r22, r23, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0379, code lost:
        com.google.ads.interactivemedia.v3.internal.vf.a((java.io.Closeable) r36);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x037c, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0454, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
        r3.add(r4);
        r0 = new com.google.ads.interactivemedia.v3.internal.qt(r3, r2);
        r16 = r81.toString();
        r3 = new java.util.HashSet();
        r4 = new java.util.HashMap();
        r5 = new java.util.HashMap();
        r15 = new java.util.ArrayList();
        r6 = new java.util.ArrayList();
        r13 = new java.util.ArrayList();
        r7 = new java.util.ArrayList();
        r8 = new java.util.ArrayList();
        r20 = false;
        r23 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b8, code lost:
        r22 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ba, code lost:
        if (r0.a() == false) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
        r14 = r0.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c4, code lost:
        if (r14.startsWith(r11) == false) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c6, code lost:
        r8.add(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cd, code lost:
        if (r14.startsWith(r10) == false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cf, code lost:
        r24 = r10;
        r25 = r11;
        r5.put(a(r14, com.google.ads.interactivemedia.v3.internal.qs.x, r5), a(r14, com.google.ads.interactivemedia.v3.internal.qs.D, r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e2, code lost:
        r26 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e6, code lost:
        r24 = r10;
        r25 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ee, code lost:
        if (r14.equals("#EXT-X-INDEPENDENT-SEGMENTS") == false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f0, code lost:
        r10 = r24;
        r11 = r25;
        r23 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fd, code lost:
        if (r14.startsWith("#EXT-X-MEDIA") == false) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ff, code lost:
        r7.add(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0107, code lost:
        if (r14.startsWith(r1) == false) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0109, code lost:
        r20 = r20 | r14.contains("CLOSED-CAPTIONS=NONE");
        r10 = a(r14, com.google.ads.interactivemedia.v3.internal.qs.c);
        r26 = r1;
        r11 = a(r14, com.google.ads.interactivemedia.v3.internal.qs.a, null, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0120, code lost:
        if (r11 == null) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0122, code lost:
        r10 = java.lang.Integer.parseInt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0126, code lost:
        r32 = r10;
        r10 = a(r14, com.google.ads.interactivemedia.v3.internal.qs.e, null, r5);
        r11 = a(r14, com.google.ads.interactivemedia.v3.internal.qs.f, null, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0134, code lost:
        if (r11 == null) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0136, code lost:
        r1 = r11.split(com.snaptube.ads.mraid.SnapAdConstants.KEY_X);
        r11 = java.lang.Integer.parseInt(r1[0]);
        r1 = java.lang.Integer.parseInt(r1[1]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014b, code lost:
        if (r11 <= 0) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x014d, code lost:
        if (r1 > 0) goto L304;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0150, code lost:
        r22 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0153, code lost:
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0154, code lost:
        r34 = r1;
        r33 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0159, code lost:
        r33 = -1;
        r34 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x015d, code lost:
        r1 = a(r14, com.google.ads.interactivemedia.v3.internal.qs.g, null, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0164, code lost:
        if (r1 == null) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0166, code lost:
        r35 = java.lang.Float.parseFloat(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016d, code lost:
        r35 = -1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0171, code lost:
        r1 = a(r14, com.google.ads.interactivemedia.v3.internal.qs.b, null, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0178, code lost:
        if (r1 == null) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x017a, code lost:
        if (r10 == null) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x017c, code lost:
        r4.put(r1, com.google.ads.interactivemedia.v3.internal.vf.a(r10, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0184, code lost:
        r1 = a(r0.b(), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0190, code lost:
        if (r3.add(r1) == false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0192, code lost:
        r15.add(new com.google.ads.interactivemedia.v3.internal.qo(r1, com.google.ads.interactivemedia.v3.internal.bs.a(java.lang.Integer.toString(r15.size()), (java.lang.String) null, com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_M3U8, (java.lang.String) null, r10, r32, r33, r34, r35, (java.util.List<byte[]>) null, 0, 0), ""));
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b4, code lost:
        r10 = r24;
        r11 = r25;
        r1 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01bc, code lost:
        r0 = 0;
        r1 = null;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01c3, code lost:
        if (r0 >= r7.size()) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01c5, code lost:
        r9 = (java.lang.String) r7.get(r0);
        r10 = a(r9, com.google.ads.interactivemedia.v3.internal.qs.B, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01d8, code lost:
        if (a(r9, com.google.ads.interactivemedia.v3.internal.qs.C, false) == false) goto L329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01da, code lost:
        r10 = r10 | true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e2, code lost:
        if (a(r9, com.google.ads.interactivemedia.v3.internal.qs.A, false) == false) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e4, code lost:
        r10 = r10 | true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01e6, code lost:
        r33 = r10;
        r10 = a(r9, com.google.ads.interactivemedia.v3.internal.qs.t, null, r5);
        r12 = a(r9, com.google.ads.interactivemedia.v3.internal.qs.x, r5);
        r35 = a(r9, com.google.ads.interactivemedia.v3.internal.qs.w, null, r5);
        r14 = a(r9, com.google.ads.interactivemedia.v3.internal.qs.y, null, r5);
        r81 = r7;
        r7 = new java.lang.StringBuilder((java.lang.String.valueOf(r14).length() + 1) + java.lang.String.valueOf(r12).length());
        r7.append(r14);
        r7.append(":");
        r7.append(r12);
        r24 = r7.toString();
        r7 = a(r9, com.google.ads.interactivemedia.v3.internal.qs.v, r5);
        r11 = r7.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0237, code lost:
        r36 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x023c, code lost:
        if (r11 == (-959297733)) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0241, code lost:
        if (r11 == (-333210994)) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0246, code lost:
        if (r11 == 62628790) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x024f, code lost:
        if (r7.equals("AUDIO") == false) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0251, code lost:
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x025e, code lost:
        if (r7.equals("CLOSED-CAPTIONS") == false) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0260, code lost:
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0268, code lost:
        if (r7.equals("SUBTITLES") == false) goto L385;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e A[Catch: all -> 0x0036, LOOP:0: B:22:0x005e->B:356:0x005e, LOOP_START, PHI: r1 r2 
      PHI: (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v45 java.lang.String) binds: [B:21:0x005c, B:356:0x005e] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r2v3 java.io.BufferedReader) = (r2v0 java.io.BufferedReader), (r2v81 java.io.BufferedReader) binds: [B:21:0x005c, B:356:0x005e] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {all -> 0x0036, blocks: (B:3:0x0015, B:5:0x0020, B:7:0x0028, B:10:0x0031, B:22:0x005e, B:24:0x0064, B:26:0x006e, B:33:0x00bc, B:35:0x00c6, B:36:0x00c9, B:38:0x00cf, B:40:0x00e6, B:43:0x00f7, B:45:0x00ff, B:46:0x0103, B:48:0x0109, B:50:0x0122, B:51:0x0126, B:53:0x0136, B:61:0x015d, B:63:0x0166, B:65:0x0171, B:68:0x017c, B:69:0x0184, B:71:0x0192, B:14:0x003d, B:16:0x0044, B:19:0x004d, B:20:0x0054), top: B:343:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x07db A[Catch: all -> 0x0454, TryCatch #2 {all -> 0x0454, blocks: (B:172:0x03f9, B:173:0x0438, B:175:0x043e, B:177:0x044e, B:181:0x0457, B:183:0x045f, B:186:0x0474, B:190:0x0483, B:192:0x048b, B:194:0x04a0, B:196:0x04a8, B:198:0x04bb, B:200:0x04cc, B:206:0x04e0, B:207:0x04e7, B:208:0x04e8, B:210:0x0503, B:212:0x050d, B:214:0x051c, B:216:0x0522, B:217:0x0535, B:219:0x053d, B:220:0x0544, B:222:0x054c, B:224:0x0555, B:226:0x055f, B:229:0x056f, B:230:0x057f, B:232:0x0585, B:233:0x05a3, B:235:0x05ac, B:237:0x05c2, B:238:0x05d6, B:240:0x05e7, B:242:0x05ef, B:245:0x0604, B:247:0x060c, B:253:0x061c, B:255:0x0624, B:261:0x065f, B:258:0x0636, B:259:0x0659, B:263:0x0673, B:265:0x067b, B:267:0x0692, B:268:0x069c, B:270:0x06a2, B:271:0x06c1, B:273:0x06c7, B:274:0x06cb, B:278:0x06d7, B:281:0x06f5, B:284:0x070d, B:287:0x0723, B:290:0x0738, B:297:0x0750, B:302:0x075f, B:304:0x0765, B:306:0x077d, B:307:0x0785, B:309:0x0788, B:310:0x0798, B:314:0x07b5, B:316:0x07db, B:296:0x074a, B:320:0x0813, B:324:0x0822, B:333:0x085a, B:334:0x0863), top: B:340:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0858  */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.HashMap] */
    @Override // com.google.ads.interactivemedia.v3.internal.tv
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.ads.interactivemedia.v3.internal.qr a(android.net.Uri r81, java.io.InputStream r82) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.qs.a(android.net.Uri, java.io.InputStream):com.google.ads.interactivemedia.v3.internal.qr");
    }

    public qs(qn qnVar) {
        this.G = qnVar;
    }

    private static fa.a a(String str, String str2, Map<String, String> map) throws ca {
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String a2 = a(str, t, map);
            return new fa.a(at.d, MimeTypes.VIDEO_MP4, Base64.decode(a2.substring(a2.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            try {
                return new fa.a(at.d, DownloadRequest.TYPE_HLS, str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                throw new ca(e2);
            }
        } else {
            return null;
        }
    }

    private static int a(String str, Pattern pattern) throws ca {
        return Integer.parseInt(a(str, pattern, Collections.emptyMap()));
    }

    private static String a(String str, Pattern pattern, Map<String, String> map) throws ca {
        String a2 = a(str, pattern, null, map);
        if (a2 != null) {
            return a2;
        }
        String pattern2 = pattern.pattern();
        StringBuilder sb = new StringBuilder(String.valueOf(pattern2).length() + 19 + String.valueOf(str).length());
        sb.append("Couldn't match ");
        sb.append(pattern2);
        sb.append(" in ");
        sb.append(str);
        throw new ca(sb.toString());
    }

    private static String a(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
        }
        return (map.isEmpty() || str2 == null) ? str2 : a(str2, map);
    }

    private static String a(String str, Map<String, String> map) {
        Matcher matcher = F.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            if (map.containsKey(group)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(group)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static boolean a(String str, Pattern pattern, boolean z2) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1).equals("YES");
        }
        return false;
    }

    private static Pattern a(String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 9);
        sb.append(str);
        sb.append("=(NO");
        sb.append("|YES");
        sb.append(")");
        return Pattern.compile(sb.toString());
    }

    private static double b(String str, Pattern pattern) throws ca {
        return Double.parseDouble(a(str, pattern, Collections.emptyMap()));
    }
}
