const fs=require('node:fs');const http=require('node:http');const assert=require('node:assert/strict');const {chromium}=require('playwright');
const html=fs.readFileSync('index.html');
const server=http.createServer((req,res)=>{if(req.url==='/'||req.url==='/index.html'){res.setHeader('content-type','text/html; charset=utf-8');res.end(html)}else{res.writeHead(404);res.end()}});
(async()=>{let browser;try{
 await new Promise(resolve=>server.listen(0,'127.0.0.1',resolve));
 browser=await chromium.launch({args:['--use-angle=swiftshader','--enable-unsafe-swiftshader','--disable-dev-shm-usage']});
 for(const mobile of [false,true]){
 const context=await browser.newContext({viewport:mobile?{width:844,height:390}:{width:1280,height:800},hasTouch:mobile,serviceWorkers:'block'});
 await context.addInitScript(m=>localStorage.setItem('apex.deviceMode.v1',m?'phone':'computer'),mobile);
 const page=await context.newPage();const errors=[];page.on('pageerror',e=>errors.push(String(e)));
 await page.goto('http://127.0.0.1:'+server.address().port+'/',{waitUntil:'domcontentloaded'});
 await page.waitForFunction(()=>typeof sceneReady!=='undefined'&&sceneReady,{},{timeout:120000});
 assert.equal(await page.locator('#viewport canvas').count(),1);
 await page.locator('#openTrackEditor').click();
 await page.locator('#trackEditor[open]').waitFor();
 await page.locator('#teSize').selectOption('10');
 assert.equal(await page.evaluate(()=>teSizeKm),10);
 await page.locator('#teSize').selectOption('1');
 assert.equal(await page.evaluate(()=>teHalf()),500);
 await page.locator('#teSave').click();
 await page.locator('#teTest').click();
 await page.waitForFunction(()=>mode==='drive'&&activeMap==='editor'&&mapSize===500,{},{timeout:120000});
 await page.waitForTimeout(600);
 assert.deepEqual(errors,[]);
 await context.close();
 console.log(mobile?'Mobile smoke passed':'Desktop smoke passed');
 }
 }catch(e){console.error(e);process.exitCode=1}finally{if(browser)await browser.close();server.close()}})();
