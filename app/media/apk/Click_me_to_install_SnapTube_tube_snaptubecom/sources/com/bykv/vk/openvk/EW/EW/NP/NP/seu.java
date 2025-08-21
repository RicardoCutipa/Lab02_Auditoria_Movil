package com.bykv.vk.openvk.EW.EW.NP.NP;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.f;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.c02;
/* loaded from: classes.dex */
public class seu {
    public final c a;
    public final List b;
    public final a c;

    /* loaded from: classes.dex */
    public static final class Zd extends Exception {
        public Zd(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public static final class a {
        public final int a;
        public final String b;
        public final String c;
        public final int d;
        public final int e;
        public final String f;
        public final List g;

        public a(int i, String str, String str2, int i2, int i3, String str3, List list) {
            this.a = i;
            this.b = str;
            this.c = str2;
            this.d = i2;
            this.e = i3;
            this.f = str3;
            this.g = list;
        }

        public static a a(c cVar, List list) {
            String str;
            int i;
            int i2;
            int indexOf = cVar.b.indexOf("?");
            if (indexOf != -1) {
                ArrayList arrayList = new ArrayList();
                String str2 = null;
                String str3 = null;
                String str4 = null;
                int i3 = 0;
                for (String str5 : cVar.b.substring(indexOf + 1).split("&")) {
                    String[] split = str5.split("=");
                    if (split.length == 2) {
                        if ("rk".equals(split[0])) {
                            str3 = Uri.decode(split[1]);
                        } else if (CampaignEx.JSON_KEY_AD_K.equals(split[0])) {
                            str4 = Uri.decode(split[1]);
                        } else if (split[0].startsWith("u")) {
                            arrayList.add(Uri.decode(split[1]));
                        } else if (f.c.equals(split[0]) && c02.s(split[1]) == 1) {
                            i3 = 1;
                        }
                    }
                }
                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        i2 = 0;
                        int i4 = 0;
                        while (it2.hasNext()) {
                            b bVar = (b) it2.next();
                            if (bVar != null && Command.HTTP_HEADER_RANGE.equalsIgnoreCase(bVar.a)) {
                                int indexOf2 = bVar.b.indexOf("=");
                                if (indexOf2 != -1) {
                                    if ("bytes".equalsIgnoreCase(bVar.b.substring(0, indexOf2).trim())) {
                                        String substring = bVar.b.substring(indexOf2 + 1);
                                        if (!substring.contains(RequestTimeModel.DELIMITER)) {
                                            int indexOf3 = substring.indexOf("-");
                                            if (indexOf3 != -1) {
                                                String trim = substring.substring(0, indexOf3).trim();
                                                String trim2 = substring.substring(indexOf3 + 1).trim();
                                                try {
                                                    if (trim.length() > 0) {
                                                        i2 = Integer.parseInt(trim);
                                                    }
                                                    if (trim2.length() > 0 && i2 > (i4 = Integer.parseInt(trim2))) {
                                                        throw new Zd("Range format error, Range: " + bVar.b);
                                                    }
                                                    str2 = bVar.b;
                                                } catch (NumberFormatException unused) {
                                                    throw new Zd("Range format error, Range: " + bVar.b);
                                                }
                                            } else {
                                                throw new Zd("Range format error, Range: " + bVar.b);
                                            }
                                        } else {
                                            throw new Zd("Range format error, Range: " + bVar.b);
                                        }
                                    } else {
                                        throw new Zd("Range format error, Range: " + bVar.b);
                                    }
                                } else {
                                    throw new Zd("Range format error, Range: " + bVar.b);
                                }
                            }
                        }
                        i = i4;
                        str = str2;
                    } else {
                        str = null;
                        i = 0;
                        i2 = 0;
                    }
                    if (!arrayList.isEmpty()) {
                        return new a(i3, str3, str4, i2, i, str, arrayList);
                    }
                    throw new Zd("no url found: path: " + cVar.b);
                }
                throw new Zd("rawKey or key is empty, path: " + cVar.b);
            }
            throw new Zd("path format error, path: " + cVar.b);
        }

        public String toString() {
            return "Extra{flag=" + this.a + ", rawKey='" + this.b + "', key='" + this.c + "', from=" + this.d + ", to=" + this.e + ", urls=" + this.g + '}';
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final String a;
        public final String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public static b a(String str) {
            int indexOf = str.indexOf(":");
            if (indexOf != -1) {
                String trim = str.substring(0, indexOf).trim();
                String trim2 = str.substring(indexOf + 1).trim();
                if (trim.length() != 0 && trim2.length() != 0) {
                    return new b(trim, trim2);
                }
                throw new Zd("request header format error, header: ".concat(str));
            }
            throw new Zd("request header format error, header: ".concat(str));
        }

        public String toString() {
            return "Header{name='" + this.a + "', value='" + this.b + "'}";
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        public final String a;
        public final String b;
        public final String c;

        public c(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        public static c a(String str) {
            int indexOf = str.indexOf(32);
            if (indexOf != -1) {
                int lastIndexOf = str.lastIndexOf(32);
                if (lastIndexOf > indexOf) {
                    String trim = str.substring(0, indexOf).trim();
                    String trim2 = str.substring(indexOf + 1, lastIndexOf).trim();
                    String trim3 = str.substring(lastIndexOf + 1).trim();
                    if (trim.length() != 0 && trim2.length() != 0 && trim3.length() != 0) {
                        return new c(trim, trim2, trim3);
                    }
                    throw new Zd("request line format error, line: ".concat(str));
                }
                throw new Zd("request line format error, line: ".concat(str));
            }
            throw new Zd("request line format error, line: ".concat(str));
        }

        public String toString() {
            return "RequestLine{method='" + this.a + "', path='" + this.b + "', version='" + this.c + "'}";
        }
    }

    public seu(c cVar, List list, a aVar) {
        this.a = cVar;
        this.b = list;
        this.c = aVar;
    }

    public static seu a(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, c02.b));
        ArrayList arrayList = new ArrayList();
        c cVar = null;
        while (true) {
            String readLine = bufferedReader.readLine();
            if (TextUtils.isEmpty(readLine)) {
                break;
            }
            String trim = readLine.trim();
            if (cVar == null) {
                cVar = c.a(trim);
            } else {
                arrayList.add(b.a(trim));
            }
        }
        if (cVar != null) {
            return new seu(cVar, arrayList, a.a(cVar, arrayList));
        }
        throw new Zd("request line is null");
    }

    public static String b(String str, String str2, List list) {
        StringBuilder sb = new StringBuilder(512);
        String str3 = null;
        do {
            if (str3 != null) {
                if (list.size() == 1) {
                    return null;
                }
                list.remove(list.size() - 1);
            }
            str3 = c(sb, str, str2, list);
        } while (str3.length() > 3072);
        return str3;
    }

    public static String c(StringBuilder sb, String str, String str2, List list) {
        sb.delete(0, sb.length());
        sb.append("rk=");
        sb.append(Uri.encode(str));
        sb.append("&k=");
        sb.append(Uri.encode(str2));
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append("&u");
            sb.append(i);
            sb.append("=");
            sb.append(Uri.encode((String) list.get(i)));
        }
        return sb.toString();
    }

    public String toString() {
        return "Request{requestLine=" + this.a + ", headers=" + this.b + ", extra=" + this.c + '}';
    }
}
