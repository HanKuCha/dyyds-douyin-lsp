import zipfile, hashlib, sys
from androguard.core.dex import DEX

apk = sys.argv[1] if len(sys.argv) > 1 else r"D:\Lenovo\Documents\deepseek\攻击\work\douyin_lsp\green_build\out_signed.apk"
data = zipfile.ZipFile(apk).read("classes.dex")
print("classes.dex bytes", len(data), "sha256", hashlib.sha256(data).hexdigest())
d = DEX(data)
print("classes", len(list(d.get_classes())))

def show(needle, maxhits=20):
    hits = 0
    for c in d.get_classes():
        cname = c.get_name()
        for m in c.get_methods():
            code = m.get_code()
            if not code: continue
            ins = list(code.get_bc().get_instructions())
            for i, x in enumerate(ins):
                if needle in str(x.get_output()):
                    hits += 1
                    if hits <= maxhits:
                        print("HIT", cname, m.get_name(), m.get_descriptor(), i, str(x.get_output()))
                        for j in range(max(0, i-2), min(len(ins), i+2)):
                            print("   ", j, str(ins[j].get_output()))
    print("TOTAL", needle, hits)

show("addFlags")
show("setSecure")
show("setRecentsScreenshotEnabled")
for c in d.get_classes():
    if "awemes/MainActivity" in c.get_name().replace("Lcom/ss/android/ugc/", "Lcom/ss/android/ugc/"):
        pass
# the gate method first instruction
for c in d.get_classes():
    if "ᲈᛳᛷᛷ" in c.get_name():
        for m in c.get_methods():
            if m.get_name() == "ᛶᲈᛸ":
                ins = list(m.get_code().get_bc().get_instructions())
                print("GATE", m.get_descriptor(), "n=", len(ins), "first:", str(ins[0].get_output()), "|", str(ins[1].get_output()))
