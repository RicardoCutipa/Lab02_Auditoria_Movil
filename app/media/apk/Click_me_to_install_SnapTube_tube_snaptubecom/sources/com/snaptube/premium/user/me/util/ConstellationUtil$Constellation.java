package com.snaptube.premium.user.me.util;

import android.content.Context;
import com.snaptube.premium.R;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006$"}, d2 = {"com/snaptube/premium/user/me/util/ConstellationUtil$Constellation", "", "Lcom/snaptube/premium/user/me/util/ConstellationUtil$Constellation;", "", "id", "strResId", "startMonth", "startDay", "endMonth", "endDay", "<init>", "(Ljava/lang/String;IIIIIII)V", "Landroid/content/Context;", "context", "", "toString", "(Landroid/content/Context;)Ljava/lang/String;", "I", "getId", "()I", "getStartMonth", "getStartDay", "getEndMonth", "getEndDay", "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo", "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public enum ConstellationUtil$Constellation {
    Aries(0, R.string.aries, 3, 21, 4, 19),
    Taurus(1, R.string.taurus, 4, 20, 5, 20),
    Gemini(2, R.string.gemini, 5, 21, 6, 21),
    Cancer(3, R.string.cancer, 6, 22, 7, 22),
    Leo(4, R.string.leo, 7, 23, 8, 22),
    Virgo(5, R.string.virgo, 8, 23, 9, 22),
    Libra(6, R.string.libra, 9, 23, 10, 23),
    Scorpio(7, R.string.scorpio, 10, 24, 11, 22),
    Sagittarius(8, R.string.sagittarius, 11, 23, 12, 21),
    Capricorn(9, R.string.capricorn, 12, 22, 1, 19),
    Aquarius(10, R.string.aquarius, 1, 20, 2, 18),
    Pisces(11, R.string.pisces, 2, 19, 3, 20);
    
    private final int endDay;
    private final int endMonth;
    private final int id;
    private final int startDay;
    private final int startMonth;
    private final int strResId;

    ConstellationUtil$Constellation(int i, int i2, int i3, int i4, int i5, int i6) {
        this.id = i;
        this.strResId = i2;
        this.startMonth = i3;
        this.startDay = i4;
        this.endMonth = i5;
        this.endDay = i6;
    }

    public final int getEndDay() {
        return this.endDay;
    }

    public final int getEndMonth() {
        return this.endMonth;
    }

    public final int getId() {
        return this.id;
    }

    public final int getStartDay() {
        return this.startDay;
    }

    public final int getStartMonth() {
        return this.startMonth;
    }

    @NotNull
    public final String toString(@NotNull Context context) {
        cr3.f(context, "context");
        String string = context.getResources().getString(this.strResId);
        cr3.e(string, "context.resources.getString(strResId)");
        return string;
    }
}
