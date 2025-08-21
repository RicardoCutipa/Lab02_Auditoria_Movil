package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.b;
import com.google.android.exoplayer2.upstream.h;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.i96;
import o.j43;
import o.ju;
import o.nf8;
import o.ni8;
import o.ys4;
/* loaded from: classes2.dex */
public final class c implements h.a {
    public final b a;
    public static final Pattern b = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern c = Pattern.compile("VIDEO=\"(.+?)\"");
    public static final Pattern d = Pattern.compile("AUDIO=\"(.+?)\"");
    public static final Pattern e = Pattern.compile("SUBTITLES=\"(.+?)\"");
    public static final Pattern f = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
    public static final Pattern g = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern h = Pattern.compile("CHANNELS=\"(.+?)\"");
    public static final Pattern i = Pattern.compile("CODECS=\"(.+?)\"");
    public static final Pattern j = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern k = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern l = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern m = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern n = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: o  reason: collision with root package name */
    public static final Pattern f210o = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern p = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern q = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern r = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern s = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern t = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern u = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern v = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    public static final Pattern w = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    public static final Pattern x = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern y = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern z = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern A = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern B = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern C = Pattern.compile("GROUP-ID=\"(.+?)\"");
    public static final Pattern D = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    public static final Pattern E = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern F = b("AUTOSELECT");
    public static final Pattern G = b("DEFAULT");
    public static final Pattern H = b("FORCED");
    public static final Pattern I = Pattern.compile("VALUE=\"(.+?)\"");
    public static final Pattern J = Pattern.compile("IMPORT=\"(.+?)\"");
    public static final Pattern K = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* loaded from: classes2.dex */
    public static class a {
        public final BufferedReader a;
        public final Queue b;
        public String c;

        public a(Queue queue, BufferedReader bufferedReader) {
            this.b = queue;
            this.a = bufferedReader;
        }

        public boolean a() {
            String trim;
            if (this.c != null) {
                return true;
            }
            if (!this.b.isEmpty()) {
                this.c = (String) ju.e((String) this.b.poll());
                return true;
            }
            do {
                String readLine = this.a.readLine();
                this.c = readLine;
                if (readLine != null) {
                    trim = readLine.trim();
                    this.c = trim;
                } else {
                    return false;
                }
            } while (trim.isEmpty());
            return true;
        }

        public String b() {
            if (a()) {
                String str = this.c;
                this.c = null;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    public c() {
        this(b.n);
    }

    public static boolean a(BufferedReader bufferedReader) {
        int read = bufferedReader.read();
        if (read == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            read = bufferedReader.read();
        }
        int v2 = v(bufferedReader, true, read);
        for (int i2 = 0; i2 < 7; i2++) {
            if (v2 != "#EXTM3U".charAt(i2)) {
                return false;
            }
            v2 = bufferedReader.read();
        }
        return ni8.m0(v(bufferedReader, false, v2));
    }

    public static Pattern b(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    public static b.C0221b c(ArrayList arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            b.C0221b c0221b = (b.C0221b) arrayList.get(i2);
            if (str.equals(c0221b.d)) {
                return c0221b;
            }
        }
        return null;
    }

    public static b.C0221b d(ArrayList arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            b.C0221b c0221b = (b.C0221b) arrayList.get(i2);
            if (str.equals(c0221b.e)) {
                return c0221b;
            }
        }
        return null;
    }

    public static b.C0221b e(ArrayList arrayList, String str) {
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            b.C0221b c0221b = (b.C0221b) arrayList.get(i2);
            if (str.equals(c0221b.c)) {
                return c0221b;
            }
        }
        return null;
    }

    public static double g(String str, Pattern pattern) {
        return Double.parseDouble(t(str, pattern, Collections.emptyMap()));
    }

    public static DrmInitData.SchemeData h(String str, String str2, Map map) {
        String p2 = p(str, w, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String t2 = t(str, x, map);
            return new DrmInitData.SchemeData(C.d, MimeTypes.VIDEO_MP4, Base64.decode(t2.substring(t2.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(C.d, DownloadRequest.TYPE_HLS, ni8.f0(str));
        } else {
            if ("com.microsoft.playready".equals(str2) && "1".equals(p2)) {
                String t3 = t(str, x, map);
                byte[] decode = Base64.decode(t3.substring(t3.indexOf(44)), 0);
                UUID uuid = C.e;
                return new DrmInitData.SchemeData(uuid, MimeTypes.VIDEO_MP4, i96.a(uuid, decode));
            }
            return null;
        }
    }

    public static String i(String str) {
        if (!"SAMPLE-AES-CENC".equals(str) && !"SAMPLE-AES-CTR".equals(str)) {
            return com.mbridge.msdk.playercommon.exoplayer2.C.CENC_TYPE_cbcs;
        }
        return com.mbridge.msdk.playercommon.exoplayer2.C.CENC_TYPE_cenc;
    }

    public static int j(String str, Pattern pattern) {
        return Integer.parseInt(t(str, pattern, Collections.emptyMap()));
    }

    public static long k(String str, Pattern pattern) {
        return Long.parseLong(t(str, pattern, Collections.emptyMap()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    public static b l(a aVar, String str) {
        Uri uri;
        ArrayList arrayList;
        Uri d2;
        char c2;
        ArrayList arrayList2;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList3;
        int parseInt;
        String str5;
        int i2;
        String str6;
        String str7;
        String str8;
        int i3;
        String str9;
        int i4;
        int i5;
        float f2;
        String str10;
        int i6;
        boolean z2;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i7;
        int i8;
        float f3;
        String str11 = str;
        int i9 = 1;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        char c3 = 0;
        boolean z3 = false;
        boolean z4 = false;
        while (aVar.a()) {
            String b2 = aVar.b();
            if (b2.startsWith("#EXT")) {
                arrayList15.add(b2);
            }
            if (b2.startsWith("#EXT-X-DEFINE")) {
                hashMap2.put(t(b2, B, hashMap2), t(b2, I, hashMap2));
            } else if (b2.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                z3 = true;
            } else if (b2.startsWith("#EXT-X-MEDIA")) {
                arrayList13.add(b2);
            } else {
                if (b2.startsWith("#EXT-X-SESSION-KEY")) {
                    DrmInitData.SchemeData h2 = h(b2, p(b2, v, "identity", hashMap2), hashMap2);
                    if (h2 != null) {
                        String i10 = i(t(b2, u, hashMap2));
                        arrayList7 = arrayList12;
                        DrmInitData.SchemeData[] schemeDataArr = new DrmInitData.SchemeData[i9];
                        schemeDataArr[c3] = h2;
                        arrayList14.add(new DrmInitData(i10, schemeDataArr));
                    } else {
                        arrayList7 = arrayList12;
                    }
                } else {
                    arrayList7 = arrayList12;
                    if (b2.startsWith("#EXT-X-STREAM-INF")) {
                        z4 |= b2.contains("CLOSED-CAPTIONS=NONE");
                        int j2 = j(b2, g);
                        o(b2, b, -1);
                        String q2 = q(b2, i, hashMap2);
                        String q3 = q(b2, j, hashMap2);
                        if (q3 != null) {
                            String[] split = q3.split(SnapAdConstants.KEY_X);
                            int parseInt2 = Integer.parseInt(split[c3]);
                            int parseInt3 = Integer.parseInt(split[i9]);
                            if (parseInt2 <= 0 || parseInt3 <= 0) {
                                parseInt3 = -1;
                                parseInt2 = -1;
                            }
                            i8 = parseInt3;
                            i7 = parseInt2;
                        } else {
                            i7 = -1;
                            i8 = -1;
                        }
                        String q4 = q(b2, k, hashMap2);
                        if (q4 != null) {
                            f3 = Float.parseFloat(q4);
                        } else {
                            f3 = -1.0f;
                        }
                        String q5 = q(b2, c, hashMap2);
                        String q6 = q(b2, d, hashMap2);
                        String q7 = q(b2, e, hashMap2);
                        String q8 = q(b2, f, hashMap2);
                        if (aVar.a()) {
                            Uri d3 = nf8.d(str11, u(aVar.b(), hashMap2));
                            arrayList6 = arrayList14;
                            arrayList8.add(new b.C0221b(d3, Format.M(Integer.toString(arrayList8.size()), null, MimeTypes.APPLICATION_M3U8, null, q2, null, j2, i7, i8, f3, null, 0, 0), q5, q6, q7, q8));
                            ArrayList arrayList16 = (ArrayList) hashMap.get(d3);
                            if (arrayList16 == null) {
                                arrayList16 = new ArrayList();
                                hashMap.put(d3, arrayList16);
                            }
                            arrayList5 = arrayList10;
                            arrayList4 = arrayList11;
                            arrayList16.add(new HlsTrackMetadataEntry.VariantInfo(j2, q5, q6, q7, q8));
                            arrayList12 = arrayList7;
                            arrayList14 = arrayList6;
                            arrayList10 = arrayList5;
                            arrayList11 = arrayList4;
                            i9 = 1;
                            c3 = 0;
                        } else {
                            throw new ParserException("#EXT-X-STREAM-INF tag must be followed by another line");
                        }
                    }
                }
                arrayList5 = arrayList10;
                arrayList4 = arrayList11;
                arrayList6 = arrayList14;
                arrayList12 = arrayList7;
                arrayList14 = arrayList6;
                arrayList10 = arrayList5;
                arrayList11 = arrayList4;
                i9 = 1;
                c3 = 0;
            }
            arrayList5 = arrayList10;
            arrayList4 = arrayList11;
            arrayList7 = arrayList12;
            arrayList6 = arrayList14;
            arrayList12 = arrayList7;
            arrayList14 = arrayList6;
            arrayList10 = arrayList5;
            arrayList11 = arrayList4;
            i9 = 1;
            c3 = 0;
        }
        ArrayList arrayList17 = arrayList10;
        ArrayList arrayList18 = arrayList11;
        ArrayList arrayList19 = arrayList12;
        ArrayList arrayList20 = arrayList14;
        ArrayList arrayList21 = new ArrayList();
        HashSet hashSet = new HashSet();
        int i11 = 0;
        while (true) {
            uri = null;
            if (i11 >= arrayList8.size()) {
                break;
            }
            b.C0221b c0221b = (b.C0221b) arrayList8.get(i11);
            if (hashSet.add(c0221b.a)) {
                if (c0221b.b.g == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ju.g(z2);
                i6 = 1;
                arrayList21.add(c0221b.a(c0221b.b.p(new Metadata(new HlsTrackMetadataEntry(null, null, (List) ju.e((ArrayList) hashMap.get(c0221b.a)))))));
            } else {
                i6 = 1;
            }
            i11 += i6;
        }
        ArrayList arrayList22 = null;
        Format format = null;
        int i12 = 0;
        while (i12 < arrayList13.size()) {
            String str12 = (String) arrayList13.get(i12);
            String t2 = t(str12, C, hashMap2);
            String t3 = t(str12, B, hashMap2);
            String q9 = q(str12, x, hashMap2);
            if (q9 == null) {
                d2 = uri;
            } else {
                d2 = nf8.d(str11, q9);
            }
            String q10 = q(str12, A, hashMap2);
            int s2 = s(str12);
            int r2 = r(str12, hashMap2);
            String str13 = t2 + ":" + t3;
            ArrayList arrayList23 = arrayList13;
            Format format2 = format;
            Metadata metadata = new Metadata(new HlsTrackMetadataEntry(t2, t3, Collections.emptyList()));
            String t4 = t(str12, z, hashMap2);
            t4.hashCode();
            switch (t4.hashCode()) {
                case -959297733:
                    if (t4.equals("SUBTITLES")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -333210994:
                    if (t4.equals("CLOSED-CAPTIONS")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 62628790:
                    if (t4.equals("AUDIO")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 81665115:
                    if (t4.equals("VIDEO")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    arrayList2 = arrayList17;
                    b.C0221b d4 = d(arrayList8, t2);
                    if (d4 != null) {
                        String F2 = ni8.F(d4.b.f, 3);
                        str2 = ys4.e(F2);
                        str3 = F2;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    if (str2 == null) {
                        str4 = MimeTypes.TEXT_VTT;
                    } else {
                        str4 = str2;
                    }
                    b.a aVar2 = new b.a(d2, Format.G(str13, t3, MimeTypes.APPLICATION_M3U8, str4, str3, -1, s2, r2, q10).p(metadata), t2, t3);
                    arrayList3 = arrayList18;
                    arrayList3.add(aVar2);
                    i2 = 1;
                    i12 += i2;
                    str11 = str;
                    arrayList17 = arrayList2;
                    arrayList18 = arrayList3;
                    arrayList13 = arrayList23;
                    format = format2;
                    uri = null;
                case 1:
                    arrayList2 = arrayList17;
                    String t5 = t(str12, E, hashMap2);
                    if (t5.startsWith("CC")) {
                        parseInt = Integer.parseInt(t5.substring(2));
                        str5 = MimeTypes.APPLICATION_CEA608;
                    } else {
                        parseInt = Integer.parseInt(t5.substring(7));
                        str5 = MimeTypes.APPLICATION_CEA708;
                    }
                    int i13 = parseInt;
                    String str14 = str5;
                    if (arrayList22 == null) {
                        arrayList22 = new ArrayList();
                    }
                    arrayList22.add(Format.H(str13, t3, null, str14, null, -1, s2, r2, q10, i13));
                    arrayList3 = arrayList18;
                    i2 = 1;
                    i12 += i2;
                    str11 = str;
                    arrayList17 = arrayList2;
                    arrayList18 = arrayList3;
                    arrayList13 = arrayList23;
                    format = format2;
                    uri = null;
                case 2:
                    b.C0221b c4 = c(arrayList8, t2);
                    if (c4 != null) {
                        str6 = ni8.F(c4.b.f, 1);
                    } else {
                        str6 = null;
                    }
                    if (str6 != null) {
                        str7 = ys4.e(str6);
                    } else {
                        str7 = null;
                    }
                    String q11 = q(str12, h, hashMap2);
                    if (q11 != null) {
                        int parseInt4 = Integer.parseInt(ni8.K0(q11, "/")[0]);
                        if (MimeTypes.AUDIO_E_AC3.equals(str7) && q11.endsWith("/JOC")) {
                            str8 = MimeTypes.AUDIO_E_AC3_JOC;
                        } else {
                            str8 = str7;
                        }
                        i3 = parseInt4;
                    } else {
                        str8 = str7;
                        i3 = -1;
                    }
                    Format s3 = Format.s(str13, t3, MimeTypes.APPLICATION_M3U8, str8, str6, null, -1, i3, -1, null, s2, r2, q10);
                    if (d2 == null) {
                        format2 = s3;
                        arrayList2 = arrayList17;
                        arrayList3 = arrayList18;
                        i2 = 1;
                        i12 += i2;
                        str11 = str;
                        arrayList17 = arrayList2;
                        arrayList18 = arrayList3;
                        arrayList13 = arrayList23;
                        format = format2;
                        uri = null;
                    } else {
                        arrayList2 = arrayList17;
                        arrayList2.add(new b.a(d2, s3.p(metadata), t2, t3));
                        arrayList3 = arrayList18;
                        i2 = 1;
                        i12 += i2;
                        str11 = str;
                        arrayList17 = arrayList2;
                        arrayList18 = arrayList3;
                        arrayList13 = arrayList23;
                        format = format2;
                        uri = null;
                    }
                    break;
                case 3:
                    b.C0221b e2 = e(arrayList8, t2);
                    if (e2 != null) {
                        Format format3 = e2.b;
                        String F3 = ni8.F(format3.f, 2);
                        int i14 = format3.n;
                        int i15 = format3.f178o;
                        f2 = format3.p;
                        str9 = F3;
                        i4 = i14;
                        i5 = i15;
                    } else {
                        str9 = null;
                        i4 = -1;
                        i5 = -1;
                        f2 = -1.0f;
                    }
                    if (str9 != null) {
                        str10 = ys4.e(str9);
                    } else {
                        str10 = null;
                    }
                    Format p2 = Format.M(str13, t3, MimeTypes.APPLICATION_M3U8, str10, str9, null, -1, i4, i5, f2, null, s2, r2).p(metadata);
                    if (d2 != null) {
                        arrayList9.add(new b.a(d2, p2, t2, t3));
                    }
                    arrayList2 = arrayList17;
                    arrayList3 = arrayList18;
                    i2 = 1;
                    i12 += i2;
                    str11 = str;
                    arrayList17 = arrayList2;
                    arrayList18 = arrayList3;
                    arrayList13 = arrayList23;
                    format = format2;
                    uri = null;
                default:
                    arrayList2 = arrayList17;
                    arrayList3 = arrayList18;
                    i2 = 1;
                    i12 += i2;
                    str11 = str;
                    arrayList17 = arrayList2;
                    arrayList18 = arrayList3;
                    arrayList13 = arrayList23;
                    format = format2;
                    uri = null;
            }
        }
        Format format4 = format;
        ArrayList arrayList24 = arrayList17;
        ArrayList arrayList25 = arrayList18;
        if (z4) {
            arrayList = Collections.emptyList();
        } else {
            arrayList = arrayList22;
        }
        return new b(str, arrayList15, arrayList21, arrayList9, arrayList24, arrayList25, arrayList19, format4, arrayList, z3, hashMap2, arrayList20);
    }

    public static HlsMediaPlaylist m(b bVar, a aVar, String str) {
        boolean z2;
        long j2;
        long j3;
        String hexString;
        long j4;
        TreeMap treeMap;
        long j5;
        DrmInitData drmInitData;
        DrmInitData drmInitData2;
        b bVar2 = bVar;
        boolean z3 = bVar2.c;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TreeMap treeMap2 = new TreeMap();
        char c2 = 0;
        long j6 = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
        int i2 = 1;
        boolean z4 = z3;
        long j7 = -9223372036854775807L;
        String str2 = "";
        int i3 = 0;
        String str3 = null;
        long j8 = 0;
        boolean z5 = false;
        int i4 = 0;
        long j9 = 0;
        int i5 = 1;
        boolean z6 = false;
        DrmInitData drmInitData3 = null;
        long j10 = 0;
        long j11 = 0;
        DrmInitData drmInitData4 = null;
        boolean z7 = false;
        String str4 = null;
        String str5 = null;
        long j12 = -1;
        int i6 = 0;
        long j13 = 0;
        HlsMediaPlaylist.a aVar2 = null;
        long j14 = 0;
        while (aVar.a()) {
            String b2 = aVar.b();
            if (b2.startsWith("#EXT")) {
                arrayList2.add(b2);
            }
            if (b2.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String t2 = t(b2, n, hashMap);
                if ("VOD".equals(t2)) {
                    i3 = 1;
                } else if ("EVENT".equals(t2)) {
                    i3 = 2;
                }
            } else if (b2.startsWith("#EXT-X-START")) {
                j6 = (long) (g(b2, r) * 1000000.0d);
            } else if (b2.startsWith("#EXT-X-MAP")) {
                String t3 = t(b2, x, hashMap);
                String q2 = q(b2, t, hashMap);
                if (q2 != null) {
                    String[] split = q2.split("@");
                    long parseLong = Long.parseLong(split[c2]);
                    if (split.length > i2) {
                        j10 = Long.parseLong(split[i2]);
                    }
                    j3 = parseLong;
                    j2 = j10;
                } else {
                    j2 = j10;
                    j3 = j12;
                }
                if (str4 != null && str5 == null) {
                    throw new ParserException("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                }
                aVar2 = new HlsMediaPlaylist.a(t3, j2, j3, str4, str5);
                c2 = 0;
                j10 = 0;
                j12 = -1;
            } else {
                if (b2.startsWith("#EXT-X-TARGETDURATION")) {
                    j7 = j(b2, l) * 1000000;
                } else if (b2.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                    j11 = k(b2, f210o);
                    j9 = j11;
                } else if (b2.startsWith("#EXT-X-VERSION")) {
                    i5 = j(b2, m);
                } else {
                    if (b2.startsWith("#EXT-X-DEFINE")) {
                        String q3 = q(b2, J, hashMap);
                        if (q3 != null) {
                            String str6 = (String) bVar2.l.get(q3);
                            if (str6 != null) {
                                hashMap.put(q3, str6);
                            }
                        } else {
                            hashMap.put(t(b2, B, hashMap), t(b2, I, hashMap));
                        }
                    } else if (b2.startsWith("#EXTINF")) {
                        str2 = p(b2, q, "", hashMap);
                        j14 = (long) (g(b2, p) * 1000000.0d);
                    } else if (b2.startsWith("#EXT-X-KEY")) {
                        String t4 = t(b2, u, hashMap);
                        String p2 = p(b2, v, "identity", hashMap);
                        if ("NONE".equals(t4)) {
                            treeMap2.clear();
                            drmInitData4 = null;
                            str4 = null;
                            str5 = null;
                        } else {
                            String q4 = q(b2, y, hashMap);
                            if ("identity".equals(p2)) {
                                if ("AES-128".equals(t4)) {
                                    str4 = t(b2, x, hashMap);
                                    str5 = q4;
                                }
                            } else {
                                if (str3 == null) {
                                    str3 = i(t4);
                                }
                                DrmInitData.SchemeData h2 = h(b2, p2, hashMap);
                                if (h2 != null) {
                                    treeMap2.put(p2, h2);
                                    str5 = q4;
                                    drmInitData4 = null;
                                    str4 = null;
                                }
                            }
                            str5 = q4;
                            str4 = null;
                        }
                    } else if (b2.startsWith("#EXT-X-BYTERANGE")) {
                        String[] split2 = t(b2, s, hashMap).split("@");
                        j12 = Long.parseLong(split2[0]);
                        if (split2.length > i2) {
                            j10 = Long.parseLong(split2[i2]);
                        }
                    } else if (b2.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                        i4 = Integer.parseInt(b2.substring(b2.indexOf(58) + i2));
                        c2 = 0;
                        z5 = true;
                    } else if (b2.equals("#EXT-X-DISCONTINUITY")) {
                        i6++;
                    } else if (b2.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                        if (j8 == 0) {
                            j8 = C.a(ni8.z0(b2.substring(b2.indexOf(58) + i2))) - j13;
                        }
                    } else if (b2.equals("#EXT-X-GAP")) {
                        c2 = 0;
                        z7 = true;
                    } else if (b2.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                        c2 = 0;
                        z4 = true;
                    } else if (b2.equals("#EXT-X-ENDLIST")) {
                        c2 = 0;
                        z6 = true;
                    } else if (!b2.startsWith("#")) {
                        if (str4 == null) {
                            hexString = null;
                        } else if (str5 != null) {
                            hexString = str5;
                        } else {
                            hexString = Long.toHexString(j11);
                        }
                        long j15 = j11 + 1;
                        int i7 = (j12 > (-1L) ? 1 : (j12 == (-1L) ? 0 : -1));
                        if (i7 == 0) {
                            j4 = 0;
                        } else {
                            j4 = j10;
                        }
                        if (drmInitData4 == null && !treeMap2.isEmpty()) {
                            treeMap = treeMap2;
                            DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap2.values().toArray(new DrmInitData.SchemeData[0]);
                            DrmInitData drmInitData5 = new DrmInitData(str3, schemeDataArr);
                            if (drmInitData3 == null) {
                                DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
                                drmInitData2 = drmInitData5;
                                j5 = j15;
                                for (int i8 = 0; i8 < schemeDataArr.length; i8++) {
                                    schemeDataArr2[i8] = schemeDataArr[i8].c(null);
                                }
                                drmInitData3 = new DrmInitData(str3, schemeDataArr2);
                            } else {
                                drmInitData2 = drmInitData5;
                                j5 = j15;
                            }
                            drmInitData = drmInitData2;
                        } else {
                            treeMap = treeMap2;
                            j5 = j15;
                            drmInitData = drmInitData4;
                        }
                        arrayList.add(new HlsMediaPlaylist.a(u(b2, hashMap), aVar2, str2, j14, i6, j13, drmInitData, str4, hexString, j4, j12, z7));
                        j13 += j14;
                        if (i7 != 0) {
                            j4 += j12;
                        }
                        j10 = j4;
                        drmInitData4 = drmInitData;
                        str2 = "";
                        j12 = -1;
                        treeMap2 = treeMap;
                        j11 = j5;
                        c2 = 0;
                        i2 = 1;
                        z7 = false;
                        j14 = 0;
                        bVar2 = bVar;
                    }
                    bVar2 = bVar;
                    treeMap2 = treeMap2;
                    c2 = 0;
                    i2 = 1;
                }
                c2 = 0;
            }
        }
        if (j8 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new HlsMediaPlaylist(i3, str, arrayList2, j6, j8, z5, i4, j9, i5, j7, z4, z6, z2, drmInitData3, arrayList);
    }

    public static boolean n(String str, Pattern pattern, boolean z2) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1).equals("YES");
        }
        return z2;
    }

    public static int o(String str, Pattern pattern, int i2) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return i2;
    }

    public static String p(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
        }
        if (!map.isEmpty() && str2 != null) {
            return u(str2, map);
        }
        return str2;
    }

    public static String q(String str, Pattern pattern, Map map) {
        return p(str, pattern, null, map);
    }

    public static int r(String str, Map map) {
        String q2 = q(str, D, map);
        int i2 = 0;
        if (TextUtils.isEmpty(q2)) {
            return 0;
        }
        String[] J0 = ni8.J0(q2, RequestTimeModel.DELIMITER);
        if (ni8.t(J0, "public.accessibility.describes-video")) {
            i2 = 512;
        }
        if (ni8.t(J0, "public.accessibility.transcribes-spoken-dialog")) {
            i2 |= 4096;
        }
        if (ni8.t(J0, "public.accessibility.describes-music-and-sound")) {
            i2 |= 1024;
        }
        if (ni8.t(J0, "public.easy-to-read")) {
            return i2 | FragmentTransaction.TRANSIT_EXIT_MASK;
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public static int s(String str) {
        boolean n2 = n(str, G, false);
        ?? r0 = n2;
        if (n(str, H, false)) {
            r0 = (n2 ? 1 : 0) | true;
        }
        if (n(str, F, false)) {
            return r0 | 4;
        }
        return r0;
    }

    public static String t(String str, Pattern pattern, Map map) {
        String q2 = q(str, pattern, map);
        if (q2 != null) {
            return q2;
        }
        throw new ParserException("Couldn't match " + pattern.pattern() + " in " + str);
    }

    public static String u(String str, Map map) {
        Matcher matcher = K.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            if (map.containsKey(group)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(group)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static int v(BufferedReader bufferedReader, boolean z2, int i2) {
        while (i2 != -1 && Character.isWhitespace(i2) && (z2 || !ni8.m0(i2))) {
            i2 = bufferedReader.read();
        }
        return i2;
    }

    @Override // com.google.android.exoplayer2.upstream.h.a
    /* renamed from: f */
    public j43 parse(Uri uri, InputStream inputStream) {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            if (a(bufferedReader)) {
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        trim = readLine.trim();
                        if (!trim.isEmpty()) {
                            if (trim.startsWith("#EXT-X-STREAM-INF")) {
                                arrayDeque.add(trim);
                                return l(new a(arrayDeque, bufferedReader), uri.toString());
                            } else if (trim.startsWith("#EXT-X-TARGETDURATION") || trim.startsWith("#EXT-X-MEDIA-SEQUENCE") || trim.startsWith("#EXTINF") || trim.startsWith("#EXT-X-KEY") || trim.startsWith("#EXT-X-BYTERANGE") || trim.equals("#EXT-X-DISCONTINUITY") || trim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || trim.equals("#EXT-X-ENDLIST")) {
                                break;
                            } else {
                                arrayDeque.add(trim);
                            }
                        }
                    } else {
                        ni8.o(bufferedReader);
                        throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                    }
                }
                arrayDeque.add(trim);
                return m(this.a, new a(arrayDeque, bufferedReader), uri.toString());
            }
            throw new UnrecognizedInputFormatException("Input does not start with the #EXTM3U header.", uri);
        } finally {
            ni8.o(bufferedReader);
        }
    }

    public c(b bVar) {
        this.a = bVar;
    }
}
