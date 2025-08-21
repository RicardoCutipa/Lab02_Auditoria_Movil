package o;

import com.snaptube.premium.lyric.model.LyricsInfo;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public final class fe4 implements fc3 {
    public final Pattern a;
    public final Pattern b;

    public fe4() {
        Pattern compile = Pattern.compile("(\\[\\d+:\\d+.\\d+\\])+");
        cr3.e(compile, "compile(timeRegexp)");
        this.a = compile;
        Pattern compile2 = Pattern.compile("\\[\\d+:\\d+.\\d+\\]");
        cr3.e(compile2, "compile(timeRegex)");
        this.b = compile2;
    }

    @Override // o.fc3
    public LyricsInfo a(InputStream inputStream) {
        cr3.f(inputStream, "inputStream");
        ArrayList arrayList = new ArrayList();
        LyricsInfo lyricsInfo = new LyricsInfo(arrayList, b());
        HashMap hashMap = new HashMap();
        String z = di2.z(inputStream);
        lyricsInfo.h(hashMap);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charset.forName(z)));
        String str = "";
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                str = readLine;
            } else {
                readLine = null;
            }
            if (readLine != null) {
                c(arrayList, hashMap, str);
            } else {
                inputStream.close();
                zu0.v(arrayList);
                return lyricsInfo;
            }
        }
    }

    public String b() {
        return "LRC";
    }

    public final void c(ArrayList arrayList, HashMap hashMap, String str) {
        String str2;
        int i;
        boolean z;
        int i2;
        boolean z2;
        if (wq7.M(str, "[ti:", false, 2, null)) {
            int h0 = StringsKt__StringsKt.h0(str, "]", 0, false, 6, null);
            String c = wf4.a.c();
            String substring = str.substring(4, h0);
            cr3.e(substring, "substring(...)");
            hashMap.put(c, substring);
        } else if (wq7.M(str, "[ar:", false, 2, null)) {
            int h02 = StringsKt__StringsKt.h0(str, "]", 0, false, 6, null);
            String a = wf4.a.a();
            String substring2 = str.substring(4, h02);
            cr3.e(substring2, "substring(...)");
            hashMap.put(a, substring2);
        } else if (wq7.M(str, "[offset:", false, 2, null)) {
            int h03 = StringsKt__StringsKt.h0(str, "]", 0, false, 6, null);
            String b = wf4.a.b();
            String substring3 = str.substring(8, h03);
            cr3.e(substring3, "substring(...)");
            hashMap.put(b, substring3);
        } else if (!wq7.M(str, "[by:", false, 2, null) && !wq7.M(str, "[total:", false, 2, null) && !wq7.M(str, "[al:", false, 2, null)) {
            Matcher matcher = this.a.matcher(str);
            if (matcher.find()) {
                Matcher matcher2 = this.b.matcher(matcher.group());
                while (matcher2.find()) {
                    String group = matcher2.group();
                    cr3.e(group, "timeMatcher.group()");
                    int length = group.length() - 1;
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 <= length) {
                        if (!z3) {
                            i2 = i3;
                        } else {
                            i2 = length;
                        }
                        if (cr3.h(group.charAt(i2), 32) <= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z3) {
                            if (!z2) {
                                z3 = true;
                            } else {
                                i3++;
                            }
                        } else if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    String obj = group.subSequence(i3, length + 1).toString();
                    xf4 xf4Var = xf4.a;
                    String substring4 = obj.substring(StringsKt__StringsKt.b0(obj, '[', 0, false, 6, null) + 1, StringsKt__StringsKt.g0(obj, ']', 0, false, 6, null));
                    cr3.e(substring4, "substring(...)");
                    long a2 = xf4Var.a(substring4);
                    String substring5 = str.substring(matcher.end(), str.length());
                    cr3.e(substring5, "substring(...)");
                    int length2 = substring5.length() - 1;
                    int i4 = 0;
                    boolean z4 = false;
                    while (i4 <= length2) {
                        if (!z4) {
                            i = i4;
                        } else {
                            i = length2;
                        }
                        if (cr3.h(substring5.charAt(i), 32) <= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z4) {
                            if (!z) {
                                z4 = true;
                            } else {
                                i4++;
                            }
                        } else if (!z) {
                            break;
                        } else {
                            length2--;
                        }
                    }
                    arrayList.add(new sf4(a2, substring5.subSequence(i4, length2 + 1).toString()));
                }
            }
        } else {
            String substring6 = str.substring(StringsKt__StringsKt.c0(str, "[", 0, false, 6, null) + 1, StringsKt__StringsKt.h0(str, "]", 0, false, 6, null));
            cr3.e(substring6, "substring(...)");
            String[] strArr = (String[]) StringsKt__StringsKt.C0(substring6, new String[]{":"}, false, 0, 6, null).toArray(new String[0]);
            String str3 = strArr[0];
            if (strArr.length == 1) {
                str2 = "";
            } else {
                str2 = strArr[1];
            }
            hashMap.put(str3, str2);
        }
    }
}
