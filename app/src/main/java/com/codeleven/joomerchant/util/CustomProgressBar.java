package com.codeleven.joomerchant.util;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;

public class CustomProgressBar extends View {
    private Paint paint;
    private ValueAnimator animator;
    private float animatedX = 0;
    private int viewWidth;

    private int[] colors = {
            Color.rgb(35, 134, 98),   // #238662
            Color.rgb(36, 168, 175),  // #24A8AF
            Color.rgb(85, 175, 231)   // #55AFE7
    };

    public CustomProgressBar(Context context) {
        super(context);
        init();
    }

    public CustomProgressBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        paint = new Paint();
        paint.setColor(colors[0]);
        paint.setStyle(Paint.Style.FILL);

        animator = ValueAnimator.ofFloat(0, 1);
        animator.setDuration(1500);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setInterpolator(new LinearInterpolator());

        animator.addUpdateListener(animation -> {
            animatedX = (float) animation.getAnimatedValue();
            invalidate();
        });

        animator.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        viewWidth = getWidth();

        float barWidth = viewWidth * 0.6f; // 30% width of view
        float xPosition = animatedX * (viewWidth + barWidth) - barWidth;

        // Animate color based on position
        int colorIndex = (int) ((animatedX * colors.length) % colors.length);
        paint.setColor(colors[colorIndex]);

        canvas.drawRoundRect(xPosition, 0, xPosition + barWidth, getHeight(), 20, 20, paint);
    }
}
