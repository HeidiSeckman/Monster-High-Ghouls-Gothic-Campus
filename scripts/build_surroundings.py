from mh_lib import save, tree

def build_catacombs():
    W, H, D, b = 36, 10, 32, {}
    for x in range(W):
        for z in range(D):
            b[(x, 0, z)] = 3
            b[(x, H - 1, z)] = 1
            for y in range(1, H - 1):
                if x in (0, W - 1) or z in (0, D - 1):
                    b[(x, y, z)] = 1 if (x + y) % 3 else 2
    for px in (8, 18, 28):
        for pz in (8, 16, 24):
            for y in range(1, H - 1): b[(px, y, pz)] = 3
            b[(px + 1, 5, pz)] = 11
    for x in range(14, 22):
        for z in range(12, 20):
            b[(x, 1, z)] = 12 if (x in (14, 21) or z in (12, 19)) else 9
    for s in range(9):
        b[(17, 1 + s, 2 + s)] = b[(18, 1 + s, 2 + s)] = 3
        for clear_y in range(2 + s, H):
            b[(17, clear_y, 2 + s)] = b[(18, clear_y, 2 + s)] = 0
    save("mh_catacombs.nbt", W, H, D, b)

def build_spooky_town():
    W, H, D, b = 42, 22, 34, {}
    for x in range(W):
        for z in range(D):
            b[(x, 0, z)] = 14
    # Left Building: The Coffin Bean Cafe (x: 2..17, z: 4..18)
    for x in range(2, 18):
        for z in range(4, 19):
            b[(x, 0, z)] = b[(x, 7, z)] = 3
            for y in range(1, 7):
                if x in (2, 17) or z in (4, 18):
                    b[(x, y, z)] = 6 if (y in (3, 4) and x % 3 == 0) else (9 if y == 6 else 1)
        for s in range(8):
            if 4 + s <= 18 - s:
                b[(x, 8 + s, 4 + s)] = b[(x, 8 + s, 18 - s)] = 4
    for dx in (9, 10):
        for dy in (1, 2, 3): b[(dx, dy, 18)] = 0
    b[(8, 4, 19)] = b[(11, 4, 19)] = 11

    # Right Building: The Maul Gothic Boutique (x: 24..39, z: 4..18)
    for x in range(24, 40):
        for z in range(4, 19):
            b[(x, 0, z)] = b[(x, 8, z)] = 3
            for y in range(1, 8):
                if x in (24, 39) or z in (4, 18):
                    b[(x, y, z)] = 7 if (y in (3, 4, 5) and x % 3 != 0) else (9 if y == 7 else 1)
        for s in range(8):
            if 4 + s <= 18 - s:
                b[(x, 9 + s, 4 + s)] = b[(x, 9 + s, 18 - s)] = 5
    for dx in (31, 32):
        for dy in (1, 2, 3): b[(dx, dy, 18)] = 0
    b[(30, 4, 19)] = b[(33, 4, 19)] = 11

    # Spooky Pink & Teal Forest Grove + Iron Fence around Town
    for tx, tz, pk in ((5, 25, True), (14, 27, False), (27, 26, True), (36, 25, False)):
        tree(b, tx, 1, tz, pk)
    for x in range(W):
        if not (18 <= x <= 23):
            b[(x, 1, D - 2)], b[(x, 2, D - 2)], b[(x, 3, D - 2)] = 1, 10, 10
            if x % 6 == 0: b[(x, 4, D - 2)] = 11
    save("mh_spooky_town.nbt", W, H, D, b)

build_catacombs(); build_spooky_town()
