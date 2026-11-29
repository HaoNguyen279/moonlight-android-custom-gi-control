package com.limelight.binding.input.genshin;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/**
 * Original vector-drawn RPG HUD icons rendered on Android Canvas for the Game UI mode.
 * Contains zero copyrighted HoYoverse bitmaps or external assets; scales cleanly to any DPI.
 */
public final class GenshinGameIcons {

    private static final Path PATH = new Path();
    private static final RectF TMP_RECT = new RectF();

    private GenshinGameIcons() {
    }

    public static void drawIcon(Canvas canvas, GenshinMapping.Action action,
                                float cx, float cy, float r, Paint fillPaint, Paint strokePaint, Paint textPaint,
                                int iconColor) {
        fillPaint.setStyle(Paint.Style.FILL);
        fillPaint.setColor(iconColor);

        strokePaint.setStyle(Paint.Style.STROKE);
        strokePaint.setColor(iconColor);
        strokePaint.setStrokeCap(Paint.Cap.ROUND);
        strokePaint.setStrokeJoin(Paint.Join.ROUND);
        strokePaint.setStrokeWidth(Math.max(2.2f, r * 0.13f));

        switch (action) {
            case ATTACK:
                drawSword(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case SKILL_E:
                drawElementalSkill(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case BURST_Q:
                drawElementalBurst(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case SPRINT:
                drawDash(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case JUMP:
                drawJump(canvas, cx, cy, r, strokePaint);
                break;
            case INTERACT_F:
                drawInteract(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case AIM_R:
                drawCrosshair(canvas, cx, cy, r, strokePaint);
                break;
            case GADGET_Z:
                drawGadget(canvas, cx, cy, r, strokePaint);
                break;
            case SPECIAL_T:
                drawSpecialHook(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case DROP_X:
                drawDrop(canvas, cx, cy, r, strokePaint);
                break;
            case WALK_CTRL:
                drawWalk(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case MAP_M:
                drawCompassMap(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case ELEMENTAL_SIGHT:
                drawEye(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case BAG_B:
                drawBag(canvas, cx, cy, r, strokePaint);
                break;
            case CHARACTER_C:
                drawCharacterBust(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case PAIMON_ESC:
                drawMenuCrown(canvas, cx, cy, r, strokePaint);
                break;
            case QUEST_J:
                drawQuestScroll(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case QUEST_NAV_V:
                drawNavMarker(canvas, cx, cy, r, fillPaint, strokePaint);
                break;
            case QUICK_WHEEL_TAB:
                drawQuickWheel(canvas, cx, cy, r, strokePaint);
                break;
            case SOFT_KEYBOARD:
                drawKeyboard(canvas, cx, cy, r, strokePaint);
                break;
            case ENTER_BTN:
                drawEnterArrow(canvas, cx, cy, r, strokePaint);
                break;
            case CHAR_1:
            case CHAR_2:
            case CHAR_3:
            case CHAR_4:
                drawPartySlot(canvas, cx, cy, r, action.characterSlot, fillPaint, strokePaint, textPaint, iconColor);
                break;
            default:
                // Fallback clean bold letter for Y / O
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setTextAlign(Paint.Align.CENTER);
                textPaint.setFakeBoldText(true);
                textPaint.setColor(iconColor);
                textPaint.setTextSize(r * 1.15f);
                canvas.drawText(action.label, cx, cy + r * 0.38f, textPaint);
                break;
        }
    }

    private static void drawSword(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        // Diagonal broadsword from bottom-left to top-right
        PATH.reset();
        PATH.moveTo(cx + r * 0.65f, cy - r * 0.65f);
        PATH.lineTo(cx + r * 0.20f, cy - r * 0.55f);
        PATH.lineTo(cx - r * 0.30f, cy + r * 0.05f);
        PATH.lineTo(cx - r * 0.05f, cy + r * 0.30f);
        PATH.lineTo(cx + r * 0.55f, cy - r * 0.20f);
        PATH.close();
        canvas.drawPath(PATH, fill);

        // Crossguard
        stroke.setStrokeWidth(Math.max(2.6f, r * 0.16f));
        canvas.drawLine(cx - r * 0.45f, cy - r * 0.05f, cx + r * 0.05f, cy + r * 0.45f, stroke);
        // Grip + pommel
        canvas.drawLine(cx - r * 0.22f, cy + r * 0.22f, cx - r * 0.55f, cy + r * 0.55f, stroke);
        canvas.drawCircle(cx - r * 0.60f, cy + r * 0.60f, r * 0.12f, fill);
    }

    private static void drawElementalSkill(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        // 4-point glowing elemental star + outer ring arcs
        PATH.reset();
        PATH.moveTo(cx, cy - r * 0.70f);
        PATH.lineTo(cx + r * 0.22f, cy - r * 0.22f);
        PATH.lineTo(cx + r * 0.70f, cy);
        PATH.lineTo(cx + r * 0.22f, cy + r * 0.22f);
        PATH.lineTo(cx, cy + r * 0.70f);
        PATH.lineTo(cx - r * 0.22f, cy + r * 0.22f);
        PATH.lineTo(cx - r * 0.70f, cy);
        PATH.lineTo(cx - r * 0.22f, cy - r * 0.22f);
        PATH.close();
        canvas.drawPath(PATH, fill);

        TMP_RECT.set(cx - r * 0.78f, cy - r * 0.78f, cx + r * 0.78f, cy + r * 0.78f);
        stroke.setStrokeWidth(Math.max(2f, r * 0.10f));
        canvas.drawArc(TMP_RECT, -60, 70, false, stroke);
        canvas.drawArc(TMP_RECT, 120, 70, false, stroke);
    }

    private static void drawElementalBurst(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        // Radiant burst: inner diamond + 8 energy rays + halo
        PATH.reset();
        PATH.moveTo(cx, cy - r * 0.45f);
        PATH.lineTo(cx + r * 0.45f, cy);
        PATH.lineTo(cx, cy + r * 0.45f);
        PATH.lineTo(cx - r * 0.45f, cy);
        PATH.close();
        canvas.drawPath(PATH, fill);

        stroke.setStrokeWidth(Math.max(2.2f, r * 0.11f));
        for (int i = 0; i < 8; i++) {
            double ang = i * Math.PI / 4.0;
            float inner = r * 0.52f;
            float outer = (i % 2 == 0) ? r * 0.85f : r * 0.72f;
            canvas.drawLine(
                    cx + (float) Math.cos(ang) * inner,
                    cy + (float) Math.sin(ang) * inner,
                    cx + (float) Math.cos(ang) * outer,
                    cy + (float) Math.sin(ang) * outer,
                    stroke);
        }
    }

    private static void drawDash(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        // Speed wind lines + forward chevron sprint glyph
        stroke.setStrokeWidth(Math.max(2.4f, r * 0.14f));
        canvas.drawLine(cx - r * 0.72f, cy - r * 0.35f, cx - r * 0.05f, cy - r * 0.35f, stroke);
        canvas.drawLine(cx - r * 0.80f, cy, cx + r * 0.10f, cy, stroke);
        canvas.drawLine(cx - r * 0.65f, cy + r * 0.35f, cx - r * 0.10f, cy + r * 0.35f, stroke);

        PATH.reset();
        PATH.moveTo(cx + r * 0.10f, cy - r * 0.55f);
        PATH.lineTo(cx + r * 0.68f, cy);
        PATH.lineTo(cx + r * 0.10f, cy + r * 0.55f);
        PATH.lineTo(cx + r * 0.32f, cy);
        PATH.close();
        canvas.drawPath(PATH, fill);
    }

    private static void drawJump(Canvas canvas, float cx, float cy, float r, Paint stroke) {
        // Double upward wing/chevron arrow
        stroke.setStrokeWidth(Math.max(2.5f, r * 0.15f));
        PATH.reset();
        PATH.moveTo(cx - r * 0.52f, cy + r * 0.08f);
        PATH.lineTo(cx, cy - r * 0.52f);
        PATH.lineTo(cx + r * 0.52f, cy + r * 0.08f);
        canvas.drawPath(PATH, stroke);

        PATH.reset();
        PATH.moveTo(cx - r * 0.38f, cy + r * 0.50f);
        PATH.lineTo(cx, cy + r * 0.06f);
        PATH.lineTo(cx + r * 0.38f, cy + r * 0.50f);
        canvas.drawPath(PATH, stroke);
    }

    private static void drawInteract(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        // Sparkle diamond pickup icon
        stroke.setStrokeWidth(Math.max(2.2f, r * 0.13f));
        PATH.reset();
        PATH.moveTo(cx, cy - r * 0.65f);
        PATH.lineTo(cx + r * 0.55f, cy);
        PATH.lineTo(cx, cy + r * 0.65f);
        PATH.lineTo(cx - r * 0.55f, cy);
        PATH.close();
        canvas.drawPath(PATH, stroke);
        canvas.drawCircle(cx, cy, r * 0.18f, fill);
    }

    private static void drawCrosshair(Canvas canvas, float cx, float cy, float r, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2f, r * 0.12f));
        canvas.drawCircle(cx, cy, r * 0.48f, stroke);
        canvas.drawLine(cx, cy - r * 0.78f, cx, cy - r * 0.25f, stroke);
        canvas.drawLine(cx, cy + r * 0.25f, cx, cy + r * 0.78f, stroke);
        canvas.drawLine(cx - r * 0.78f, cy, cx - r * 0.25f, cy, stroke);
        canvas.drawLine(cx + r * 0.25f, cy, cx + r * 0.78f, cy, stroke);
    }

    private static void drawGadget(Canvas canvas, float cx, float cy, float r, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2f, r * 0.12f));
        TMP_RECT.set(cx - r * 0.55f, cy - r * 0.42f, cx + r * 0.55f, cy + r * 0.55f);
        canvas.drawRoundRect(TMP_RECT, r * 0.15f, r * 0.15f, stroke);
        canvas.drawLine(cx - r * 0.55f, cy - r * 0.05f, cx + r * 0.55f, cy - r * 0.05f, stroke);
        canvas.drawCircle(cx, cy - r * 0.55f, r * 0.14f, stroke);
    }

    private static void drawSpecialHook(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2.2f, r * 0.13f));
        canvas.drawCircle(cx, cy, r * 0.62f, stroke);
        PATH.reset();
        PATH.moveTo(cx, cy - r * 0.42f);
        PATH.lineTo(cx + r * 0.35f, cy + r * 0.18f);
        PATH.lineTo(cx - r * 0.35f, cy + r * 0.18f);
        PATH.close();
        canvas.drawPath(PATH, fill);
    }

    private static void drawDrop(Canvas canvas, float cx, float cy, float r, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2.4f, r * 0.14f));
        canvas.drawLine(cx, cy - r * 0.55f, cx, cy + r * 0.30f, stroke);
        PATH.reset();
        PATH.moveTo(cx - r * 0.40f, cy - r * 0.05f);
        PATH.lineTo(cx, cy + r * 0.35f);
        PATH.lineTo(cx + r * 0.40f, cy - r * 0.05f);
        canvas.drawPath(PATH, stroke);
        canvas.drawLine(cx - r * 0.48f, cy + r * 0.58f, cx + r * 0.48f, cy + r * 0.58f, stroke);
    }

    private static void drawWalk(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        // Simple walking figure glyph
        canvas.drawCircle(cx + r * 0.08f, cy - r * 0.52f, r * 0.18f, fill);
        stroke.setStrokeWidth(Math.max(2.2f, r * 0.14f));
        canvas.drawLine(cx + r * 0.05f, cy - r * 0.30f, cx - r * 0.05f, cy + r * 0.15f, stroke);
        canvas.drawLine(cx - r * 0.05f, cy + r * 0.15f, cx - r * 0.38f, cy + r * 0.62f, stroke);
        canvas.drawLine(cx - r * 0.05f, cy + r * 0.15f, cx + r * 0.32f, cy + r * 0.62f, stroke);
        canvas.drawLine(cx - r * 0.30f, cy - r * 0.05f, cx + r * 0.34f, cy - r * 0.12f, stroke);
    }

    private static void drawCompassMap(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2f, r * 0.12f));
        canvas.drawCircle(cx, cy, r * 0.65f, stroke);
        PATH.reset();
        PATH.moveTo(cx, cy - r * 0.50f);
        PATH.lineTo(cx + r * 0.22f, cy);
        PATH.lineTo(cx, cy + r * 0.50f);
        PATH.lineTo(cx - r * 0.22f, cy);
        PATH.close();
        canvas.drawPath(PATH, fill);
    }

    private static void drawEye(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2f, r * 0.12f));
        PATH.reset();
        PATH.moveTo(cx - r * 0.72f, cy);
        PATH.quadTo(cx, cy - r * 0.62f, cx + r * 0.72f, cy);
        PATH.quadTo(cx, cy + r * 0.62f, cx - r * 0.72f, cy);
        PATH.close();
        canvas.drawPath(PATH, stroke);
        canvas.drawCircle(cx, cy, r * 0.22f, fill);
    }

    private static void drawBag(Canvas canvas, float cx, float cy, float r, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2f, r * 0.12f));
        TMP_RECT.set(cx - r * 0.50f, cy - r * 0.25f, cx + r * 0.50f, cy + r * 0.58f);
        canvas.drawRoundRect(TMP_RECT, r * 0.16f, r * 0.16f, stroke);
        TMP_RECT.set(cx - r * 0.26f, cy - r * 0.58f, cx + r * 0.26f, cy - r * 0.05f);
        canvas.drawArc(TMP_RECT, 180, 180, false, stroke);
    }

    private static void drawCharacterBust(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        canvas.drawCircle(cx, cy - r * 0.26f, r * 0.26f, fill);
        stroke.setStrokeWidth(Math.max(2.2f, r * 0.14f));
        TMP_RECT.set(cx - r * 0.55f, cy + r * 0.08f, cx + r * 0.55f, cy + r * 0.85f);
        canvas.drawArc(TMP_RECT, 180, 180, false, stroke);
    }

    private static void drawMenuCrown(Canvas canvas, float cx, float cy, float r, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2.2f, r * 0.13f));
        PATH.reset();
        PATH.moveTo(cx - r * 0.55f, cy + r * 0.35f);
        PATH.lineTo(cx - r * 0.62f, cy - r * 0.28f);
        PATH.lineTo(cx - r * 0.20f, cy + r * 0.04f);
        PATH.lineTo(cx, cy - r * 0.45f);
        PATH.lineTo(cx + r * 0.20f, cy + r * 0.04f);
        PATH.lineTo(cx + r * 0.62f, cy - r * 0.28f);
        PATH.lineTo(cx + r * 0.55f, cy + r * 0.35f);
        PATH.close();
        canvas.drawPath(PATH, stroke);
    }

    private static void drawQuestScroll(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2.4f, r * 0.15f));
        canvas.drawLine(cx, cy - r * 0.55f, cx, cy + r * 0.12f, stroke);
        canvas.drawCircle(cx, cy + r * 0.45f, r * 0.13f, fill);
    }

    private static void drawNavMarker(Canvas canvas, float cx, float cy, float r, Paint fill, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2f, r * 0.12f));
        PATH.reset();
        PATH.moveTo(cx, cy - r * 0.65f);
        PATH.lineTo(cx + r * 0.52f, cy + r * 0.55f);
        PATH.lineTo(cx, cy + r * 0.25f);
        PATH.lineTo(cx - r * 0.52f, cy + r * 0.55f);
        PATH.close();
        canvas.drawPath(PATH, fill);
    }

    private static void drawQuickWheel(Canvas canvas, float cx, float cy, float r, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2f, r * 0.11f));
        canvas.drawCircle(cx, cy, r * 0.62f, stroke);
        canvas.drawCircle(cx, cy, r * 0.20f, stroke);
        canvas.drawLine(cx, cy - r * 0.62f, cx, cy - r * 0.20f, stroke);
        canvas.drawLine(cx, cy + r * 0.20f, cx, cy + r * 0.62f, stroke);
        canvas.drawLine(cx - r * 0.62f, cy, cx - r * 0.20f, cy, stroke);
        canvas.drawLine(cx + r * 0.20f, cy, cx + r * 0.62f, cy, stroke);
    }

    private static void drawKeyboard(Canvas canvas, float cx, float cy, float r, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2f, r * 0.11f));
        TMP_RECT.set(cx - r * 0.68f, cy - r * 0.42f, cx + r * 0.68f, cy + r * 0.42f);
        canvas.drawRoundRect(TMP_RECT, r * 0.12f, r * 0.12f, stroke);
        canvas.drawLine(cx - r * 0.42f, cy - r * 0.12f, cx - r * 0.22f, cy - r * 0.12f, stroke);
        canvas.drawLine(cx - r * 0.08f, cy - r * 0.12f, cx + r * 0.12f, cy - r * 0.12f, stroke);
        canvas.drawLine(cx + r * 0.26f, cy - r * 0.12f, cx + r * 0.42f, cy - r * 0.12f, stroke);
        canvas.drawLine(cx - r * 0.34f, cy + r * 0.18f, cx + r * 0.34f, cy + r * 0.18f, stroke);
    }

    private static void drawEnterArrow(Canvas canvas, float cx, float cy, float r, Paint stroke) {
        stroke.setStrokeWidth(Math.max(2.3f, r * 0.14f));
        PATH.reset();
        PATH.moveTo(cx + r * 0.48f, cy - r * 0.42f);
        PATH.lineTo(cx + r * 0.48f, cy + r * 0.15f);
        PATH.lineTo(cx - r * 0.45f, cy + r * 0.15f);
        canvas.drawPath(PATH, stroke);

        PATH.reset();
        PATH.moveTo(cx - r * 0.18f, cy - r * 0.14f);
        PATH.lineTo(cx - r * 0.50f, cy + r * 0.15f);
        PATH.lineTo(cx - r * 0.18f, cy + r * 0.44f);
        canvas.drawPath(PATH, stroke);
    }

    private static void drawPartySlot(Canvas canvas, float cx, float cy, float r, int slot,
                                      Paint fill, Paint stroke, Paint text, int iconColor) {
        // Bust silhouette on left + bold slot number on right
        canvas.drawCircle(cx - r * 0.24f, cy - r * 0.22f, r * 0.22f, fill);
        stroke.setStrokeWidth(Math.max(2f, r * 0.12f));
        TMP_RECT.set(cx - r * 0.62f, cy + r * 0.08f, cx + r * 0.14f, cy + r * 0.68f);
        canvas.drawArc(TMP_RECT, 180, 180, false, stroke);

        text.setStyle(Paint.Style.FILL);
        text.setTextAlign(Paint.Align.CENTER);
        text.setFakeBoldText(true);
        text.setColor(iconColor);
        text.setTextSize(r * 0.92f);
        canvas.drawText(String.valueOf(slot), cx + r * 0.36f, cy + r * 0.32f, text);
    }
}
