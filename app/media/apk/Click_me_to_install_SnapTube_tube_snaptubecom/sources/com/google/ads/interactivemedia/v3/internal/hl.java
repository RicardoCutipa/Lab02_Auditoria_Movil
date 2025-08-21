package com.google.ads.interactivemedia.v3.internal;

import android.util.Log;
import com.google.ads.interactivemedia.v3.internal.js;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.InternalFrame;
import java.nio.ByteBuffer;
/* loaded from: classes2.dex */
final class hl {
    private static final int a = vf.h("nam");
    private static final int b = vf.h("trk");
    private static final int c = vf.h("cmt");
    private static final int d = vf.h("day");
    private static final int e = vf.h("ART");
    private static final int f = vf.h("too");
    private static final int g = vf.h("alb");
    private static final int h = vf.h("com");
    private static final int i = vf.h("wrt");
    private static final int j = vf.h("lyr");
    private static final int k = vf.h("gen");
    private static final int l = vf.h("covr");
    private static final int m = vf.h("gnre");
    private static final int n = vf.h("grp");

    /* renamed from: o  reason: collision with root package name */
    private static final int f146o = vf.h("disk");
    private static final int p = vf.h("trkn");
    private static final int q = vf.h("tmpo");
    private static final int r = vf.h("cpil");
    private static final int s = vf.h("aART");
    private static final int t = vf.h("sonm");
    private static final int u = vf.h("soal");
    private static final int v = vf.h("soar");
    private static final int w = vf.h("soaa");
    private static final int x = vf.h("soco");
    private static final int y = vf.h("rtng");
    private static final int z = vf.h("pgap");
    private static final int A = vf.h("sosn");
    private static final int B = vf.h("tvsh");
    private static final int C = vf.h(InternalFrame.ID);
    private static final String[] D = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    public static bs a(int i2, bs bsVar, js jsVar, js jsVar2, fu fuVar) {
        if (i2 == 1) {
            if (fuVar.a()) {
                bsVar = bsVar.a(fuVar.a, fuVar.b);
            }
            return jsVar != null ? bsVar.a(jsVar) : bsVar;
        } else if (i2 != 2 || jsVar2 == null) {
            return bsVar;
        } else {
            for (int i3 = 0; i3 < jsVar2.a(); i3++) {
                js.a a2 = jsVar2.a(i3);
                if (a2 instanceof hj) {
                    hj hjVar = (hj) a2;
                    if ("com.android.capture.fps".equals(hjVar.a) && hjVar.c == 23) {
                        try {
                            bsVar = bsVar.a(ByteBuffer.wrap(hjVar.b).asFloatBuffer().get()).a(new js(hjVar));
                        } catch (NumberFormatException unused) {
                            Log.w("MetadataUtil", "Ignoring invalid framerate");
                        }
                    }
                }
            }
            return bsVar;
        }
    }

    private static kw b(int i2, String str, ut utVar) {
        int l2 = utVar.l();
        if (utVar.l() == gu.aQ && l2 >= 22) {
            utVar.d(10);
            int f2 = utVar.f();
            if (f2 > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(f2);
                String sb2 = sb.toString();
                int f3 = utVar.f();
                if (f3 > 0) {
                    String valueOf = String.valueOf(sb2);
                    StringBuilder sb3 = new StringBuilder(valueOf.length() + 12);
                    sb3.append(valueOf);
                    sb3.append("/");
                    sb3.append(f3);
                    sb2 = sb3.toString();
                }
                return new kw(str, null, sb2);
            }
        }
        String valueOf2 = String.valueOf(gu.c(i2));
        Log.w("MetadataUtil", valueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(valueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    private static int b(ut utVar) {
        utVar.d(4);
        if (utVar.l() == gu.aQ) {
            utVar.d(8);
            return utVar.e();
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:7:0x0020, B:9:0x0025, B:11:0x002b, B:13:0x0030, B:18:0x003a, B:19:0x0041, B:22:0x004a, B:24:0x004e, B:27:0x0058, B:29:0x005c, B:32:0x0066, B:34:0x006b, B:37:0x0075, B:39:0x0079, B:42:0x0083, B:44:0x0088, B:46:0x0094, B:54:0x00ad, B:55:0x00c4, B:56:0x00d5, B:59:0x00de, B:61:0x00e2, B:64:0x00ec, B:66:0x00f0, B:69:0x00fa, B:71:0x00fe, B:74:0x0108, B:76:0x010c, B:79:0x0116, B:81:0x011a, B:84:0x0124, B:86:0x0128, B:89:0x0132, B:91:0x0136, B:94:0x0140, B:96:0x0144, B:99:0x014e, B:101:0x0152, B:104:0x015c, B:106:0x0160, B:109:0x016a, B:112:0x0173, B:114:0x0179, B:116:0x018c, B:117:0x0193, B:119:0x0197, B:120:0x019e, B:123:0x01a4, B:128:0x01b1, B:189:0x0280, B:191:0x0290, B:193:0x029a, B:192:0x0295, B:132:0x01c9, B:134:0x01cd, B:136:0x01d9, B:137:0x01eb, B:139:0x01fb, B:141:0x0205, B:140:0x0200, B:144:0x020c, B:146:0x0210, B:149:0x0216, B:151:0x021a, B:154:0x0220, B:156:0x0224, B:159:0x022e, B:161:0x0232, B:164:0x023c, B:166:0x0240, B:169:0x024a, B:171:0x024e, B:174:0x0258, B:176:0x025c, B:179:0x0266, B:181:0x026a, B:184:0x0272, B:186:0x0276, B:196:0x02a1, B:199:0x02ab), top: B:204:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:7:0x0020, B:9:0x0025, B:11:0x002b, B:13:0x0030, B:18:0x003a, B:19:0x0041, B:22:0x004a, B:24:0x004e, B:27:0x0058, B:29:0x005c, B:32:0x0066, B:34:0x006b, B:37:0x0075, B:39:0x0079, B:42:0x0083, B:44:0x0088, B:46:0x0094, B:54:0x00ad, B:55:0x00c4, B:56:0x00d5, B:59:0x00de, B:61:0x00e2, B:64:0x00ec, B:66:0x00f0, B:69:0x00fa, B:71:0x00fe, B:74:0x0108, B:76:0x010c, B:79:0x0116, B:81:0x011a, B:84:0x0124, B:86:0x0128, B:89:0x0132, B:91:0x0136, B:94:0x0140, B:96:0x0144, B:99:0x014e, B:101:0x0152, B:104:0x015c, B:106:0x0160, B:109:0x016a, B:112:0x0173, B:114:0x0179, B:116:0x018c, B:117:0x0193, B:119:0x0197, B:120:0x019e, B:123:0x01a4, B:128:0x01b1, B:189:0x0280, B:191:0x0290, B:193:0x029a, B:192:0x0295, B:132:0x01c9, B:134:0x01cd, B:136:0x01d9, B:137:0x01eb, B:139:0x01fb, B:141:0x0205, B:140:0x0200, B:144:0x020c, B:146:0x0210, B:149:0x0216, B:151:0x021a, B:154:0x0220, B:156:0x0224, B:159:0x022e, B:161:0x0232, B:164:0x023c, B:166:0x0240, B:169:0x024a, B:171:0x024e, B:174:0x0258, B:176:0x025c, B:179:0x0266, B:181:0x026a, B:184:0x0272, B:186:0x0276, B:196:0x02a1, B:199:0x02ab), top: B:204:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.ads.interactivemedia.v3.internal.js.a a(com.google.ads.interactivemedia.v3.internal.ut r13) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.hl.a(com.google.ads.interactivemedia.v3.internal.ut):com.google.ads.interactivemedia.v3.internal.js$a");
    }

    public static hj a(ut utVar, int i2, String str) {
        while (true) {
            int d2 = utVar.d();
            if (d2 >= i2) {
                return null;
            }
            int l2 = utVar.l();
            if (utVar.l() == gu.aQ) {
                int l3 = utVar.l();
                int l4 = utVar.l();
                int i3 = l2 - 16;
                byte[] bArr = new byte[i3];
                utVar.a(bArr, 0, i3);
                return new hj(str, bArr, l4, l3);
            }
            utVar.c(d2 + l2);
        }
    }

    private static kw a(int i2, String str, ut utVar) {
        int l2 = utVar.l();
        if (utVar.l() == gu.aQ) {
            utVar.d(8);
            return new kw(str, null, utVar.f(l2 - 16));
        }
        String valueOf = String.valueOf(gu.c(i2));
        Log.w("MetadataUtil", valueOf.length() != 0 ? "Failed to parse text attribute: ".concat(valueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    private static kp a(int i2, String str, ut utVar, boolean z2, boolean z3) {
        int b2 = b(utVar);
        if (z3) {
            b2 = Math.min(1, b2);
        }
        if (b2 >= 0) {
            if (z2) {
                return new kw(str, null, Integer.toString(b2));
            }
            return new ki(C.LANGUAGE_UNDETERMINED, str, Integer.toString(b2));
        }
        String valueOf = String.valueOf(gu.c(i2));
        Log.w("MetadataUtil", valueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(valueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }
}
