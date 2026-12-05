# DistroInvaders.java'yı web derlemesine kopyalar. Kodun mantığı aynen kalır; yalnız:
# - java.awt / javax.swing / javax.imageio / javax.sound / java.io.File / java.util.prefs importları
#   tarayıcıda çalışan aynı adlı sınıflara (webawt) çevrilir,
# - System.exit(...) tarayıcıda "sekmeyi kapatın" uyarısı olur (sayfa kendini kapatamaz);
#   metni oyunun kendi getText(tr, en) yardımcısı seçili dile göre seçer.
import re, sys
src = open(sys.argv[1], encoding="utf-8").read()
pattern = r"^import (java\.awt\.|javax\.swing\.|javax\.imageio\.|javax\.sound\.sampled\.|java\.io\.File;|java\.util\.prefs\.)[^\n]*\n"
out, n = re.subn(pattern, "", src, flags=re.M)
assert n >= 1, "değiştirilecek import bulunamadı"
notice = 'WebSystem.exit(getText("Çıkmak için tarayıcı sekmesini kapatın", "Close the browser tab to exit"))'
out, exits = re.subn(r"\bSystem\.exit\([^)]*\)", notice, out)
open(sys.argv[2], "w", encoding="utf-8").write(
    "// Üretilen dosya: prepare.py ile DistroInvaders.java'dan kopyalanır, elle düzenlenmez.\nimport webawt.*;\n" + out)
print(f"hazır: {n} import, {exits} System.exit çevrildi")
