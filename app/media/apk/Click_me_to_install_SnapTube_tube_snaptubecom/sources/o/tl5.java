package o;

import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import java.util.Locale;
import net.pubnative.mediation.config.model.ClientBiddingStrategyType;
import net.pubnative.mediation.request.ClientBiddingStrategyManager;
import net.pubnative.mediation.request.model.AdSourceType;
import net.pubnative.mediation.request.model.AuctionResultReceiver;
/* loaded from: classes3.dex */
public final class tl5 implements AuctionResultReceiver {
    public static final a c = new a(null);
    public final float a;
    public final PAGClientBidding b;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public tl5(float f, PAGClientBidding pAGClientBidding) {
        cr3.f(pAGClientBidding, "pangleAuctionResultReceiver");
        this.a = f;
        this.b = pAGClientBidding;
    }

    @Override // net.pubnative.mediation.request.model.AuctionResultReceiver
    public void onAuctionLoss(float f, String str, AdSourceType adSourceType) {
        String str2;
        String str3;
        String upperCase;
        boolean z;
        cr3.f(str, "winner");
        cr3.f(adSourceType, "winnerSourceType");
        Locale locale = Locale.ROOT;
        String upperCase2 = str.toUpperCase(locale);
        cr3.e(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (cr3.a(upperCase2, "VUNGLE")) {
            str2 = "liftoff";
        } else {
            String upperCase3 = str.toUpperCase(locale);
            cr3.e(upperCase3, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (!cr3.a(upperCase3, "SNAPTUBE")) {
                String upperCase4 = str.toUpperCase(locale);
                cr3.e(upperCase4, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                if (!cr3.a(upperCase4, "PANGLE") || adSourceType != AdSourceType.BIDDING) {
                    str2 = str.toLowerCase(locale);
                    cr3.e(str2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                }
            }
            str2 = "direct_63659";
        }
        if (adSourceType == AdSourceType.WATERFALL) {
            String upperCase5 = str.toUpperCase(locale);
            cr3.e(upperCase5, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (!cr3.a(upperCase5, "SNAPTUBE")) {
                str3 = "w_";
                ClientBiddingStrategyManager clientBiddingStrategyManager = ClientBiddingStrategyManager.INSTANCE;
                upperCase = str.toUpperCase(locale);
                cr3.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                if (!cr3.a(upperCase, "PANGLE") && adSourceType == AdSourceType.BIDDING) {
                    z = true;
                } else {
                    z = false;
                }
                float noisyPrice = clientBiddingStrategyManager.getNoisyPrice(z, ClientBiddingStrategyType.LOSS, f, this.a);
                PAGClientBidding pAGClientBidding = this.b;
                Double valueOf = Double.valueOf(noisyPrice);
                pAGClientBidding.loss(valueOf, "102", str3 + str2);
            }
        }
        str3 = "";
        ClientBiddingStrategyManager clientBiddingStrategyManager2 = ClientBiddingStrategyManager.INSTANCE;
        upperCase = str.toUpperCase(locale);
        cr3.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (!cr3.a(upperCase, "PANGLE")) {
        }
        z = false;
        float noisyPrice2 = clientBiddingStrategyManager2.getNoisyPrice(z, ClientBiddingStrategyType.LOSS, f, this.a);
        PAGClientBidding pAGClientBidding2 = this.b;
        Double valueOf2 = Double.valueOf(noisyPrice2);
        pAGClientBidding2.loss(valueOf2, "102", str3 + str2);
    }

    @Override // net.pubnative.mediation.request.model.AuctionResultReceiver
    public void onAuctionWon(Float f, String str, AdSourceType adSourceType) {
        Double d;
        boolean z;
        if (f != null && str != null && adSourceType != null) {
            ClientBiddingStrategyManager clientBiddingStrategyManager = ClientBiddingStrategyManager.INSTANCE;
            String upperCase = str.toUpperCase(Locale.ROOT);
            cr3.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (cr3.a(upperCase, "PANGLE") && adSourceType == AdSourceType.BIDDING) {
                z = true;
            } else {
                z = false;
            }
            f = Float.valueOf(clientBiddingStrategyManager.getNoisyPrice(z, ClientBiddingStrategyType.WIN, this.a, f.floatValue()));
        }
        PAGClientBidding pAGClientBidding = this.b;
        if (f != null) {
            d = Double.valueOf(f.floatValue());
        } else {
            d = null;
        }
        pAGClientBidding.win(d);
    }
}
