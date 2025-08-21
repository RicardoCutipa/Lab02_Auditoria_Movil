package com.snaptube.premium.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import o.vv7;
/* loaded from: classes4.dex */
public final class AdjustSpeedLimit {
    public Dialog a;
    public SpeedLimit b;
    public Activity c;

    /* loaded from: classes4.dex */
    public enum SpeedLimit {
        SPEED_128K("128K bps", PlaybackStateCompat.ACTION_PREPARE_FROM_URI),
        SPEED_512K("512K bps", PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED),
        SPEED_1M("1M bps", PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED),
        SPEED_2M("2M bps", 2097152),
        SPEED_5M("5M bps", 5242880),
        SPEED_10M("10M bps", 10485760),
        SPEED_20M("20M bps", 20971520),
        SPEED_50M("50M bps", 52428800),
        SPEED_100M("100M bps", 104857600),
        SPEED_UNLIMITED("UNLIMITED", -1);
        
        private static LongSparseArray<SpeedLimit> sSpeedLimits = new LongSparseArray<>();
        private final long mBitsPerSecond;
        private final String mDisplay;

        static {
            SpeedLimit[] values;
            for (SpeedLimit speedLimit : values()) {
                sSpeedLimits.put(speedLimit.getBitsPerSecond(), speedLimit);
            }
        }

        SpeedLimit(String str, long j) {
            this.mDisplay = str;
            this.mBitsPerSecond = j;
        }

        @Nullable
        public static SpeedLimit fromBps(long j) {
            return sSpeedLimits.get(j);
        }

        public long getBitsPerSecond() {
            return this.mBitsPerSecond;
        }

        public String toString(Context context) {
            if (this == SPEED_UNLIMITED) {
                return context.getResources().getString(R.string.unlimited);
            }
            return this.mDisplay;
        }
    }

    /* loaded from: classes4.dex */
    public class a implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ TextView a;
        public final /* synthetic */ Activity b;

        public a(TextView textView, Activity activity) {
            this.a = textView;
            this.b = activity;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            AdjustSpeedLimit.this.b = SpeedLimit.values()[i];
            this.a.setText(AdjustSpeedLimit.this.b.toString(this.b));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AdjustSpeedLimit.this.b != null) {
                Config.v5(AdjustSpeedLimit.this.b.getBitsPerSecond());
            }
            AdjustSpeedLimit.this.a.dismiss();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AdjustSpeedLimit.this.a.dismiss();
        }
    }

    public AdjustSpeedLimit(Activity activity) {
        this.c = activity;
        Dialog dialog = new Dialog(activity, R.style.no_frame_dialog);
        this.a = dialog;
        dialog.setContentView(R.layout.dialog_adjust_speed_limit_layout);
        TextView textView = (TextView) this.a.findViewById(R.id.speed_limit_text);
        SeekBar seekBar = (SeekBar) this.a.findViewById(R.id.seekbar);
        SpeedLimit d = d();
        int length = SpeedLimit.values().length - 1;
        int i = 0;
        while (true) {
            if (i <= length) {
                if (d.getBitsPerSecond() == SpeedLimit.values()[i].getBitsPerSecond()) {
                    break;
                }
                i++;
            } else {
                i = length;
                break;
            }
        }
        textView.setText(d.toString(activity));
        seekBar.setProgress(i);
        seekBar.setMax(length);
        seekBar.setOnSeekBarChangeListener(new a(textView, activity));
        this.a.findViewById(R.id.select).setOnClickListener(new b());
        this.a.findViewById(R.id.cancel).setOnClickListener(new c());
    }

    public static SpeedLimit d() {
        SpeedLimit fromBps = SpeedLimit.fromBps(Config.L());
        if (fromBps == null) {
            return SpeedLimit.SPEED_UNLIMITED;
        }
        return fromBps;
    }

    public static String e(Context context) {
        return d().toString(context);
    }

    public void f() {
        if (vv7.U(this.c)) {
            this.a.show();
        }
    }
}
