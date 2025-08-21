package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.dialog.ChooseSocialMediaDialog;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/* loaded from: classes4.dex */
public class uj4 {
    public static final String a = PhoenixApplication.y().getResources().getString(R.string.follow_snaptube_ins);
    public static final String b = PhoenixApplication.y().getResources().getString(R.string.follow_snaptube_fb);

    /* loaded from: classes4.dex */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(ChooseSocialMediaDialog.b bVar, ChooseSocialMediaDialog.b bVar2) {
            return Long.signum(bVar.d - bVar2.d);
        }
    }

    public static List a(Context context) {
        int i;
        ArrayList arrayList = new ArrayList(3);
        ChooseSocialMediaDialog.b bVar = new ChooseSocialMediaDialog.b("instagram", a, 2, "http://img-app.thejeu.com/image/em-video/37abb9b4957990a298babb67c941ad4c.png", "intent://instagram.com/_u/snaptubeapp#Intent;package=com.instagram.android;scheme=http;end;", "https://www.instagram.com/snaptubeapp/", true);
        ChooseSocialMediaDialog.b bVar2 = new ChooseSocialMediaDialog.b("facebook", b, 1, "http://img-app.thejeu.com/image/em-video/b8b15dd2c9bc796dbe73a864e7c6d88b.png", "intent://page/746438775443012#Intent;package=com.facebook.katana;scheme=fb;end;", "https://m.facebook.com/snaptubeapp", true);
        ChooseSocialMediaDialog.b bVar3 = new ChooseSocialMediaDialog.b("twitter", "Twitter", 3, "http://img-app.thejeu.com/image/em-video/161e646698917f47b7b85f248439b189.png", "", "https://mobile.twitter.com/snaptubeapp", false);
        arrayList.add(bVar);
        arrayList.add(bVar2);
        arrayList.add(bVar3);
        SharedPreferences sharedPreferences = context.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        b(sharedPreferences, bVar);
        b(sharedPreferences, bVar2);
        b(sharedPreferences, bVar3);
        int i2 = bVar.d;
        int i3 = bVar2.d;
        if (i2 == i3 || i2 == (i = bVar3.d) || i3 == i) {
            bVar.d = 1;
            bVar2.d = 2;
            bVar3.d = 3;
        }
        Collections.sort(arrayList, new a());
        return arrayList;
    }

    public static void b(SharedPreferences sharedPreferences, ChooseSocialMediaDialog.b bVar) {
        bVar.a = sharedPreferences.getBoolean("/" + bVar.b + "/enabled", bVar.a);
        bVar.d = sharedPreferences.getInt("/" + bVar.b + "/order", bVar.d);
        bVar.e = sharedPreferences.getString("/" + bVar.b + "/icon", bVar.e);
        bVar.f = sharedPreferences.getString("/" + bVar.b + "/intent", bVar.f);
        String string = sharedPreferences.getString("/" + bVar.b + "/fallback_link", bVar.g);
        if (!TextUtils.isEmpty(string)) {
            bVar.g = string;
        }
    }
}
