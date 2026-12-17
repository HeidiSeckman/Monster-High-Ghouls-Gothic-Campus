import math
from mh_lib import save, jg, tree

def build_center():
    W, H, D, b, bes = 36, 47, 28, {}, []
    for x in range(W):
        for z in range(D):
            for fy in (0, 9, 17): b[(x, fy, z)] = 3
    for y in range(1, 18):
        for x in range(W):
            for z in (2, D - 3):
                win = (x in (5, 6, 9, 10, 25, 26, 29, 30) and (3 <= y <= 7 or 11 <= y <= 15))
                b[(x, y, z)] = 6 if win else (9 if y in (8, 16) else (1 if (x + y) % 3 else 2))
        for z in range(2, D - 2):
            for x in (0, W - 1): b[(x, y, z)] = 1
    for x in range(15, 21):
        for y in range(1, 8):
            if y < 6 or 16 <= x <= 19: b[(x, y, D - 3)] = b[(x, y, D - 2)] = 0
            else: b[(x, y, D - 3)] = 3
    b[(14, 4, D - 2)] = b[(21, 4, D - 2)] = 11
    for y in range(18, 35):
        for x in range(13, 23):
            for z in range(8, 20):
                if x in (13, 22) or z in (8, 19): b[(x, y, z)] = 1
                elif y in (25, 34): b[(x, y, z)] = 3
    for x in range(16, 20):
        for y in range(27, 31): b[(x, y, 19)] = 13
    for s in range(6):
        b[(12 - s, 18 + s, 14)] = b[(23 + s, 18 + s, 14)] = 3
        b[(12 - s, 19 + s, 14)] = b[(23 + s, 19 + s, 14)] = 1
    for s in range(12):
        for x in range(W):
            if not (13 <= x <= 22) and 2 + s <= D - 3 - s:
                b[(x, 18 + s, 2 + s)] = b[(x, 18 + s, D - 3 - s)] = 4
    for s in range(5):
        for x in range(13 + s, 23 - s):
            for z in range(8 + s, 20 - s):
                b[(x, 35 + s * 2, z)] = 4
                b[(x, 36 + s * 2, z)] = 5
    for sy in (45, 46): b[(17, sy, 14)] = b[(18, sy, 14)] = 10
    b[(0, 2, D // 2)] = 20; bes.append(jg(0, 2, D // 2, "ghouls_campus:west_conn", "ghouls_campus:east_conn", "ghouls_campus:left_wing_pool"))
    b[(W - 1, 2, D // 2)] = 19; bes.append(jg(W - 1, 2, D // 2, "ghouls_campus:east_conn", "ghouls_campus:west_conn", "ghouls_campus:right_wing_pool"))
    b[(W // 2, 1, D - 1)] = 21; bes.append(jg(W // 2, 1, D - 1, "ghouls_campus:south_conn", "ghouls_campus:north_conn", "ghouls_campus:courtyard_pool", "minecraft:cobblestone"))
    save("mh_center_clocktower.nbt", W, H, D, b, bes)

def build_courtyard():
    W, H, D, b, bes = 36, 14, 32, {}, []
    for x in range(W):
        for z in range(D): b[(x, 0, z)] = 14
    cx, cz = W // 2, 14
    for x in range(cx - 7, cx + 8):
        for z in range(cz - 7, cz + 8):
            d = math.hypot(x - cx, z - cz)
            if d <= 7.2: b[(x, 1, z)] = 3
            if d <= 5.5: b[(x, 2, z)] = 12 if d > 2.2 else 1
            if d <= 1.8:
                for fy in range(2, 7): b[(x, fy, z)] = 12 if fy == 6 else 13
    tree(b, 5, 1, 8, True); tree(b, W - 6, 1, 8, False)
    tree(b, 5, 1, 22, False); tree(b, W - 6, 1, 22, True)
    for x in range(W):
        if not (cx - 2 <= x <= cx + 2):
            b[(x, 1, D - 2)], b[(x, 2, D - 2)], b[(x, 3, D - 2)] = 1, 10, 10
            if x % 6 == 0:
                for gy in range(1, 5): b[(x, gy, D - 2)] = 1
                b[(x, 5, D - 2)] = 11
    for gx in (cx - 5, cx + 3):
        for x in range(gx, gx + 3):
            for z in range(D - 4, D - 1):
                for y in range(1, 7): b[(x, y, z)] = 1
                b[(x, 7, z)] = 3
    b[(W // 2, 1, 0)] = 22; bes.append(jg(W // 2, 1, 0, "ghouls_campus:north_conn", "ghouls_campus:south_conn", "minecraft:empty", "minecraft:cobblestone"))
    save("mh_courtyard_fountain.nbt", W, H, D, b, bes)

build_center(); build_courtyard()
