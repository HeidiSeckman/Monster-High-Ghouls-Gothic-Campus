import os, nbtlib
from nbtlib.tag import Compound, List, Int, String

OUT = "src/main/resources/data/ghouls_campus/structure"
os.makedirs(OUT, exist_ok=True)

PAL = [
    {"Name": String("minecraft:air")}, {"Name": String("minecraft:deepslate_bricks")},
    {"Name": String("minecraft:cracked_deepslate_bricks")}, {"Name": String("minecraft:polished_blackstone")},
    {"Name": String("minecraft:oxidized_cut_copper")}, {"Name": String("minecraft:warped_planks")},
    {"Name": String("minecraft:magenta_stained_glass")}, {"Name": String("minecraft:purple_stained_glass")},
    {"Name": String("minecraft:cyan_stained_glass")}, {"Name": String("minecraft:pink_terracotta")},
    {"Name": String("minecraft:iron_bars")},
    {"Name": String("minecraft:soul_lantern"), "Properties": Compound({"hanging": String("false")})},
    {"Name": String("minecraft:crying_obsidian")}, {"Name": String("minecraft:amethyst_block")},
    {"Name": String("minecraft:cobblestone")},
    {"Name": String("minecraft:cherry_leaves"), "Properties": Compound({"persistent": String("true")})},
    {"Name": String("minecraft:warped_wart_block")},
    {"Name": String("minecraft:dark_oak_log"), "Properties": Compound({"axis": String("y")})},
    {"Name": String("minecraft:magenta_wall_banner"), "Properties": Compound({"facing": String("south")})},
    {"Name": String("minecraft:jigsaw"), "Properties": Compound({"orientation": String("east_up")})},
    {"Name": String("minecraft:jigsaw"), "Properties": Compound({"orientation": String("west_up")})},
    {"Name": String("minecraft:jigsaw"), "Properties": Compound({"orientation": String("south_up")})},
    {"Name": String("minecraft:jigsaw"), "Properties": Compound({"orientation": String("north_up")})},
]

def save(fn, sx, sy, sz, b, bes=None):
    bm = {e["pos"]: e["nbt"] for e in (bes or [])}
    bl = List[Compound]([Compound({"pos": List[Int]([Int(x), Int(y), Int(z)]), "state": Int(s), **({"nbt": bm[(x, y, z)]} if (x, y, z) in bm else {})}) for (x, y, z), s in b.items()])
    root = Compound({"DataVersion": Int(3955), "size": List[Int]([Int(sx), Int(sy), Int(sz)]), "palette": List[Compound]([Compound(dict(p)) for p in PAL]), "blocks": bl, "entities": List[Compound]()})
    nbtlib.File({"": root}).save(os.path.join(OUT, fn), gzipped=True)
    print(f"Built {fn}")

def jg(x, y, z, n, t, p, f="minecraft:deepslate_bricks"):
    return {"pos": (x, y, z), "nbt": Compound({"id": String("minecraft:jigsaw"), "name": String(n), "target": String(t), "pool": String(p), "final_state": String(f), "joint": String("aligned")})}

def tree(b, tx, ty, tz, pink=True):
    leaf = 15 if pink else 16
    for y in range(ty, ty + 4): b[(tx, y, tz)] = 17
    for dx in range(-2, 3):
        for dz in range(-2, 3):
            for dy in (3, 4):
                if abs(dx) + abs(dz) <= 3: b[(tx + dx, ty + dy, tz + dz)] = leaf
    for dx in (-1, 0, 1):
        for dz in (-1, 0, 1): b[(tx + dx, ty + 5, tz + dz)] = leaf
