package o;

import com.snaptube.account.entity.LoginUserInfo;
import o.ih3;
/* loaded from: classes3.dex */
public final class ix0 implements ih3.b {
    public final LoginUserInfo a;
    public final ih3.a b;

    public ix0(LoginUserInfo loginUserInfo) {
        cr3.f(loginUserInfo, "user");
        this.a = loginUserInfo;
        this.b = new gx0(loginUserInfo.getAccessToken());
    }

    @Override // o.ih3.b
    public ih3.a a() {
        return this.b;
    }

    @Override // o.ih3.b
    public int b() {
        return this.a.getPlatformId();
    }

    @Override // o.ih3.b
    public String c() {
        String avatar = this.a.getAvatar();
        if (avatar == null) {
            return "";
        }
        return avatar;
    }

    @Override // o.ih3.b
    public String d() {
        String email = this.a.getEmail();
        if (email == null) {
            return "";
        }
        return email;
    }

    @Override // o.ih3.b
    public String getName() {
        String name = this.a.getName();
        if (name == null) {
            return "";
        }
        return name;
    }

    @Override // o.ih3.b
    public String getUserId() {
        return this.a.getId();
    }

    public String toString() {
        return this.a.toString();
    }
}
