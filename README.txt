═══════════════════════════════════════════════════════════════
  WATERMOD - Minecraft Java 1.20.1 Forge Mod
  PojavLauncher UYUMLU
═══════════════════════════════════════════════════════════════

📦 MOD ÖZELLİKLERİ
───────────────────
  ✦ Dalgalı su texture'ları (1024x1024 / 512x512)
  ✦ Beyaz su sıçramaları (particle efektleri)
  ✦ Tekne fırlatma - yüksek dalgalardan tekne havaya fırlar
  ✦ TNT patlayınca kuyuya su dolar
  ✦ Gri su ve normal su desteği
  ✦ Blok/item ıslanma efektleri (WIP)

🎨 TEXTURE'LAR
───────────────
  • water_still.png      → Dalgalı durgun su (mavi, 1024x)
  • water_flow.png       → Dalgalı akan su (mavi, 512x)
  • water_placeholder.png→ Düz su (mavi, 1024x)
  • *_grey.png           → Gri versiyonlar

⚡ MEKANİKLER
─────────────
  1. TEKNE FIRLATMA
     - Tekne su üzerindeyse %30 ihtimalle dalga tarafından
       havaya fırlatılır
     - Beyaz su sıçrama partikülleri çıkar

  2. TNT + KUYU = SU
     - Kuyuda (etrafı bloklarla çevrili) TNT patlatırsan
     - Etraf suyla dolar
     - Su partikülleri fırlar

  3. BEYAZ SICRAMALAR
     - Tekne düşerken/dalgalanırken beyaz splash particle'ları
     - Hem mavi hem gri su için geçerli

📱 POJAVLAUNCHER KURULUM
─────────────────────────
  1. Bu modu DERLE (aşağıya bak)
  2. Çıkan .jar dosyasını şuraya at:
     /storage/emulated/0/games/PojavLauncher/.minecraft/mods/
  3. Forge 1.20.1 profili ile başlat

🔨 DERLEME TALİMATLARI
───────────────────────
  1. PC'ye Java 17 kur
  2. Bu klasörde terminal aç
  3. ./gradlew build  (Linux/Mac)
     gradlew.bat build (Windows)
  4. build/libs/ içindeki .jar dosyasını mods klasörüne at

⚠️ BU BİR FORGE MODU!
──────────────────────
  • Forge 1.20.1 (47.x) gereklidir
  • Resource pack değil, MOD klasörüne at
  • PojavLauncher'da Forge profili seç

📝 BİLİNEN SORUNLAR
───────────────────
  • Blok ıslanma ve item ıslanma henüz tamamlanmadı
  • Dalga yükselme/düşme döngüsü WIP
  • Gri su particle'ları ayrı olarak ayarlanmalı

═══════════════════════════════════════════════════════════════
