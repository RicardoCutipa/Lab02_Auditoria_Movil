package o;

import com.snaptube.premium.lyric.model.LyricsInfo;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public final class ia8 implements fc3 {
    @Override // o.fc3
    public LyricsInfo a(InputStream inputStream) {
        cr3.f(inputStream, "inputStream");
        ArrayList arrayList = new ArrayList();
        LyricsInfo lyricsInfo = new LyricsInfo(arrayList, b());
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charset.forName(di2.z(inputStream))));
        String str = "";
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                str = readLine;
            } else {
                readLine = null;
            }
            if (readLine != null) {
                c(arrayList, str);
            } else {
                inputStream.close();
                return lyricsInfo;
            }
        }
    }

    public String b() {
        return "TXT";
    }

    public final void c(ArrayList arrayList, String str) {
        arrayList.add(new sf4(0L, str));
    }
}
