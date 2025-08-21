package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public class Wd {
    private static volatile Wd lc;
    private Map<String, String> EW;
    private volatile boolean NP = false;
    private Context Zd;

    private Wd(Context context) {
        if (context != null && this.Zd == null) {
            this.Zd = context.getApplicationContext();
            EW();
        }
        this.Zd = context;
    }

    private static String NP(String str) {
        String substring;
        int indexOf = str.indexOf(47);
        int indexOf2 = str.indexOf(59);
        if (indexOf < 0) {
            return null;
        }
        String trim = str.substring(0, indexOf).trim();
        Locale locale = Locale.ENGLISH;
        String lowerCase = trim.toLowerCase(locale);
        if (!lc(lowerCase)) {
            return null;
        }
        int i = indexOf + 1;
        if (indexOf2 < 0) {
            substring = str.substring(i);
        } else {
            substring = str.substring(i, indexOf2);
        }
        String lowerCase2 = substring.trim().toLowerCase(locale);
        if (!lc(lowerCase2)) {
            return null;
        }
        StringBuilder sb = new StringBuilder(lowerCase.length() + lowerCase2.length() + 1);
        sb.append(lowerCase);
        sb.append('/');
        sb.append(lowerCase2);
        return sb.toString();
    }

    private String Zd(String str) {
        String str2;
        String oA = oA(str);
        if (oA.isEmpty()) {
            return null;
        }
        EW();
        Map<String, String> map = this.EW;
        if (map == null || map.isEmpty()) {
            return null;
        }
        do {
            str2 = this.EW.get(oA);
            if (str2 == null) {
                oA = oA(oA);
            }
            if (str2 != null) {
                break;
            }
        } while (!oA.isEmpty());
        return str2;
    }

    private void bTk(String str) {
        String trim = str.trim();
        if (!trim.isEmpty()) {
            if (trim.charAt(0) != '#') {
                String replaceAll = trim.replaceAll("\\s*#.*", "");
                if (replaceAll.indexOf(61) > 0) {
                    Matcher matcher = Pattern.compile("\\btype=(\"\\p{Graph}+?/\\p{Graph}+?\"|\\p{Graph}+/\\p{Graph}+\\b)").matcher(replaceAll);
                    if (matcher.find()) {
                        String substring = matcher.group().substring(5);
                        if (substring.charAt(0) == '\"') {
                            substring = substring.substring(1, substring.length() - 1);
                        }
                        Matcher matcher2 = Pattern.compile("\\bexts=(\"[\\p{Graph}|\\p{Blank}]+?\"|\\p{Graph}+\\b)").matcher(replaceAll);
                        if (matcher2.find()) {
                            String substring2 = matcher2.group().substring(5);
                            if (substring2.charAt(0) == '\"') {
                                substring2 = substring2.substring(1, substring2.length() - 1);
                            }
                            for (String str2 : substring2.split("[\\p{Blank}|\\p{Punct}]+")) {
                                EW(str2, substring);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                String[] split = replaceAll.split("\\s+");
                for (int i = 1; i < split.length; i++) {
                    EW(split[i], split[0]);
                }
            }
        }
    }

    private static boolean lc(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (!EW(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static String oA(String str) {
        int indexOf;
        if (str != null && !str.isEmpty() && (indexOf = str.indexOf(46)) >= 0 && indexOf < str.length() - 1) {
            return str.substring(indexOf + 1);
        }
        return "";
    }

    public static String EW(Context context, String str) {
        if (str != null) {
            try {
                if (str.startsWith("http") && str.contains("?")) {
                    str = str.split("\\?")[0];
                    if (str.endsWith("/")) {
                        str = str.substring(0, str.length() - 1);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return EW(context).EW(str);
    }

    public static Wd EW(Context context) {
        if (lc == null) {
            synchronized (Wd.class) {
                try {
                    if (lc == null) {
                        lc = new Wd(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return lc;
    }

    public final String EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String Zd = Zd(str);
        if (TextUtils.isEmpty(Zd)) {
            return null;
        }
        return NP(Zd);
    }

    private static boolean EW(char c) {
        return c > ' ' && c < 127 && "()<>@,;:/[]?=\\\"".indexOf(c) < 0;
    }

    private void EW() {
        if (this.Zd == null || this.NP) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.NP) {
                    List list = (List) AccessController.doPrivileged(new PrivilegedAction<List<String>>() { // from class: com.bytedance.sdk.component.utils.Wd.1
                        @Override // java.security.PrivilegedAction
                        /* renamed from: EW */
                        public List<String> run() {
                            BufferedReader bufferedReader;
                            InputStream inputStream = null;
                            try {
                                ArrayList arrayList = new ArrayList();
                                InputStream open = Wd.this.Zd.getAssets().open("tt_mime_type.pro");
                                try {
                                    bufferedReader = new BufferedReader(new InputStreamReader(open));
                                    while (true) {
                                        try {
                                            String readLine = bufferedReader.readLine();
                                            if (readLine == null) {
                                                break;
                                            } else if (!TextUtils.isEmpty(readLine)) {
                                                arrayList.add(readLine);
                                            }
                                        } catch (Throwable unused) {
                                            inputStream = open;
                                            try {
                                                List<String> emptyList = Collections.emptyList();
                                                if (bufferedReader != null) {
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Throwable unused2) {
                                                    }
                                                }
                                                return emptyList;
                                            } finally {
                                                if (inputStream != null) {
                                                    try {
                                                        inputStream.close();
                                                    } catch (Throwable unused3) {
                                                    }
                                                }
                                                if (bufferedReader != null) {
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Throwable unused4) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (open != null) {
                                        try {
                                            open.close();
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable unused6) {
                                    }
                                    return arrayList;
                                } catch (Throwable unused7) {
                                    bufferedReader = null;
                                }
                            } catch (Throwable unused8) {
                                bufferedReader = null;
                            }
                        }
                    });
                    this.EW = new HashMap(list.size());
                    String str = "";
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        String str2 = str + ((String) it2.next());
                        if (str2.endsWith("\\")) {
                            str = str2.substring(0, str2.length() - 1);
                        } else {
                            bTk(str2);
                            str = "";
                        }
                    }
                    if (!str.isEmpty()) {
                        bTk(str);
                    }
                    this.NP = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void EW(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || this.EW.containsKey(str)) {
            return;
        }
        this.EW.put(str, str2);
    }
}
