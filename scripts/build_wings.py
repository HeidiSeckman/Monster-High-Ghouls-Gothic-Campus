from mh_lib import save, jg

def build_left():
    W, H, D, b, bes = 40, 34, 24, {}, []
    for x in range(26, W):
        for z in range(6, 18):
            b[(x, 0, z)], b[(x, 7, z)], b[(x, 8, z)] = 3, 4, 5
            if z in (6, 17):
                if x % 3 == 0:
                    for y in range(1, 7): b[(x, y, z)] = 1
                else: b[(x, 6, z)] = 1
    for x in range(0, 26):
        for z in range(2, D - 2):
            for fy in (0, 8, 15): b[(x, fy, z)] = 3
            for y in range(1, 16):
                if x in (0, 25) or z in (2, D - 3):
                    b[(x, y, z)] = 6 if (x % 4 in (1, 2) and y in (3, 4, 5, 10, 11, 12)) else (9 if y in (7, 15) else 1)
        for s in range(10):
            for z in (2 + s, D - 3 - s): b[(x, 16 + s, z)] = 4
        if x % 6 == 0: b[(x, 26, D // 2)] = 18
    for y in range(1, 27):
        for x in range(20, 26):
            for z in range(D - 7, D - 1):
                if x in (20, 25) or z in (D - 7, D - 2):
                    b[(x, y, z)] = 7 if (y in (12, 13, 19, 20) and x in (22, 23)) else 1
    for s in range(3):
        for x in range(20 + s, 26 - s):
            for z in range(D - 7 + s, D - 1 - s): b[(x, 27 + s * 2, z)] = 4
    b[(W - 1, 2, D // 2)] = 19; bes.append(jg(W - 1, 2, D // 2, "ghouls_campus:east_conn", "ghouls_campus:west_conn", "minecraft:empty"))
    save("mh_left_wing.nbt", W, H, D, b, bes)

def build_right():
    W, H, D, b, bes = 40, 34, 24, {}, []
    for x in range(0, 18):
        for z in range(4, D - 4):
            b[(x, 0, z)] = 3
            for y in range(1, 9):
                if x in (0, 17) or z in (4, D - 5):
                    b[(x, y, z)] = 1 if (x % 4 == 0 or y in (1, 8)) else (7 if (x + y) % 2 == 0 else 8)
            for s in range(8):
                if 4 + s <= D - 5 - s:
                    b[(x, 9 + s, 4 + s)] = 1 if x % 4 == 0 else 7
                    b[(x, 9 + s, D - 5 - s)] = 1 if x % 4 == 0 else 8
    for x in range(18, W):
        for z in range(2, D - 2):
            for fy in (0, 8, 15): b[(x, fy, z)] = 3
            for y in range(1, 16):
                if x in (18, W - 1) or z in (2, D - 3):
                    b[(x, y, z)] = 7 if (x % 4 in (1, 2) and y in (3, 4, 5, 10, 11, 12)) else (9 if y in (7, 15) else 1)
        for s in range(10):
            for z in (2 + s, D - 3 - s): b[(x, 16 + s, z)] = 4
    for y in range(1, 27):
        for x in range(18, 24):
            for z in range(D - 7, D - 1):
                if x in (18, 23) or z in (D - 7, D - 2):
                    b[(x, y, z)] = 6 if (y in (12, 13, 19, 20) and x in (20, 21)) else 1
    for s in range(3):
        for x in range(18 + s, 24 - s):
            for z in range(D - 7 + s, D - 1 - s): b[(x, 27 + s * 2, z)] = 4
    b[(0, 2, D // 2)] = 20; bes.append(jg(0, 2, D // 2, "ghouls_campus:west_conn", "ghouls_campus:east_conn", "minecraft:empty"))
    save("mh_right_wing.nbt", W, H, D, b, bes)

build_left(); build_right()
