const cacheName='rihe-mobile-2.2.0'
const resources=['./','./index.html','./manifest.webmanifest','./192.png','./512.png'].map(x=>new URL(x,self.registration.scope).href)
self.oninstall=e=>e.waitUntil(caches.open(cacheName).then(c=>c.addAll(resources)).then(()=>self.skipWaiting()))
self.onactivate=e=>e.waitUntil(caches.keys().then(keys=>Promise.all(keys.filter(k=>k.startsWith('rihe-mobile-')&&k!==cacheName).map(k=>caches.delete(k)))).then(()=>clients.claim()))
self.onfetch=e=>{
 let url=new URL(e.request.url);url.search=''
 if(e.request.method!=='GET'||!resources.includes(url.href))return
 e.respondWith((async()=>{
 const cache=await caches.open(cacheName)
 try{
 const response=await fetch(e.request)
 if(response.ok){await cache.put(url.href,response.clone());return response}
 return await cache.match(url.href)||response
 }catch{return await cache.match(url.href)||Response.error()}
 })())
}
