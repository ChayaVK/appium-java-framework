// Docs only: screenshots of the Extent HTML report.
import { chromium } from 'playwright';
import fs from 'fs';
const [,, report, out] = process.argv;
fs.mkdirSync(out, { recursive: true });
const b = await chromium.launch();
const p = await b.newPage({ viewport: { width: 1500, height: 900 } });
const shot = async (n) => { try { await p.screenshot({ path: `${out}/${n}.png` }); fs.writeFileSync(`${out}/${n}.html`, await p.content()); console.log('shot', n); } catch (e) { console.log('shot failed', n, e.message); } };
const tryit = async (label, fn) => { try { await fn(); console.log('ok', label); } catch (e) { console.log('FAILED', label, e.message.split('\n')[0]); } };
await p.goto('file://' + report, { waitUntil: 'networkidle' });
await p.waitForTimeout(3000);
await shot('r01_tests');
await tryit('open failed test', async () => { await p.locator('li[status="fail"]').first().click(); });
await p.waitForTimeout(2000);
await shot('r02_failed');
await tryit('dashboard', async () => { await p.locator(`[onclick="toggleView('dashboard-view')"]`).first().click(); });
await p.waitForTimeout(2500);
await shot('r03_dashboard');
await b.close();
