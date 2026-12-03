import java.awt.*;
import java.awt.geom.*;

/** Handles the stage-selection screens and their custom drawing. */
public class Stages {
    private final PixelPaws game;

    public Stages(PixelPaws game) { this.game = game; }

    public Rectangle cardRect(int i) {
        int cols = 6;
        int cardW = 135, cardH = 68;
        int gapX = 12, gapY = 10;
        int row = i / cols;
        int col = i % cols;
        int startX = 14;
        int startY = 52;
        return new Rectangle(startX + col * (cardW + gapX), startY + row * (cardH + gapY), cardW, cardH);
    }

    void drawThemeCard(Graphics2D g, int i, boolean sel) {
        PixelPaws.Theme t = PixelPaws.Theme.values()[i];
        Rectangle r = cardRect(i);
        boolean hover = r.contains(game.mouse);
        if (sel || hover) {
            for (int k = 5; k >= 1; k--) {
                g.setColor(new Color(124, 255, 90, sel ? 30 : 16));
                g.setStroke(new BasicStroke(k * 2f));
                g.drawRoundRect(r.x, r.y, r.width, r.height, 16, 16);
            }
        }
        Shape oldClip = g.getClip();
        g.setClip(new RoundRectangle2D.Double(r.x, r.y, r.width, r.height, 16, 16));
        g.setPaint(new GradientPaint(0, r.y, t.skyTop, 0, r.y + 44, t.skyBottom));
        g.fillRect(r.x, r.y, r.width, 44);
        g.setColor(t.groundTop);
        g.fillRect(r.x, r.y + 44, r.width, 6);
        g.setColor(t.groundBody);
        g.fillRect(r.x, r.y + 50, r.width, 18);
        g.setClip(oldClip);
        game.drawPlayer(g, r.x + 20, r.y + 48, 0.30, game.selected, false, false, game.frame);
        g.setStroke(new BasicStroke(sel ? 3f : 1.5f));
        g.setColor(sel ? new Color(0x7CFF5A) : new Color(255, 255, 255, 170));
        g.drawRoundRect(r.x, r.y, r.width, r.height, 16, 16);
        g.setStroke(new BasicStroke(1f));
        game.text(g, t.label, r.x + r.width * 0.58, r.y + 56, t.label.length() > 11 ? 9 : 11, Color.WHITE);
        game.text(g, String.valueOf(i + 1), r.x + 12, r.y + 12, 10, new Color(0, 0, 0, 150));
        game.text(g, String.valueOf(i + 1), r.x + 11, r.y + 11, 10, Color.WHITE);
    }

    public void drawThemeSelect(Graphics2D g) {
        game.drawMenuBg(g);
        game.text(g, "SELECT YOUR STAGE:", PixelPaws.W / 2.0, 30, 24, Color.BLACK);
        for (int i = 0; i < PixelPaws.NUM_THEMES; i++) drawThemeCard(g, i, game.themeChoice == i);
        game.drawButton(g, game.themeBox, "SELECTED: " + PixelPaws.Theme.values()[game.themeChoice].label, PixelPaws.GLASS, 20);
        game.drawButton(g, game.themeStart, "START", PixelPaws.GREEN, 36);
        game.drawButton(g, game.themeBack, "BACK", PixelPaws.RED, 20);
        game.text(g, "CLICK A STAGE OR USE ARROW KEYS", PixelPaws.W / 2.0, PixelPaws.H - 8, 11, new Color(255, 255, 255, 200));
    }

    public void drawThemeMenu(Graphics2D g) {
        g.setColor(new Color(0, 0, 0, 175));
        g.fillRect(0, 0, PixelPaws.W, PixelPaws.H);
        game.text(g, "CHOOSE YOUR STAGE", PixelPaws.W / 2.0, 30, 24, Color.WHITE);
        for (int i = 0; i < PixelPaws.NUM_THEMES; i++) drawThemeCard(g, i, game.themeChoice == i);
        game.drawButton(g, game.menuResume, "RESUME", PixelPaws.GREEN, 26);
        game.text(g, "CLICK A STAGE OR USE ARROW KEYS   ESC: RESUME", PixelPaws.W / 2.0, PixelPaws.H - 8, 12, new Color(255, 255, 255, 210));
    }
}
