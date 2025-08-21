package o;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.io.BufferedReader;
import java.io.StringReader;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public class bg4 {
    public static final Pattern a = Pattern.compile("#EXTINF:([\\d.]+)(?:,.*)?");

    /* loaded from: classes4.dex */
    public static class b {
        public int a;
        public String b;
        public String c;
        public float d;
        public String e;
        public String f;
        public String g;
        public double h;

        public b() {
        }
    }

    public static Map a(String str) {
        Matcher matcher = Pattern.compile("[-A-Z0-9]+=((\\\".*?\\\")|(.*?))(?=,|$)").matcher(str);
        HashMap hashMap = new HashMap();
        while (matcher.find()) {
            String[] split = matcher.group().split("=");
            String str2 = split[1];
            if (str2.length() >= 2 && str2.charAt(0) == '\"' && str2.charAt(str2.length() - 1) == '\"') {
                str2 = str2.substring(1, str2.length() - 1);
            }
            hashMap.put(split[0], str2);
        }
        return hashMap;
    }

    public static String b(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        String[] split = str2.split(SnapAdConstants.KEY_X);
        if (split.length >= 2) {
            int intValue = Integer.valueOf(split[0]).intValue();
            int intValue2 = Integer.valueOf(split[1]).intValue();
            if (intValue >= intValue2) {
                intValue = intValue2;
            }
            return intValue + "P";
        }
        return str.toUpperCase();
    }

    public static String c(String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            if (str2.startsWith("http")) {
                return str2;
            }
            if (str2.startsWith("/")) {
                URI create = URI.create(str);
                try {
                    return new URI(create.getScheme(), create.getAuthority(), str2, null, null).toString();
                } catch (URISyntaxException e) {
                    e.printStackTrace();
                    return null;
                }
            }
            String substring = str.substring(0, str.lastIndexOf(47) + 1);
            return substring + str2;
        }
        return str2;
    }

    public static boolean d(String str) {
        if (str != null && str.length() != 0) {
            try {
                String path = URI.create(str).getPath();
                if (path == null) {
                    return false;
                }
                if (!path.endsWith(".m3u8")) {
                    if (!path.endsWith(".m3u")) {
                        return false;
                    }
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public static boolean e(String str) {
        if (str != null && str.contains("#EXTM3U") && !str.contains("#EXT-X-TARGETDURATION")) {
            return true;
        }
        return false;
    }

    public static List f(String str) {
        return g(str, null);
    }

    public static List g(String str, List list) {
        List<b> k = k(str, list);
        ArrayList arrayList = new ArrayList(k.size());
        for (b bVar : k) {
            arrayList.add(l(str, bVar));
        }
        return arrayList;
    }

    public static List h(String str) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (str == null) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new StringReader(str));
            try {
                LinkedList linkedList = new LinkedList();
                while (true) {
                    b bVar = null;
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            if (readLine.startsWith("#")) {
                                if (readLine.startsWith("#EXT-X-STREAM-INF")) {
                                    bVar = new b();
                                    Map a2 = a(readLine);
                                    bVar.a = Integer.parseInt((String) a2.get("BANDWIDTH"));
                                    bVar.b = (String) a2.get("CODECS");
                                    if (a2.containsKey("FRAME-RATE")) {
                                        bVar.d = Float.parseFloat((String) a2.get("FRAME-RATE"));
                                    }
                                    bVar.c = (String) a2.get("RESOLUTION");
                                    bVar.e = (String) a2.get("NAME");
                                } else if (readLine.startsWith("#EXT-X-MEDIA")) {
                                    Map a3 = a(readLine);
                                    if (h08.a((String) a3.get("TYPE"), "AUDIO")) {
                                        b bVar2 = new b();
                                        bVar2.g = (String) a3.get("TYPE");
                                        bVar2.f = (String) a3.get("URI");
                                        linkedList.add(bVar2);
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            } else if (!readLine.trim().isEmpty() && bVar != null) {
                                bVar.f = readLine;
                                linkedList.add(bVar);
                                break;
                            }
                        } else {
                            id3.a(bufferedReader);
                            return linkedList;
                        }
                    }
                }
            } catch (Exception unused) {
                id3.a(bufferedReader);
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                id3.a(bufferedReader2);
                throw th;
            }
        } catch (Exception unused2) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static double i(String str) {
        double d = 0.0d;
        for (b bVar : k(str, null)) {
            d += bVar.h;
        }
        return d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
        if (r2.add(r4) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0073, code lost:
        r3.f = r4;
        r7.add(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List j(java.lang.String r7) {
        /*
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            java.io.StringReader r2 = new java.io.StringReader     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L7f
            java.util.LinkedList r7 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            r7.<init>()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            java.util.HashSet r2 = new java.util.HashSet     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            r2.<init>()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
        L18:
            r3 = r0
        L19:
            java.lang.String r4 = r1.readLine()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            if (r4 == 0) goto L79
            java.lang.String r5 = "#"
            boolean r5 = r4.startsWith(r5)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            if (r5 == 0) goto L60
            java.lang.String r5 = "#EXT-X-BYTERANGE"
            boolean r5 = r4.startsWith(r5)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            if (r5 == 0) goto L38
            o.bg4$b r3 = new o.bg4$b     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            r3.<init>()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            goto L38
        L35:
            r7 = move-exception
            r0 = r1
            goto L81
        L38:
            java.lang.String r5 = "#EXTINF"
            boolean r5 = r4.startsWith(r5)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            if (r5 == 0) goto L19
            java.util.regex.Pattern r5 = o.bg4.a     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            java.util.regex.Matcher r4 = r5.matcher(r4)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            boolean r5 = r4.find()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            if (r5 == 0) goto L19
            r5 = 1
            java.lang.String r4 = r4.group(r5)     // Catch: java.lang.NumberFormatException -> L19 java.lang.Throwable -> L35 java.lang.Exception -> L85
            double r4 = java.lang.Double.parseDouble(r4)     // Catch: java.lang.NumberFormatException -> L19 java.lang.Throwable -> L35 java.lang.Exception -> L85
            if (r3 != 0) goto L5d
            o.bg4$b r6 = new o.bg4$b     // Catch: java.lang.NumberFormatException -> L19 java.lang.Throwable -> L35 java.lang.Exception -> L85
            r6.<init>()     // Catch: java.lang.NumberFormatException -> L19 java.lang.Throwable -> L35 java.lang.Exception -> L85
            r3 = r6
        L5d:
            r3.h = r4     // Catch: java.lang.NumberFormatException -> L19 java.lang.Throwable -> L35 java.lang.Exception -> L85
            goto L19
        L60:
            java.lang.String r5 = r4.trim()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            if (r5 == 0) goto L6b
            goto L19
        L6b:
            if (r3 == 0) goto L19
            boolean r5 = r2.add(r4)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            if (r5 == 0) goto L18
            r3.f = r4     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            r7.add(r3)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L85
            goto L18
        L79:
            o.id3.a(r1)
            return r7
        L7d:
            r7 = move-exception
            goto L81
        L7f:
            r1 = r0
            goto L85
        L81:
            o.id3.a(r0)
            throw r7
        L85:
            o.id3.a(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.bg4.j(java.lang.String):java.util.List");
    }

    public static List k(String str, List list) {
        List j;
        String C = gz8.C(str, list);
        if (e(C)) {
            j = h(C);
        } else {
            j = j(C);
        }
        if (j != null && !j.isEmpty()) {
            return j;
        }
        return new ArrayList();
    }

    public static DownloadInfo l(String str, b bVar) {
        DownloadInfo h = tq1.h(b(CampaignEx.JSON_KEY_ST_TS, bVar.c), CampaignEx.JSON_KEY_ST_TS, c(str, bVar.f), null);
        if (h08.a("AUDIO", bVar.g)) {
            h.setMime("audio/mp3");
            h.setAlias("mp3");
        } else {
            h.setMime(MimeTypes.VIDEO_MP4);
        }
        return h;
    }
}
