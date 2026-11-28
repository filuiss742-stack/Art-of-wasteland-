package com.wasteland.mobile;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/**
 * Touch overlay for the original MIDP game.
 *
 * Attach this above the original game's Surface/Canvas and provide a sink that
 * forwards the key events to the active javax.microedition.lcdui.Canvas.
 * MIDP key codes are used so the game's own getGameAction() mapping remains in
 * control. No game simulation or movement is reimplemented here.
 */
public final class TouchFlightControls extends FrameLayout {
    public interface KeySink {
        void keyPressed(int midpKeyCode);
        void keyReleased(int midpKeyCode);
    }

    private final KeySink sink;
    private final ControlSurface controls;
    private final int ascentKeyCode;
    private final int[] directionKeys = {
            -1, // Canvas.KEY_UP
            -2, // Canvas.KEY_DOWN
            -3, // Canvas.KEY_LEFT
            -4  // Canvas.KEY_RIGHT
    };
    private final boolean[] directionDown = new boolean[4];
    private boolean ascentDown;

    /**
     * @param ascentKeyCode MIDP key code assigned to the original game's ascend action.
     *                     Pass the key configured by the original game; do not
     *                     substitute a new flight mechanic.
     */
    public TouchFlightControls(Context context, KeySink sink, int ascentKeyCode) {
        super(context);
        if (sink == null) throw new IllegalArgumentException("sink == null");
        this.sink = sink;
        this.ascentKeyCode = ascentKeyCode;
        setClipChildren(false);
        controls = new ControlSurface(context);
        addView(controls, new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT));
        setClickable(false);
    }

    private void setDirection(int index, boolean pressed) {
        if (directionDown[index] == pressed) return;
        directionDown[index] = pressed;
        if (pressed) sink.keyPressed(directionKeys[index]);
        else sink.keyReleased(directionKeys[index]);
    }

    private void setAscent(boolean pressed) {
        if (ascentDown == pressed) return;
        ascentDown = pressed;
        if (pressed) sink.keyPressed(ascentKeyCode);
        else sink.keyReleased(ascentKeyCode);
    }

    /** Release every virtual key if Android interrupts the gesture or the view detaches. */
    public void releaseAll() {
        for (int i = 0; i < directionDown.length; i++) setDirection(i, false);
        setAscent(false);
        controls.reset();
    }

    @Override protected void onDetachedFromWindow() {
        releaseAll();
        super.onDetachedFromWindow();
    }

    private final class ControlSurface extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final RectF base = new RectF();
        private final RectF knob = new RectF();
        private float baseX, baseY, knobX, knobY, radius;
        private float stickPointer = -1f;
        private float ascentPointer = -1f;
        private boolean stickVisible;

        ControlSurface(Context context) {
            super(context);
            setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        }

        void reset() {
            stickPointer = -1f;
            ascentPointer = -1f;
            stickVisible = false;
            for (int i = 0; i < directionDown.length; i++) setDirection(i, false);
            setAscent(false);
            invalidate();
        }

        @Override protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float density = getResources().getDisplayMetrics().density;
            float r = 66f * density;
            float margin = 28f * density;
            float centerX = margin + r;
            float centerY = getHeight() - margin - r;
            if (stickPointer >= 0f || stickVisible) {
                paint.setColor(0x55333333);
                paint.setStyle(Paint.Style.FILL);
                canvas.drawCircle(centerX, centerY, r, paint);
                paint.setColor(0x99FFFFFF);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(2f * density);
                canvas.drawCircle(centerX, centerY, r, paint);
                paint.setStyle(Paint.Style.FILL);
                float kx = stickPointer >= 0f ? knobX : centerX;
                float ky = stickPointer >= 0f ? knobY : centerY;
                paint.setColor(0xAAE6F0F2);
                canvas.drawCircle(kx, ky, r * .38f, paint);
            }

            float buttonR = 48f * density;
            float bx = getWidth() - margin - buttonR;
            float by = getHeight() - margin - buttonR;
            paint.setColor(ascentPointer >= 0f ? 0xCC65B7D4 : 0x99505050);
            canvas.drawCircle(bx, by, buttonR, paint);
            paint.setColor(Color.WHITE);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTextSize(15f * density);
            canvas.drawText("ВВЕРХ", bx, by + 5f * density, paint);
        }

        @Override public boolean onTouchEvent(MotionEvent event) {
            int action = event.getActionMasked();
            int index = event.getActionIndex();
            int pointerId = event.getPointerId(index);
            float x = event.getX(index), y = event.getY(index);
            float density = getResources().getDisplayMetrics().density;
            float margin = 28f * density;
            float joystickR = 66f * density;
            float buttonR = 48f * density;
            float joystickX = margin + joystickR;
            float joystickY = getHeight() - margin - joystickR;
            float buttonX = getWidth() - margin - buttonR;
            float buttonY = getHeight() - margin - buttonR;

            if (action == MotionEvent.ACTION_DOWN || action == MotionEvent.ACTION_POINTER_DOWN) {
                if (distance(x, y, joystickX, joystickY) <= joystickR * 1.65f && stickPointer < 0f) {
                    stickPointer = pointerId;
                    stickVisible = true;
                    updateStick(x, y, joystickX, joystickY, joystickR);
                    invalidate();
                    return true;
                }
                if (distance(x, y, buttonX, buttonY) <= buttonR * 1.45f && ascentPointer < 0f) {
                    ascentPointer = pointerId;
                    setAscent(true);
                    invalidate();
                    return true;
                }
                return stickPointer >= 0f || ascentPointer >= 0f;
            }

            if (action == MotionEvent.ACTION_MOVE) {
                boolean handled = false;
                for (int i = 0; i < event.getPointerCount(); i++) {
                    int id = event.getPointerId(i);
                    if (id == stickPointer) {
                        updateStick(event.getX(i), event.getY(i), joystickX, joystickY, joystickR);
                        handled = true;
                    }
                    if (id == ascentPointer) handled = true;
                }
                invalidate();
                return handled;
            }

            if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_POINTER_UP
                    || action == MotionEvent.ACTION_CANCEL) {
                if (action == MotionEvent.ACTION_CANCEL) {
                    reset();
                    return true;
                }
                if (pointerId == stickPointer) {
                    stickPointer = -1f;
                    stickVisible = false;
                    for (int i = 0; i < directionDown.length; i++) setDirection(i, false);
                    invalidate();
                    return true;
                }
                if (pointerId == ascentPointer) {
                    ascentPointer = -1f;
                    setAscent(false); // releasing ascent lets the original game descend/land
                    invalidate();
                    return true;
                }
            }
            return stickPointer >= 0f || ascentPointer >= 0f;
        }

        private void updateStick(float x, float y, float cx, float cy, float maxRadius) {
            float dx = x - cx, dy = y - cy;
            float length = (float) Math.hypot(dx, dy);
            if (length > maxRadius) {
                dx *= maxRadius / length;
                dy *= maxRadius / length;
                length = maxRadius;
            }
            knobX = cx + dx;
            knobY = cy + dy;
            float nx = dx / maxRadius;
            float ny = dy / maxRadius;
            float deadZone = .28f;
            setDirection(0, ny < -deadZone);
            setDirection(1, ny > deadZone);
            setDirection(2, nx < -deadZone);
            setDirection(3, nx > deadZone);
        }

        private float distance(float x1, float y1, float x2, float y2) {
            return (float) Math.hypot(x1 - x2, y1 - y2);
        }
    }
}
