// Practice data for the QAMadeEasy Shop app. Everything is local: no server, no internet.

export const USERS = {
  qauser: { password: 'Pass@123', name: 'QA User', locked: false },
  lockeduser: { password: 'Pass@123', name: 'Locked User', locked: true },
};

export const PRODUCTS = [
  { id: 1, name: 'Wireless Earbuds', price: 1499, category: 'Audio', description: 'Bluetooth earbuds with a charging case and 24 hours of battery.' },
  { id: 2, name: 'Smart Watch', price: 3999, category: 'Wearables', description: 'Tracks steps, heart rate and sleep. Water resistant.' },
  { id: 3, name: 'Power Bank 10000 mAh', price: 1199, category: 'Accessories', description: 'Charges two devices at once with fast charging.' },
  { id: 4, name: 'Phone Stand', price: 299, category: 'Accessories', description: 'Foldable aluminium stand for phones and small tablets.' },
  { id: 5, name: 'Bluetooth Speaker', price: 2499, category: 'Audio', description: 'Portable speaker with deep bass and 12 hours of play time.' },
  { id: 6, name: 'USB-C Cable', price: 199, category: 'Accessories', description: 'One metre braided cable for charging and data.' },
  { id: 7, name: 'Fitness Band', price: 1799, category: 'Wearables', description: 'Slim band with step count, alarms and notifications.' },
  { id: 8, name: 'Laptop Sleeve', price: 899, category: 'Accessories', description: 'Padded sleeve for laptops up to 14 inches.' },
  { id: 9, name: 'Webcam HD', price: 2199, category: 'Computer', description: 'Full HD webcam with a built-in microphone.' },
  { id: 10, name: 'Wireless Mouse', price: 699, category: 'Computer', description: 'Silent clicks and a battery that lasts a year.' },
];

// Formats 149900 as "₹1,49,900" (Indian digit grouping), without relying on Intl.
export function formatPrice(value) {
  const s = String(Math.round(value));
  if (s.length <= 3) return '₹' + s;
  const last3 = s.slice(-3);
  let rest = s.slice(0, -3);
  const parts = [];
  while (rest.length > 2) { parts.unshift(rest.slice(-2)); rest = rest.slice(0, -2); }
  if (rest) parts.unshift(rest);
  return '₹' + parts.join(',') + ',' + last3;
}
