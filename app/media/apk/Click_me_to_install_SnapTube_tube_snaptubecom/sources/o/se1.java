package o;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.snaptube.premium.configs.Config;
/* loaded from: classes4.dex */
public class se1 extends f60 {
    public static boolean k = false;

    public se1(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // o.f60
    public boolean T(ViewGroup viewGroup, View view) {
        if (!k) {
            k = true;
            te1.a(this.a);
            return false;
        }
        return false;
    }

    @Override // com.snaptube.premium.dialog.coordinator.IPopElement
    public int c() {
        return 4;
    }

    @Override // o.f60
    public boolean o() {
        return Config.x3();
    }

    @Override // o.f60
    public boolean t() {
        return true;
    }
}
