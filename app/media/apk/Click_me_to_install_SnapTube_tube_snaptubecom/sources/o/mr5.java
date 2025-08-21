package o;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.format.DateUtils;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.EnumSet;
/* loaded from: classes3.dex */
public class mr5 implements gb3 {
    public nr5 b;
    public boolean d;
    public int e;
    public int f;
    public ArrayList a = new ArrayList();
    public int c = Integer.MAX_VALUE;
    public int g = 10;

    /* loaded from: classes3.dex */
    public static class a {
        public static final mr5 a = new mr5();
    }

    public static mr5 d() {
        return a.a;
    }

    @Override // o.gb3
    public PlayerGuideAdPos a() {
        if (!DateUtils.isToday(GlobalConfig.getPlayEndShowTime())) {
            GlobalConfig.setPlayEndShowTime(System.currentTimeMillis());
            GlobalConfig.setPlayEndShowCount(0);
        }
        int playEndShowCount = GlobalConfig.getPlayEndShowCount();
        this.f = playEndShowCount;
        if (playEndShowCount > this.c) {
            return null;
        }
        int size = this.a.size();
        int i = this.e;
        if (i >= size || i < 0) {
            this.e = 0;
        }
        while (true) {
            int i2 = this.e;
            if (i2 >= size) {
                return null;
            }
            nr5 nr5Var = (nr5) this.a.get(i2);
            this.b = nr5Var;
            if (e(nr5Var.b)) {
                this.e++;
            } else {
                if (this.d) {
                    this.e++;
                }
                int i3 = this.f + 1;
                this.f = i3;
                GlobalConfig.setPlayEndShowCount(i3);
                return new PlayerGuideAdPos(this.b.a, EnumSet.of(IPlayerGuide.MediaType.MEDIA_AUDIO, IPlayerGuide.MediaType.MEDIA_VIDEO));
            }
        }
    }

    public int b() {
        return this.g;
    }

    public nr5 c() {
        return this.b;
    }

    public final boolean e(String str) {
        Context appContext = GlobalConfig.getAppContext();
        if (appContext == null) {
            return false;
        }
        try {
            if (appContext.getPackageManager().getPackageInfo(str, 0) == null) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
}
