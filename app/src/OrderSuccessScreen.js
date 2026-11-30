import React from 'react';
import { View, Text } from 'react-native';
import { tid } from './ids';
import { s, C, Header, Button } from './ui';
import { formatPrice } from './data';

export default function OrderSuccessScreen({ order, onContinue }) {
  return (
    <View style={s.screen}>
      <Header title="Order placed" />
      <View style={[s.body, { alignItems: 'center', paddingTop: 48 }]}>
        <Text style={{ fontSize: 52, color: C.green }}>✓</Text>
        <Text {...tid('order_success_message')} style={[s.h1, { marginTop: 8, textAlign: 'center' }]}>Thank you for your order!</Text>
        <Text {...tid('order_id')} style={[s.p, { marginTop: 14 }]}>{'Order ID: ' + order.id}</Text>
        <Text {...tid('order_total')} style={[s.p, { marginTop: 6 }]}>{'Amount: ' + formatPrice(order.total)}</Text>
        <Text {...tid('order_customer')} style={[s.p, { marginTop: 6 }]}>{'Deliver to: ' + order.name}</Text>
        <Button id="continue_shopping_button" label="Continue shopping" onPress={onContinue} style={{ alignSelf: 'stretch' }} />
      </View>
    </View>
  );
}
