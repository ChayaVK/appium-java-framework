// Docs only: drives the Appium Inspector (web version served by the Appium "inspector" plugin)
// and takes screenshots for the guide. Every step is best-effort.
import { chromium } from 'playwright';
import fs from 'fs';
const out = process.argv[2] || 'tour/inspector';
const apk = process.argv[3];
fs.mkdirSync(out, { recursive: true });
const b = await chromium.launch();
const p = await b.newPage({ viewport: { width: 1680, height: 1000 } });
const shot = async (n) => { try { await p.screenshot({ path: `${out}/${n}.png` }); fs.writeFileSync(`${out}/${n}.html`, await p.content()); console.log('shot', n); } catch (e) { console.log('shot failed', n, e.message); } };
const tryit = async (label, fn) => { try { await fn(); console.log('ok', label); } catch (e) { console.log('FAILED', label, e.message.split('\n')[0]); } };
await p.goto('http://127.0.0.1:4723/inspector', { waitUntil: 'networkidle' });
await p.waitForTimeout(4000);
await shot('i01_start');
const caps = {
  platformName: 'Android',
  'appium:automationName': 'UiAutomator2',
  'appium:deviceName': 'Android Emulator',
  'appium:app': apk,
  'appium:appPackage': 'com.qamadeeasy.shop',
  'appium:appActivity': '.MainActivity',
};
await tryit('edit raw json', async () => { await p.getByRole('button', { name: 'Edit Raw JSON' }).click(); });
await p.waitForTimeout(1000);
await tryit('fill json', async () => { await p.locator('textarea').first().fill(JSON.stringify(caps, null, 2)); });
await shot('i02_editing');
await tryit('save json', async () => {
  const save = p.locator('button[aria-label*="Save" i], button[aria-label*="Apply" i], button[aria-label*="Done" i]');
  console.log('save buttons', await save.count());
  await save.first().click();
});
await p.waitForTimeout(1500);
await shot('i03_caps');
await tryit('start session', async () => { await p.locator('#btnStartSession').click(); });
await p.waitForTimeout(30000);
await shot('i04_session');
await tryit('tap Login button in the screenshot', async () => {
  const img = p.locator('#screenshot');
  const box = await img.boundingBox();
  // The Login button spans most of the width at 46% of the screen height
  await p.mouse.click(box.x + box.width * 0.15, box.y + box.height * 0.462);   // the button's left part, away from its text
});
await p.waitForTimeout(4000);
await shot('i05_selected');
await b.close();
