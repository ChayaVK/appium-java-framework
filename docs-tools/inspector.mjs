// Docs only: drives the Appium Inspector (web version served by the Appium "inspector" plugin)
// and takes screenshots for the guide. Every step is best-effort.
import { chromium } from 'playwright';
import fs from 'fs';
const out = process.argv[2] || 'tour/inspector';
fs.mkdirSync(out, { recursive: true });
const b = await chromium.launch();
const p = await b.newPage({ viewport: { width: 1600, height: 1000 } });
const shot = async (n) => { try { await p.screenshot({ path: `${out}/${n}.png` }); console.log('shot', n); } catch (e) { console.log('shot failed', n, e.message); } };
const tryit = async (label, fn) => { try { await fn(); console.log('ok', label); } catch (e) { console.log('FAILED', label, e.message.split('\n')[0]); } };
await p.goto('http://127.0.0.1:4723/inspector', { waitUntil: 'networkidle' });
await p.waitForTimeout(4000);
await shot('i01_start');
fs.writeFileSync(`${out}/i01_start.html`, await p.content());
await tryit('attach tab', async () => { await p.getByText('Attach to Session', { exact: false }).first().click(); });
await p.waitForTimeout(3000);
await shot('i02_attach_tab');
fs.writeFileSync(`${out}/i02_attach.html`, await p.content());
await tryit('attach button', async () => {
  const btns = p.getByRole('button', { name: /Attach to Session/i });
  await btns.last().click();
});
await p.waitForTimeout(20000);
await shot('i03_session');
fs.writeFileSync(`${out}/i03_session.html`, await p.content());
await tryit('select login_button in tree', async () => { await p.getByText('login_button').first().click(); });
await p.waitForTimeout(3000);
await shot('i04_selected');
fs.writeFileSync(`${out}/i04_selected.html`, await p.content());
await b.close();
