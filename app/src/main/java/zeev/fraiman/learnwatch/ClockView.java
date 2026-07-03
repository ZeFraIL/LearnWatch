package zeev.fraiman.learnwatch;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.Nullable;

public class ClockView extends View {

    private Paint circlePaint;
    private Paint handsPaint;
    private Paint outerNumberPaint;
    private Paint innerNumberPaint;
    private int hour = 0;
    private int minute = 0;
    private boolean isDraggingHour = false;
    private boolean isDraggingMinute = false;
    private boolean touchEnabled = true;
    private final Rect textBounds = new Rect();

    public ClockView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        circlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        circlePaint.setColor(Color.BLACK);
        circlePaint.setStyle(Paint.Style.STROKE);
        circlePaint.setStrokeWidth(8f);

        handsPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        handsPaint.setColor(Color.BLACK);
        handsPaint.setStrokeWidth(8f);

        outerNumberPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        outerNumberPaint.setColor(Color.BLACK);
        outerNumberPaint.setTextSize(40f);

        innerNumberPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        innerNumberPaint.setColor(Color.DKGRAY);
        innerNumberPaint.setTextSize(32f);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        int radius = Math.min(centerX, centerY) - 40;

        // Draw clock face
        canvas.drawCircle(centerX, centerY, radius, circlePaint);

        // Draw ticks
        for (int i = 0; i < 60; i++) {
            double angle = Math.PI / 30 * i;
            float startX = (float) (centerX + Math.cos(angle) * radius);
            float startY = (float) (centerY + Math.sin(angle) * radius);
            float endX, endY;
            if (i % 5 == 0) {
                endX = (float) (centerX + Math.cos(angle) * (radius - 30));
                endY = (float) (centerY + Math.sin(angle) * (radius - 30));
            } else {
                endX = (float) (centerX + Math.cos(angle) * (radius - 20));
                endY = (float) (centerY + Math.sin(angle) * (radius - 20));
            }
            canvas.drawLine(startX, startY, endX, endY, handsPaint);
        }

        // Draw outer numbers (1-12)
        for (int i = 1; i <= 12; i++) {
            String number = String.valueOf(i);
            outerNumberPaint.getTextBounds(number, 0, number.length(), textBounds);
            double angle = Math.PI / 6 * (i - 3);
            int x = (int) (centerX + Math.cos(angle) * (radius - 60) - textBounds.width() / 2);
            int y = (int) (centerY + Math.sin(angle) * (radius - 60) + textBounds.height() / 2);
            canvas.drawText(number, x, y, outerNumberPaint);
        }

        // Draw inner numbers (13-24)
        for (int i = 1; i <= 12; i++) {
            String number = (i + 12 == 24) ? "00" : String.valueOf(i + 12);
            innerNumberPaint.getTextBounds(number, 0, number.length(), textBounds);
            double angle = Math.PI / 6 * (i - 3);
            int x = (int) (centerX + Math.cos(angle) * (radius - 110) - textBounds.width() / 2);
            int y = (int) (centerY + Math.sin(angle) * (radius - 110) + textBounds.height() / 2);
            canvas.drawText(number, x, y, innerNumberPaint);
        }

        // Draw hour hand
        drawHand(canvas, centerX, centerY, radius * 0.5, hour * 30 + minute / 2.0);

        // Draw minute hand
        drawHand(canvas, centerX, centerY, radius * 0.8, minute * 6);
    }

    private void drawHand(Canvas canvas, int cx, int cy, double length, double angle) {
        double angleRad = Math.toRadians(angle - 90);
        canvas.drawLine(cx, cy, (float) (cx + length * Math.cos(angleRad)), (float) (cy + length * Math.sin(angleRad)), handsPaint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (!touchEnabled) {
            return false;
        }
        float x = event.getX();
        float y = event.getY();
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                isDraggingHour = isNearHourHand(x, y);
                isDraggingMinute = !isDraggingHour && isNearMinuteHand(x, y);
                return isDraggingHour || isDraggingMinute;
            case MotionEvent.ACTION_MOVE:
                if (isDraggingHour || isDraggingMinute) {
                    double angle = Math.toDegrees(Math.atan2(y - centerY, x - centerX)) + 90;
                    if (angle < 0) {
                        angle += 360;
                    }
                    if (isDraggingHour) {
                        hour = (int) (angle / 30);
                        if (hour == 0) hour = 12;
                    }
                    if (isDraggingMinute) {
                        minute = (int) (angle / 6);
                    }
                    invalidate();
                    return true;
                }
                break;
            case MotionEvent.ACTION_UP:
                isDraggingHour = false;
                isDraggingMinute = false;
                break;
        }
        return true;
    }

    private boolean isNearHourHand(float x, float y) {
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        int radius = Math.min(centerX, centerY) - 40;
        double angle = Math.toRadians(hour * 30 + minute / 2.0 - 90);
        float handX = (float) (centerX + radius * 0.5 * Math.cos(angle));
        float handY = (float) (centerY + radius * 0.5 * Math.sin(angle));
        return (x - handX) * (x - handX) + (y - handY) * (y - handY) < 4000;
    }

    private boolean isNearMinuteHand(float x, float y) {
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        int radius = Math.min(centerX, centerY) - 40;
        double angle = Math.toRadians(minute * 6 - 90);
        float handX = (float) (centerX + radius * 0.8 * Math.cos(angle));
        float handY = (float) (centerY + radius * 0.8 * Math.sin(angle));
        return (x - handX) * (x - handX) + (y - handY) * (y - handY) < 4000;
    }

    public boolean isTimeCorrect(int targetHour, int targetMinute) {
        int adjustedHour = this.hour;
        if (adjustedHour == 12) adjustedHour = 0;
        return adjustedHour == targetHour && this.minute == targetMinute;
    }

    public void setTime(int hour, int minute) {
        this.hour = hour;
        this.minute = minute;
        invalidate();
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    public void setTouchEnabled(boolean touchEnabled) {
        this.touchEnabled = touchEnabled;
    }
}
