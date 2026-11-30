import React from 'react';
import { View, Text, ScrollView } from 'react-native';
import { tid } from './ids';
import { s, C, Header, Button } from './ui';
import { PRODUCTS, formatPrice } from './data';

export const DELIVERY_FEE = 49;
export const FREE_DELIVERY_FROM = 999;

export function totals(cart) {
  const subtotal = cart.reduce((sum, i) => sum + PRODUCTS.find(p => p.id === i.id).price * i.qty, 0);
  const delivery = subtotal === 0 || subtotal >= FREE_DELIVERY_FROM ? 0 : DELIVERY_FEE;
  return { subtotal, delivery, total: subtotal + delivery };
}

export default function CartScreen({ cart, onChangeQty, onRemove, onCheckout, onBack }) {
  const t = totals(cart);
  return (
    <View style={s.screen}>
      <Header title="Your cart" onBack={onBack} />
      <ScrollView contentContainerStyle={s.body}>
        {cart.length === 0 ? (
          <Text {...tid('empty_cart_message')} style={[s.p, { textAlign: 'center', marginTop: 40 }]}>Your cart is empty</Text>
        ) : null}
        {cart.map(item => {
          const p = PRODUCTS.find(x => x.id === item.id);
          return (
            <View key={item.id} style={s.card}>
              <Text {...tid('cart_item_name_' + p.id)} style={s.h2}>{p.name}</Text>
              <Text {...tid('cart_item_price_' + p.id)} style={{ color: C.muted, marginTop: 2 }}>{formatPrice(p.price) + ' each'}</Text>
              <View style={[s.row, { marginTop: 8 }]}>
                <Button id={'cart_minus_' + p.id} label="−" kind="secondary" style={{ marginTop: 0, width: 46, paddingVertical: 8 }} disabled={item.qty <= 1} onPress={() => onChangeQty(p.id, item.qty - 1)} />
                <Text {...tid('cart_qty_' + p.id)} style={{ fontSize: 18, fontWeight: '700', marginHorizontal: 16, color: C.text }}>{item.qty}</Text>
                <Button id={'cart_plus_' + p.id} label="+" kind="secondary" style={{ marginTop: 0, width: 46, paddingVertical: 8 }} disabled={item.qty >= 5} onPress={() => onChangeQty(p.id, item.qty + 1)} />
                <View style={{ flex: 1 }} />
                <Button id={'cart_remove_' + p.id} label="Remove" kind="danger" style={{ marginTop: 0, paddingHorizontal: 14, paddingVertical: 8 }} onPress={() => onRemove(p.id)} />
              </View>
            </View>
          );
        })}
        {cart.length > 0 ? (
          <View style={[s.card, { marginTop: 4 }]}>
            <View style={[s.row, { justifyContent: 'space-between' }]}>
              <Text style={s.p}>Subtotal</Text>
              <Text {...tid('cart_subtotal')} style={s.p}>{formatPrice(t.subtotal)}</Text>
            </View>
            <View style={[s.row, { justifyContent: 'space-between', marginTop: 6 }]}>
              <Text style={s.p}>Delivery</Text>
              <Text {...tid('cart_delivery')} style={s.p}>{t.delivery === 0 ? 'Free' : formatPrice(t.delivery)}</Text>
            </View>
            <View style={[s.row, { justifyContent: 'space-between', marginTop: 10, borderTopWidth: 1, borderTopColor: C.line, paddingTop: 10 }]}>
              <Text style={s.h2}>Total</Text>
              <Text {...tid('cart_total')} style={s.h2}>{formatPrice(t.total)}</Text>
            </View>
            <Text style={{ color: C.muted, marginTop: 6 }}>{'Free delivery on orders of ' + formatPrice(FREE_DELIVERY_FROM) + ' or more'}</Text>
          </View>
        ) : null}
        <Button id="checkout_button" label="Checkout" disabled={cart.length === 0} onPress={onCheckout} />
      </ScrollView>
    </View>
  );
}
