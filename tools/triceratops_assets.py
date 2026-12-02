from PIL import Image, ImageDraw
import os, random

def run():
    R=os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))), 'src', 'main', 'resources', 'assets', 'prehistoricsurvival')
    T=os.path.join(R,'textures')
    TR=os.path.join(T,'entity','triceratops')
    os.makedirs(TR,exist_ok=True)
    # UV atlas rectangles: each box gets its own material region, preserving readable pixel scale.
    REGIONS={
     'body':(0,0,72,28),'shoulder':(0,30,48,18),'belly':(0,50,56,17),
     'head':(0,69,42,18),'muzzle':(44,69,30,11),'frill':(0,89,56,10),
     'frillrim':(58,89,50,9),'legs':(76,0,18,13),'hoof':(76,15,20,8),
     'tail':(76,25,26,13),'tailtip':(76,40,16,8),'horn':(106,0,8,6),
     'horntip':(116,0,4,6),'eye':(106,8,4,2),'mouth':(106,12,12,4),'scute':(106,20,10,5)
    }
    PALETTES={
     'forest':((91,112,62),(112,132,74),(67,86,49),(133,147,86),(79,96,58)),
     'earth':((139,105,72),(158,124,88),(108,78,55),(177,142,104),(119,89,63)),
     'stone':((105,116,116),(128,139,138),(76,88,91),(151,158,151),(91,101,104)),
     'alpha':((92,92,62),(130,118,57),(52,65,47),(199,160,64),(71,74,49))
    }
    def paint_patch(im, rect, base, light, dark, accent, seed, scale=1):
        x,y,w,h=rect; rng=random.Random(seed); dr=ImageDraw.Draw(im)
        # base shading with a restrained lower-side shadow
        for yy in range(h):
            f=yy/max(1,h-1)
            col=tuple(int(base[i]*(1-0.12*f)+dark[i]*(0.12*f)) for i in range(3))+(255,)
            dr.line((x,y+yy,x+w-1,y+yy),fill=col)
        # fine scales, not noisy camouflage
        for yy in range(y+1,y+h-1):
            for xx in range(x+1,x+w-1):
                if rng.random()<0.10:
                    c=light if rng.random()<0.62 else dark
                    dr.point((xx,yy),fill=(*c,255))
                if rng.random()<0.018:
                    dr.point((xx,yy),fill=(*accent,255))
        # occasional small paired scale flecks
        if w >= 6 and h >= 6:
            for _ in range(max(2,w*h//100)):
                xx=rng.randrange(x+2,x+w-2); yy=rng.randrange(y+2,y+h-2)
                c=light if rng.random()<.5 else dark
                dr.rectangle((xx,yy,xx+1,yy),fill=(*c,255))

    def make_atlas(palette_name, female=False, alpha=False):
        im=Image.new('RGBA',(128,128),(0,0,0,0)); base,light,dark,accent,mid=PALETTES[palette_name]
        if female and not alpha:
            base=tuple(int(c*.96+10) for c in base); light=tuple(int(c*.94+10) for c in light)
        if alpha:
            base,light,dark,accent,mid=PALETTES['alpha']
        for i,(name,rect) in enumerate(REGIONS.items()):
            if name in ('horn','horntip','hoof','frillrim'):
                b=(190,174,127) if not alpha else (204,171,83)
                l=(224,211,169) if not alpha else (247,211,105)
                d=(132,116,83) if not alpha else (139,105,49)
                a=(235,226,194) if not alpha else (255,232,132)
            elif name=='belly':
                b=tuple(min(255,int(c*1.12+8)) for c in base); l=tuple(min(255,int(c*1.12+10)) for c in light); d=base; a=accent
            elif name=='muzzle':
                b=tuple(int(c*.90) for c in base); l=base; d=dark; a=accent
            elif name in ('eye','mouth'):
                b=(35,31,25); l=(78,65,45); d=(18,16,15); a=(222,179,79)
            elif name=='scute':
                b=tuple(int(c*.84) for c in base); l=light; d=dark; a=accent
            elif name=='frill':
                b=tuple(int(c*.95+12) for c in base); l=light; d=mid; a=accent
            else:
                b=base; l=light; d=dark; a=accent
            paint_patch(im,rect,b,l,d,a,seed=410+i*37+(1 if female else 0)+(5 if alpha else 0))
        # distinct dorsal pattern, small coherent plates on the back UV
        x,y,w,h=REGIONS['body']; dr=ImageDraw.Draw(im)
        stripe=(accent if not alpha else (231,181,73))
        for yy in (y+4,y+9,y+14):
            for xx in range(x+12,x+w-10,11):
                dr.rectangle((xx,yy,xx+2,yy+1),fill=(*stripe,170))
        # pale face markings and dark nostrils/eye shine
        x,y,w,h=REGIONS['head']; dr=ImageDraw.Draw(im)
        dr.point((x+8,y+7),fill=(24,21,17,255)); dr.point((x+30,y+7),fill=(24,21,17,255))
        dr.point((x+9,y+6),fill=(239,214,157,255)); dr.point((x+31,y+6),fill=(239,214,157,255))
        if alpha:
            # Alpha: restrained gold streaks on flank and frill, not a full flat gold animal.
            dr=ImageDraw.Draw(im)
            for xx in (x+3,x+6,x+33): dr.line((xx,y+11,xx+3,y+14),fill=(245,198,76,255),width=1)
        return im

    for v in ('forest','earth','stone'):
        for gender in ('male','female'):
            make_atlas(v,gender=='female').save(os.path.join(TR,f'triceratops_{v}_{gender}.png'))
    make_atlas('alpha',alpha=True).save(os.path.join(TR,'triceratops_alpha.png'))
    # Glow map: only luminous plates, eyes and horn bands remain opaque; rest transparent.
    glow=Image.new('RGBA',(128,128),(0,0,0,0)); gd=ImageDraw.Draw(glow)
    for name in ('body','head','frill','frillrim','horn','horntip','eye','scute'):
        x,y,w,h=REGIONS[name]
        if name=='body':
            for xx in (x+17,x+28,x+39,x+50): gd.line((xx,y+5,xx+3,y+8),fill=(255,198,65,230),width=2)
        elif name=='head':
            gd.rectangle((x+7,y+6,x+10,y+8),fill=(255,219,100,255)); gd.rectangle((x+29,y+6,x+32,y+8),fill=(255,219,100,255))
        elif name=='frill':
            gd.line((x+4,y+7,x+w-5,y+7),fill=(255,190,61,240),width=2)
        elif name=='frillrim':
            for xx in range(x+3,x+w-3,6): gd.rectangle((xx,y+2,xx+2,y+5),fill=(255,220,115,240))
        else:
            if w >= 4 and h >= 4:
                gd.rectangle((x+1,y+1,x+w-2,y+h-2),fill=(255,211,90,240))
            else:
                gd.point((x,y),fill=(255,211,90,240))
    glow.save(os.path.join(TR,'triceratops_alpha_glow.png'))

    # 32x32 detailed pixel-art paleontology icons
    ITEM=os.path.join(T,'item'); os.makedirs(ITEM,exist_ok=True)
    BONE=(218,205,163,255); HI=(245,232,194,255); MID=(178,158,116,255); SHA=(116,98,69,255); OUT=(67,55,42,255)
    def canvas(): return Image.new('RGBA',(32,32),(0,0,0,0))
    def poly(d,pts,fill,outline=OUT): d.polygon(pts,fill=fill); d.line(pts+[pts[0]],fill=outline,width=1)
    def bone_icon(kind):
     im=canvas(); d=ImageDraw.Draw(im)
     if kind=='fossil_skull':
      poly(d,[(7,12),(9,7),(14,5),(20,6),(24,10),(24,16),(21,20),(20,25),(12,25),(11,21),(7,18)],BONE)
      poly(d,[(7,12),(3,7),(5,6),(11,11)],MID); poly(d,[(23,11),(27,6),(29,8),(24,15)],MID)
      d.ellipse((10,12,14,17),fill=OUT); d.ellipse((18,12,22,17),fill=OUT)
      d.line((14,22,18,22),fill=SHA,width=2); d.line((13,25,19,25),fill=HI,width=1)
     elif kind=='fossil_vertebra':
      d.ellipse((9,9,23,23),fill=MID,outline=OUT,width=1); d.ellipse((13,13,19,19),fill=(57,48,38,255),outline=SHA)
      poly(d,[(12,11),(7,5),(10,4),(16,10)],BONE); poly(d,[(20,11),(25,5),(28,7),(21,14)],BONE)
      poly(d,[(12,21),(6,26),(9,28),(16,22)],MID); poly(d,[(20,21),(26,26),(23,29),(17,22)],MID)
     elif kind=='fossil_rib':
      d.arc((5,4,27,29),5,175,fill=OUT,width=5); d.arc((6,5,26,28),5,175,fill=BONE,width=3)
      d.line((6,18,5,23),fill=HI,width=2); d.line((26,18,27,23),fill=SHA,width=2)
     elif kind=='fossil_tooth':
      poly(d,[(8,8),(13,10),(16,5),(19,10),(24,8),(22,20),(18,27),(14,27),(10,20)],HI)
      d.polygon([(10,19),(16,22),(22,19),(18,27),(14,27)],fill=MID)
      d.line((13,11,16,8),fill=HI,width=1)
     elif kind=='fossil_limb_bone':
      poly(d,[(7,6),(11,4),(14,8),(18,18),(22,23),(26,24),(27,28),(22,29),(17,25),(12,15),(8,12),(5,10)],BONE)
      d.ellipse((4,4,12,12),fill=MID,outline=OUT); d.ellipse((21,21,29,29),fill=MID,outline=OUT)
      d.line((10,9,20,22),fill=HI,width=2)
     elif kind=='fossil_fragment':
      poly(d,[(5,12),(10,7),(16,9),(21,5),(27,12),(25,20),(21,26),(12,25),(7,21)],MID)
      poly(d,[(10,13),(15,11),(20,14),(22,19),(16,22),(10,19)],BONE)
      d.line((12,14,17,13),fill=HI,width=2)
     elif kind=='unidentified_fossil':
      poly(d,[(4,13),(8,7),(15,8),(20,5),(27,10),(29,19),(23,25),(14,27),(7,23)],(116,94,66,255))
      poly(d,[(11,17),(15,11),(19,13),(21,19),(17,23),(12,22)],BONE)
      d.line((15,14,18,18),fill=HI,width=2)
     elif kind=='fossil_brush':
      d.line((8,25,22,9),fill=OUT,width=6); d.line((8,24,22,9),fill=(135,86,48,255),width=4)
      poly(d,[(18,10),(22,4),(28,8),(23,15)],(198,172,119,255))
      for i in range(4): d.line((20+i,12-i,24+i,16-i),fill=HI,width=1)
     elif kind=='paleontology_tool':
      d.line((9,24,21,11),fill=OUT,width=6); d.line((9,23,21,11),fill=(135,86,48,255),width=4)
      poly(d,[(18,10),(19,5),(26,3),(28,7),(23,14)],(151,157,157,255))
      d.line((21,8,26,5),fill=(225,230,226,255),width=2)
     return im
    for name in ('fossil_skull','fossil_vertebra','fossil_rib','fossil_tooth','fossil_limb_bone','fossil_fragment','unidentified_fossil','fossil_brush','paleontology_tool'):
     bone_icon(name).save(os.path.join(ITEM,name+'.png'))

    # Richer 32x32 block textures
    BLOCK=os.path.join(T,'block'); os.makedirs(BLOCK,exist_ok=True)
    def noise_texture(name, base, palette, seed, detail='stone'):
     rng=random.Random(seed); im=Image.new('RGBA',(32,32),(*base,255)); d=ImageDraw.Draw(im)
     for y in range(32):
      for x in range(32):
       if rng.random()<.18:
        c=rng.choice(palette); d.point((x,y),fill=(*c,255))
     if detail=='deposit':
      # Embedded pale bone seam and sediment strata.
      d.line((3,23,9,18,14,19,20,12,28,10),fill=(178,160,120,255),width=3)
      d.line((4,22,10,17,14,18,21,11,27,9),fill=(230,217,177,255),width=1)
      for x,y in ((8,7),(22,25),(27,18),(14,28)): d.rectangle((x,y,x+2,y+1),fill=(210,194,153,255))
     elif detail=='table':
      d.rectangle((2,2,29,29),outline=(61,40,25,255),width=2)
      for y in (6,13,21,27): d.line((3,y,28,y),fill=(105,66,39,255),width=1)
      d.rectangle((8,8,23,18),fill=(211,199,160,255),outline=(80,59,39,255))
      d.line((10,11,20,11),fill=(121,103,74,255),width=1); d.line((10,14,18,14),fill=(121,103,74,255),width=1)
      d.line((5,23,26,23),fill=(185,137,76,255),width=2)
     elif detail=='bone':
      d.rectangle((0,0,31,31),fill=(210,195,154,255))
      for x in range(0,32,8): d.line((x,0,x,31),fill=(178,159,120,255),width=1)
      d.line((2,26,13,15,18,18,29,5),fill=(242,230,193,255),width=4)
      d.line((2,26,13,15,18,18,29,5),fill=(150,130,94,255),width=1)
     return im
    noise_texture('fossil_deposit.png',(95,91,77),[(125,117,93),(69,76,69),(143,131,101),(84,86,74),(178,159,120)],222,'deposit').save(os.path.join(BLOCK,'fossil_deposit.png'))
    noise_texture('research_table.png',(112,76,45),[(137,92,53),(82,53,34),(164,118,70),(194,167,111)],223,'table').save(os.path.join(BLOCK,'research_table.png'))
    noise_texture('triceratops_skeleton.png',(210,195,154),[(178,159,120),(242,230,193),(150,130,94)],224,'bone').save(os.path.join(BLOCK,'triceratops_skeleton.png'))
    print('Texturas paleontológicas y del Triceratops generadas')

    # Tablero y laterales separados para el modelo 3D de la mesa de investigación.
    side = Image.new('RGBA', (32, 32), (105, 67, 39, 255)); sd = ImageDraw.Draw(side); rr = random.Random(910)
    for yy in range(32):
        col = (105, 67, 39) if yy % 8 not in (0, 1) else (74, 45, 27)
        sd.line((0, yy, 31, yy), fill=(*col, 255))
        if yy % 8 in (2, 5):
            for xx in range(2, 31, 7):
                if rr.random() < .7: sd.line((xx, yy, xx + 3, yy), fill=(146, 98, 55, 255))
    for xx, yy in ((7, 8), (24, 23), (15, 4)):
        sd.ellipse((xx-2, yy-1, xx+2, yy+1), outline=(63, 40, 25, 255)); sd.point((xx, yy), fill=(158, 111, 67, 255))
    side.save(os.path.join(BLOCK, 'research_table_side.png'))
    top = Image.new('RGBA', (32, 32), (126, 82, 46, 255)); td = ImageDraw.Draw(top)
    for yy in (0, 8, 16, 24, 31): td.line((0, yy, 31, yy), fill=(71, 43, 25, 255), width=1)
    for yy in (3, 11, 19, 27): td.line((1, yy, 30, yy), fill=(153, 103, 58, 255), width=1)
    td.rectangle((6, 5, 24, 25), fill=(68, 46, 30, 255)); td.rectangle((7, 4, 23, 24), fill=(222, 210, 174, 255), outline=(126, 101, 68, 255))
    for yy in (8, 11, 14, 17): td.line((10, yy, 20-(yy%2), yy), fill=(150, 130, 92, 255), width=1)
    td.polygon([(15, 17), (13, 20), (15, 22), (17, 20)], fill=(181, 162, 121, 255), outline=(101, 84, 57, 255))
    td.line((25, 5, 28, 2), fill=(72, 43, 26, 255), width=2); td.line((24, 6, 27, 3), fill=(207, 179, 121, 255), width=2)
    top.save(os.path.join(BLOCK, 'research_table_top.png'))

if __name__ == "__main__":
    run()
