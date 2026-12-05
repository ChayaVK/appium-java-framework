// QAMadeEasy Shop: a practice app for learning mobile test automation with Appium.
// Same screens and the same automation IDs on Android and iOS.
import React, { useEffect, useRef, useState } from 'react';
import { BackHandler, Linking, SafeAreaView, StatusBar, View } from 'react-native';
import { C } from './src/ui';
import LoginScreen from './src/LoginScreen';
import ProductsScreen from './src/ProductsScreen';
import DetailsScreen from './src/DetailsScreen';
import CartScreen from './src/CartScreen';
import CheckoutScreen from './src/CheckoutScreen';
import OrderSuccessScreen from './src/OrderSuccessScreen';
import MenuScreen, { AboutScreen } from './src/MenuScreen';
import FormsScreen from './src/FormsScreen';
import GesturesScreen from './src/GesturesScreen';
import { LongListScreen, AlertsScreen, WebViewScreen } from './src/MoreScreens';
import PracticeScreen from './src/PracticeScreen';

export default function App() {
  const [user, setUser] = useState(null);
  const [stack, setStack] = useState([{ name: 'login' }]);
  const [cart, setCart] = useState([]);
  const [order, setOrder] = useState(null);
  const orderNo = useRef(1001);
  const pendingLink = useRef(null);

  const current = stack[stack.length - 1];
  const push = (name, params = {}) => setStack(st => [...st, { name, ...params }]);
  const back = () => setStack(st => (st.length > 1 ? st.slice(0, -1) : st));
  const resetTo = (name) => setStack([{ name }]);

  // Android hardware back button goes back one screen (but never past the products or login screen).
  useEffect(() => {
    const sub = BackHandler.addEventListener('hardwareBackPress', () => {
      if (stack.length > 1 && current.name !== 'success') { back(); return true; }
      return false;
    });
    return () => sub.remove();
  }, [stack]);

  // Deep links: qmeshop://product/2 opens that product. If nobody is logged in yet,
  // the link is remembered and opened right after login.
  function openLink(url) {
    const m = /^qmeshop:\/\/product\/(\d+)/.exec(url || '');
    if (!m) return false;
    setStack([{ name: 'products' }, { name: 'details', productId: Number(m[1]) }]);
    return true;
  }
  const userRef = useRef(null);
  userRef.current = user;
  useEffect(() => {
    const handle = url => {
      if (!url) return;
      console.log('Deep link received: ' + url);
      if (userRef.current) openLink(url);
      else pendingLink.current = url;
    };
    Linking.getInitialURL().then(handle);
    const sub = Linking.addEventListener('url', e => handle(e.url));
    return () => sub.remove();
  }, []);

  function addToCart(id, qty) {
    setCart(c => {
      const found = c.find(i => i.id === id);
      if (found) return c.map(i => (i.id === id ? { ...i, qty: Math.min(5, i.qty + qty) } : i));
      return [...c, { id, qty: Math.min(5, qty) }];
    });
  }
  const removeFromCart = id => setCart(c => c.filter(i => i.id !== id));
  const changeQty = (id, qty) => setCart(c => c.map(i => (i.id === id ? { ...i, qty } : i)));

  let screen = null;
  switch (current.name) {
    case 'login':
      screen = <LoginScreen onLogin={u => { setUser(u); const link = pendingLink.current; pendingLink.current = null; if (!openLink(link)) resetTo('products'); }} />;
      break;
    case 'products':
      screen = <ProductsScreen cart={cart} onAdd={addToCart} onRemove={removeFromCart} onOpen={id => push('details', { productId: id })} onCart={() => push('cart')} onMenu={() => push('menu')} />;
      break;
    case 'details':
      screen = <DetailsScreen productId={current.productId} onAdd={addToCart} onBack={back} />;
      break;
    case 'cart':
      screen = <CartScreen cart={cart} onChangeQty={changeQty} onRemove={removeFromCart} onCheckout={() => push('checkout')} onBack={back} />;
      break;
    case 'checkout':
      screen = <CheckoutScreen cart={cart} onBack={back} onPlaceOrder={o => {
        setOrder({ ...o, id: 'QME' + orderNo.current });
        orderNo.current += 1;
        setCart([]);
        setStack([{ name: 'products' }, { name: 'success' }]);
      }} />;
      break;
    case 'success':
      screen = <OrderSuccessScreen order={order} onContinue={() => resetTo('products')} />;
      break;
    case 'menu':
      screen = <MenuScreen user={user} onBack={back} onGo={push} onLogout={() => { setUser(null); setCart([]); resetTo('login'); }} />;
      break;
    case 'forms': screen = <FormsScreen onBack={back} />; break;
    case 'gestures': screen = <GesturesScreen onBack={back} />; break;
    case 'longlist': screen = <LongListScreen onBack={back} />; break;
    case 'alerts': screen = <AlertsScreen onBack={back} />; break;
    case 'webview': screen = <WebViewScreen onBack={back} />; break;
    case 'about': screen = <AboutScreen onBack={back} />; break;
    case 'practice': screen = <PracticeScreen onBack={back} />; break;
    default: screen = null;
  }

  return (
    <SafeAreaView style={{ flex: 1, backgroundColor: C.navy }}>
      <StatusBar barStyle="light-content" backgroundColor={C.navy} />
      <View style={{ flex: 1, backgroundColor: C.cream }}>{screen}</View>
    </SafeAreaView>
  );
}
