# -*- coding: utf-8 -*-
"""
Генератор локальных изображений для Android TV:
  - app/src/main/res/drawable-nodpi/tv_banner.png  (320x180, баннер для TV-лаунчера)
  - app/src/main/res/mipmap-xxxhdpi/ic_launcher.png (192x192, иконка)
Работает офлайн, использует шрифты Windows с кириллицей.
"""
import os
from PIL import Image, ImageDraw, ImageFont

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
BANNER_DIR = os.path.join(ROOT, "app", "src", "main", "res", "drawable-nodpi")
ICON_DIR = os.path.join(ROOT, "app", "src", "main", "res", "mipmap-xxxhdpi")

FONT_CANDIDATES = [
    r"C:\Windows\Fonts\arialbd.ttf",
    r"C:\Windows\Fonts\arial.ttf",
    r"C:\Windows\Fonts\segoeuib.ttf",
    r"C:\Windows\Fonts\segoeui.ttf",
    r"C:\Windows\Fonts\calibrib.ttf",
    r"C:\Windows\Fonts\calibri.ttf",
]


def load_font(size):
    for path in FONT_CANDIDATES:
        if os.path.exists(path):
            try:
                return ImageFont.truetype(path, size)
            except Exception:
                continue
    return ImageFont.load_default()


def v_gradient(w, h, top, bottom):
    img = Image.new("RGB", (w, h))
    d = ImageDraw.Draw(img)
    for y in range(h):
        t = y / max(h - 1, 1)
        r = int(top[0] + (bottom[0] - top[0]) * t)
        g = int(top[1] + (bottom[1] - top[1]) * t)
        b = int(top[2] + (bottom[2] - top[2]) * t)
        d.line([(0, y), (w, y)], fill=(r, g, b))
    return img


def draw_text_center(d, xy, text, font, fill, shadow=None):
    x, y = xy
    if shadow:
        d.text((x + 2, y + 2), text, font=font, fill=shadow)
    d.text((x, y), text, font=font, fill=fill)


def text_size(d, text, font):
    bbox = d.textbbox((0, 0), text, font=font)
    return bbox[2] - bbox[0], bbox[3] - bbox[1]


def make_banner():
    w, h = 320, 180
    img = v_gradient(w, h, (100, 181, 246), (225, 245, 254))
    d = ImageDraw.Draw(img)

    # Милый "солнышко" в углу
    d.ellipse([w - 46, 12, w - 14, 44], fill=(255, 213, 79))
    # Лучи
    cx, cy = w - 30, 28
    for ang in range(0, 360, 45):
        import math
        x1 = cx + math.cos(math.radians(ang)) * 22
        y1 = cy + math.sin(math.radians(ang)) * 22
        x2 = cx + math.cos(math.radians(ang)) * 30
        y2 = cy + math.sin(math.radians(ang)) * 30
        d.line([x1, y1, x2, y2], fill=(255, 179, 0), width=3)

    title_font = load_font(34)
    sub_font = load_font(22)

    tw, th = text_size(d, "Азбука и Цифры", title_font)
    draw_text_center(d, ((w - tw) / 2, 40), "Азбука и Цифры", title_font,
                     (255, 255, 255), shadow=(33, 33, 33))

    sw, sh = text_size(d, "А Б В   1 2 3", sub_font)
    draw_text_center(d, ((w - sw) / 2, 90), "А Б В   1 2 3", sub_font,
                     (255, 152, 0), shadow=(255, 255, 255))

    # Простая милая такса
    body_color = (141, 110, 99)
    ear_color = (109, 76, 65)
    # голова
    d.ellipse([24, 118, 64, 158], fill=body_color)
    # ухо
    d.ellipse([30, 110, 46, 126], fill=ear_color)
    # глаз и нос
    d.ellipse([44, 128, 50, 134], fill=(0, 0, 0))
    d.ellipse([24, 136, 30, 142], fill=(0, 0, 0))
    # тело
    d.rounded_rectangle([60, 128, 260, 158], radius=15, fill=body_color)
    # заполнение тела (прогресс)
    d.rounded_rectangle([60, 128, 180, 158], radius=15, fill=(188, 143, 143))
    # лапки
    for lx in (80, 120, 200, 240):
        d.rounded_rectangle([lx, 156, lx + 12, 172], radius=5, fill=body_color)
    # хвост
    d.rounded_rectangle([256, 112, 272, 130], radius=8, fill=body_color)

    os.makedirs(BANNER_DIR, exist_ok=True)
    out = os.path.join(BANNER_DIR, "tv_banner.png")
    img.save(out, "PNG")
    print("banner ->", out)


def make_icon():
    size = 192
    img = v_gradient(size, size, (255, 183, 77), (255, 138, 101))
    d = ImageDraw.Draw(img)

    big = load_font(96)
    small = load_font(30)

    tw, th = text_size(d, "А", big)
    draw_text_center(d, ((size - tw) / 2, 34), "А", big, (255, 255, 255), shadow=(180, 90, 30))

    sw, sh = text_size(d, "123", small)
    draw_text_center(d, ((size - sw) / 2, 140), "123", small, (255, 255, 255), shadow=(180, 90, 30))

    os.makedirs(ICON_DIR, exist_ok=True)
    out = os.path.join(ICON_DIR, "ic_launcher.png")
    img.save(out, "PNG")
    print("icon ->", out)


if __name__ == "__main__":
    make_banner()
    make_icon()
    print("OK")
