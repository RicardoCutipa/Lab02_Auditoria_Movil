package com.snaptube.search.api.ins.model;

import androidx.annotation.Keep;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/snaptube/search/api/ins/model/InsUserWrap;", "", "position", "", "user", "Lcom/snaptube/search/api/ins/model/InsUser;", "(ILcom/snaptube/search/api/ins/model/InsUser;)V", "getPosition", "()I", "getUser", "()Lcom/snaptube/search/api/ins/model/InsUser;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class InsUserWrap {
    private final int position;
    @NotNull
    private final InsUser user;

    public InsUserWrap(int i, @NotNull InsUser insUser) {
        cr3.f(insUser, "user");
        this.position = i;
        this.user = insUser;
    }

    public static /* synthetic */ InsUserWrap copy$default(InsUserWrap insUserWrap, int i, InsUser insUser, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = insUserWrap.position;
        }
        if ((i2 & 2) != 0) {
            insUser = insUserWrap.user;
        }
        return insUserWrap.copy(i, insUser);
    }

    public final int component1() {
        return this.position;
    }

    @NotNull
    public final InsUser component2() {
        return this.user;
    }

    @NotNull
    public final InsUserWrap copy(int i, @NotNull InsUser insUser) {
        cr3.f(insUser, "user");
        return new InsUserWrap(i, insUser);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InsUserWrap) {
            InsUserWrap insUserWrap = (InsUserWrap) obj;
            return this.position == insUserWrap.position && cr3.a(this.user, insUserWrap.user);
        }
        return false;
    }

    public final int getPosition() {
        return this.position;
    }

    @NotNull
    public final InsUser getUser() {
        return this.user;
    }

    public int hashCode() {
        return (this.position * 31) + this.user.hashCode();
    }

    @NotNull
    public String toString() {
        int i = this.position;
        InsUser insUser = this.user;
        return "InsUserWrap(position=" + i + ", user=" + insUser + ")";
    }
}
