const CACHE_NAME = 'cepkit-v12';
const APP_FILES = [
 './','./index.html','./assets/i18n.js','./manifest.json','./assets/logo.svg','./assets/icon-192.png','./assets/icon-512.png',
 './apps/mesai-sayaci.html','./apps/zikirmatik.html','./apps/app.js',
 './apps/alisveris-listesi.html',
 './apps/yapilacaklar.html',
 './apps/gelir-gider.html',
 './apps/gun-sayaci.html',
 './apps/pomodoro.html',
 './apps/su-icme-sayaci.html',
 './apps/ilac-hatirlatici.html',
 './apps/uyku-takipcisi.html',
 './apps/kilo-takipcisi.html',
 './apps/aliskanlik-takipcisi.html',
 './apps/kuran.html',
 './apps/2048.html',
 './apps/sudoku.html',
 './apps/mayin-tarlasi.html',
 './apps/hafiza-oyunu.html',
 './apps/kelime-oyunu.html',
 './apps/sifre-uretici.html',
 './apps/not-defteri.html',
 './apps/geri-sayim.html',
 './apps/kronometre.html',
 './apps/birim-donusturucu.html',
 './apps/hesap-makinesi.html',
];
self.addEventListener('install',e=>e.waitUntil(caches.open(CACHE_NAME).then(c=>c.addAll(APP_FILES)).then(()=>self.skipWaiting())));
self.addEventListener('activate',e=>e.waitUntil(caches.keys().then(keys=>Promise.all(keys.filter(k=>k!==CACHE_NAME).map(k=>caches.delete(k)))).then(()=>self.clients.claim())));
self.addEventListener('fetch',e=>{const r=e.request;if(r.method!=='GET'||new URL(r.url).origin!==self.location.origin)return;e.respondWith(fetch(r).then(res=>{if(res&&res.ok){const cp=res.clone();caches.open(CACHE_NAME).then(c=>c.put(r,cp));}return res;}).catch(()=>caches.match(r).then(c=>c|| (r.mode==='navigate'?caches.match('./index.html'):Response.error()))));});
