package o;

import android.content.Context;
import com.wandoujia.base.config.GlobalConfig;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
/* loaded from: classes4.dex */
public class pu extends k0 {

    /* loaded from: classes4.dex */
    public static class a {
        public static n7 a = new pu();
    }

    public static n7 e() {
        return a.a;
    }

    @Override // o.k0
    public void c() {
        try {
            f(GlobalConfig.getAppContext());
        } catch (IOException unused) {
        }
    }

    public final void f(Context context) {
        InputStream open = context.getAssets().open("ad_block_host");
        InputStreamReader inputStreamReader = new InputStreamReader(open);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                this.a.add(readLine);
            } else {
                bufferedReader.close();
                inputStreamReader.close();
                open.close();
                return;
            }
        }
    }
}
