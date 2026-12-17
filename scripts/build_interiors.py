import os, nbtlib
from nbtlib.tag import Compound, List, Int, String

DIR = "src/main/resources/data/ghouls_campus/structure"
FURN = [
    {"Name": String("minecraft:purple_carpet")},
    {"Name": String("minecraft:magenta_carpet")},
    {"Name": String("minecraft:polished_blackstone_stairs"), "Properties": Compound({"facing": String("north")})},
    {"Name": String("minecraft:soul_lantern"), "Properties": Compound({"hanging": String("true")})},
    {"Name": String("minecraft:bookshelf")},
    {"Name": String("minecraft:brewing_stand")},
    {"Name": String("minecraft:water_cauldron"), "Properties": Compound({"level": String("3")})},
    {"Name": String("minecraft:lectern"), "Properties": Compound({"facing": String("south")})},
    {"Name": String("minecraft:pink_bed"), "Properties": Compound({"facing": String("north"), "part": String("foot")})},
    {"Name": String("minecraft:purple_bed"), "Properties": Compound({"facing": String("north"), "part": String("foot")})},
    {"Name": String("minecraft:cyan_bed"), "Properties": Compound({"facing": String("north"), "part": String("foot")})},
    {"Name": String("minecraft:dark_oak_fence")},
    {"Name": String("minecraft:pink_carpet")},
    {"Name": String("minecraft:water"), "Properties": Compound({"level": String("0")})},
    {"Name": String("minecraft:sea_lantern")},
    {"Name": String("minecraft:iron_block")},
]

def add_blocks(fn, extras):
    path = os.path.join(DIR, fn)
    f = nbtlib.load(path)
    root = f[""]
    pal = root["palette"]
    idx_map = {}
    for i, entry in enumerate(FURN):
        idx_map[i] = len(pal)
        pal.append(Compound(dict(entry)))
    b_map = {tuple(int(c) for c in b["pos"]): b for b in root["blocks"]}
    for (x, y, z), f_idx in extras.items():
        b_map[(x, y, z)] = Compound({"pos": List[Int]([Int(x), Int(y), Int(z)]), "state": Int(idx_map[f_idx])})
    root["blocks"] = List[Compound](list(b_map.values()))
    f.save()
    print(f"Furnished {fn} (+{len(extras)} interior blocks)")

# 1. Center Hall: Carpet Runner, Grand Staircase, Lockers & Chandeliers
c_ext = {}
for z in range(5, 25):
    for x in range(16, 20): c_ext[(x, 1, z)] = 0 if x in (16, 19) else 1
for s in range(8):
    for x in (14, 15, 20, 21):
        c_ext[(x, 1 + s, 14 - s)] = 2
        c_ext[(x, 9, 14 - s)] = 0
for x in range(4, 13):
    for y in (1, 2, 10, 11): c_ext[(x, y, 4)] = 15  # School lockers
for lx in (10, 18, 26):
    c_ext[(lx, 8, 14)] = c_ext[(lx, 16, 14)] = 3
add_blocks("mh_center_clocktower.nbt", c_ext)

# 2. Left Wing: Creepateria (1st floor) & Ghoul Dorms (2nd floor)
l_ext = {}
for x in range(3, 23):
    for z in range(4, 20): l_ext[(x, 1, z)] = 0 if (x + z) % 2 == 0 else 1
for tx in (5, 11, 17):
    for tz in (6, 12, 17):
        l_ext[(tx, 1, tz)] = 11; l_ext[(tx, 2, tz)] = 12  # Creepateria tables
for i, bx in enumerate((4, 10, 16, 21)):
    for z in range(3, 21):
        if z != 12:
            for y in range(9, 15): l_ext[(bx + 3, y, z)] = 4  # Dorm walls/bookshelves
    l_ext[(bx, 9, 5)] = 8 + (i % 3)  # Pink, Purple, Cyan ghoul beds
    l_ext[(bx + 1, 9, 4)] = 4
    l_ext[(bx + 1, 14, 10)] = 3
add_blocks("mh_left_wing.nbt", l_ext)

# 3. Right Wing: Indoor Pool Conservatory & Mad Science Classrooms
r_ext = {}
for x in range(3, 15):
    for z in range(6, 18):
        r_ext[(x, 0, z)] = 14 if (x in (3, 14) or z in (6, 17)) else 13  # Glowing indoor pool
for x in range(20, 38):
    for z in range(4, 20): r_ext[(x, 1, z)] = 0
    if x % 4 == 0:
        r_ext[(x, 1, 7)] = r_ext[(x, 1, 14)] = 7  # Classroom lecterns/desks
        r_ext[(x, 9, 6)] = 6; r_ext[(x + 1, 9, 6)] = 5  # Mad Science cauldrons & brewing stands
        r_ext[(x, 14, 12)] = 3
add_blocks("mh_right_wing.nbt", r_ext)
