package com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.ad;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralAdapterUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralMediationAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardItem;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.out.RewardVideoListener;
import java.util.Map;
/* loaded from: classes.dex */
public class MintegralRewardAd extends PAGMRewardAd implements RewardVideoListener {
    protected String adUnitId;
    protected boolean isLoadSuccess = false;
    protected final PAGMAdLoadCallback<PAGMRewardAd> mCallback;
    protected final PAGMRewardAdConfiguration mConfiguration;
    private MBBidRewardVideoHandler mbBidRewardVideoHandler;
    private MBRewardVideoHandler mbRewardVideoHandler;
    protected String placementId;

    public MintegralRewardAd(@NonNull PAGMRewardAdConfiguration pAGMRewardAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMRewardAd> pAGMAdLoadCallback) {
        this.mConfiguration = pAGMRewardAdConfiguration;
        this.mCallback = pAGMAdLoadCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        MBRewardVideoHandler mBRewardVideoHandler = this.mbRewardVideoHandler;
        if (mBRewardVideoHandler != null && this.isLoadSuccess) {
            return mBRewardVideoHandler.getRequestId();
        }
        MBBidRewardVideoHandler mBBidRewardVideoHandler = this.mbBidRewardVideoHandler;
        if (mBBidRewardVideoHandler != null && this.isLoadSuccess) {
            return mBBidRewardVideoHandler.getRequestId();
        }
        return super.getReqId();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public PAGMBaseAd.AdIsReadyStatus isReadyStatus() {
        MBRewardVideoHandler mBRewardVideoHandler = this.mbRewardVideoHandler;
        if (mBRewardVideoHandler != null) {
            if (mBRewardVideoHandler.isReady()) {
                return PAGMBaseAd.AdIsReadyStatus.AD_IS_READY;
            }
            return PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY;
        }
        MBBidRewardVideoHandler mBBidRewardVideoHandler = this.mbBidRewardVideoHandler;
        if (mBBidRewardVideoHandler != null) {
            if (mBBidRewardVideoHandler.isBidReady()) {
                return PAGMBaseAd.AdIsReadyStatus.AD_IS_READY;
            }
            return PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY;
        }
        return PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY;
    }

    public void loadAd() {
        Bundle serverParameters = this.mConfiguration.getServerParameters();
        Context context = this.mConfiguration.getContext();
        this.placementId = serverParameters.getString(MintegralAdapterUtils.KEY_PLACEMENT_ID);
        this.adUnitId = serverParameters.getString("adn_slot_id");
        if (context == null) {
            this.mCallback.onFailure(MintegralAdapterUtils.getAdapterError(106));
            return;
        }
        if (TextUtils.isEmpty(this.placementId)) {
            this.placementId = "";
        }
        if (TextUtils.isEmpty(this.adUnitId)) {
            this.mCallback.onFailure(MintegralAdapterUtils.getAdapterError(103));
            return;
        }
        int i = 2;
        if (TextUtils.isEmpty(this.mConfiguration.getBidResponse())) {
            Map<String, MBRewardVideoHandler> map = MintegralMediationAdapter.S_REWARD_VIDEO_HANDLER_HASH_MAP;
            if (map.containsKey(this.adUnitId)) {
                this.mbRewardVideoHandler = map.get(this.adUnitId);
            } else {
                MBRewardVideoHandler mBRewardVideoHandler = new MBRewardVideoHandler(context, this.placementId, this.adUnitId);
                this.mbRewardVideoHandler = mBRewardVideoHandler;
                map.put(this.adUnitId, mBRewardVideoHandler);
            }
            int muteAudioStatus = MintegralAdapterUtils.getMuteAudioStatus(this.mConfiguration);
            if (muteAudioStatus != -1) {
                MBRewardVideoHandler mBRewardVideoHandler2 = this.mbRewardVideoHandler;
                if (muteAudioStatus == 1) {
                    i = 1;
                }
                mBRewardVideoHandler2.playVideoMute(i);
            }
            this.mbRewardVideoHandler.setRewardVideoListener(this);
            if (this.mbRewardVideoHandler.isReady()) {
                this.mCallback.onSuccess(this);
                return;
            } else {
                this.mbRewardVideoHandler.load();
                return;
            }
        }
        this.mbBidRewardVideoHandler = new MBBidRewardVideoHandler(context, this.placementId, this.adUnitId);
        int muteAudioStatus2 = MintegralAdapterUtils.getMuteAudioStatus(this.mConfiguration);
        if (muteAudioStatus2 != -1) {
            MBBidRewardVideoHandler mBBidRewardVideoHandler = this.mbBidRewardVideoHandler;
            if (muteAudioStatus2 == 1) {
                i = 1;
            }
            mBBidRewardVideoHandler.playVideoMute(i);
        }
        this.mbBidRewardVideoHandler.setRewardVideoListener(this);
        this.mbBidRewardVideoHandler.loadFromBid(this.mConfiguration.getBidResponse());
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.b.g
    public void onAdClose(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        int i = 0;
        PAGMRewardAdCallback pAGMRewardAdCallback = this.pagmRewardAdCallback;
        if (pAGMRewardAdCallback != null) {
            pAGMRewardAdCallback.onAdDismissed();
        }
        if (rewardInfo != null && this.pagmRewardAdCallback != null) {
            String rewardName = rewardInfo.getRewardName();
            try {
                i = Integer.parseInt(rewardInfo.getRewardAmount());
            } catch (Exception e) {
                PAGMLog.e(MintegralAdapterUtils.TAG, "Failed to get reward amount.", e.getMessage());
            }
            this.pagmRewardAdCallback.onUserEarnedReward(new PAGMRewardItem(i, rewardName));
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.b.g
    public void onAdShow(MBridgeIds mBridgeIds) {
        PAGMRewardAdCallback pAGMRewardAdCallback = this.pagmRewardAdCallback;
        if (pAGMRewardAdCallback != null) {
            pAGMRewardAdCallback.onAdShowed();
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.b.g
    public void onEndcardShow(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.b.g
    public void onLoadSuccess(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.b.g
    public void onShowFail(MBridgeIds mBridgeIds, String str) {
        PAGMRewardAdCallback pAGMRewardAdCallback = this.pagmRewardAdCallback;
        if (pAGMRewardAdCallback != null) {
            pAGMRewardAdCallback.onAdShowFailed(MintegralAdapterUtils.getAdnError(str));
        }
        Log.d(MintegralAdapterUtils.TAG, "Mintegral Reward onAdShowFailed and the reason is: " + str);
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.b.g
    public void onVideoAdClicked(MBridgeIds mBridgeIds) {
        PAGMRewardAdCallback pAGMRewardAdCallback = this.pagmRewardAdCallback;
        if (pAGMRewardAdCallback != null) {
            pAGMRewardAdCallback.onAdClicked();
        }
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.b.g
    public void onVideoComplete(MBridgeIds mBridgeIds) {
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.b.g
    public void onVideoLoadFail(MBridgeIds mBridgeIds, String str) {
        this.mCallback.onFailure(MintegralAdapterUtils.getAdnError(str));
        PAGMLog.e(MintegralAdapterUtils.TAG, "Mintegral Reward onVideoLoadFail and the reason is: " + str);
    }

    @Override // com.mbridge.msdk.out.RewardVideoListener, com.mbridge.msdk.video.bt.module.b.g
    public void onVideoLoadSuccess(MBridgeIds mBridgeIds) {
        this.isLoadSuccess = true;
        this.mCallback.onSuccess(this);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd
    public void showAd(Activity activity) {
        MBRewardVideoHandler mBRewardVideoHandler = this.mbRewardVideoHandler;
        if (mBRewardVideoHandler != null) {
            mBRewardVideoHandler.show();
        }
        MBBidRewardVideoHandler mBBidRewardVideoHandler = this.mbBidRewardVideoHandler;
        if (mBBidRewardVideoHandler != null) {
            mBBidRewardVideoHandler.showFromBid();
        }
    }
}
