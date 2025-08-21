package net.pubnative.mediation.config.model;

import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lnet/pubnative/mediation/config/model/ClientBiddingStrategyConfigInfo;", "", "type", "Lnet/pubnative/mediation/config/model/ClientBiddingStrategyType;", "percentage", "", "minCoefficient", "", "maxCoefficient", "(Lnet/pubnative/mediation/config/model/ClientBiddingStrategyType;IFF)V", "getMaxCoefficient", "()F", "getMinCoefficient", "getPercentage", "()I", "getType", "()Lnet/pubnative/mediation/config/model/ClientBiddingStrategyType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ClientBiddingStrategyConfigInfo {
    private final float maxCoefficient;
    private final float minCoefficient;
    private final int percentage;
    @NotNull
    private final ClientBiddingStrategyType type;

    public ClientBiddingStrategyConfigInfo(@NotNull ClientBiddingStrategyType clientBiddingStrategyType, int i, float f, float f2) {
        cr3.f(clientBiddingStrategyType, "type");
        this.type = clientBiddingStrategyType;
        this.percentage = i;
        this.minCoefficient = f;
        this.maxCoefficient = f2;
    }

    public static /* synthetic */ ClientBiddingStrategyConfigInfo copy$default(ClientBiddingStrategyConfigInfo clientBiddingStrategyConfigInfo, ClientBiddingStrategyType clientBiddingStrategyType, int i, float f, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            clientBiddingStrategyType = clientBiddingStrategyConfigInfo.type;
        }
        if ((i2 & 2) != 0) {
            i = clientBiddingStrategyConfigInfo.percentage;
        }
        if ((i2 & 4) != 0) {
            f = clientBiddingStrategyConfigInfo.minCoefficient;
        }
        if ((i2 & 8) != 0) {
            f2 = clientBiddingStrategyConfigInfo.maxCoefficient;
        }
        return clientBiddingStrategyConfigInfo.copy(clientBiddingStrategyType, i, f, f2);
    }

    @NotNull
    public final ClientBiddingStrategyType component1() {
        return this.type;
    }

    public final int component2() {
        return this.percentage;
    }

    public final float component3() {
        return this.minCoefficient;
    }

    public final float component4() {
        return this.maxCoefficient;
    }

    @NotNull
    public final ClientBiddingStrategyConfigInfo copy(@NotNull ClientBiddingStrategyType clientBiddingStrategyType, int i, float f, float f2) {
        cr3.f(clientBiddingStrategyType, "type");
        return new ClientBiddingStrategyConfigInfo(clientBiddingStrategyType, i, f, f2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClientBiddingStrategyConfigInfo) {
            ClientBiddingStrategyConfigInfo clientBiddingStrategyConfigInfo = (ClientBiddingStrategyConfigInfo) obj;
            return this.type == clientBiddingStrategyConfigInfo.type && this.percentage == clientBiddingStrategyConfigInfo.percentage && Float.compare(this.minCoefficient, clientBiddingStrategyConfigInfo.minCoefficient) == 0 && Float.compare(this.maxCoefficient, clientBiddingStrategyConfigInfo.maxCoefficient) == 0;
        }
        return false;
    }

    public final float getMaxCoefficient() {
        return this.maxCoefficient;
    }

    public final float getMinCoefficient() {
        return this.minCoefficient;
    }

    public final int getPercentage() {
        return this.percentage;
    }

    @NotNull
    public final ClientBiddingStrategyType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((this.type.hashCode() * 31) + this.percentage) * 31) + Float.floatToIntBits(this.minCoefficient)) * 31) + Float.floatToIntBits(this.maxCoefficient);
    }

    @NotNull
    public String toString() {
        ClientBiddingStrategyType clientBiddingStrategyType = this.type;
        int i = this.percentage;
        float f = this.minCoefficient;
        float f2 = this.maxCoefficient;
        return "ClientBiddingStrategyConfigInfo(type=" + clientBiddingStrategyType + ", percentage=" + i + ", minCoefficient=" + f + ", maxCoefficient=" + f2 + ")";
    }
}
